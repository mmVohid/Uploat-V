package uz.vohid.vport.ui

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import uz.vohid.vport.R

@Composable
internal fun NotificationsSection(vm: SettingsViewModel) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var enabled by remember { mutableStateOf(NotificationManagerCompat.from(context).areNotificationsEnabled()) }

    // Tizim sozlamalaridan qaytganda holat yangilansin
    LifecycleResumeEffect(Unit) {
        enabled = NotificationManagerCompat.from(context).areNotificationsEnabled()
        onPauseOrDispose { }
    }

    val openNotificationSettings = {
        context.startActivity(
            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        enabled = NotificationManagerCompat.from(context).areNotificationsEnabled()
        // Ikki marta rad etilgan bo'lsa tizim oynasi endi chiqmaydi: sozlamalar ochiladi
        val activity = context as? Activity
        if (!granted &&
            activity != null &&
            !ActivityCompat.shouldShowRequestPermissionRationale(activity, Manifest.permission.POST_NOTIFICATIONS)
        ) {
            openNotificationSettings()
        }
    }

    SectionLabel("Bildirishnomalar")
    run {
        SettingsCard {
            // Android ilovaga tizim ruxsatini o'zi qaytarib olishga ruxsat bermaydi, shuning uchun
            // "o'chirish" ilova ichida (natija xabarlarini to'xtatish) bajariladi, tizim sozlamalari ochilmaydi.
            SwitchRow(
                icon = Icons.Rounded.Notifications,
                title = stringResource(R.string.settings_notifications_bildirishnoma_ruxsati),
                subtitle = when {
                    !enabled -> "Tizimda o'chirilgan. Yoqish uchun bosing"
                    settings.notifyOnDone -> "Yuklash tugaganda xabar chiqadi"
                    else -> "O'chirilgan: natija xabari chiqmaydi"
                },
                checked = enabled && settings.notifyOnDone,
                onChange = { want ->
                    vm.setNotifyOnDone(want)
                    if (want && !enabled) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            openNotificationSettings()
                        }
                    }
                }
            )
            RowDivider()
            SwitchRow(
                icon = Icons.Rounded.ErrorOutline,
                title = stringResource(R.string.settings_notifications_xatolik_haqida_xabar),
                subtitle = if (settings.notifyOnError) "Yuklab bo'lmasa, sababi bilan xabar chiqadi" else "Xato xabarlari chiqmaydi, holat Yuklashlar sahifasida ko'rinadi",
                checked = enabled && settings.notifyOnError,
                onChange = { want ->
                    vm.setNotifyOnError(want)
                    if (want && !enabled) openNotificationSettings()
                }
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Notifications,
                title = stringResource(R.string.settings_notifications_tizim_sozlamalari),
                subtitle = stringResource(R.string.settings_notifications_kanallar_muhimlik_va_qulf_ekrani_kor),
                onClick = { openNotificationSettings() }
            )
        }

        CollapsibleSection("Tovush", startExpanded = false) {
            SettingsCard {
                SoundRow("Tugash tovushi", settings.doneSound, uz.vohid.vport.notify.ResultChannels.KIND_DONE, vm::setDoneSound)
                RowDivider()
                SoundRow("Xato tovushi", settings.errorSound, uz.vohid.vport.notify.ResultChannels.KIND_ERROR, vm::setErrorSound)
            }
        }
        Caption("Tizim ro'yxatidan melodiya tanlanadi. Jim soatlarda tovush chalinmaydi")

        CollapsibleSection("Jim soatlar", summary = if (settings.quietEnabled) "${uz.vohid.vport.notify.QuietHours.format(settings.quietStart)}–${uz.vohid.vport.notify.QuietHours.format(settings.quietEnd)}" else "O'chiq", startExpanded = false) {
            SettingsCard {
                SwitchRow(
                    icon = Icons.Rounded.Bedtime,
                    title = stringResource(R.string.settings_notifications_jim_soatlar),
                    subtitle = if (settings.quietEnabled) {
                        "${uz.vohid.vport.notify.QuietHours.format(settings.quietStart)}–${uz.vohid.vport.notify.QuietHours.format(settings.quietEnd)} oralig'ida xabarlar tovushsiz va tebranishsiz keladi"
                    } else {
                        "Masalan tunda xabarlar uyg'otmasligi uchun"
                    },
                    checked = settings.quietEnabled,
                    onChange = vm::setQuietEnabled
                )
                if (settings.quietEnabled) {
                    RowDivider()
                    QuietTimeRow("Boshlanishi", settings.quietStart, vm::setQuietStart)
                    RowDivider()
                    QuietTimeRow("Tugashi", settings.quietEnd, vm::setQuietEnd)
                }
            }
        }

        CollapsibleSection("Xabar ko'rinishi", startExpanded = false) {
            SettingsCard {
                SwitchRow(
                    title = stringResource(R.string.settings_notifications_hamma_tugaganda_bitta_xabar),
                    subtitle = if (settings.notifySummary) "Navbat tugaganda umumiy xabar chiqadi" else "Har video tugashi bilan alohida xabar chiqadi",
                    checked = settings.notifySummary,
                    onChange = vm::setNotifySummary
                )
                RowDivider()
                SwitchRow(
                    title = stringResource(R.string.settings_notifications_jarayon_xabarida_tugmalar),
                    subtitle = stringResource(R.string.settings_notifications_pauza_va_bekor_qilish_pauzadan_keyin),
                    checked = settings.notifyProgressActions,
                    onChange = vm::setNotifyProgressActions
                )
                RowDivider()
                SwitchRow(
                    title = stringResource(R.string.settings_notifications_tugash_xabarida_tugmalar),
                    subtitle = stringResource(R.string.settings_notifications_yuklangan_faylni_ochish_va_ulashish),
                    checked = settings.notifyResultActions,
                    onChange = vm::setNotifyResultActions
                )
                RowDivider()
                SwitchRow(
                    title = stringResource(R.string.settings_notifications_tezlik_va_qolgan_vaqt),
                    subtitle = stringResource(R.string.settings_notifications_yuklash_xabarida_tezlik_va_qolgan_va),
                    checked = settings.notifyDetail,
                    onChange = vm::setNotifyDetail
                )
            }
        }
    }
}

