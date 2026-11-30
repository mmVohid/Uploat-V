package uz.vohid.vport

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import uz.vohid.vport.data.MediaFormat
import uz.vohid.vport.download.DownloadManager

/**
 * Ulashish menyusidagi "Tezkor video yuklash" varianti. Ekran ko'rsatmaydi:
 * havolani oladi, orqa fonda video (MP4) yuklashni boshlaydi va darhol yopiladi.
 * Sozlamadagi tur bu yerda hisobga olinmaydi: tanlov ulashish menyusining o'zida qilinadi.
 */
class QuickShareActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleQuickShare(MediaFormat.MP4)
    }
}

/** Ulashish menyusidagi "Tezkor musiqa yuklash" varianti: ekransiz, faqat ovoz (MP3). */
class QuickShareAudioActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleQuickShare(MediaFormat.MP3)
    }
}

private val URL_REGEX = Regex("""https?://\S+""")

private fun ComponentActivity.handleQuickShare(format: MediaFormat) {
    val text = if (intent?.action == Intent.ACTION_SEND) intent.getStringExtra(Intent.EXTRA_TEXT) else null
    val url = text?.let { URL_REGEX.find(it)?.value }
    if (url == null) {
        Toast.makeText(this, this.getString(R.string.quick_share_activity_havola_topilmadi), Toast.LENGTH_SHORT).show()
    } else {
        DownloadManager.quickDownload(url, format)
        Toast.makeText(
            this,
            if (format == MediaFormat.MP3) "Musiqa yuklash boshlandi" else "Video yuklash boshlandi",
            Toast.LENGTH_SHORT
        ).show()
    }
    finish()
}
