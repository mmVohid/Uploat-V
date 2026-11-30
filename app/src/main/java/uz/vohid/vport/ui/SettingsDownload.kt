package uz.vohid.vport.ui

import androidx.compose.ui.res.stringResource
import uz.vohid.vport.R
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
import uz.vohid.vport.download.CookieStore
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
import uz.vohid.vport.data.changedPages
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
import uz.vohid.vport.BuildConfig
import uz.vohid.vport.data.Quality
import uz.vohid.vport.data.ThemeMode
import uz.vohid.vport.download.DEFAULT_FOLDER
import uz.vohid.vport.download.describeTree
import uz.vohid.vport.download.formatBytes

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
                    Text(stringResource(R.string.settings_download_standart_video_sifati), style = MaterialTheme.typography.bodyLarge)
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

        CollapsibleSection("Qismni yuklash", summary = if (settings.preciseCut) "Aniq" else "Tez", startExpanded = false) {
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.ContentCut,
                title = "Aniq kesish",
                subtitle = if (settings.preciseCut) {
                    "Qism aniq kesiladi, lekin ancha sekin bo'ladi"
                } else {
                    "Tez, lekin boshlanish va tugash joyi bir necha soniyaga farq qilishi mumkin"
                },
                checked = settings.preciseCut,
                onChange = vm::setPreciseCut,
            )
        }
        }
        }
        if (page == "network") {
        SectionLabel("Tarmoq")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val modes = uz.vohid.vport.data.NetworkMode.entries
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
                                    uz.vohid.vport.data.NetworkMode.ANY -> "Hammasi"
                                    uz.vohid.vport.data.NetworkMode.WIFI -> "Wi‑Fi"
                                    uz.vohid.vport.data.NetworkMode.MOBILE -> "Mobil"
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

        CollapsibleSection("Tezlik", summary = settings.speedLimit.label, startExpanded = false) {
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.Layers)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(stringResource(R.string.settings_download_bir_vaqtda_yuklashlar), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            stringResource(R.string.settings_download_qolganlari_navbatda_kutadi),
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
                        Text(stringResource(R.string.settings_download_tezlik_chegarasi), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            stringResource(R.string.settings_download_har_bir_yuklash_uchun_alohida),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    uz.vohid.vport.data.SpeedLimit.entries.forEach { l ->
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
                        Text(stringResource(R.string.settings_download_tezlashtirish), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            stringResource(R.string.settings_download_video_bir_necha_bolakda_bir_vaqtda_t),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    uz.vohid.vport.data.FRAGMENT_OPTIONS.forEachIndexed { i, n ->
                        SegmentedButton(
                            selected = settings.fragmentThreads == n,
                            onClick = { vm.setFragmentThreads(n) },
                            shape = SegmentedButtonDefaults.itemShape(i, uz.vohid.vport.data.FRAGMENT_OPTIONS.size),
                            icon = {},
                        ) { Text(if (n == 4) "4 (tavsiya)" else "$n", maxLines = 1) }
                    }
                }
            }
        }
        }
        Caption("Tez internetda katta videolar tezroq tushadi. Juda ko'p qilsangiz, sayt vaqtincha to'sib qo'yishi mumkin. Xato chiqsa, 4 ga qaytaring")
        }
        if (page == "links") {
        SectionLabel("Ko'p havola")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val bulkModes = uz.vohid.vport.data.BulkMode.entries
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

        CollapsibleSection("Playlist", startExpanded = false) {
        SettingsCard {
            val appContext = LocalContext.current.applicationContext
            var archived by remember { mutableStateOf(uz.vohid.vport.download.PlaylistArchive.count(appContext)) }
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
                title = "Yuklangan videolar ro'yxatini tozalash",
                subtitle = if (archived == 0) "Hozircha bo'sh" else "$archived ta video ro'yxatda",
                onClick = { if (archived > 0) confirmClear = true },
                trailing = null,
            )
            if (confirmClear) {
                androidx.compose.material3.AlertDialog(
                    onDismissRequest = { confirmClear = false },
                    title = { Text(stringResource(R.string.settings_download_royxat_tozalansinmi)) },
                    text = { Text(stringResource(R.string.settings_download_playlistlar_keyingi_yuklashda_hamma)) },
                    confirmButton = {
                        TextButton(onClick = {
                            uz.vohid.vport.download.PlaylistArchive.clear(appContext)
                            archived = 0
                            confirmClear = false
                        }) { Text(stringResource(R.string.common_tozalash)) }
                    },
                    dismissButton = { TextButton(onClick = { confirmClear = false }) { Text(stringResource(R.string.common_bekor_qilish)) } },
                )
            }
        }
        }
        Caption("Playlistdagi videolar qaysi havola orqali kelganidan qat'i nazar, bir marta yuklangani yodda qoladi. Inkognito rejimida yodlanmaydi")

        CollapsibleSection("Fayl nomi", summary = settings.fileNameTemplate.label, startExpanded = false) {
        SettingsCard {
            uz.vohid.vport.data.FileNameTemplate.entries.forEachIndexed { i, t ->
                if (i > 0) RowDivider()
                ChoiceRow(
                    title = t.label,
                    subtitle = t.example,
                    selected = settings.fileNameTemplate == t,
                    onClick = { vm.setFileNameTemplate(t) },
                )
            }
            if (settings.fileNameTemplate == uz.vohid.vport.data.FileNameTemplate.CUSTOM) {
                RowDivider()
                CustomNameEditor(settings.customFileName, vm::setCustomFileName)
            }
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

        CollapsibleSection("Tugash signali", summary = settings.doneVibration.label, startExpanded = false) {
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val modes = uz.vohid.vport.data.DoneVibration.entries
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    modes.forEachIndexed { i, mode ->
                        SegmentedButton(
                            selected = settings.doneVibration == mode,
                            onClick = {
                                vm.setDoneVibration(mode)
                                uz.vohid.vport.download.VibrationPlayer.play(context, mode)
                            },
                            shape = SegmentedButtonDefaults.itemShape(i, modes.size),
                            icon = {},
                        ) { Text(mode.label, maxLines = 1) }
                    }
                }
            }
        }
        }
        Caption("Hamma yuklashlar tugaganda telefon tebranadi. Tanlaganingizda namuna tebranadi")

        CollapsibleSection("Xotira", startExpanded = false) {
        SettingsCard {
            val storage by vm.storage.collectAsStateWithLifecycle()
            LaunchedEffect(Unit) { vm.refreshStorage() }
            InfoRow("Video fayllar", storage.video?.let { formatBytes(it) } ?: "Hisoblanmoqda…")
            RowDivider()
            InfoRow("Musiqa fayllari", storage.music?.let { formatBytes(it) } ?: "Hisoblanmoqda…")
        }
        }
        Caption("Faqat tarixda turgan yuklashlar hisoblanadi. Katta fayllarni Yuklashlar sahifasida tanlab o'chirishingiz mumkin")

        CollapsibleSection("Kesh", startExpanded = false) {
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
}

