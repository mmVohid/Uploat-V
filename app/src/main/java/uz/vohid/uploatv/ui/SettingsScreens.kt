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

/** Sozlamalar sahifalarining yo'llari (navigatsiya manzillari). */
object SettingsRoutes {
    const val MAIN = "settings"
    const val APPEARANCE = "settings/appearance"
    const val ENGINE = "settings/engine"
    const val DOWNLOAD = "settings/download"
    const val DL_VIDEO = "settings/download/video"
    const val DL_MUSIC = "settings/download/music"
    const val DL_NETWORK = "settings/download/network"
    const val DL_LINKS = "settings/download/links"
    const val DL_COMFORT = "settings/download/comfort"
    const val ABOUT = "settings/about"
    const val PLAYER = "settings/player"
    const val ENGINE_LOG = "settings/enginelog"
    const val LICENSES = "settings/licenses"
    const val FAQ = "settings/faq"
    const val DIAG = "settings/diagnostics"
    const val COOKIES = "settings/cookies"
    const val PRIVACY = "settings/privacy"
    const val GUIDE = "settings/guide"
    const val LOGIN = "settings/login?url={url}"
    fun login(url: String) = "settings/login?url=${Uri.encode(url)}"
}

// ======================= Asosiy ro'yxat =======================

@Composable
fun SettingsMainScreen(vm: SettingsViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val engine by vm.engine.collectAsStateWithLifecycle()
    val banner by EngineWatch.banner.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var batteryOk by remember { mutableStateOf(isBatteryUnrestricted(context)) }
    LifecycleResumeEffect(Unit) {
        batteryOk = isBatteryUnrestricted(context)
        EngineWatch.check()
        onPauseOrDispose { }
    }

    var query by remember { mutableStateOf("") }
    SettingsPage(title = "Sozlamalar", onBack = onBack) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Sozlamalardan qidirish") },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Tozalash") }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
        )
        val results = remember(query) { SettingsIndex.search(query) }
        if (query.isNotBlank()) {
            if (results.isEmpty()) {
                Text(
                    text = "Hech narsa topilmadi",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp),
                )
            } else {
                CategoryGroup {
                    results.forEachIndexed { i, e ->
                        if (i > 0) CategoryDivider()
                        CategoryRow(
                            icon = searchIcon(e.route),
                            title = e.title,
                            subtitle = e.path,
                            onClick = {
                                SettingsFocus.section = e.section.takeIf { it.isNotBlank() }
                                onNavigate(e.route)
                            },
                        )
                    }
                }
            }
        } else {
        if (!batteryOk) {
            BatteryCard(onAllow = { requestBatteryUnrestricted(context) })
        }
        if (banner.phase != BannerPhase.HIDDEN) {
            EngineBanner(state = banner, onUpdate = EngineWatch::update, onDismiss = EngineWatch::dismiss)
        }
        val downloadSubtitle = "Video ${settings.defaultQuality.label} · Musiqa ${settings.musicQuality.label}"
        val privacySubtitle = buildString {
            append(if (settings.incognito) "Inkognito yoqilgan" else "Inkognito o'chiq")
            CookieStore.count().takeIf { it > 0 }?.let { append(" · cookies bor") }
        }

        CategoryGroup {
            CategoryRow(
                icon = Icons.Rounded.Download,
                title = "Yuklash",
                subtitle = downloadSubtitle,
                onClick = { onNavigate(SettingsRoutes.DOWNLOAD) },
            )
            CategoryDivider()
            CategoryRow(
                icon = Icons.Rounded.Shield,
                title = "Maxfiylik",
                subtitle = privacySubtitle,
                onClick = { onNavigate(SettingsRoutes.PRIVACY) },
            )
        }
        CategoryGroup {
            CategoryRow(
                icon = Icons.Rounded.MusicNote,
                title = "Pleer",
                subtitle = "Tezlik ${settings.playerSpeed}x · Takrorlash ${when (settings.playerRepeat) { 1 -> "bitta"; 2 -> "hammasi"; else -> "o'chiq" }}",
                onClick = { onNavigate(SettingsRoutes.PLAYER) },
                changed = "player" in settings.changedPages(),
            )
            CategoryDivider()
            CategoryRow(
                icon = Icons.Rounded.Palette,
                title = "Tashqi ko'rinish",
                subtitle = buildString {
                    append(settings.themeMode.label)
                    append(" · ").append(settings.accent.label)
                    if (settings.amoled) append(" · AMOLED")
                },
                onClick = { onNavigate(SettingsRoutes.APPEARANCE) },
                changed = "appearance" in settings.changedPages(),
            )
            CategoryDivider()
            CategoryRow(
                icon = Icons.Rounded.Memory,
                title = "Yuklovchi",
                subtitle = "yt-dlp ${engine.version ?: ""}".trim(),
                onClick = { onNavigate(SettingsRoutes.ENGINE) },
                changed = "engine" in settings.changedPages(),
            )
        }
        CategoryGroup {
            CategoryRow(
                icon = Icons.Rounded.Build,
                title = "Muammolarni tekshirish",
                subtitle = "Ruxsatlar, internet, xotira, dvigatel",
                onClick = { onNavigate(SettingsRoutes.DIAG) },
            )
            CategoryDivider()
            CategoryRow(
                icon = Icons.Rounded.Info,
                title = "Ilova haqida",
                subtitle = "Versiya ${BuildConfig.VERSION_NAME}",
                onClick = { onNavigate(SettingsRoutes.ABOUT) },
            )
        }
        }
    }
}

private fun searchIcon(route: String): ImageVector = when {
    route == SettingsRoutes.DL_VIDEO -> Icons.Rounded.Movie
    route == SettingsRoutes.DL_MUSIC -> Icons.Rounded.MusicNote
    route == SettingsRoutes.DL_NETWORK -> Icons.Rounded.Speed
    route == SettingsRoutes.DL_LINKS -> Icons.Rounded.Link
    route == SettingsRoutes.DL_COMFORT -> Icons.Rounded.Tune
    route == SettingsRoutes.PLAYER -> Icons.Rounded.MusicNote
    route == SettingsRoutes.PRIVACY || route == SettingsRoutes.COOKIES -> Icons.Rounded.Shield
    route == SettingsRoutes.APPEARANCE -> Icons.Rounded.Palette
    route == SettingsRoutes.ENGINE -> Icons.Rounded.Memory
    route == SettingsRoutes.ABOUT || route == SettingsRoutes.GUIDE -> Icons.Rounded.Info
    else -> Icons.Rounded.Download
}

@Composable
private fun CategoryGroup(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = glassCardColors(),
    ) {
        Column(modifier = Modifier.clip(RoundedCornerShape(24.dp)), content = content)
    }
}

@Composable
private fun CategoryRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit, changed: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (changed) {
                    // Standartdan farq qiladigan sozlamalar bor
                    Box(
                        Modifier
                            .padding(start = 8.dp)
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                    )
                }
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(Modifier.width(8.dp))
        Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
    }
}

@Composable
private fun CategoryDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 76.dp, end = 16.dp),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
    )
}

// ======================= Bildirishnomalar =======================

@Composable
private fun NotificationsSection(vm: SettingsViewModel) {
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

        SectionLabel("Tovush")
        SettingsCard {
            SoundRow("Tugash tovushi", settings.doneSound, uz.vohid.uploatv.notify.ResultChannels.KIND_DONE, vm::setDoneSound)
            RowDivider()
            SoundRow("Xato tovushi", settings.errorSound, uz.vohid.uploatv.notify.ResultChannels.KIND_ERROR, vm::setErrorSound)
        }
        Caption("Tizim ro'yxatidan melodiya tanlanadi. Jim soatlarda tovush chalinmaydi")

        SectionLabel("Jim soatlar")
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

        SectionLabel("Xabar ko'rinishi")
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
                title = "Holat qatori",
                subtitle = "Jarayon xabarida tezlik va qolgan vaqt ko'rinadi",
                checked = settings.notifyDetail,
                onChange = vm::setNotifyDetail,
            )
        }
    }
}

@Composable
private fun QuietTimeRow(title: String, minutes: Int, onPick: (Int) -> Unit) {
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

private fun soundLabel(context: android.content.Context, value: String): String = when (value) {
    "" -> "Tizim standarti"
    "none" -> "Tovushsiz"
    else -> runCatching {
        android.media.RingtoneManager.getRingtone(context, Uri.parse(value)).getTitle(context)
    }.getOrNull() ?: "Tanlangan melodiya"
}

/** Tizim melodiya tanlash oynasini ochadi; natija kanalga yoziladi. */
@Composable
private fun SoundRow(title: String, value: String, kind: String, onPick: (String) -> Unit) {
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

@Composable
fun PlayerSettingsScreen(vm: SettingsViewModel, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    SettingsPage(title = "Pleer", onBack = onBack, onReset = { vm.resetPage("player") }, changed = "player" in settings.changedPages()) {
        SectionLabel("Standart tezlik")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val speeds = uz.vohid.uploatv.data.PLAYER_SPEEDS
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    speeds.forEachIndexed { i, sp ->
                        SegmentedButton(
                            selected = settings.playerSpeed == sp,
                            onClick = { vm.setPlayerSpeed(sp) },
                            shape = SegmentedButtonDefaults.itemShape(i, speeds.size),
                            icon = {},
                        ) { Text("${sp}x", maxLines = 1) }
                    }
                }
            }
        }
        Caption("Yangi musiqa navbati boshlanganda shu tezlik qo'llanadi. Pleerning o'zida ham o'zgartirsa bo'ladi")

        SectionLabel("Takrorlash")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val modes = listOf(0 to "O'chiq", 2 to "Hammasi", 1 to "Bitta")
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    modes.forEachIndexed { i, (value, label) ->
                        SegmentedButton(
                            selected = settings.playerRepeat == value,
                            onClick = { vm.setPlayerRepeat(value) },
                            shape = SegmentedButtonDefaults.itemShape(i, modes.size),
                            icon = {},
                        ) { Text(label, maxLines = 1) }
                    }
                }
            }
        }

        SectionLabel("Tartib")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Shuffle,
                title = "Aralashtirib chalish",
                subtitle = "Yangi navbat boshlanganda treklar tasodifiy tartibda chalinadi",
                checked = settings.playerShuffle,
                onChange = vm::setPlayerShuffle,
            )
        }
    }
}

