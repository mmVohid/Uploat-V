package uz.vohid.vport.ui

import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import uz.vohid.vport.BuildConfig
import uz.vohid.vport.R

/** Xato yuborishda va "Versiya haqida" oynasida ko'rinadigan qurilma ma'lumoti. */
internal fun deviceInfo(engineVersion: String?): String = buildString {
    appendLine("V-Port ${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE})")
    appendLine("Android ${android.os.Build.VERSION.RELEASE} (SDK ${android.os.Build.VERSION.SDK_INT})")
    appendLine("Qurilma: ${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}")
    appendLine("Arxitektura: ${android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "?"}")
    append("yt-dlp: ${engineVersion ?: "noma'lum"}")
}

internal fun copyErrorLog(context: android.content.Context, engineVersion: String?) {
    val log = uz.vohid.vport.download.ErrorLog.read().ifBlank { "Xatolar yo'q" }
    context.getSystemService(android.content.ClipboardManager::class.java)
        .setPrimaryClip(android.content.ClipData.newPlainText("V-Port jurnal", deviceInfo(engineVersion) + "\n\n" + log))
}

@Composable
fun AboutScreen(vm: SettingsViewModel, onOpenLicenses: () -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val engine by vm.engine.collectAsStateWithLifecycle()
    val downloads by uz.vohid.vport.download.DownloadManager.items.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var showNews by remember { mutableStateOf(false) }
    var showVersion by remember { mutableStateOf(false) }
    val install by uz.vohid.vport.update.ApkInstaller.state.collectAsStateWithLifecycle()
    // Yuklab bo'lingach o'rnatish oynasi o'zi ochiladi
    LaunchedEffect(install) {
        val s = install
        if (s is uz.vohid.vport.update.ApkInstaller.State.Ready) {
            uz.vohid.vport.update.ApkInstaller.install(context, s.file)
        }
    }
    if (showNews) {
        WhatsNewSheet(onSeen = vm::markNewsSeen, onDismiss = { showNews = false })
    }
    val hasNews = settings.loaded && settings.changelogSeen != Changelog.LATEST_ID
    val doneItems = remember(downloads) { downloads.filter { it.status == uz.vohid.vport.download.Status.DONE && it.savedUri != null } }
    val musicCount = doneItems.count { it.format == uz.vohid.vport.data.MediaFormat.MP3 }
    val videoCount = doneItems.size - musicCount

    if (showVersion) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showVersion = false },
            title = { Text(stringResource(R.string.settings_about_versiya_haqida)) },
            text = { Text(deviceInfo(engine.version), style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = {
                    context.getSystemService(android.content.ClipboardManager::class.java)
                        .setPrimaryClip(android.content.ClipData.newPlainText("V-Port versiya", deviceInfo(engine.version)))
                    android.widget.Toast.makeText(context, context.getString(R.string.settings_about_nusxalandi), android.widget.Toast.LENGTH_SHORT).show()
                    showVersion = false
                }) { Text(stringResource(R.string.common_nusxalash)) }
            },
            dismissButton = { androidx.compose.material3.TextButton(onClick = { showVersion = false }) { Text(stringResource(R.string.common_yopish)) } }
        )
    }
    SettingsPage(title = stringResource(R.string.common_ilova_haqida), onBack = onBack) {
        // Tepa karta: bosilsa versiya tafsiloti ochiladi
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f))
                .clickable(role = Role.Button) { showVersion = true }
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            androidx.compose.foundation.Image(
                bitmap = androidx.compose.ui.graphics.ImageBitmap.imageResource(uz.vohid.vport.R.drawable.vohid_logo),
                contentDescription = stringResource(R.string.settings_about_vohid_logosi),
                modifier = Modifier.size(96.dp),
                filterQuality = androidx.compose.ui.graphics.FilterQuality.None
            )
            Text(stringResource(R.string.common_v_port), style = MaterialTheme.typography.headlineMedium, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            Text(
                stringResource(R.string.settings_about_video_va_musiqa_yuklovchi),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                "Versiya ${BuildConfig.VERSION_NAME} · tafsilot",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }

        val latest = settings.latestVersion
        if (latest != null && uz.vohid.vport.update.UpdateChecker.isNewer(latest, BuildConfig.VERSION_NAME)) {
            UpdateCard(
                version = latest,
                state = install,
                onStart = { uz.vohid.vport.update.ApkInstaller.start(context) },
                onInstall = { f -> uz.vohid.vport.update.ApkInstaller.install(context, f) },
                onRetry = {
                    uz.vohid.vport.update.ApkInstaller.reset()
                    uz.vohid.vport.update.ApkInstaller.start(context)
                },
                onOpenPage = { openUrl(context, "$REPO_URL/releases/latest") }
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
                title = stringResource(R.string.whats_new_yangiliklar),
                subtitle = if (hasNews) "Yangi xabar bor" else "Ilovada nimalar o'zgardi",
                onClick = { showNews = true }
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Refresh,
                title = stringResource(R.string.settings_about_yangilanishni_tekshirish),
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
                }
            )
            RowDivider()
            SwitchRow(
                icon = Icons.Rounded.Notifications,
                title = stringResource(R.string.settings_about_yangi_versiya_haqida_xabar),
                subtitle = stringResource(R.string.settings_about_reliz_chiqqanda_bosh_sahifada_bildir),
                checked = settings.updateCheck,
                onChange = vm::setUpdateCheck
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.SystemUpdate,
                title = stringResource(R.string.settings_about_eng_songgi_versiya),
                subtitle = stringResource(R.string.settings_about_yangi_apkni_yuklab_olish_sahifasi),
                onClick = { openUrl(context, "$REPO_URL/releases/latest") },
                trailing = { OpenInNewIcon() }
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.History,
                title = stringResource(R.string.settings_about_ozgarishlar_va_versiyalar),
                subtitle = stringResource(R.string.settings_about_har_bir_versiyada_nima_yangilangani),
                onClick = { openUrl(context, "$REPO_URL/releases") },
                trailing = { OpenInNewIcon() }
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Campaign,
                title = stringResource(R.string.settings_about_telegram_kanal),
                subtitle = stringResource(R.string.settings_about_yangiliklar_va_yangilanishlar_eloni),
                onClick = { openExternal(context, "https://t.me/Vohidbrend") },
                trailing = null
            )
        }

        SectionLabel("Loyihani qo'llab-quvvatlash")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.Star,
                title = stringResource(R.string.settings_about_githubda_yulduzcha_qoyish),
                subtitle = stringResource(R.string.settings_about_loyiha_koproq_odamga_korinishiga_yor),
                onClick = { openExternal(context, REPO_URL) },
                trailing = null
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Share,
                title = stringResource(R.string.settings_about_ilovani_ulashish),
                subtitle = stringResource(R.string.settings_about_dostlaringizga_havolani_yuboring),
                onClick = {
                    val send = android.content.Intent(android.content.Intent.ACTION_SEND)
                        .setType("text/plain")
                        .putExtra(android.content.Intent.EXTRA_TEXT, "V-Port: video va musiqa yuklovchi\n$REPO_URL/releases/latest")
                    runCatching { context.startActivity(android.content.Intent.createChooser(send, "Ulashish")) }
                },
                trailing = null
            )
            if (SPONSORS_URL.isNotBlank()) {
                RowDivider()
                ActionRow(
                    icon = Icons.Rounded.Favorite,
                    title = stringResource(R.string.settings_about_moliyaviy_yordam),
                    subtitle = stringResource(R.string.settings_about_github_sponsors_orqali_ixtiyoriy),
                    onClick = { openExternal(context, SPONSORS_URL) },
                    trailing = null
                )
            }
        }
        Caption("Ilova bepul va reklamasiz. Yordam ixtiyoriy: ulashish va yulduzcha ham katta hissa.")

        SectionLabel("Muallif")
        SettingsCard {
            ActionRow(
                icon = Icons.Rounded.Info,
                title = stringResource(R.string.settings_about_vohid),
                subtitle = stringResource(R.string.settings_about_backend_va_android_dasturchi_github),
                onClick = { openExternal(context, "https://github.com/mmVohid") },
                trailing = { OpenInNewIcon() }
            )
            RowDivider()
            ActionRow(
                icon = Icons.Rounded.Code,
                title = stringResource(R.string.settings_about_ochiq_manba_litsenziyalari),
                subtitle = stringResource(R.string.settings_about_yt_dlp_ffmpeg_media3_va_boshqa_kutub),
                onClick = onOpenLicenses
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
    OssItem("Kotlin va Coroutines", "Apache-2.0", "https://kotlinlang.org")
)

@Composable
fun LicensesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    SettingsPage(title = stringResource(R.string.settings_about_litsenziyalar), onBack = onBack) {
        SettingsCard {
            OSS_ITEMS.forEachIndexed { i, item ->
                if (i > 0) RowDivider()
                ActionRow(
                    icon = Icons.Rounded.Code,
                    title = item.name,
                    subtitle = item.license,
                    onClick = { openUrl(context, item.url) },
                    trailing = { OpenInNewIcon() }
                )
            }
        }
        Caption("V-Port shu loyihalar asosida ishlaydi. To'liq litsenziya matnlari har bir loyihaning sahifasida.")
    }
}

