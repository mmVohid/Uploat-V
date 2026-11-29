package uz.vohid.uploatv.ui

import android.content.Intent
import androidx.compose.ui.res.imageResource
import androidx.core.app.ActivityCompat
import android.os.Build
import android.app.Activity
import android.Manifest
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.border
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.ui.graphics.luminance
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Autorenew
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlaylistAddCheck
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.ContentCut
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.HighQuality
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import kotlinx.coroutines.launch
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material.icons.rounded.RateReview
import androidx.compose.material.icons.rounded.Help
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material3.Card
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.TopAppBar
import uz.vohid.uploatv.download.CookieStore
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.Composable
import uz.vohid.uploatv.data.changedPages
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import uz.vohid.uploatv.BuildConfig
import uz.vohid.uploatv.data.Quality
import uz.vohid.uploatv.data.ThemeMode
import uz.vohid.uploatv.download.DEFAULT_FOLDER
import uz.vohid.uploatv.download.describeTree
import uz.vohid.uploatv.download.formatBytes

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
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        enabled = NotificationManagerCompat.from(context).areNotificationsEnabled()
        // Ikki marta rad etilgan bo'lsa tizim oynasi endi chiqmaydi: sozlamalar ochiladi
        val activity = context as? Activity
        if (!granted && activity != null &&
            !ActivityCompat.shouldShowRequestPermissionRationale(activity, Manifest.permission.POST_NOTIFICATIONS)
        ) openNotificationSettings()
    }

    SectionLabel("Bildirishnomalar")
    run {
        SettingsCard {
            // Android ilovaga tizim ruxsatini o'zi qaytarib olishga ruxsat bermaydi, shuning uchun
            // "o'chirish" ilova ichida (natija xabarlarini to'xtatish) bajariladi, tizim sozlamalari ochilmaydi.
            SwitchRow(
                icon = Icons.Rounded.Notifications,
                title = "Bildirishnoma ruxsati",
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
                },
            )
            RowDivider()
            SwitchRow(
                icon = Icons.Rounded.ErrorOutline,
                title = "Xatolik haqida xabar",
                subtitle = if (settings.notifyOnError) "Yuklab bo'lmasa, sababi bilan xabar chiqadi" else "Xato xabarlari chiqmaydi, holat Yuklashlar sahifasida ko'rinadi",
                checked = enabled && settings.notifyOnError,
                onChange = { want ->
                    vm.setNotifyOnError(want)
                    if (want && !enabled) openNotificationSettings()
                },
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Notifications,
                title = "Tizim sozlamalari",
                subtitle = "Kanallar, muhimlik va qulf ekrani ko'rinishi",
                onClick = { openNotificationSettings() },
            )
        }

        CollapsibleSection("Tovush", startExpanded = false) {
        SettingsCard {
            SoundRow("Tugash tovushi", settings.doneSound, uz.vohid.uploatv.notify.ResultChannels.KIND_DONE, vm::setDoneSound)
            RowDivider()
            SoundRow("Xato tovushi", settings.errorSound, uz.vohid.uploatv.notify.ResultChannels.KIND_ERROR, vm::setErrorSound)
        }
        }
        Caption("Tizim ro'yxatidan melodiya tanlanadi. Jim soatlarda tovush chalinmaydi")

        CollapsibleSection("Jim soatlar", summary = if (settings.quietEnabled) "${uz.vohid.uploatv.notify.QuietHours.format(settings.quietStart)}–${uz.vohid.uploatv.notify.QuietHours.format(settings.quietEnd)}" else "O'chiq", startExpanded = false) {
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Bedtime,
                title = "Jim soatlar",
                subtitle = if (settings.quietEnabled) {
                    "${uz.vohid.uploatv.notify.QuietHours.format(settings.quietStart)}–${uz.vohid.uploatv.notify.QuietHours.format(settings.quietEnd)} oralig'ida xabarlar tovushsiz va tebranishsiz keladi"
                } else {
                    "Masalan tunda xabarlar uyg'otmasligi uchun"
                },
                checked = settings.quietEnabled,
                onChange = vm::setQuietEnabled,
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
                title = "Hamma tugaganda bitta xabar",
                subtitle = if (settings.notifySummary) "Navbat tugaganda umumiy xabar chiqadi" else "Har video tugashi bilan alohida xabar chiqadi",
                checked = settings.notifySummary,
                onChange = vm::setNotifySummary,
            )
            RowDivider()
            SwitchRow(
                title = "Jarayon xabarida tugmalar",
                subtitle = "«Pauza» va «Bekor qilish». Pauzadan keyin «Davom etish» xabari chiqadi",
                checked = settings.notifyProgressActions,
                onChange = vm::setNotifyProgressActions,
            )
            RowDivider()
            SwitchRow(
                title = "Tugash xabarida tugmalar",
                subtitle = "Yuklangan faylni «Ochish» va «Ulashish»",
                checked = settings.notifyResultActions,
                onChange = vm::setNotifyResultActions,
            )
            RowDivider()
            SwitchRow(
                title = "Tezlik va qolgan vaqt",
                subtitle = "Yuklash xabarida tezlik va qolgan vaqt yoziladi",
                checked = settings.notifyDetail,
                onChange = vm::setNotifyDetail,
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
        subtitle = uz.vohid.uploatv.notify.QuietHours.format(minutes),
        onClick = {
            android.app.TimePickerDialog(context, { _, h, m -> onPick(h * 60 + m) }, minutes / 60, minutes % 60, true).show()
        },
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
        uz.vohid.uploatv.notify.ResultChannels.ensure(context, kind, v)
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
                    .putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, existing),
            )
        },
    )
}

// ======================= Pleer =======================