// ======================= Ko'rinish =======================

@Composable
fun AppearanceScreen(vm: SettingsViewModel, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()

    SettingsPage(title = "Tashqi ko'rinish", onBack = onBack, onReset = { vm.resetPage("appearance") }, changed = "appearance" in settings.changedPages()) {
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Rang mavzusi", style = MaterialTheme.typography.titleMedium)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ThemeMode.entries.forEach { mode ->
                        ThemePreview(
                            mode = mode,
                            selected = settings.themeMode == mode,
                            onClick = { vm.setTheme(mode) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                Text(
                    text = when (settings.themeMode) {
                        ThemeMode.SYSTEM -> "Telefon sozlamasiga qarab avtomatik o'zgaradi"
                        ThemeMode.LIGHT -> "Doim yorug' ko'rinish"
                        ThemeMode.DARK -> "Doim qorong'i ko'rinish"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        SectionLabel("Aksent rangi")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    uz.vohid.uploatv.data.AccentColor.entries.forEach { accent ->
                        AccentSwatch(
                            accent = accent,
                            selected = settings.accent == accent,
                            onClick = { vm.setAccent(accent) },
                        )
                    }
                }
                Text(
                    text = settings.accent.label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Caption("Tugmalar, jarayon chiziqlari va belgilar shu rangda ko'rinadi")

        SectionLabel("Qorong'i rejim")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.DarkMode,
                title = "Toza qora (AMOLED)",
                subtitle = "Qorong'i rejimda fon sof qora bo'ladi. OLED ekranda batareya tejaydi",
                checked = settings.amoled,
                onChange = vm::setAmoled,
            )
        }
    }
}

/** Aksent rangi namunasi: doira, tanlangani halqa va ✓ bilan ajraladi. */
@Composable
private fun AccentSwatch(accent: uz.vohid.uploatv.data.AccentColor, selected: Boolean, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val fill = accent.argb?.let { Color(it) } ?: scheme.onSurface
    val mark = if (fill.luminance() > 0.5f) Color(0xFF111318) else Color.White
    val ring by animateColorAsState(if (selected) scheme.onSurface else Color.Transparent, label = "accentRing")
    Box(
        modifier = Modifier
            .size(48.dp)
            .border(2.dp, ring, CircleShape)
            .padding(5.dp)
            .clip(CircleShape)
            .background(fill)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (selected) Icon(Icons.Rounded.Check, contentDescription = accent.label, tint = mark, modifier = Modifier.size(20.dp))
    }
}

/** Mavzuning kichik ko'rinishi: bosilganda tanlanadi, tanlangani rangli ramka va ✓ bilan ajraladi. */
@Composable
private fun ThemePreview(mode: ThemeMode, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val borderColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        label = "themeBorder",
    )
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier.selectable(selected = selected, role = Role.RadioButton, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.72f)
                .clip(shape)
                .border(if (selected) 2.dp else 1.dp, borderColor, shape),
        ) {
            when (mode) {
                ThemeMode.LIGHT -> MiniScreen(light = true, modifier = Modifier.fillMaxSize())
                ThemeMode.DARK -> MiniScreen(light = false, modifier = Modifier.fillMaxSize())
                ThemeMode.SYSTEM -> Row(Modifier.fillMaxSize()) {
                    MiniScreen(light = true, modifier = Modifier.weight(1f).fillMaxHeight())
                    MiniScreen(light = false, modifier = Modifier.weight(1f).fillMaxHeight())
                }
            }
            if (selected) {
                Icon(
                    Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.TopEnd).padding(6.dp).size(20.dp),
                )
            }
        }
        Text(
            text = mode.label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun MiniScreen(light: Boolean, modifier: Modifier = Modifier) {
    val bg = if (light) Color(0xFFF4F4F6) else Color(0xFF0B0B0F)
    val card = if (light) Color(0xFFFFFFFF) else Color(0xFF1B1B21)
    val line = if (light) Color(0xFF1B1B21) else Color(0xFFF4F4F6)
    Column(
        modifier = modifier.background(bg).padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(Modifier.fillMaxWidth(0.55f).height(6.dp).background(line, RoundedCornerShape(3.dp)))
        Box(Modifier.fillMaxWidth().height(22.dp).background(card, RoundedCornerShape(6.dp)))
        Box(Modifier.fillMaxWidth().height(22.dp).background(card, RoundedCornerShape(6.dp)))
        Box(Modifier.fillMaxWidth(0.7f).height(22.dp).background(card, RoundedCornerShape(6.dp)))
    }
}

// ======================= Yuklovchi =======================

@Composable
fun EngineScreen(vm: SettingsViewModel, onOpenLog: () -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val engine by vm.engine.collectAsStateWithLifecycle()

    SettingsPage(title = "Yuklovchi", onBack = onBack, onReset = { vm.resetPage("engine") }, changed = "engine" in settings.changedPages()) {
        SettingsCard {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.Memory)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("yt-dlp", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Versiya: ${engine.version ?: "…"}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                engine.message?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (engine.messageOk) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.error
                        },
                    )
                }
                if (engine.updating) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        LinearProgressIndicator(Modifier.fillMaxWidth())
                        Text(
                            "Yangilanmoqda…",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                } else {
                    FilledTonalButton(onClick = vm::updateEngine, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Yangilash")
                    }
                }
            }
        }

        SectionLabel("Yangilanish")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Autorenew,
                title = "Avtomatik yangilash",
                subtitle = "Kuniga bir marta, internet sarflaydi",
                checked = settings.autoUpdateYtdlp,
                onChange = vm::setAutoUpdate,
            )
            RowDivider()
        }
        SectionLabel("Yangilanish kanali")
        SettingsCard {
            uz.vohid.uploatv.data.EngineChannel.entries.forEachIndexed { i, c ->
                if (i > 0) RowDivider()
                ChoiceRow(
                    title = c.label,
                    subtitle = c.hint,
                    selected = settings.ytdlpChannel == c,
                    onClick = { vm.setYtdlpChannel(c) },
                )
            }
            settings.ytdlpPrevVersion?.let { prev ->
                RowDivider()
                var confirmRollback by remember { mutableStateOf(false) }
                TextButton(
                    onClick = { confirmRollback = true },
                    enabled = !engine.updating,
                    modifier = Modifier.padding(horizontal = 8.dp),
                ) { Text("Oldingi versiyaga qaytish ($prev)") }
                if (confirmRollback) {
                    androidx.compose.material3.AlertDialog(
                        onDismissRequest = { confirmRollback = false },
                        title = { Text("Oldingi versiyaga qaytish") },
                        text = { Text("Yuklovchi $prev versiyasiga qaytariladi. Yangi versiya yuklashni buzgan bo'lsa shu yordam beradi. Avtomatik yangilash keyingi kunga qadar o'tkazib yuboriladi.") },
                        confirmButton = {
                            TextButton(onClick = { confirmRollback = false; vm.rollbackEngine() }) { Text("Qaytarish") }
                        },
                        dismissButton = { TextButton(onClick = { confirmRollback = false }) { Text("Bekor qilish") } },
                    )
                }
            }
        }
        Caption("Kanalni almashtirgandan keyin tepadagi «Yangilash» ni bosing. Sayt o'zgarib video yuklanmay qolsa, avval yuklovchini (yt-dlp) yangilang")

        SectionLabel("Qo'shimcha argumentlar")
        SettingsCard {
            var text by remember { mutableStateOf(settings.extraArgs) }
            LaunchedEffect(settings.extraArgs) { text = settings.extraArgs }
            val blockedArgs = remember(text) { uz.vohid.uploatv.download.EngineArgs.blocked(uz.vohid.uploatv.download.EngineArgs.split(text)) }
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it.take(500) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("yt-dlp argumentlari") },
                    placeholder = { Text("--sleep-requests 1 --geo-bypass") },
                    isError = blockedArgs.isNotEmpty(),
                    supportingText = {
                        Text(
                            if (blockedArgs.isNotEmpty()) "Ruxsat etilmagan: ${blockedArgs.joinToString(" ")}" else "Har yuklashga oxirida qo'shiladi",
                        )
                    },
                    minLines = 2,
                    maxLines = 4,
                )
                FilledTonalButton(
                    onClick = { vm.setExtraArgs(text) },
                    enabled = text.trim() != settings.extraArgs && blockedArgs.isEmpty(),
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                ) { Text("Saqlash") }
            }
        }
        Caption("Ilg'or foydalanuvchilar uchun. Noto'g'ri argument yuklashlarni buzishi mumkin: shunda ↺ bilan tozalang. Chiqish yo'li (-o), cookies, --exec va playlist argumentlari taqiqlangan.")

        SectionLabel("Jonli log")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.Code,
                title = "yt-dlp chiqishini ko'rish",
                subtitle = "Yuklash paytida dvigatel yozgan qatorlar",
                onClick = onOpenLog,
            )
        }
    }
}

