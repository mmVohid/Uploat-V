package uz.vohid.vport.quick

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import uz.vohid.vport.R
import uz.vohid.vport.data.AppSettings
import uz.vohid.vport.data.SettingsRepository
import uz.vohid.vport.download.DownloadManager
import uz.vohid.vport.ui.theme.VPortTheme

/**
 * Plitka yoki doimiy tugma bosilganda ochiladi: buferdagi havolani o'qiydi va
 * "Havolani yuklaymi?" deb so'raydi. Bufer faqat oyna fokus olgandan keyin o'qiladi (Android 10+ qoidasi).
 */
class ClipboardDownloadActivity : ComponentActivity() {

    private var url by mutableStateOf<String?>(null)
    private var checked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val settings by remember { SettingsRepository(applicationContext).settings }.collectAsState(AppSettings())
            VPortTheme(themeMode = settings.themeMode) {
                val u = url
                if (u != null) {
                    AlertDialog(
                        onDismissRequest = { finish() },
                        title = { Text(stringResource(R.string.clipboard_download_activity_havolani_yuklaymi)) },
                        text = { Text("Salom, olgan havolangizni yuklaymi?\n\n${ClipLink.host(u)}") },
                        confirmButton = {
                            TextButton(onClick = {
                                DownloadManager.quickDownload(u)
                                Toast.makeText(this@ClipboardDownloadActivity, "Yuklash boshlandi", Toast.LENGTH_SHORT).show()
                                finish()
                            }) { Text(stringResource(R.string.clipboard_download_activity_ha_yuklashni_boshla)) }
                        },
                        dismissButton = {
                            TextButton(onClick = { finish() }) { Text(stringResource(R.string.clipboard_download_activity_yoq_hozir_emas)) }
                        }
                    )
                }
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (!hasFocus || checked) return
        checked = true
        val found = ClipLink.read(this)
        if (found == null) {
            Toast.makeText(this, this.getString(R.string.clipboard_download_activity_buferda_havola_yoq_avval_videoning_h), Toast.LENGTH_LONG).show()
            finish()
        } else {
            url = found
        }
    }
}
