package uz.vohid.vport.media

import android.content.ComponentName
import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.MoreExecutors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Navbatdagi bitta trek (pleerdagi ro'yxat uchun). */
data class QueueEntry(val id: String, val title: String)

data class PlayerState(
    val mediaId: String? = null,
    val title: String = "",
    val artist: String = "",
    val artwork: String? = null,
    val playing: Boolean = false,
    val durationMs: Long = 0L,
    val hasNext: Boolean = false,
    val hasPrev: Boolean = false,
    val shuffle: Boolean = false,
    val repeat: Int = Player.REPEAT_MODE_OFF,
    val speed: Float = 1f,
    val index: Int = 0,
    val queue: List<QueueEntry> = emptyList()
) {
    val hasMedia get() = mediaId != null
}

/** Musiqa xizmatiga yagona ulanish: pleer ekrani ham, mini-pleer ham shundan foydalanadi. */
object PlayerConnection {
    private val _state = MutableStateFlow(PlayerState())
    val state: StateFlow<PlayerState> = _state.asStateFlow()

    @Volatile
    var controller: MediaController? = null
        private set
    private var connecting = false
    private val pending = mutableListOf<(MediaController) -> Unit>()
    private val main = Handler(Looper.getMainLooper())

    /** Ulanadi (bir marta) va tayyor bo'lgach [block] ni bajaradi. */
    fun connect(context: Context, block: ((MediaController) -> Unit)? = null) {
        controller?.let { c ->
            block?.invoke(c)
            return
        }
        if (block != null) pending += block
        if (connecting) return
        connecting = true
        val app = context.applicationContext
        val token = SessionToken(app, ComponentName(app, PlaybackService::class.java))
        val future = MediaController.Builder(app, token).buildAsync()
        future.addListener({
            connecting = false
            val c = runCatching { future.get() }.getOrNull() ?: return@addListener
            controller = c
            c.addListener(object : Player.Listener {
                override fun onEvents(player: Player, events: Player.Events) = sync(c)
            })
            sync(c)
            pending.toList().also { pending.clear() }.forEach { it(c) }
        }, MoreExecutors.directExecutor())
    }

    private fun sync(c: MediaController) {
        val item = c.currentMediaItem
        val md = item?.mediaMetadata
        val queue = List(c.mediaItemCount) { i ->
            val m = c.getMediaItemAt(i)
            QueueEntry(m.mediaId, m.mediaMetadata.title?.toString().orEmpty())
        }
        _state.update {
            PlayerState(
                mediaId = item?.mediaId,
                title = md?.title?.toString().orEmpty(),
                artist = md?.artist?.toString().orEmpty(),
                artwork = md?.artworkUri?.toString(),
                playing = c.isPlaying,
                durationMs = c.duration.takeIf { it > 0 } ?: 0L,
                hasNext = c.hasNextMediaItem(),
                hasPrev = c.hasPreviousMediaItem(),
                shuffle = c.shuffleModeEnabled,
                repeat = c.repeatMode,
                speed = c.playbackParameters.speed,
                index = c.currentMediaItemIndex,
                queue = queue
            )
        }
    }

    /** Pleer to'xtatiladi va navbat tozalanadi (mini-pleerdagi ✕). */
    fun stop() {
        controller?.run {
            pause()
            clearMediaItems()
        }
    }

    // Uyqu taymeri: belgilangan vaqtdan keyin musiqa pauzaga qo'yiladi
    private val _sleepEnd = MutableStateFlow<Long?>(null)
    val sleepEnd: StateFlow<Long?> = _sleepEnd.asStateFlow()
    private val sleepRunnable = Runnable {
        controller?.pause()
        _sleepEnd.value = null
    }

    fun setSleepTimer(minutes: Int?) {
        main.removeCallbacks(sleepRunnable)
        if (minutes == null) {
            _sleepEnd.value = null
            return
        }
        _sleepEnd.value = System.currentTimeMillis() + minutes * 60_000L
        main.postDelayed(sleepRunnable, minutes * 60_000L)
    }
}