@Composable
internal fun QuietTimeRow(title: String, minutes: Int, onPick: (Int) -> Unit) {
    val context = LocalContext.current
    ActionRow(
        icon = Icons.Rounded.Schedule,
        title = title,
        subtitle = uz.vohid.vport.notify.QuietHours.format(minutes),
        onClick = {
            android.app.TimePickerDialog(context, { _, h, m -> onPick(h * 60 + m) }, minutes / 60, minutes % 60, true).show()
        }
    )
}

internal fun soundLabel(context: android.content.Context, value: String): String = when (value) {
    "" -> "Tizim standarti"
    "none" -> "Tovushsiz"
    else -> runCatching {
        android.media.RingtoneManager.getRingtone(context, Uri.parse(value)).getTitle(context)
    }.getOrNull() ?: "Tanlangan melodiya"
}

/** Tizim melodiya tanlash oynasini ochadi; natija kanalga yoziladi. */
@Composable
internal fun SoundRow(title: String, value: String, kind: String, onPick: (String) -> Unit) {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode != Activity.RESULT_OK) return@rememberLauncherForActivityResult
        val key = android.media.RingtoneManager.EXTRA_RINGTONE_PICKED_URI
        val picked: Uri? = if (Build.VERSION.SDK_INT >= 33) {
            r.data?.getParcelableExtra(key, Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            r.data?.getParcelableExtra(key)
        }
        val v = when {
            picked == null -> "none"
            picked == Settings.System.DEFAULT_NOTIFICATION_URI -> ""
            else -> picked.toString()
        }
        uz.vohid.vport.notify.ResultChannels.ensure(context, kind, v)
        onPick(v)
    }
    ActionRow(
        icon = Icons.Rounded.Notifications,
        title = title,
        subtitle = remember(value) { soundLabel(context, value) },
        onClick = {
            val existing: Uri? = when (value) {
                "" -> Settings.System.DEFAULT_NOTIFICATION_URI
                "none" -> null
                else -> Uri.parse(value)
            }
            launcher.launch(
                Intent(android.media.RingtoneManager.ACTION_RINGTONE_PICKER)
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_TYPE, android.media.RingtoneManager.TYPE_NOTIFICATION)
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_TITLE, title)
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true)
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT, true)
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_DEFAULT_URI, Settings.System.DEFAULT_NOTIFICATION_URI)
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, existing)
            )
        }
    )
}

// ======================= Pleer =======================