@Composable
internal fun OpenInNewIcon() {
    Icon(
        Icons.AutoMirrored.Rounded.OpenInNew,
        contentDescription = null,
        modifier = Modifier.size(20.dp),
        tint = MaterialTheme.colorScheme.outline
    )
}

internal const val REPO_URL = "https://github.com/mmVohid/V-Port"

internal fun openUrl(context: android.content.Context, url: String) {
    runCatching {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }.onFailure {
        android.widget.Toast.makeText(context, context.getString(R.string.common_brauzer_topilmadi), android.widget.Toast.LENGTH_SHORT).show()
    }
}

// ======================= Umumiy qismlar =======================

internal val GUIDE = listOf(
    "1. Yuklash" to "Havolani nusxalang va «Havolani joylash» ni bosing, so'ng «Videoni yuklash». " +
        "Yoki boshqa ilovada «Ulashish» → «V-Port».",
    "2. Tezkor yuklash" to "Ulashishda «Tezkor video yuklash» yoki «Tezkor musiqa yuklash» ni tanlasangiz, ilova ochilmasdan fonda MP4 yoki MP3 yuklanadi. «Ilovani ochish» havolani ilovaga qo'yadi.",
    "3. Yuklashlar" to "Pastdagi yuklashlar ikonkasi ro'yxatni ochadi. Bir vaqtda 2 ta video yuklanadi, qolganlari " +
        "navbatda kutadi. Tugaganini chapga surib o'chirasiz.",
    "4. Video ochilmasa" to "Instagram kabi saytlar uchun Maxfiylik → Cookies bo'limida saytga kiring.",
    "5. Xato chiqsa" to "Yuklovchi bo'limida yt-dlp'ni yangilang. Hal bo'lmasa, xatodagi «Nusxalash» ni bosib yuboring."
)

