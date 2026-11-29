package uz.vohid.uploatv.notify

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.AudioAttributes
import android.net.Uri
import java.util.Calendar

/** Jim soatlar: daqiqalar (0..1439) bo'yicha oraliq; yarim tundan o'tishi mumkin (23:00–07:00). */
object QuietHours {
    fun isQuiet(nowMin: Int, start: Int, end: Int): Boolean = when {
        start == end -> false
        start < end -> nowMin in start until end
        else -> nowMin >= start || nowMin < end
    }

    fun nowMinutes(): Int = Calendar.getInstance().let { it.get(Calendar.HOUR_OF_DAY) * 60 + it.get(Calendar.MINUTE) }

    fun format(min: Int) = "%02d:%02d".format(min / 60, min % 60)
}

/**
 * Natija xabarlari kanallari. Android'da kanal tovushi yaratilgandan keyin o'zgarmaydi,
 * shuning uchun har bir tovush tanlovi o'z kanaliga ega (id tovush nomidan olinadi).
 * Tovush qiymati: "" — tizim standarti, "none" — tovushsiz, boshqa — melodiya manzili.
 */
object ResultChannels {
    const val QUIET = "res_quiet"
    const val KIND_DONE = "done"
    const val KIND_ERROR = "error"

    private fun key(sound: String) = when (sound) {
        "" -> "def"
        "none" -> "none"
        else -> Integer.toHexString(sound.hashCode())
    }

    fun ensure(context: Context, kind: String, sound: String): String {
        val nm = context.getSystemService(NotificationManager::class.java)
        val id = "res_${kind}_${key(sound)}"
        if (nm.getNotificationChannel(id) == null) {
            val name = if (kind == KIND_DONE) "Yuklandi" else "Xatolar"
            val ch = NotificationChannel(id, name, NotificationManager.IMPORTANCE_HIGH)
            when (sound) {
                "" -> Unit
                "none" -> ch.setSound(null, null)
                else -> runCatching {
                    ch.setSound(
                        Uri.parse(sound),
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build(),
                    )
                }
            }
            nm.createNotificationChannel(ch)
            // Bir xil turdagi eski tovush kanallari ro'yxatni to'ldirib turmasligi uchun olib tashlanadi
            nm.notificationChannels
                .filter { it.id.startsWith("res_${kind}_") && it.id != id }
                .forEach { nm.deleteNotificationChannel(it.id) }
        }
        return id
    }

    /** Jim soatlardagi xabarlar: ko'rinadi, lekin tovushsiz va tebranishsiz. */
    fun ensureQuiet(context: Context): String {
        val nm = context.getSystemService(NotificationManager::class.java)
        if (nm.getNotificationChannel(QUIET) == null) {
            nm.createNotificationChannel(
                NotificationChannel(QUIET, "Jim soatlardagi xabarlar", NotificationManager.IMPORTANCE_LOW).apply {
                    setSound(null, null)
                    enableVibration(false)
                },
            )
        }
        return QUIET
    }
}