// ======================= Yuklash =======================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DownloadSettingsScreen(vm: SettingsViewModel, page: String, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val pickFolder = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            // Ilova qayta ishga tushsa ham papkaga yozish huquqi saqlansin
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
                )
            }
            vm.setSaveTree(uri.toString())
        }
    }

    val cache by vm.cache.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) { vm.refreshCache() }

    SettingsPage(title = downloadPageTitle(page), onBack = onBack, onReset = { vm.resetPage(page) }, changed = page in settings.changedPages()) {
        if (page == "video") {
        SectionLabel("Video")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.HighQuality)
                    Spacer(Modifier.width(16.dp))
                    Text("Standart video sifati", style = MaterialTheme.typography.bodyLarge)
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Quality.entries.forEach { q ->
                        FilterChip(
                            selected = settings.defaultQuality == q,
                            onClick = { vm.setDefaultQuality(q) },
                            label = { Text(q.label) },
                        )
                    }
                }
            }
            RowDivider()
            val treeUri = settings.saveTreeUri
            ActionRow(
                icon = Icons.Rounded.Folder,
                title = "Saqlash joyi",
                subtitle = treeUri?.let { describeTree(Uri.parse(it)) } ?: DEFAULT_FOLDER,
                onClick = { pickFolder.launch(null) },
            )
            if (treeUri != null) {
                RowDivider()
                ActionRow(
                    icon = Icons.Rounded.RestartAlt,
                    title = "Standart papkaga qaytarish",
                    subtitle = DEFAULT_FOLDER,
                    onClick = { vm.setSaveTree(null) },
                    trailing = null,
                )
            }
        }

        SectionLabel("Qismni yuklash")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.ContentCut,
                title = "Aniq kesish",
                subtitle = if (settings.preciseCut) {
                    "Qism aniq kesiladi, lekin video qayta kodlanadi va ancha sekin bo'ladi"
                } else {
                    "Tez: kesish joyi eng yaqin kalit kadrga tushadi va bir necha soniyaga farq qilishi mumkin"
                },
                checked = settings.preciseCut,
                onChange = vm::setPreciseCut,
            )
        }
        }
        if (page == "network") {
        SectionLabel("Tarmoq")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val modes = uz.vohid.uploatv.data.NetworkMode.entries
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    modes.forEachIndexed { i, mode ->
                        SegmentedButton(
                            selected = settings.networkMode == mode,
                            onClick = { vm.setNetworkMode(mode) },
                            shape = SegmentedButtonDefaults.itemShape(i, modes.size),
                            icon = {},
                        ) {
                            Text(
                                when (mode) {
                                    uz.vohid.uploatv.data.NetworkMode.ANY -> "Hammasi"
                                    uz.vohid.uploatv.data.NetworkMode.WIFI -> "Wi‑Fi"
                                    uz.vohid.uploatv.data.NetworkMode.MOBILE -> "Mobil"
                                },
                                maxLines = 1,
                            )
                        }
                    }
                }
                Text(
                    text = settings.networkMode.label + ". " + settings.networkMode.hint,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        SectionLabel("Tezlik")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.Layers)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Bir vaqtda yuklashlar", style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "Qolganlari navbatda kutadi",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                val counts = listOf(1, 2, 3)
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    counts.forEachIndexed { i, n ->
                        SegmentedButton(
                            selected = settings.maxParallel == n,
                            onClick = { vm.setMaxParallel(n) },
                            shape = SegmentedButtonDefaults.itemShape(i, counts.size),
                            icon = {},
                        ) { Text("$n ta", maxLines = 1) }
                    }
                }
            }
            RowDivider()
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.Speed)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Tezlik chegarasi", style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "Har bir yuklash uchun alohida",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    uz.vohid.uploatv.data.SpeedLimit.entries.forEach { l ->
                        FilterChip(
                            selected = settings.speedLimit == l,
                            onClick = { vm.setSpeedLimit(l) },
                            label = { Text(l.label) },
                        )
                    }
                }
            }
            RowDivider()
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.Bolt)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Parcha oqimlari", style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "Bitta video bir vaqtda nechta parchada yuklanadi",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    uz.vohid.uploatv.data.FRAGMENT_OPTIONS.forEachIndexed { i, n ->
                        SegmentedButton(
                            selected = settings.fragmentThreads == n,
                            onClick = { vm.setFragmentThreads(n) },
                            shape = SegmentedButtonDefaults.itemShape(i, uz.vohid.uploatv.data.FRAGMENT_OPTIONS.size),
                            icon = {},
                        ) { Text(if (n == 4) "4 (tavsiya)" else "$n", maxLines = 1) }
                    }
                }
            }
        }
        Caption("Tez internetda katta videolar tezroq tushadi. Juda yuqori qiymatda sayt so'rovlarni cheklashi (429/403) mumkin. Xato chiqsa, 4 ga qaytaring")
        }
        if (page == "links") {
        SectionLabel("Ko'p havola")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val bulkModes = uz.vohid.uploatv.data.BulkMode.entries
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    bulkModes.forEachIndexed { i, mode ->
                        SegmentedButton(
                            selected = settings.bulkMode == mode,
                            onClick = { vm.setBulkMode(mode) },
                            shape = SegmentedButtonDefaults.itemShape(i, bulkModes.size),
                            icon = {},
                        ) { Text(mode.label, maxLines = 1) }
                    }
                }
                Text(
                    text = settings.bulkMode.hint,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Caption("Bir nechta havola birdan joylanganda (yoki nusxalanganda) qanday ishlashi")

        SectionLabel("Playlist")
        SettingsCard {
            val appContext = LocalContext.current.applicationContext
            var archived by remember { mutableStateOf(uz.vohid.uploatv.download.PlaylistArchive.count(appContext)) }
            var confirmClear by remember { mutableStateOf(false) }
            SwitchRow(
                icon = Icons.Rounded.PlaylistAddCheck,
                title = "Yuklanganlarini o'tkazib yuborish",
                subtitle = "Playlist qayta yuklanganda faqat yangi videolar tushadi",
                checked = settings.skipDownloaded,
                onChange = vm::setSkipDownloaded,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.DeleteSweep,
                title = "Yodlangan videolarni tozalash",
                subtitle = if (archived == 0) "Hozircha bo'sh" else "$archived ta video yodlangan",
                onClick = { if (archived > 0) confirmClear = true },
                trailing = null,
            )
            if (confirmClear) {
                androidx.compose.material3.AlertDialog(
                    onDismissRequest = { confirmClear = false },
                    title = { Text("Ro'yxat tozalansinmi?") },
                    text = { Text("Playlistlar keyingi yuklashda hamma videolarni qaytadan yuklaydi. Telefondagi fayllar o'chmaydi.") },
                    confirmButton = {
                        TextButton(onClick = {
                            uz.vohid.uploatv.download.PlaylistArchive.clear(appContext)
                            archived = 0
                            confirmClear = false
                        }) { Text("Tozalash") }
                    },
                    dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Bekor qilish") } },
                )
            }
        }
        Caption("Playlistdagi videolar qaysi havola orqali kelganidan qat'i nazar, bir marta yuklangani yodda qoladi. Inkognito rejimida yodlanmaydi")

        SectionLabel("Fayl nomi")
        SettingsCard {
            uz.vohid.uploatv.data.FileNameTemplate.entries.forEachIndexed { i, t ->
                if (i > 0) RowDivider()
                ChoiceRow(
                    title = t.label,
                    subtitle = t.example,
                    selected = settings.fileNameTemplate == t,
                    onClick = { vm.setFileNameTemplate(t) },
                )
            }
            if (settings.fileNameTemplate == uz.vohid.uploatv.data.FileNameTemplate.CUSTOM) {
                RowDivider()
                CustomNameEditor(settings.customFileName, vm::setCustomFileName)
            }
        }
        Caption("Playlistda nomlar takrorlanmasligi uchun oxiriga [id] qo'shiladi. O'zgarish keyingi yuklashlarga ta'sir qiladi")
        }
        if (page == "comfort") {
        SectionLabel("Qulaylik")
        SettingsCard {
            var unrestricted by remember { mutableStateOf(isBatteryUnrestricted(context)) }
            LifecycleResumeEffect(Unit) {
                unrestricted = isBatteryUnrestricted(context)
                onPauseOrDispose { }
            }
            SwitchRow(
                icon = Icons.Rounded.BatteryChargingFull,
                title = "Batareya cheklovisiz ishlash",
                subtitle = if (unrestricted) {
                    "Yoqilgan. O'chirish uchun tizim ro'yxatidan «Optimallashtirish»ni tanlang"
                } else {
                    "Ekran o'chiq paytda yuklash uzilib qolmasligi uchun yoqing"
                },
                checked = unrestricted,
                onChange = { want ->
                    if (want) {
                        requestBatteryUnrestricted(context)
                    } else {
                        // Android ilovaga cheklovni o'zi qaytarishga ruxsat bermaydi: tizim ro'yxati ochiladi
                        runCatching {
                            context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
                        }
                    }
                },
            )
            RowDivider()
            SwitchRow(
                icon = Icons.Rounded.ContentPaste,
                title = "Bildirishnomada «Buferdan yuklash» tugmasi",
                subtitle = "Havolani nusxalang, panelni tushirib tugmani bosing. Tezkor sozlamalarga ham plitka qo'shishingiz mumkin",
                checked = settings.clipShortcut,
                onChange = vm::setClipShortcut,
            )
        }

        NotificationsSection(vm)

        SectionLabel("Tugash signali")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val modes = uz.vohid.uploatv.data.DoneVibration.entries
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    modes.forEachIndexed { i, mode ->
                        SegmentedButton(
                            selected = settings.doneVibration == mode,
                            onClick = {
                                vm.setDoneVibration(mode)
                                uz.vohid.uploatv.download.VibrationPlayer.play(context, mode)
                            },
                            shape = SegmentedButtonDefaults.itemShape(i, modes.size),
                            icon = {},
                        ) { Text(mode.label, maxLines = 1) }
                    }
                }
            }
        }
        Caption("Hamma yuklashlar tugaganda telefon tebranadi. Tanlaganingizda namuna tebranadi")

        SectionLabel("Xotira")
        SettingsCard {
            val storage by vm.storage.collectAsStateWithLifecycle()
            LaunchedEffect(Unit) { vm.refreshStorage() }
            InfoRow("Video fayllar", storage.video?.let { formatBytes(it) } ?: "Hisoblanmoqda…")
            RowDivider()
            InfoRow("Musiqa fayllari", storage.music?.let { formatBytes(it) } ?: "Hisoblanmoqda…")
        }
        Caption("Faqat tarixda turgan yuklashlar hisoblanadi. Katta fayllarni Yuklashlar sahifasida tanlab o'chirishingiz mumkin")

        SectionLabel("Kesh")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.DeleteSweep,
                title = "Keshni tozalash",
                subtitle = when {
                    cache.busy -> "Tozalanmoqda…"
                    cache.message != null -> cache.message.orEmpty()
                    else -> "Vaqtinchalik fayllar o'chadi, yuklab olingan videolar saqlanib qoladi"
                },
                onClick = vm::clearCache,
                trailing = {
                    if (cache.busy) {
                        CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    } else {
                        Text(
                            text = cache.bytes?.let { formatBytes(it) } ?: "…",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                },
            )
        }
        }
    }
}