internal fun downloadPageTitle(page: String) = when (page) {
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
        uz.vohid.vport.data.NetworkMode.ANY -> "Hammasi"
        uz.vohid.vport.data.NetworkMode.WIFI -> "Faqat Wi‑Fi"
        uz.vohid.vport.data.NetworkMode.MOBILE -> "Faqat mobil"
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
                    Text(stringResource(R.string.settings_download_mp3_sifati), style = MaterialTheme.typography.bodyLarge)
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    uz.vohid.vport.data.MusicQuality.entries.forEach { q ->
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
        Caption("Tanlanmasa, musiqa umumiy saqlash joyiga tushadi, u ham tanlanmagan bo'lsa Download/V-Port/Musiqa papkasiga")
    }
}

// ======================= Ilova haqida =======================

/** «O'z shablonim» maydoni: tez qo'shish chiplari, tekshiruv va oldindan ko'rish. */
@Composable
internal fun CustomNameEditor(saved: String, onSave: (String) -> Unit) {
    var text by remember { mutableStateOf(saved) }
    LaunchedEffect(saved) { text = saved }
    val check = remember(text) { uz.vohid.vport.download.FileNameBuilder.check(text) }
    val preview = remember(text) { uz.vohid.vport.download.FileNameBuilder.preview(text) }
    val max = uz.vohid.vport.download.FileNameBuilder.MAX_LENGTH
    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it.take(max) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text(stringResource(R.string.settings_download_shablon)) },
            placeholder = { Text(stringResource(R.string.settings_download_uploader_title)) },
            isError = check is uz.vohid.vport.download.FileNameBuilder.Check.Bad,
            supportingText = {
                Text(
                    when (check) {
                        is uz.vohid.vport.download.FileNameBuilder.Check.Bad -> check.reason
                        else -> "Ko'rinishi: ${preview.orEmpty()}"
                    },
                )
            },
        )
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            uz.vohid.vport.download.FileNameBuilder.tokens.forEach { t ->
                androidx.compose.material3.AssistChip(
                    onClick = { text = (text + "{${t.key}}").take(max) },
                    label = { Text(t.label) },
                )
            }
        }
        FilledTonalButton(
            onClick = { onSave(text) },
            enabled = check is uz.vohid.vport.download.FileNameBuilder.Check.Ok && text.trim() != saved,
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
        ) { Text(stringResource(R.string.common_saqlash)) }
    }
}
