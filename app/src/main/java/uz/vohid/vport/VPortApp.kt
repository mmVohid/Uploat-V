package uz.vohid.vport

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import com.yausername.ffmpeg.FFmpeg
import com.yausername.youtubedl_android.YoutubeDL
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import uz.vohid.vport.download.DownloadManager
import uz.vohid.vport.download.EngineUpdater

class VPortApp : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this
        // Sozlamalar fonda oldindan yuklanadi: birinchi ekran tema bilan darrov chiziladi
        uz.vohid.vport.data.SettingsRepository.shared(this)
        createChannels()
        uz.vohid.vport.download.CookieStore.init(this)
        uz.vohid.vport.download.Preflight.init(this)
        uz.vohid.vport.download.ErrorLog.init(this)
        DownloadManager.init(this)
        EngineUpdater.init(this)
        uz.vohid.vport.ui.EngineWatch.init(this)

        // Dvigatel (Python + yt-dlp + ffmpeg) og'ir: birinchi kadr chizilib bo'lgach ishga tushadi.
        // Yuklash yoki ma'lumot kerak bo'lib qolsa, awaitEngine() uni darrov boshlaydi.
        CoroutineScope(Dispatchers.Default).launch {
            delay(ENGINE_DELAY_MS)
            startEngine()
        }
    }

    private fun startEngine() {
        if (!engineStarted.compareAndSet(false, true)) return
        CoroutineScope(Dispatchers.IO).launch {
            try {
                YoutubeDL.getInstance().init(this@VPortApp)
                FFmpeg.getInstance().init(this@VPortApp)
                engineReady.complete(Unit)
            } catch (e: Throwable) {
                runCatching { uz.vohid.vport.download.ErrorLog.add("yt-dlp dvigateli ishga tushmadi", uz.vohid.vport.download.errorReport(e)) }
                engineReady.completeExceptionally(e)
                return@launch
            }
            // Foydalanuvchi ruxsat bergan bo'lsa, yt-dlp kuniga bir marta yangilanadi
            runCatching { EngineUpdater.autoUpdateIfDue(this@VPortApp) }
        }
    }

    private fun createChannels() {
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_PROGRESS, "Yuklash jarayoni", NotificationManager.IMPORTANCE_LOW)
        )
        // Eski "done" kanali (oddiy muhimlik) o'chiriladi: yangisi ekranda banner bo'lib chiqadi (SMS kabi)
        nm.deleteNotificationChannel("done")
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_DONE, "Yuklash natijasi", NotificationManager.IMPORTANCE_HIGH)
        )
        uz.vohid.vport.quick.QuickNotifications.createChannels(nm)
    }

    companion object {
        const val CHANNEL_PROGRESS = "progress"
        const val CHANNEL_DONE = "done_v2"

        /** Dvigatel tayyor bo'lganda yakunlanadi. */
        val engineReady = CompletableDeferred<Unit>()

        private const val ENGINE_DELAY_MS = 700L
        private val engineStarted = AtomicBoolean(false)
        private lateinit var instance: VPortApp

        /** Dvigatelni (hali boshlanmagan bo'lsa) hoziroq ishga tushirib, tayyor bo'lishini kutadi. */
        suspend fun awaitEngine() {
            instance.startEngine()
            engineReady.await()
        }
    }
}