private fun downloadPageTitle(page: String) = when (page) {
    "video" -> "Video"
    "network" -> "Tarmoq va tezlik"
    "links" -> "Havolalar va fayl nomi"
    else -> "Qulaylik va xotira"
}

/** «Yuklash» bo'limining bosh sahifasi: har bir mavzu alohida ichki sahifada. */
@Composable
fun DownloadHubScreen(vm: SettingsViewModel, onNavigate: (String) -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val videoFolder = settings.saveTreeUri?.let { describeTree(Uri.parse(it)) } ?: DEFAULT_FOLDER
    val musicFolder = (settings.musicTreeUri ?: settings.saveTreeUri)?.let { describeTree(Uri.parse(it)) } ?: "$DEFAULT_FOLDER/Musiqa"
    val networkShort = when (settings.networkMode) {
        uz.vohid.uploatv.data.NetworkMode.ANY -> "Hammasi"
        uz.vohid.uploatv.data.NetworkMode.WIFI -> "Faqat Wi‑Fi"
        uz.vohid.uploatv.data.NetworkMode.MOBILE -> "Faqat mobil"
    }
    SettingsPage(title = "Yuklash", onBack = onBack) {
        CategoryGroup {
            CategoryRow(
                icon = Icons.Rounded.Movie,
                title = "Video",
                subtitle = "MP4 · ${settings.defaultQuality.label} · $videoFolder",
                onClick = { onNavigate(SettingsRoutes.DL_VIDEO) },
                changed = "video" in settings.changedPages(),
            )
            CategoryDivider()
            CategoryRow(
                icon = Icons.Rounded.MusicNote,
                title = "Musiqa",
                subtitle = "MP3 · ${settings.musicQuality.label} · $musicFolder",
                onClick = { onNavigate(SettingsRoutes.DL_MUSIC) },
                changed = "music" in settings.changedPages(),
            )
        }
        CategoryGroup {
            CategoryRow(
                icon = Icons.Rounded.Speed,
                title = "Tarmoq va tezlik",
                subtitle = "$networkShort · ${settings.maxParallel} ta parallel · ${settings.speedLimit.label}",
                onClick = { onNavigate(SettingsRoutes.DL_NETWORK) },
                changed = "network" in settings.changedPages(),
            )
            CategoryDivider()
            CategoryRow(
                icon = Icons.Rounded.Link,
                title = "Havolalar va fayl nomi",
                subtitle = "${settings.bulkMode.label} · ${settings.fileNameTemplate.label}",
                onClick = { onNavigate(SettingsRoutes.DL_LINKS) },
                changed = "links" in settings.changedPages(),
            )
        }
        CategoryGroup {
            CategoryRow(
                icon = Icons.Rounded.Tune,
                title = "Qulaylik va xotira",
                subtitle = "Batareya · bildirishnomalar · signal · kesh",
                onClick = { onNavigate(SettingsRoutes.DL_COMFORT) },
                changed = "comfort" in settings.changedPages(),
            )
        }
    }
}

