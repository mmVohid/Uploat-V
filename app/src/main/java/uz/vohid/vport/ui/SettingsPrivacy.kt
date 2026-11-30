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
                label = { Text(stringResource(R.string.settings_privacy_boshqa_sayt_manzili)) },
                placeholder = { Text(stringResource(R.string.settings_privacy_example_com)) },
            )
            FilledTonalButton(
                onClick = {
                    val t = custom.trim()
                    if (t.isNotEmpty()) onOpenLogin(if (t.startsWith("http")) t else "https://$t")
                },
                modifier = Modifier.padding(16.dp),
            ) { Text(stringResource(R.string.common_ochish)) }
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
                ) { Text(stringResource(R.string.settings_privacy_barcha_cookielarni_tozalash), color = MaterialTheme.colorScheme.error) }
            }
        }
    }

    if (confirmClear) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text(stringResource(R.string.settings_privacy_cookielarni_tozalash)) },
            text = { Text(stringResource(R.string.settings_privacy_barcha_saytlardan_chiqiladi_kerak_bo)) },
            confirmButton = {
                TextButton(onClick = {
                    CookieStore.clear()
                    refresh++
                    confirmClear = false
                }) { Text(stringResource(R.string.common_tozalash), color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text(stringResource(R.string.common_bekor_qilish)) } },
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
                    }) { Text(stringResource(R.string.settings_privacy_tayyor)) }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
            )
        },
    ) { pad ->
        Column(Modifier.padding(pad).fillMaxSize()) {
            if (failed) {
                Text(
                    stringResource(R.string.settings_privacy_hali_kirilmagan_korinadi_avval_saytg),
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
                    Text(stringResource(R.string.settings_privacy_yuklashlar_tarixini_saqlash), style = MaterialTheme.typography.bodyLarge)
                }
                val options = uz.vohid.vport.data.Retention.entries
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

        SectionLabel("Dastur maxfiyligi")
        SettingsCard {
            InfoRow(Icons.Rounded.Shield, "Hisob va kuzatuv yo'q", "Ilova ro'yxatdan o'tishni so'ramaydi va foydalanishingizni kuzatmaydi")
            RowDivider()
            InfoRow(Icons.Rounded.History, "Tarix telefoningizda", "Yuklashlar tarixi va sozlamalar faqat shu qurilmada saqlanadi")
            RowDivider()
            InfoRow(Icons.Rounded.SystemUpdate, "Internet nima uchun", "Video saytlariga ulanish va (yoqilgan bo'lsa) yangi versiyani GitHub'dan tekshirish")
        }
    }
}

// ======================= Foydalanish qo'llanmasi =======================
