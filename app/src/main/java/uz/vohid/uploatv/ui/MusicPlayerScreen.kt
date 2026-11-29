package uz.vohid.uploatv.ui

import android.content.ComponentName
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import coil.compose.AsyncImage
import com.google.common.util.concurrent.MoreExecutors
import kotlinx.coroutines.delay
import uz.vohid.uploatv.data.MediaFormat
import uz.vohid.uploatv.download.DownloadItem
import uz.vohid.uploatv.download.DownloadManager
import uz.vohid.uploatv.download.Status
import uz.vohid.uploatv.download.TimeRange
import uz.vohid.uploatv.media.PlaybackService

/** Musiqa navbati: tugagan MP3 yuklashlar, yangilari avval. */
fun musicQueue(items: List<DownloadItem>): List<DownloadItem> =
    items.filter { it.format == MediaFormat.MP3 && it.status == Status.DONE && it.savedUri != null && !it.playlist }
        .sortedByDescending { it.createdAt }

private fun DownloadItem.toMediaItem(): MediaItem = MediaItem.Builder()
    .setMediaId(id)
    .setUri(Uri.parse(savedUri))
    .setMediaMetadata(
        MediaMetadata.Builder()
            .setTitle(title)
            .setArtist(uploader)
            .setArtworkUri(thumbnail?.let(Uri::parse))
            .build(),
    )
    .build()

@Composable
fun MusicPlayerScreen(id: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val items by DownloadManager.items.collectAsStateWithLifecycle()
    val queue = remember(items) { musicQueue(items) }
    var controller by remember { mutableStateOf<MediaController?>(null) }
    var currentId by remember { mutableStateOf<String?>(null) }
    var playing by remember { mutableStateOf(false) }
    var position by remember { mutableLongStateOf(0L) }
    var duration by remember { mutableLongStateOf(0L) }
    var dragging by remember { mutableStateOf(false) }
    var dragValue by remember { mutableFloatStateOf(0f) }
    var hasNext by remember { mutableStateOf(false) }
    var hasPrev by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        val token = SessionToken(context, ComponentName(context, PlaybackService::class.java))
        val future = MediaController.Builder(context, token).buildAsync()
        var listener: Player.Listener? = null
        future.addListener({
            val c = runCatching { future.get() }.getOrNull() ?: return@addListener
            controller = c
            fun sync() {
                currentId = c.currentMediaItem?.mediaId
                playing = c.isPlaying
                duration = c.duration.takeIf { it > 0 } ?: 0L
                hasNext = c.hasNextMediaItem()
                hasPrev = c.hasPreviousMediaItem()
            }
            val l = object : Player.Listener {
                override fun onEvents(player: Player, events: Player.Events) = sync()
            }
            listener = l
            c.addListener(l)
            sync()
        }, MoreExecutors.directExecutor())
        onDispose {
            listener?.let { controller?.removeListener(it) }
            // Boshqaruvchi uziladi, lekin musiqa xizmatda chalinishda davom etadi
            MediaController.releaseFuture(future)
            controller = null
        }
    }

    // Tanlangan trekni boshlash: shu trek allaqachon chalinayotgan bo'lsa, qayta boshlanmaydi
    LaunchedEffect(controller, id) {
        val c = controller ?: return@LaunchedEffect
        val q = musicQueue(DownloadManager.items.value)
        val start = q.indexOfFirst { it.id == id }
        if (start < 0 || c.currentMediaItem?.mediaId == id) return@LaunchedEffect
        c.setMediaItems(q.map { it.toMediaItem() }, start, 0L)
        c.prepare()
        c.play()
    }

    // Joylashuvni yangilab turish
    LaunchedEffect(controller, playing) {
        val c = controller ?: return@LaunchedEffect
        while (true) {
            if (!dragging) position = c.currentPosition.coerceAtLeast(0L)
            if (duration == 0L && c.duration > 0) duration = c.duration
            delay(250)
        }
    }

    val current = queue.firstOrNull { it.id == (currentId ?: id) } ?: queue.firstOrNull { it.id == id }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Orqaga") }
            Text("Musiqa", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(start = 4.dp))
        }
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .widthIn(max = 360.dp)
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(28.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center,
            ) {
                if (current?.thumbnail != null) {
                    AsyncImage(
                        model = current.thumbnail,
                        contentDescription = current.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Icon(
                        Icons.Rounded.MusicNote,
                        contentDescription = null,
                        modifier = Modifier.size(96.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.height(28.dp))
            Text(
                text = current?.title ?: "Fayl topilmadi",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            current?.uploader?.takeIf { it.isNotBlank() }?.let {
                Spacer(Modifier.height(4.dp))
                Text(
                    it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
            val total = (duration / 1000).coerceAtLeast(0L)
            val shown = if (dragging) dragValue else position.toFloat()
            Slider(
                value = if (duration > 0) shown.coerceIn(0f, duration.toFloat()) else 0f,
                onValueChange = {
                    dragging = true
                    dragValue = it
                },
                onValueChangeFinished = {
                    controller?.seekTo(dragValue.toLong())
                    position = dragValue.toLong()
                    dragging = false
                },
                valueRange = 0f..(if (duration > 0) duration.toFloat() else 1f),
                enabled = duration > 0,
            )
            Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(TimeRange.format((shown / 1000).toLong()), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(TimeRange.format(total), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp, top = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = { controller?.seekToPreviousMediaItem() }, enabled = hasPrev, modifier = Modifier.size(64.dp)) {
                Icon(Icons.Rounded.SkipPrevious, contentDescription = "Oldingisi", modifier = Modifier.size(36.dp))
            }
            Spacer(Modifier.size(16.dp))
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
            ) {
                IconButton(
                    onClick = { controller?.let { if (it.isPlaying) it.pause() else it.play() } },
                    modifier = Modifier.fillMaxSize(),
                ) {
                    Icon(
                        if (playing) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = if (playing) "To'xtatish" else "Ijro etish",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(42.dp),
                    )
                }
            }
            Spacer(Modifier.size(16.dp))
            IconButton(onClick = { controller?.seekToNextMediaItem() }, enabled = hasNext, modifier = Modifier.size(64.dp)) {
                Icon(Icons.Rounded.SkipNext, contentDescription = "Keyingisi", modifier = Modifier.size(36.dp))
            }
        }
    }
}