/** Musiqa (MP3) sozlamalari: sifat, muqova va alohida papka. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MusicSettingsScreen(vm: SettingsViewModel, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val pickFolder = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
                )
            }
            vm.setMusicTree(uri.toString())
        }
    }
    SettingsPage(title = "Musiqa", onBack = onBack, onReset = { vm.resetPage("music") }, changed = "music" in settings.changedPages()) {
        SectionLabel("Sifat")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.MusicNote)
                    Spacer(Modifier.width(16.dp))
                    Text("MP3 sifati", style = MaterialTheme.typography.bodyLarge)
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    uz.vohid.uploatv.data.MusicQuality.entries.forEach { q ->
                        FilterChip(
                            selected = settings.musicQuality == q,
                            onClick = { vm.setMusicQuality(q) },
                            label = { Text(q.label) },
                        )
                    }
                }
            }
        }
        Caption("«Eng yaxshi» manbadagi eng yuqori sifatni oladi. Past bitrate fayl hajmini kamaytiradi")

        SectionLabel("Muqova va ma'lumot")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Image,
                title = "Muqova rasmini joylash",
                subtitle = "Musiqa pleyerlarida albom rasmi ko'rinadi. Nom va ijrochi har doim yoziladi",
                checked = settings.musicCover,
                onChange = vm::setMusicCover,
            )
        }

        SectionLabel("Saqlash joyi")
        SettingsCard {
            val tree = settings.musicTreeUri
            ActionRow(
                icon = Icons.Rounded.Folder,
                title = "Musiqa papkasi",
                subtitle = tree?.let { describeTree(Uri.parse(it)) }
                    ?: (settings.saveTreeUri?.let { describeTree(Uri.parse(it)) } ?: "$DEFAULT_FOLDER/Musiqa"),
                onClick = { pickFolder.launch(null) },
            )
            if (tree != null) {
                RowDivider()
                ActionRow(
                    icon = Icons.Rounded.RestartAlt,
                    title = "Standart joyga qaytarish",
                    subtitle = "$DEFAULT_FOLDER/Musiqa",
                    onClick = { vm.setMusicTree(null) },
                    trailing = null,
                )
            }
        }
        Caption("Tanlanmasa, musiqa umumiy saqlash joyiga tushadi, u ham tanlanmagan bo'lsa Download/Uploat-V/Musiqa papkasiga")
    }
}

// ======================= Ilova haqida =======================

/** Xato yuborishda va "Versiya haqida" oynasida ko'rinadigan qurilma ma'lumoti. */
internal fun deviceInfo(engineVersion: String?): String = buildString {
    appendLine("Uploat-V ${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE})")
    appendLine("Android ${android.os.Build.VERSION.RELEASE} (SDK ${android.os.Build.VERSION.SDK_INT})")
    appendLine("Qurilma: ${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}")
    appendLine("Arxitektura: ${android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "?"}")
    append("yt-dlp: ${engineVersion ?: "noma'lum"}")
}

private fun copyErrorLog(context: android.content.Context, engineVersion: String?) {
    val log = uz.vohid.uploatv.download.ErrorLog.read().ifBlank { "Xatolar yo'q" }
    context.getSystemService(android.content.ClipboardManager::class.java)
        .setPrimaryClip(android.content.ClipData.newPlainText("Uploat-V jurnal", deviceInfo(engineVersion) + "\n\n" + log))
}

@Composable
private fun StatTile(value: Int, label: String, modifier: Modifier = Modifier) {
    Column(modifier.padding(vertical = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value.toString(), style = MaterialTheme.typography.headlineMedium, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun InfoRow(icon: ImageVector, title: String, text: String) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.Top,
    ) {
        RowIcon(icon)
        Spacer(Modifier.width(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun AboutScreen(vm: SettingsViewModel, onOpenGuide: () -> Unit, onOpenLicenses: () -> Unit, onOpenFaq: () -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val engine by vm.engine.collectAsStateWithLifecycle()
    val downloads by uz.vohid.uploatv.download.DownloadManager.items.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var showNews by remember { mutableStateOf(false) }
    var showVersion by remember { mutableStateOf(false) }
    var showLog by remember { mutableStateOf(false) }
    var showFeedback by remember { mutableStateOf(false) }
    val install by uz.vohid.uploatv.update.ApkInstaller.state.collectAsStateWithLifecycle()
    // Yuklab bo'lingach o'rnatish oynasi o'zi ochiladi
    LaunchedEffect(install) {
        val s = install
        if (s is uz.vohid.uploatv.update.ApkInstaller.State.Ready) {
            uz.vohid.uploatv.update.ApkInstaller.install(context, s.file)
        }
    }
    if (showFeedback) {
        FeedbackDialog(
            onDismiss = { showFeedback = false },
            onSend = { stars, text ->
                showFeedback = false
                val msg = buildString {
                    append("Fikr: ").append("★".repeat(stars)).append("☆".repeat(5 - stars)).append(" ($stars/5)\n")
                    if (text.isNotBlank()) append(text.trim()).append("\n")
                    append("\n").append(deviceInfo(engine.version))
                }
                context.getSystemService(android.content.ClipboardManager::class.java)
                    .setPrimaryClip(android.content.ClipData.newPlainText("Uploat-V fikr", msg))
                android.widget.Toast.makeText(context, "Fikr nusxalandi. Botga yopishtiring", android.widget.Toast.LENGTH_LONG).show()
                openExternal(context, "https://t.me/mmvohidbot")
            },
        )
    }
    if (showNews) {
        WhatsNewSheet(onSeen = vm::markNewsSeen, onDismiss = { showNews = false })
    }
    val hasNews = settings.loaded && settings.changelogSeen != Changelog.LATEST_ID
    val doneItems = remember(downloads) { downloads.filter { it.status == uz.vohid.uploatv.download.Status.DONE && it.savedUri != null } }
    val musicCount = doneItems.count { it.format == uz.vohid.uploatv.data.MediaFormat.MP3 }
    val videoCount = doneItems.size - musicCount

    if (showVersion) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showVersion = false },
            title = { Text("Versiya haqida") },
            text = { Text(deviceInfo(engine.version), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = {
                    context.getSystemService(android.content.ClipboardManager::class.java)
                        .setPrimaryClip(android.content.ClipData.newPlainText("Uploat-V versiya", deviceInfo(engine.version)))
                    android.widget.Toast.makeText(context, "Nusxalandi", android.widget.Toast.LENGTH_SHORT).show()
                    showVersion = false
                }) { Text("Nusxalash") }
            },
            dismissButton = { androidx.compose.material3.TextButton(onClick = { showVersion = false }) { Text("Yopish") } },
        )
    }
    if (showLog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showLog = false },
            title = { Text("Xato jurnali") },
            text = {
                Column {
                    androidx.compose.material3.TextButton(onClick = {
                        copyErrorLog(context, engine.version)
                        android.widget.Toast.makeText(context, "Jurnal nusxalandi. Chatga yopishtiring", android.widget.Toast.LENGTH_LONG).show()
                        showLog = false
                        openExternal(context, "https://t.me/mmvohidbot")
                    }) { Text("Telegramda yuborish") }
                    androidx.compose.material3.TextButton(onClick = {
                        copyErrorLog(context, engine.version)
                        android.widget.Toast.makeText(context, "Jurnal nusxalandi", android.widget.Toast.LENGTH_SHORT).show()
                        showLog = false
                    }) { Text("Nusxalash") }
                    androidx.compose.material3.TextButton(onClick = {
                        uz.vohid.uploatv.download.ErrorLog.clear()
                        android.widget.Toast.makeText(context, "Jurnal tozalandi", android.widget.Toast.LENGTH_SHORT).show()
                        showLog = false
                    }) { Text("Tozalash") }
                }
            },
            confirmButton = { androidx.compose.material3.TextButton(onClick = { showLog = false }) { Text("Yopish") } },
        )
    }

    SettingsPage(title = "Ilova haqida", onBack = onBack) {
        // Tepa karta: bosilsa versiya tafsiloti ochiladi
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f))
                .clickable(role = Role.Button) { showVersion = true }
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            androidx.compose.foundation.Image(
                bitmap = androidx.compose.ui.graphics.ImageBitmap.imageResource(uz.vohid.uploatv.R.drawable.vohid_logo),
                contentDescription = "Vohid logosi",
                modifier = Modifier.size(96.dp),
                filterQuality = androidx.compose.ui.graphics.FilterQuality.None,
            )
            Text("Uploat-V", style = MaterialTheme.typography.headlineMedium, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            Text(
                "Video va musiqa yuklovchi",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                "Versiya ${BuildConfig.VERSION_NAME} · tafsilot",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 14.dp, vertical = 6.dp),
            )
        }

        val latest = settings.latestVersion
        if (latest != null && uz.vohid.uploatv.update.UpdateChecker.isNewer(latest, BuildConfig.VERSION_NAME)) {
            UpdateCard(
                version = latest,
                state = install,
                onStart = { uz.vohid.uploatv.update.ApkInstaller.start(context) },
                onInstall = { f -> uz.vohid.uploatv.update.ApkInstaller.install(context, f) },
                onRetry = {
                    uz.vohid.uploatv.update.ApkInstaller.reset()
                    uz.vohid.uploatv.update.ApkInstaller.start(context)
                },
                onOpenPage = { openUrl(context, "$REPO_URL/releases/latest") },
            )
        }

        if (doneItems.isNotEmpty()) {
            SectionLabel("Statistika")
            SettingsCard {
                Row(Modifier.fillMaxWidth()) {
                    StatTile(videoCount, "video yuklangan", Modifier.weight(1f))
                    StatTile(musicCount, "musiqa yuklangan", Modifier.weight(1f))
                }
            }
            Caption("Yuklashlar tarixidagi tugagan fayllar. Tarixdan olib tashlangani hisoblanmaydi.")
        }

        SectionLabel("Yangilanishlar")
        SettingsCard {
            val check by vm.updateCheck.collectAsStateWithLifecycle()
            ActionRow(
                icon = Icons.Rounded.Notifications,
                title = "Yangiliklar",
                subtitle = if (hasNews) "Yangi xabar bor" else "Ilovada nimalar o'zgardi",
                onClick = { showNews = true },
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Refresh,
                title = "Yangilanishni tekshirish",
                subtitle = when {
                    check.checking -> "Tekshirilmoqda…"
                    check.message != null -> check.message
                    else -> "Hozirgi versiya: ${BuildConfig.VERSION_NAME}"
                },
                onClick = vm::checkUpdateNow,
                trailing = if (check.checking) {
                    { CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp) }
                } else {
                    null
                },
            )
            RowDivider()
            SwitchRow(
                icon = Icons.Rounded.Notifications,
                title = "Yangi versiya haqida xabar",
                subtitle = "Reliz chiqqanda bosh sahifada bildiriladi",
                checked = settings.updateCheck,
                onChange = vm::setUpdateCheck,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.SystemUpdate,
                title = "Eng so'nggi versiya",
                subtitle = "Yangi APK'ni yuklab olish sahifasi",
                onClick = { openUrl(context, "$REPO_URL/releases/latest") },
                trailing = { OpenInNewIcon() },
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.History,
                title = "O'zgarishlar va versiyalar",
                subtitle = "Har bir versiyada nima yangilangani",
                onClick = { openUrl(context, "$REPO_URL/releases") },
                trailing = { OpenInNewIcon() },
            )
        }

        SectionLabel("Yordam va aloqa")
        SettingsCard {
            ActionRow(
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                title = "Foydalanish qo'llanmasi",
                subtitle = "Havola qo'shish, yuklash, akkauntlar va boshqalar",
                onClick = onOpenGuide,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Help,
                title = "Ko'p so'raladigan savollar",
                subtitle = "Yuklanmasa, sifat, muqova, fayllar qayerda",
                onClick = onOpenFaq,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.RateReview,
                title = "Fikr bildirish",
                subtitle = "Baho va izohni Telegram botga yuboring",
                onClick = { showFeedback = true },
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Send,
                title = "Telegram bot",
                subtitle = "Savol yoki taklifni @mmvohidbot ga yozing",
                onClick = { openExternal(context, "https://t.me/mmvohidbot") },
                trailing = null,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Campaign,
                title = "Telegram kanal",
                subtitle = "Yangiliklar va yangilanishlar",
                onClick = { openExternal(context, "https://t.me/Vohidbrend") },
                trailing = null,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.BugReport,
                title = "Muammo haqida xabar berish",
                subtitle = "Xatolik yoki taklifni Issues bo'limiga yuboring",
                onClick = { openUrl(context, "$REPO_URL/issues/new/choose") },
                trailing = { OpenInNewIcon() },
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.ContentCopy,
                title = "Xato jurnali",
                subtitle = "Telegramda yuborish, nusxalash yoki tozalash",
                onClick = { showLog = true },
            )
        }

        SectionLabel("Loyihani qo'llab-quvvatlash")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.Star,
                title = "GitHub'da yulduzcha qo'yish",
                subtitle = "Loyiha ko'proq odamga ko'rinishiga yordam beradi",
                onClick = { openExternal(context, REPO_URL) },
                trailing = null,
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Share,
                title = "Ilovani ulashish",
                subtitle = "Do'stlaringizga havolani yuboring",
                onClick = {
                    val send = android.content.Intent(android.content.Intent.ACTION_SEND)
                        .setType("text/plain")
                        .putExtra(android.content.Intent.EXTRA_TEXT, "Uploat-V: video va musiqa yuklovchi\n$REPO_URL/releases/latest")
                    runCatching { context.startActivity(android.content.Intent.createChooser(send, "Ulashish")) }
                },
                trailing = null,
            )
            if (SPONSORS_URL.isNotBlank()) {
                RowDivider()
                ActionRow(
                    icon = Icons.Rounded.Favorite,
                    title = "Moliyaviy yordam",
                    subtitle = "GitHub Sponsors orqali (ixtiyoriy)",
                    onClick = { openExternal(context, SPONSORS_URL) },
                    trailing = null,
                )
            }
        }
        Caption("Ilova bepul va reklamasiz. Yordam ixtiyoriy: ulashish va yulduzcha ham katta hissa.")

        SectionLabel("Maxfiylik")
        SettingsCard {
            InfoRow(Icons.Rounded.Shield, "Hisob va kuzatuv yo'q", "Ilova ro'yxatdan o'tishni so'ramaydi va foydalanishingizni kuzatmaydi")
            RowDivider()
            InfoRow(Icons.Rounded.History, "Tarix telefoningizda", "Yuklashlar tarixi va sozlamalar faqat shu qurilmada saqlanadi")
            RowDivider()
            InfoRow(Icons.Rounded.SystemUpdate, "Internet nima uchun", "Video saytlariga ulanish va (yoqilgan bo'lsa) yangi versiyani GitHub'dan tekshirish")
        }

        SectionLabel("Muallif")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.Info,
                title = "Vohid",
                subtitle = "Backend va Android dasturchi · GitHub",
                onClick = { openExternal(context, "https://github.com/mmVohid") },
                trailing = { OpenInNewIcon() },
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Code,
                title = "Ochiq manba litsenziyalari",
                subtitle = "yt-dlp, FFmpeg, Media3 va boshqa kutubxonalar",
                onClick = onOpenLicenses,
            )
        }
    }
}

