package uz.vohid.vport.download

import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.IBinder
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import uz.vohid.vport.MainActivity
import uz.vohid.vport.R
import uz.vohid.vport.VPortApp
import uz.vohid.vport.data.AppSettings
import uz.vohid.vport.data.SettingsRepository
import uz.vohid.vport.notify.QuietHours
import uz.vohid.vport.notify.ResultChannels

/** Ilova yopilganda ham yuklash davom etishi uchun foreground xizmat. */
class DownloadService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var job: Job? = null
    private val seen = mutableSetOf<String>()
    private val notified = mutableSetOf<String>()
    private var prevActive = 0
    private var cfg = AppSettings()

    /** Yangi nusxada bir marta eski «Pauzada» xabari tozalanadi (ilova ichidan davom ettirilgan bo'lishi mumkin). */
    private var pausedShown = true

    /** "Hamma tugaganda bitta xabar" rejimida yig'iladigan natijalar. */
    private val batch = mutableListOf<DownloadItem>()

    private fun quietNow() = cfg.quietEnabled && QuietHours.isQuiet(QuietHours.nowMinutes(), cfg.quietStart, cfg.quietEnd)

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(
            NOTIF_ID,
            build("Yuklash boshlanmoqda…", null, 0),
            ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
        )
        if (job == null) {
            job = scope.launch {
                val repo = SettingsRepository(this@DownloadService)
                cfg = repo.settings.first()
                launch { repo.settings.collect { cfg = it } }
                DownloadManager.items.collect { onItems(it) }
            }
        }
        return START_NOT_STICKY
    }

    private suspend fun onItems(items: List<DownloadItem>) {
        val nm = getSystemService(NotificationManager::class.java)
        val active = items.filter { it.isActive }
        seen += active.map { it.id }
        // qayta urinilgan yuklash tugaganda yana xabar berilishi uchun
        notified -= active.map { it.id }.toSet()

        // Har bir video tugashi bilan alohida xabar: qaysi biri yuklandi, qaysi biri yo'q
        val finished = items.filter {
            it.id in seen &&
                it.id !in notified &&
                (it.status == Status.DONE || it.status == Status.FAILED) &&
                !(it.status == Status.FAILED && DownloadManager.willAutoRetry(it.id))
        }
        if (finished.isNotEmpty()) {
            finished.forEach { item ->
                notified += item.id
                val want = if (item.status == Status.DONE) cfg.notifyOnDone else cfg.notifyOnError
                if (!want) return@forEach
                if (cfg.notifySummary) batch += item else nm.notify(resultId(item.id), buildResult(item))
            }
        }
        if (!cfg.notifySummary) batch.clear()

        val waiting = items.count { it.status == Status.FAILED && DownloadManager.willAutoRetry(it.id) }
        val queueEnded = prevActive > 0 && active.isEmpty() && waiting == 0
        if (queueEnded && batch.isNotEmpty()) {
            postSummary(nm, batch.toList())
            batch.clear()
        }
        // Hamma yuklashlar tugadi (bekor qilish hisoblanmaydi): sozlangan tebranish (jim soatlarda emas)
        if (queueEnded && finished.isNotEmpty() && !quietNow()) {
            VibrationPlayer.play(this, cfg.doneVibration)
        }
        // Foydalanuvchi pauza qilgan yuklashlar bo'lsa, «Davom etish» tugmali xabar qoladi
        val pausedCount = items.count { it.paused }
        if (pausedCount == 0 && pausedShown) {
            nm.cancel(PAUSED_ID)
            pausedShown = false
        }
        if (queueEnded && pausedCount > 0) {
            nm.notify(PAUSED_ID, buildPaused(pausedCount))
            pausedShown = true
        }
        prevActive = active.size
        if (active.isEmpty() && waiting == 0) {
            stopForeground(STOP_FOREGROUND_REMOVE)
            stopSelf()
        } else if (active.isEmpty()) {
            nm.notify(NOTIF_ID, build("Internet kutilmoqda", "$waiting ta yuklash aloqa qaytganda davom etadi", 0))
        } else {
            val current = active.firstOrNull { it.status == Status.RUNNING } ?: active.first()
            val pct = (current.progress * 100).toInt()
            val title = if (active.size > 1) "Yuklanmoqda (${active.size} ta)" else "Yuklanmoqda"
            nm.notify(NOTIF_ID, build(title, current.title, pct, sub = current.detail.takeIf { cfg.notifyDetail && it.isNotBlank() }, actions = cfg.notifyProgressActions))
        }
    }

    private fun resultId(id: String) = 1000 + (id.hashCode() and 0x7fffffff) % 100000

    private fun resultChannel(ok: Boolean): String = when {
        quietNow() -> ResultChannels.ensureQuiet(this)
        ok -> ResultChannels.ensure(this, ResultChannels.KIND_DONE, cfg.doneSound)
        else -> ResultChannels.ensure(this, ResultChannels.KIND_ERROR, cfg.errorSound)
    }

    private fun openApp() = PendingIntent.getActivity(
        this,
        0,
        Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
    )

    private fun buildResult(item: DownloadItem): android.app.Notification {
        val ok = item.status == Status.DONE
        // Inkognito yuklashda video nomi bildirishnomada ko'rsatilmaydi
        val name = if (item.incognito) "Video" else item.title
        val text = if (ok) name else "$name\n${item.error ?: "Yuklab bo'lmadi"}"
        val b = NotificationCompat.Builder(this, resultChannel(ok))
            .setSmallIcon(R.drawable.ic_stat_penguin)
            .setContentTitle(
                if (!ok) {
                    "Yuklab bo'lmadi"
                } else if (item.savedUri == null) {
                    "Yangi video yo'q"
                } else {
                    "Yuklandi"
                }
            )
            .setContentText(name)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setAutoCancel(true)
            .setContentIntent(openApp())
        val uri = item.savedUri
        if (ok && cfg.notifyResultActions && uri != null) {
            val code = (item.id.hashCode() and 0x7fffffff) % 500_000
            val data = android.net.Uri.parse(uri)
            val mime = item.mime ?: "*/*"
            val view = Intent(Intent.ACTION_VIEW).setDataAndType(data, mime)
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            val send = Intent.createChooser(
                Intent(Intent.ACTION_SEND).setType(mime).putExtra(Intent.EXTRA_STREAM, data)
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION),
                null
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            val flags = PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            b.addAction(0, "Ochish", PendingIntent.getActivity(this, 10 + code, view, flags))
            b.addAction(0, "Ulashish", PendingIntent.getActivity(this, 600_000 + code, send, flags))
        }
        return b.build()
    }

    private fun postSummary(nm: NotificationManager, results: List<DownloadItem>) {
        if (results.size == 1) {
            nm.notify(resultId(results[0].id), buildResult(results[0]))
            return
        }
        val done = results.count { it.status == Status.DONE }
        val failed = results.size - done
        val title = when {
            failed == 0 -> "Yuklandi: $done ta"
            done == 0 -> "Yuklab bo'lmadi: $failed ta"
            else -> "$done ta yuklandi, $failed ta xato"
        }
        val names = results.take(5).joinToString("\n") { if (it.incognito) "Video" else it.title }
        val more = if (results.size > 5) "\n…va yana ${results.size - 5} ta" else ""
        val n = NotificationCompat.Builder(this, resultChannel(done > 0))
            .setSmallIcon(R.drawable.ic_stat_penguin)
            .setContentTitle(title)
            .setContentText("${results.size} ta yuklash tugadi")
            .setStyle(NotificationCompat.BigTextStyle().bigText(names + more))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setAutoCancel(true)
            .setContentIntent(openApp())
            .build()
        nm.notify(SUMMARY_ID, n)
    }

    private fun actionIntent(action: String, code: Int) = PendingIntent.getBroadcast(
        this,
        code,
        Intent(this, NotificationActionReceiver::class.java).setAction(action),
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
    )

    private fun buildPaused(count: Int) = NotificationCompat.Builder(this, VPortApp.CHANNEL_PROGRESS)
        .setSmallIcon(R.drawable.ic_stat_penguin)
        .setContentTitle("Pauzada")
        .setContentText("$count ta yuklash davom ettirishni kutmoqda")
        .setAutoCancel(true)
        .setContentIntent(openApp())
        .addAction(0, "Davom etish", actionIntent(NotificationActionReceiver.ACTION_RESUME, 3))
        .build()

    private fun build(title: String, text: String?, percent: Int, done: Boolean = false, sub: String? = null, actions: Boolean = false) = NotificationCompat.Builder(this, if (done) VPortApp.CHANNEL_DONE else VPortApp.CHANNEL_PROGRESS)
        .setSmallIcon(R.drawable.ic_stat_penguin)
        .setContentTitle(title)
        .setContentText(text)
        .setSubText(sub)
        .setOnlyAlertOnce(true)
        .setOngoing(!done)
        .setAutoCancel(done)
        .setContentIntent(
            PendingIntent.getActivity(
                this,
                0,
                Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
        )
        .apply {
            if (!done) setProgress(100, percent.coerceAtLeast(0), percent <= 0)
            if (actions && !done) {
                addAction(0, "Pauza", actionIntent(NotificationActionReceiver.ACTION_PAUSE, 1))
                addAction(0, "Bekor qilish", actionIntent(NotificationActionReceiver.ACTION_CANCEL, 2))
            }
        }
        .build()

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        private const val NOTIF_ID = 1
        private const val SUMMARY_ID = 2
        const val PAUSED_ID = 3
    }
}
