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

/** Xato yuborishda va "Versiya haqida" oynasida ko'rinadigan qurilma ma'lumoti. */
internal fun deviceInfo(engineVersion: String?): String = buildString {
    appendLine("Uploat-V ${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE})")
    appendLine("Android ${android.os.Build.VERSION.RELEASE} (SDK ${android.os.Build.VERSION.SDK_INT})")
    appendLine("Qurilma: ${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}")
    appendLine("Arxitektura: ${android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "?"}")
    append("yt-dlp: ${engineVersion ?: "noma'lum"}")
}

internal fun copyErrorLog(context: android.content.Context, engineVersion: String?) {
    val log = uz.vohid.uploatv.download.ErrorLog.read().ifBlank { "Xatolar yo'q" }
    context.getSystemService(android.content.ClipboardManager::class.java)
        .setPrimaryClip(android.content.ClipData.newPlainText("Uploat-V jurnal", deviceInfo(engineVersion) + "\n\n" + log))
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
internal data class OssItem(val name: String, val license: String, val url: String)

internal val OSS_ITEMS = listOf(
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
internal fun OpenInNewIcon() {
    Icon(
        Icons.AutoMirrored.Rounded.OpenInNew,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
        tint = MaterialTheme.colorScheme.outline,
    )
}

internal const val REPO_URL = "https://github.com/mmVohid/Uploat-V"

internal fun openUrl(context: android.content.Context, url: String) {
    runCatching {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }.onFailure {
        android.widget.Toast.makeText(context, "Brauzer topilmadi", android.widget.Toast.LENGTH_SHORT).show()
    }
}

// ======================= Umumiy qismlar =======================

internal val GUIDE = listOf(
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

internal fun openExternal(context: android.content.Context, url: String) {
    val i = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url))
        .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
    runCatching { context.startActivity(i) }
        .onFailure { android.widget.Toast.makeText(context, "Ochib bo'lmadi", android.widget.Toast.LENGTH_SHORT).show() }
}

/** GitHub Sponsors sahifasi tayyor bo'lgach shu yerga havola yoziladi (masalan, https://github.com/sponsors/<login>); bo'sh bo'lsa, tugma ko'rinmaydi. */
internal const val SPONSORS_URL = ""

@Composable
internal fun QuickStep(number: Int, icon: ImageVector, text: String) {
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
internal fun UpdateCard(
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
internal fun FeedbackDialog(onDismiss: () -> Unit, onSend: (Int, String) -> Unit) {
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

internal val FAQ_ITEMS = listOf(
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