/** Ishlatilgan ochiq manba loyihalari va ularning litsenziyalari. */
private data class OssItem(val name: String, val license: String, val url: String)

private val OSS_ITEMS = listOf(
    OssItem("yt-dlp", "Unlicense", "https://github.com/yt-dlp/yt-dlp"),
    OssItem("youtubedl-android", "GPL-3.0", "https://github.com/JunkFood02/youtubedl-android"),
    OssItem("FFmpeg", "LGPL-2.1 / GPL-2.0", "https://ffmpeg.org"),
    OssItem("Python", "PSF License", "https://www.python.org"),
    OssItem("Media3 (ExoPlayer)", "Apache-2.0", "https://github.com/androidx/media"),
    OssItem("Android Jetpack (Compose, Navigation, DataStore, Biometric)", "Apache-2.0", "https://developer.android.com/jetpack"),
    OssItem("Coil", "Apache-2.0", "https://github.com/coil-kt/coil"),
    OssItem("Kotlin va Coroutines", "Apache-2.0", "https://kotlinlang.org"),
)

@Composable
fun LicensesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    SettingsPage(title = "Litsenziyalar", onBack = onBack) {
        SettingsCard {
            OSS_ITEMS.forEachIndexed { i, item ->
                if (i > 0) RowDivider()
                ActionRow(
                    icon = Icons.Rounded.Code,
                    title = item.name,
                    subtitle = item.license,
                    onClick = { openUrl(context, item.url) },
                    trailing = { OpenInNewIcon() },
                )
            }
        }
        Caption("Uploat-V shu loyihalar asosida ishlaydi. To'liq litsenziya matnlari har bir loyihaning sahifasida.")
    }
}

@Composable
private fun OpenInNewIcon() {
    Icon(
        Icons.AutoMirrored.Rounded.OpenInNew,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
        tint = MaterialTheme.colorScheme.outline,
    )
}

private const val REPO_URL = "https://github.com/mmVohid/Uploat-V"

private fun openUrl(context: android.content.Context, url: String) {
    runCatching {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }.onFailure {
        android.widget.Toast.makeText(context, "Brauzer topilmadi", android.widget.Toast.LENGTH_SHORT).show()
    }
}

// ======================= Umumiy qismlar =======================

/**
 * Har bir sozlamalar sahifasining asosi: katta sarlavha, ← tugma va chap chetdan o'ngga surib
 * orqaga qaytish. (Tizimning orqaga qaytish ishorasi navigatsiya orqali alohida ishlaydi.)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingsPage(
    title: String,
    onBack: () -> Unit,
    onReset: (() -> Unit)? = null,
    changed: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    val scroll = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    var confirmReset by remember { mutableStateOf(false) }
    if (confirmReset && onReset != null) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text("Standartga qaytarilsinmi?") },
            text = { Text("Shu sahifadagi sozlamalar boshlang'ich holatiga qaytadi. Papkalar, akkauntlar va yuklangan fayllarga tegilmaydi.") },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = {
                    confirmReset = false
                    onReset()
                }) { Text("Qaytarish") }
            },
            dismissButton = { androidx.compose.material3.TextButton(onClick = { confirmReset = false }) { Text("Bekor qilish") } },
        )
    }
    val side = adaptiveSidePadding()

    Scaffold(
        modifier = Modifier.nestedScroll(scroll.nestedScrollConnection),
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            LargeTopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Orqaga")
                    }
                },
                actions = {
                    if (onReset != null) {
                        IconButton(onClick = { confirmReset = true }) {
                            androidx.compose.material3.BadgedBox(badge = { if (changed) androidx.compose.material3.Badge() }) {
                                Icon(Icons.Rounded.RestartAlt, contentDescription = "Standartga qaytarish")
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = Color.Transparent,
                ),
                scrollBehavior = scroll,
            )
        },
    ) { pad ->
        Box(Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = pad.calculateTopPadding())
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(start = side, end = side, top = 4.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                content = content,
            )
            // Tugmali navigatsiyada ham ishlashi uchun: chap chetdan o'ngga surish = orqaga
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .fillMaxHeight()
                    .width(20.dp)
                    .pointerInput(Unit) {
                        var total = 0f
                        detectHorizontalDragGestures(
                            onDragStart = { total = 0f },
                            onDragCancel = { total = 0f },
                            onDragEnd = { if (total > 120f) onBack() },
                            onHorizontalDrag = { _, delta -> total += delta },
                        )
                    },
            )
        }
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun SectionLabel(text: String) {
    val focused = SettingsFocus.section == text
    val bring = remember { androidx.compose.foundation.relocation.BringIntoViewRequester() }
    val bg by androidx.compose.animation.animateColorAsState(
        if (focused) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        animationSpec = androidx.compose.animation.core.tween(400),
        label = "focusBg",
    )
    // Qidiruvdan kelganda: bo'limni ko'rinadigan joyga keltirib, qisqa vaqt ajratib ko'rsatadi
    LaunchedEffect(focused) {
        if (focused) {
            kotlinx.coroutines.delay(350)
            runCatching { bring.bringIntoView() }
            kotlinx.coroutines.delay(1800)
            if (SettingsFocus.section == text) SettingsFocus.section = null
        }
    }
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = if (focused) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .padding(start = 4.dp, top = 4.dp)
            .bringIntoViewRequester(bring)
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 2.dp),
    )
}

/** Karta ostidagi kichik tushuntirish matni. */
@Composable
internal fun Caption(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 12.dp),
    )
}

@Composable
internal fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = glassCardColors(),
    ) {
        Column(
            modifier = Modifier.clip(RoundedCornerShape(24.dp)).animateContentSize(),
            content = content,
        )
    }
}

/** Qator boshidagi doira ichidagi ikonka: barcha sahifalarda bir xil o'lcham. */
@Composable
private fun RowIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            icon,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

/** Bitta variantni tanlash qatori (radio). */
@Composable
private fun ChoiceRow(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.material3.RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
internal fun RowDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 72.dp, end = 16.dp),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
    )
}

/** Bosiladigan qator: ikonka, sarlavha, izoh va o'ngda (odatda ›) belgi. */
@Composable
private fun ActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String?,
    onClick: () -> Unit,
    trailing: (@Composable () -> Unit)? = {
        Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
    },
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RowIcon(icon)
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            if (subtitle != null) {
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        if (trailing != null) {
            Spacer(Modifier.width(12.dp))
            trailing()
        }
    }
}