@Composable
fun GuideScreen(onBack: () -> Unit) {
    SettingsPage(title = stringResource(R.string.common_foydalanish_qollanmasi), onBack = onBack) {
        SectionLabel("Tez boshlash")
        SettingsCard {
            Row(
                Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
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
                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
        .onFailure { android.widget.Toast.makeText(context, context.getString(R.string.settings_about_ochib_bolmadi), android.widget.Toast.LENGTH_SHORT).show() }
}

/** GitHub Sponsors sahifasi tayyor bo'lgach shu yerga havola yoziladi (masalan, https://github.com/sponsors/<login>); bo'sh bo'lsa, tugma ko'rinmaydi. */
internal const val SPONSORS_URL = ""

@Composable
internal fun QuickStep(number: Int, icon: ImageVector, text: String) {
    Column(Modifier.width(96.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            Modifier.size(56.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(28.dp))
        }
        Text("$number", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Text(
            text,
            style = MaterialTheme.typography.bodySmall,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
internal fun UpdateCard(
    version: String,
    state: uz.vohid.vport.update.ApkInstaller.State,
    onStart: () -> Unit,
    onInstall: (java.io.File) -> Unit,
    onRetry: () -> Unit,
    onOpenPage: () -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.SystemUpdate, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.settings_about_yangi_versiya_mavjud), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Text(
                    "$version · hozir ${BuildConfig.VERSION_NAME}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
        }
        when (state) {
            is uz.vohid.vport.update.ApkInstaller.State.Downloading -> {
                LinearProgressIndicator(progress = { state.progress }, modifier = Modifier.fillMaxWidth())
                Text("Yuklanmoqda… ${(state.progress * 100).toInt()}%", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            is uz.vohid.vport.update.ApkInstaller.State.Ready -> {
                FilledTonalButton(onClick = { onInstall(state.file) }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.settings_about_ornatish)) }
                Text(
                    stringResource(R.string.settings_about_agar_soralsa_nomalum_manbalardan_orn),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
            is uz.vohid.vport.update.ApkInstaller.State.Failed -> {
                Text(state.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalButton(onClick = onRetry) { Text(stringResource(R.string.common_qayta_urinish)) }
                    androidx.compose.material3.TextButton(onClick = onOpenPage) { Text(stringResource(R.string.settings_about_sahifada_ochish)) }
                }
            }
            uz.vohid.vport.update.ApkInstaller.State.Idle -> {
                FilledTonalButton(onClick = onStart, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.settings_about_yuklab_olish_va_ornatish)) }
                androidx.compose.material3.TextButton(onClick = onOpenPage) { Text(stringResource(R.string.settings_about_nima_yangi_github)) }
            }
        }
    }
}

internal val FAQ_ITEMS = listOf(
    "Nega video yuklanmadi?" to "Avval internetni va havola ochiq ekanini tekshiring. Keyin Sozlamalar › Yuklovchi bo'limida yt-dlp'ni yangilang: saytlar tez-tez o'zgaradi. Instagram kabi yoki yosh cheklovi bor videolar uchun Maxfiylik › Cookies orqali saytga kiring. Hal bo'lmasa, Sozlamalar › Muammolarni tekshirish › Xato jurnali orqali yuboring.",
    "Qaysi sifatni tanlash kerak?" to "«Eng yaxshi» eng yuqori sifatni oladi, lekin fayl katta bo'ladi. Telefon uchun odatda 1080p yetarli. Mobil internetda trafikni tejash uchun 480p yoki 360p tanlang.",
    "MP3 muqovasi qayerda?" to "Sozlamalar › Yuklash › Musiqa bo'limida «Muqova rasmi» yoqilgan bo'lsa, rasm MP3 fayliga joylanadi. Ilovaning musiqa pleerida u ko'rinadi; ba'zi boshqa pleerlar muqovani ko'rsatmasligi mumkin.",
    "Yuklangan fayllar qayerda?" to "Videolar Download/V-Port papkasida, musiqa Download/V-Port/Musiqa papkasida. Sozlamalar › Yuklash bo'limida papkani o'zingiz tanlashingiz mumkin.",
    "Playlistni qayta yuklasam nima bo'ladi?" to "«Yuklanganlarini o'tkazib yuborish» yoqilgan bo'lsa (odatda yoqiq), faqat yangi videolar yuklanadi. Bu inkognito rejimida ishlamaydi.",
    "Videoning faqat bir qismini qanday yuklayman?" to "Havolani tekshirgach, «Faqat bir qismini yuklash» ni yoqing va boshlanish hamda tugash vaqtini 1:20 ko'rinishida yozing. Kesish joyi bir necha soniyaga farq qilishi mumkin; aniqroq kesish Sozlamalar › Yuklash › Video bo'limida yoqiladi (sekinroq).",
    "Yuklash fonda to'xtab qoladi" to "Telefon ilovani fonda cheklashi mumkin. Sozlamalar › Muammolarni tekshirish bo'limida «Batareya cheklovisiz ishlash» ni ruxsat bering va bildirishnomalarni yoqing.",
    "Yuklashlarimni qanday yashiraman?" to "Maxfiylik bo'limida «Inkognito» tarix saqlamaydi, «Yuklashlarni qulflash» esa Yuklashlar sahifasini barmoq izi yoki ekran qulfi bilan yopadi."
)

@Composable
fun FaqScreen(onBack: () -> Unit) {
    SettingsPage(title = stringResource(R.string.common_kop_soraladigan_savollar), onBack = onBack) {
        FAQ_ITEMS.forEach { (q, a) ->
            var open by remember { mutableStateOf(false) }
            SettingsCard {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clickable(role = Role.Button) { open = !open }
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(q, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                        Icon(
                            if (open) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (open) "Yopish" else "Ochish",
                            tint = MaterialTheme.colorScheme.outline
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
