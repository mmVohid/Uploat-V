package uz.vohid.vport.ui

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.StatFs
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Help
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import uz.vohid.vport.R
import uz.vohid.vport.VPortApp

private data class Check(
    val title: String,
    val ok: Boolean,
    val detail: String,
    val fixLabel: String? = null,
    val fix: (() -> Unit)? = null
)

@Composable
fun DiagnosticsScreen(vm: SettingsViewModel, onOpenGuide: () -> Unit, onOpenFaq: () -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    val settings by vm.settings.collectAsStateWithLifecycle()
    val engine by vm.engine.collectAsStateWithLifecycle()
    var tick by remember { mutableIntStateOf(0) }
    var showLog by remember { mutableStateOf(false) }
    LifecycleResumeEffect(Unit) {
        tick++
        onPauseOrDispose { }
    }
    val checks = remember(tick, settings.saveTreeUri, engine.version) { runChecks(context, settings.saveTreeUri, engine.version) }
    val problems = checks.count { !it.ok }
    if (showLog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showLog = false },
            title = { Text(stringResource(R.string.diagnostics_screen_xato_jurnali)) },
            text = {
                Column {
                    androidx.compose.material3.TextButton(onClick = {
                        copyErrorLog(context, engine.version)
                        android.widget.Toast.makeText(context, context.getString(R.string.diagnostics_screen_jurnal_nusxalandi_chatga_yopishtirin), android.widget.Toast.LENGTH_LONG).show()
                        showLog = false
                        openExternal(context, "https://t.me/mmvohidbot")
                    }) { Text(stringResource(R.string.diagnostics_screen_telegramda_yuborish)) }
                    androidx.compose.material3.TextButton(onClick = {
                        copyErrorLog(context, engine.version)
                        android.widget.Toast.makeText(context, context.getString(R.string.diagnostics_screen_jurnal_nusxalandi), android.widget.Toast.LENGTH_SHORT).show()
                        showLog = false
                    }) { Text(stringResource(R.string.common_nusxalash)) }
                    androidx.compose.material3.TextButton(onClick = {
                        uz.vohid.vport.download.ErrorLog.clear()
                        android.widget.Toast.makeText(context, context.getString(R.string.diagnostics_screen_jurnal_tozalandi), android.widget.Toast.LENGTH_SHORT).show()
                        showLog = false
                    }) { Text(stringResource(R.string.common_tozalash)) }
                }
            },
            confirmButton = { androidx.compose.material3.TextButton(onClick = { showLog = false }) { Text(stringResource(R.string.common_yopish)) } }
        )
    }
    SettingsPage(title = stringResource(R.string.common_muammolarni_tekshirish), onBack = onBack) {
        Text(
            if (problems == 0) "Hammasi joyida" else "$problems ta muammo topildi",
            style = MaterialTheme.typography.titleMedium,
            color = if (problems == 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        SettingsCard {
            checks.forEachIndexed { i, c ->
                if (i > 0) RowDivider()
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        if (c.ok) Icons.Rounded.CheckCircle else Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = if (c.ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(c.title, style = MaterialTheme.typography.bodyLarge)
                        Text(c.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (!c.ok && c.fix != null && c.fixLabel != null) {
                        TextButton(onClick = c.fix) { Text(c.fixLabel) }
                    }
                }
            }
        }
        Caption("Tuzatgach ortga qaytsangiz, ro'yxat avtomatik yangilanadi.")

        SectionLabel("Yordam va aloqa")
        SettingsCard {
            ActionRow(
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                title = stringResource(R.string.common_foydalanish_qollanmasi),
                subtitle = stringResource(R.string.diagnostics_screen_havola_qoshish_yuklash_akkauntlar_va),
                onClick = onOpenGuide
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Help,
                title = stringResource(R.string.common_kop_soraladigan_savollar),
                subtitle = stringResource(R.string.diagnostics_screen_yuklanmasa_sifat_muqova_fayllar_qaye),
                onClick = onOpenFaq
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.BugReport,
                title = stringResource(R.string.diagnostics_screen_muammo_haqida_xabar_berish),
                subtitle = stringResource(R.string.diagnostics_screen_xatolik_yoki_taklifni_issues_bolimig),
                onClick = { openUrl(context, "$REPO_URL/issues/new/choose") },
                trailing = { OpenInNewIcon() }
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.ContentCopy,
                title = stringResource(R.string.diagnostics_screen_xato_jurnali),
                subtitle = stringResource(R.string.diagnostics_screen_telegramda_yuborish_nusxalash_yoki_t),
                onClick = { showLog = true }
            )
        }
    }
}

private fun runChecks(context: Context, saveTree: String?, engineVersion: String?): List<Check> {
    val cm = context.getSystemService(ConnectivityManager::class.java)
    val caps = cm.activeNetwork?.let { cm.getNetworkCapabilities(it) }
    val online = caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
    val notif = NotificationManagerCompat.from(context).areNotificationsEnabled()
    val battery = isBatteryUnrestricted(context)
    val freeMb = runCatching {
        StatFs((context.getExternalFilesDir(null) ?: context.filesDir).path).availableBytes / (1024 * 1024)
    }.getOrDefault(-1L)
    val treeOk = saveTree == null ||
        runCatching {
            val u = android.net.Uri.parse(saveTree)
            context.contentResolver.persistedUriPermissions.any { it.uri == u && it.isWritePermission }
        }.getOrDefault(false)
    val engineDone = VPortApp.engineReady.isCompleted
    val engineFailed = engineDone && VPortApp.engineReady.isCancelled
    val errors = uz.vohid.vport.download.ErrorLog.read().isNotBlank()
    return listOf(
        Check("Internet", online, if (online) "Ulanish bor" else "Internet yo'q: Wi-Fi yoki mobil tarmoqni yoqing"),
        Check(
            "Bildirishnoma ruxsati",
            notif,
            if (notif) "Yoqilgan" else "O'chiq: yuklash tugashi haqida xabar kelmaydi",
            "Yoqish"
        ) {
            context.startActivity(
                Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        },
        Check(
            "Batareya cheklovisiz ishlash",
            battery,
            if (battery) "Ruxsat berilgan" else "Cheklangan: tizim yuklashni fonda to'xtatib qo'yishi mumkin",
            "Ruxsat berish"
        ) { requestBatteryUnrestricted(context) },
        Check(
            "Bo'sh joy",
            freeMb < 0 || freeMb >= 300,
            if (freeMb < 0) {
                "Aniqlab bo'lmadi"
            } else if (freeMb >= 300) {
                "$freeMb MB bo'sh"
            } else {
                "Faqat $freeMb MB qoldi: joy bo'shating"
            }
        ),
        Check(
            "Saqlash papkasi",
            treeOk,
            if (saveTree == null) {
                "Standart: Download/V-Port"
            } else if (treeOk) {
                "Tanlangan papkaga yozish mumkin"
            } else {
                "Papkaga ruxsat yo'qolgan: Sozlamalar › Yuklash › Video da qayta tanlang"
            }
        ),
        Check(
            "Yuklovchi dvigatel",
            engineDone && !engineFailed,
            when {
                engineFailed -> "Ishga tushmadi: ilovani qayta oching yoki qayta o'rnating"
                engineDone -> "Tayyor${engineVersion?.let { " · yt-dlp $it" } ?: ""}"
                else -> "Tayyorlanmoqda… (birinchi yuklashda ishga tushadi)"
            }
        ),
        Check("Xato jurnali", !errors, if (errors) "Jurnalda xatolar bor: Ilova haqida › Xato jurnali" else "Xatolar yo'q")
    )
}