@Composable
private fun LabeledRow(label: String, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        content()
    }
}

@Composable
private fun SwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit,
    icon: ImageVector? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .toggleable(value = checked, role = Role.Switch, onValueChange = onChange)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            RowIcon(icon)
            Spacer(Modifier.width(16.dp))
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        Switch(checked = checked, onCheckedChange = null)
    }
}

@Composable
private fun ClickableRow(title: String, value: String, hint: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        Text(
            hint,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun InfoRow(title: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge)
        Text(
            value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}


// ======================= Cookies =======================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CookiesScreen(vm: SettingsViewModel, onOpenLogin: (String) -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    var refresh by remember { mutableStateOf(0) }
    LifecycleResumeEffect(Unit) {
        refresh++
        onPauseOrDispose { }
    }
    val count = remember(refresh) { CookieStore.count() }
    val domains = remember(refresh) { CookieStore.domains() }
    var custom by remember { mutableStateOf("") }
    var confirmClear by remember { mutableStateOf(false) }

    SettingsPage(title = "Cookies", onBack = onBack) {
        Text(
            "Ba'zi saytlar (masalan Instagram) akkauntsiz video bermaydi. Saytga shu yerda kirsangiz, " +
                "ilova sizning nomingizdan yuklaydi. Parol saqlanmaydi, faqat kirish belgisi (cookie).",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
        SettingsCard {
            SwitchRow(
                title = "Avtomatik boshqarish",
                subtitle = "Instagram kabi saytlar uchun kirish belgilari (cookie) avtomatik olinadi va yangilab turiladi",
                checked = settings.autoCookies,
                onChange = vm::setAutoCookies,
            )
        }
        SettingsCard {
            InfoRow(
                "Saqlangan cookie",
                if (count == 0) "Hozircha yo'q" else "$count ta · ${domains.joinToString(", ")}",
            )
        }

        SectionLabel("Saytga kirish")
        SettingsCard {
            FlowRow(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                CookieStore.quickSites.forEach { site ->
                    FilterChip(selected = false, onClick = { onOpenLogin(site.url) }, label = { Text(site.name) })
                }
            }
            androidx.compose.material3.OutlinedTextField(
                value = custom,
                onValueChange = { custom = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                singleLine = true,
                label = { Text("Boshqa sayt manzili") },
                placeholder = { Text("example.com") },
            )
            FilledTonalButton(
                onClick = {
                    val t = custom.trim()
                    if (t.isNotEmpty()) onOpenLogin(if (t.startsWith("http")) t else "https://$t")
                },
                modifier = Modifier.padding(16.dp),
            ) { Text("Ochish") }
        }

        SectionLabel("Fayldan import")
        SettingsCard {
            val context = LocalContext.current
            val scope = androidx.compose.runtime.rememberCoroutineScope()
            var importMsg by remember { mutableStateOf<String?>(null) }
            var importing by remember { mutableStateOf(false) }
            val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
                if (uri != null) {
                    importing = true
                    scope.launch {
                        importMsg = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                            CookieStore.importFrom(context, uri)
                        }
                        importing = false
                        refresh++
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Brauzer kengaytmasidan (masalan «Get cookies.txt») saqlangan cookies.txt faylini tanlang. " +
                        "Mavjud cookie'lar o'chmaydi, yangilari qo'shiladi.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FilledTonalButton(
                    onClick = { pick.launch(arrayOf("*/*")) },
                    enabled = !importing,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                ) { Text(if (importing) "O'qilmoqda…" else "cookies.txt tanlash") }
                importMsg?.let {
                    Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        Caption("Cookie fayli akkauntingizga kirish imkonini beradi: uni hech kimga bermang. Ilova uni faqat shu telefonda, o'z yopiq xotirasida saqlaydi va faqat mos saytlar uchun ishlatadi.")

        if (count > 0) {
            SettingsCard {
                TextButton(
                    onClick = { confirmClear = true },
                    modifier = Modifier.padding(horizontal = 8.dp),
                ) { Text("Barcha cookie'larni tozalash", color = MaterialTheme.colorScheme.error) }
            }
        }
    }

    if (confirmClear) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Cookie'larni tozalash") },
            text = { Text("Barcha saytlardan chiqiladi. Kerak bo'lsa, qayta kirasiz.") },
            confirmButton = {
                TextButton(onClick = {
                    CookieStore.clear()
                    refresh++
                    confirmClear = false
                }) { Text("Tozalash", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Bekor qilish") } },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginWebScreen(startUrl: String, onDone: () -> Unit) {
    var failed by remember { mutableStateOf(false) }
    val webRef = remember { arrayOfNulls<android.webkit.WebView>(1) }
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text(Uri.parse(startUrl).host.orEmpty()) },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Orqaga")
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val current = webRef[0]?.url ?: startUrl
                        if (CookieStore.saveFromWebView(current)) onDone() else failed = true
                    }) { Text("Tayyor") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
            )
        },
    ) { pad ->
        Column(Modifier.padding(pad).fillMaxSize()) {
            if (failed) {
                Text(
                    "Hali kirilmagan ko'rinadi. Avval saytga kiring, so'ng \"Tayyor\" ni bosing.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(16.dp, 4.dp),
                )
            }
            androidx.compose.ui.viewinterop.AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    android.webkit.WebView(ctx).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        val cm = android.webkit.CookieManager.getInstance()
                        cm.setAcceptCookie(true)
                        cm.setAcceptThirdPartyCookies(this, true)
                        webViewClient = android.webkit.WebViewClient()
                        webRef[0] = this
                        loadUrl(startUrl)
                    }
                },
                onRelease = { webRef[0] = null; it.destroy() },
            )
        }
    }
}

// ======================= Maxfiylik =======================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PrivacyScreen(vm: SettingsViewModel, onOpenCookies: () -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    SettingsPage(title = "Maxfiylik", onBack = onBack) {
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.VisibilityOff,
                title = "Inkognito",
                subtitle = "Yuklashlar tarixga saqlanmaydi",
                checked = settings.incognito,
                onChange = vm::setIncognito,
            )
        }

        SectionLabel("Qulf")
        val lockContext = LocalContext.current
        val lockAvailable = remember { AppLock.available(lockContext) }
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Lock,
                title = "Yuklashlarni qulflash",
                subtitle = if (lockAvailable) {
                    "Video va Musiqa yuklashlari sahifasi barmoq izi yoki ekran qulfi bilan ochiladi"
                } else {
                    "Telefonda ekran qulfi (PIN, grafik kalit yoki barmoq izi) o'rnatilmagan"
                },
                checked = settings.lockDownloads && lockAvailable,
                onChange = { on ->
                    if (!lockAvailable) return@SwitchRow
                    // Yoqishdan oldin tasdiqlanadi, shunda o'zingiz qulfdan chiqib qolmaysiz
                    AppLock.authenticate(lockContext, if (on) "Qulfni yoqish" else "Qulfni o'chirish") {
                        vm.setLockDownloads(on)
                        if (on) AppLock.unlock()
                    }
                },
            )
        }
        Caption("Ilova fonga ketsa, qulf qayta yopiladi. Bosh ekrandagi faol yuklashlar ro'yxati qulflanmaydi.")

        SectionLabel("Tarix")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.History)
                    Spacer(Modifier.width(16.dp))
                    Text("Yuklashlar tarixini saqlash", style = MaterialTheme.typography.bodyLarge)
                }
                val options = uz.vohid.uploatv.data.Retention.entries
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    options.forEachIndexed { i, r ->
                        SegmentedButton(
                            selected = settings.historyRetention == r,
                            onClick = { vm.setRetention(r) },
                            shape = SegmentedButtonDefaults.itemShape(i, options.size),
                            icon = {},
                        ) { Text(r.label, maxLines = 1) }
                    }
                }
            }
        }
        Caption("Faqat ro'yxatdagi eski yozuvlar o'chadi. Yuklangan videolar telefonda qoladi.")

        SectionLabel("Akkauntlar")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.Public,
                title = "Cookies",
                subtitle = CookieStore.count().let { if (it == 0) "Hozircha yo'q" else "$it ta cookie saqlangan" },
                onClick = onOpenCookies,
            )
        }
        Caption("Login talab qiladigan saytlar (Instagram va boshqalar) uchun kirish")
    }
}

// ======================= Foydalanish qo'llanmasi =======================

private val GUIDE = listOf(
    "1. Yuklash" to "Havolani nusxalang va «Havolani joylash» ni bosing, so'ng «Videoni yuklash». " +
        "Yoki boshqa ilovada «Ulashish» → «Uploat-V».",
    "2. Tezkor yuklash" to "Ulashishda «Tezkor video yuklash» yoki «Tezkor musiqa yuklash» ni tanlasangiz, ilova ochilmasdan fonda MP4 yoki MP3 yuklanadi. «Ilovani ochish» havolani ilovaga qo'yadi.",
    "3. Yuklashlar" to "Pastdagi yuklashlar ikonkasi ro'yxatni ochadi. Bir vaqtda 2 ta video yuklanadi, qolganlari " +
        "navbatda kutadi. Tugaganini chapga surib o'chirasiz.",
    "4. Video ochilmasa" to "Instagram kabi saytlar uchun Maxfiylik → Cookies bo'limida saytga kiring.",
    "5. Xato chiqsa" to "Yuklovchi bo'limida yt-dlp'ni yangilang. Hal bo'lmasa, xatodagi «Nusxalash» ni bosib yuboring.",
)

@Composable
fun GuideScreen(onBack: () -> Unit) {
    SettingsPage(title = "Foydalanish qo'llanmasi", onBack = onBack) {
        SectionLabel("Tez boshlash")
        SettingsCard {
            Row(
                Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                QuickStep(1, Icons.Rounded.ContentCopy, "Havolani nusxalang")
                QuickStep(2, Icons.Rounded.Link, "«Havolani joylash» ni bosing")
                QuickStep(3, Icons.Rounded.CloudDownload, "Yuklashni kuzating")
            }
        }
        SectionLabel("Batafsil")
        GUIDE.forEach { (title, text) ->
            SettingsCard {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}


private fun openExternal(context: android.content.Context, url: String) {
    val i = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url))
        .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
    runCatching { context.startActivity(i) }
        .onFailure { android.widget.Toast.makeText(context, "Ochib bo'lmadi", android.widget.Toast.LENGTH_SHORT).show() }
}

/** GitHub Sponsors sahifasi tayyor bo'lgach shu yerga havola yoziladi (masalan, https://github.com/sponsors/<login>); bo'sh bo'lsa, tugma ko'rinmaydi. */
private const val SPONSORS_URL = ""


@Composable
private fun QuickStep(number: Int, icon: ImageVector, text: String) {
    Column(Modifier.width(96.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            Modifier.size(56.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(28.dp))
        }
        Text("$number", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Text(
            text,
            style = MaterialTheme.typography.bodySmall,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun UpdateCard(
    version: String,
    state: uz.vohid.uploatv.update.ApkInstaller.State,
    onStart: () -> Unit,
    onInstall: (java.io.File) -> Unit,
    onRetry: () -> Unit,
    onOpenPage: () -> Unit,
) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.SystemUpdate, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Yangi versiya mavjud", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Text(
                    "$version · hozir ${BuildConfig.VERSION_NAME}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                )
            }
        }
        when (state) {
            is uz.vohid.uploatv.update.ApkInstaller.State.Downloading -> {
                LinearProgressIndicator(progress = { state.progress }, modifier = Modifier.fillMaxWidth())
                Text("Yuklanmoqda… ${(state.progress * 100).toInt()}%", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            is uz.vohid.uploatv.update.ApkInstaller.State.Ready -> {
                FilledTonalButton(onClick = { onInstall(state.file) }, modifier = Modifier.fillMaxWidth()) { Text("O'rnatish") }
                Text(
                    "Agar so'ralsa, «Noma'lum manbalardan o'rnatish» ruxsatini bering va ortga qaytib, yana «O'rnatish» ni bosing",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                )
            }
            is uz.vohid.uploatv.update.ApkInstaller.State.Failed -> {
                Text(state.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalButton(onClick = onRetry) { Text("Qayta urinish") }
                    androidx.compose.material3.TextButton(onClick = onOpenPage) { Text("Sahifada ochish") }
                }
            }
            uz.vohid.uploatv.update.ApkInstaller.State.Idle -> {
                FilledTonalButton(onClick = onStart, modifier = Modifier.fillMaxWidth()) { Text("Yuklab olish va o'rnatish") }
                androidx.compose.material3.TextButton(onClick = onOpenPage) { Text("Nima yangi (GitHub)") }
            }
        }
    }
}

@Composable
private fun FeedbackDialog(onDismiss: () -> Unit, onSend: (Int, String) -> Unit) {
    var stars by remember { mutableStateOf(0) }
    var text by remember { mutableStateOf("") }
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Fikr bildirish") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Ilova sizga yoqdimi?", style = MaterialTheme.typography.bodyMedium)
                Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                    (1..5).forEach { i ->
                        IconButton(onClick = { stars = i }) {
                            Icon(
                                if (i <= stars) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                                contentDescription = "$i yulduz",
                                tint = if (i <= stars) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                modifier = Modifier.size(32.dp),
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it.take(500) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Izoh (ixtiyoriy)") },
                    minLines = 2,
                    maxLines = 5,
                )
                Text(
                    "Yuborish: fikr nusxalanadi va @mmvohidbot chati ochiladi, «Yopishtirish» ni bosing",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = { onSend(stars, text) }, enabled = stars > 0) { Text("Yuborish") }
        },
        dismissButton = { androidx.compose.material3.TextButton(onClick = onDismiss) { Text("Bekor qilish") } },
    )
}

private val FAQ_ITEMS = listOf(
    "Nega video yuklanmadi?" to "Avval internetni va havola ochiq ekanini tekshiring. Keyin Sozlamalar › Yuklovchi bo'limida yt-dlp'ni yangilang: saytlar tez-tez o'zgaradi. Instagram kabi yoki yosh cheklovi bor videolar uchun Maxfiylik › Cookies orqali saytga kiring. Hal bo'lmasa, Ilova haqida › Yordam va aloqa › Xato jurnali orqali yuboring.",
    "Qaysi sifatni tanlash kerak?" to "«Eng yaxshi» eng yuqori sifatni oladi, lekin fayl katta bo'ladi. Telefon uchun odatda 1080p yetarli. Mobil internetda trafikni tejash uchun 480p yoki 360p tanlang.",
    "MP3 muqovasi qayerda?" to "Sozlamalar › Yuklash › Musiqa bo'limida «Muqova rasmi» yoqilgan bo'lsa, rasm MP3 fayliga joylanadi. Ilovaning musiqa pleerida u ko'rinadi; ba'zi boshqa pleerlar muqovani ko'rsatmasligi mumkin.",
    "Yuklangan fayllar qayerda?" to "Videolar Download/Uploat-V papkasida, musiqa Download/Uploat-V/Musiqa papkasida. Sozlamalar › Yuklash bo'limida papkani o'zingiz tanlashingiz mumkin.",
    "Playlistni qayta yuklasam nima bo'ladi?" to "«Yuklanganlarini o'tkazib yuborish» yoqilgan bo'lsa (odatda yoqiq), faqat yangi videolar yuklanadi. Bu inkognito rejimida ishlamaydi.",
    "Videoning faqat bir qismini qanday yuklayman?" to "Havolani tekshirgach, «Faqat bir qismini yuklash» ni yoqing va boshlanish hamda tugash vaqtini 1:20 ko'rinishida yozing. Kesish joyi bir necha soniyaga farq qilishi mumkin; aniqroq kesish Sozlamalar › Yuklash › Video bo'limida yoqiladi (sekinroq).",
    "Yuklash fonda to'xtab qoladi" to "Telefon ilovani fonda cheklashi mumkin. Sozlamalar › Muammolarni tekshirish bo'limida «Batareya cheklovisiz ishlash» ni ruxsat bering va bildirishnomalarni yoqing.",
    "Yuklashlarimni qanday yashiraman?" to "Maxfiylik bo'limida «Inkognito» tarix saqlamaydi, «Yuklashlarni qulflash» esa Yuklashlar sahifasini barmoq izi yoki ekran qulfi bilan yopadi.",
)

@Composable
fun FaqScreen(onBack: () -> Unit) {
    SettingsPage(title = "Ko'p so'raladigan savollar", onBack = onBack) {
        FAQ_ITEMS.forEach { (q, a) ->
            var open by remember { mutableStateOf(false) }
            SettingsCard {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clickable(role = Role.Button) { open = !open }
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(q, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                        Icon(
                            if (open) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (open) "Yopish" else "Ochish",
                            tint = MaterialTheme.colorScheme.outline,
                        )
                    }
                    if (open) {
                        Text(a, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}


/** «O'z shablonim» maydoni: tez qo'shish chiplari, tekshiruv va oldindan ko'rish. */
@Composable
private fun CustomNameEditor(saved: String, onSave: (String) -> Unit) {
    var text by remember { mutableStateOf(saved) }
    LaunchedEffect(saved) { text = saved }
    val check = remember(text) { uz.vohid.uploatv.download.FileNameBuilder.check(text) }
    val preview = remember(text) { uz.vohid.uploatv.download.FileNameBuilder.preview(text) }
    val max = uz.vohid.uploatv.download.FileNameBuilder.MAX_LENGTH
    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it.take(max) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text("Shablon") },
            placeholder = { Text("{uploader} - {title}") },
            isError = check is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad,
            supportingText = {
                Text(
                    when (check) {
                        is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad -> check.reason
                        else -> "Ko'rinishi: ${preview.orEmpty()}"
                    },
                )
            },
        )
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            uz.vohid.uploatv.download.FileNameBuilder.tokens.forEach { t ->
                androidx.compose.material3.AssistChip(
                    onClick = { text = (text + "{${t.key}}").take(max) },
                    label = { Text(t.label) },
                )
            }
        }
        FilledTonalButton(
            onClick = { onSave(text) },
            enabled = check is uz.vohid.uploatv.download.FileNameBuilder.Check.Ok && text.trim() != saved,
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
        ) { Text("Saqlash") }
    }
}
