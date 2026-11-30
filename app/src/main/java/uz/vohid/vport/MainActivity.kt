package uz.vohid.vport

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cookie
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import uz.vohid.vport.data.SettingsRepository
import uz.vohid.vport.download.DownloadManager
import uz.vohid.vport.download.ErrorAction
import uz.vohid.vport.ui.AboutScreen
import uz.vohid.vport.ui.AppearanceScreen
import uz.vohid.vport.ui.CookiesScreen
import uz.vohid.vport.ui.DownloadHubScreen
import uz.vohid.vport.ui.DownloadSettingsScreen
import uz.vohid.vport.ui.DownloadsScreen
import uz.vohid.vport.ui.EngineScreen
import uz.vohid.vport.ui.GlassScaffold
import uz.vohid.vport.ui.GuideScreen
import uz.vohid.vport.ui.HomeScreen
import uz.vohid.vport.ui.HomeViewModel
import uz.vohid.vport.ui.LoginWebScreen
import uz.vohid.vport.ui.MusicSettingsScreen
import uz.vohid.vport.ui.PlayerPip
import uz.vohid.vport.ui.PlayerScreen
import uz.vohid.vport.ui.PrivacyScreen
import uz.vohid.vport.ui.SettingsMainScreen
import uz.vohid.vport.ui.SettingsRoutes
import uz.vohid.vport.ui.SettingsViewModel
import uz.vohid.vport.ui.theme.VPortTheme

private const val HOME = "home"

class MainActivity : FragmentActivity() {

    private var sharedUrl by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // Ilova qayta yaratilganda (tema, til, jarayon o'chishi) eski ulashilgan havola qayta ishlanmasin
        if (savedInstanceState == null) handleIntent(intent)

        val shared = SettingsRepository.shared(applicationContext)
        setContent {
            val settings by shared.collectAsStateWithLifecycle()
            VPortTheme(themeMode = settings.themeMode, accent = settings.accent, amoled = settings.amoled) {
                GlassScaffold {
                    AppRoot(sharedUrl = sharedUrl, onSharedConsumed = { sharedUrl = null })
                }
            }
        }
    }

    // Android 11 va undan eski: ijro paytida ilovadan chiqilsa, video ekran ustiga o'tadi (12+ da avtomatik)
    override fun onStop() {
        // Ilova fonga ketsa, Yuklashlar qulfi qayta yopiladi
        uz.vohid.vport.ui.AppLock.relock()
        super.onStop()
    }

    override fun onUserLeaveHint() {
        super.onUserLeaveHint()
        if (PlayerPip.active && PlayerPip.playing && Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            PlayerPip.enter(this)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        if (intent?.action != Intent.ACTION_SEND) return
        val text = intent.getStringExtra(Intent.EXTRA_TEXT) ?: return
        sharedUrl = URL_REGEX.find(text)?.value
        // Intent bir marta ishlatiladi: keyingi qayta yaratishda yana ko'rinmasin
        setIntent(Intent())
    }

    private companion object {
        val URL_REGEX = Regex("""https?://\S+""")
    }
}

@Composable
private fun OnboardingDialog(onAccept: () -> Unit, onSkip: () -> Unit) {
    AlertDialog(
        onDismissRequest = {},
        shape = RoundedCornerShape(28.dp),
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.92f),
        title = { Text(stringResource(R.string.main_activity_boshlashdan_oldin)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                PermissionRow(
                    icon = Icons.Rounded.SystemUpdate,
                    title = stringResource(R.string.main_activity_yt_dlp_yangilash),
                    text = "Sayt o'zgarganda video yuklanishi uchun yuklovchi (yt-dlp) kuniga bir marta " +
                        "avtomatik yangilanadi (internet sarflaydi). Sozlamalardan o'chirish mumkin."
                )
                PermissionRow(
                    icon = Icons.Rounded.Cookie,
                    title = stringResource(R.string.main_activity_cookielarni_avtomatik_boshqarish),
                    text = "Instagram kabi saytlar uchun kirish belgilari avtomatik olinadi va yangilab turiladi. " +
                        "Parol saqlanmaydi, ma'lumot telefoningizda qoladi."
                )
            }
        },
        confirmButton = { Button(onClick = onAccept) { Text(stringResource(R.string.main_activity_ruxsat_berish)) } },
        dismissButton = { TextButton(onClick = onSkip) { Text(stringResource(R.string.main_activity_hozir_emas)) } }
    )
}

@Composable
private fun PermissionRow(icon: ImageVector, title: String, text: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Column {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(
                text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AppRoot(sharedUrl: String?, onSharedConsumed: () -> Unit) {
    val homeVm: HomeViewModel = viewModel()
    val settingsVm: SettingsViewModel = viewModel()
    val snackbar = remember { SnackbarHostState() }
    val nav = rememberNavController()
    val settings by settingsVm.settings.collectAsStateWithLifecycle()

    // Birinchi ochilish: 0 = bildirishnoma (tizim oynasi), 1 = batareya (tizim oynasi), 2 = bizning oyna
    var step by rememberSaveable { mutableIntStateOf(0) }
    val notificationPermission =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { step = 1 }
    val batteryRequest =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { step = 2 }
    val appContext = LocalContext.current
    val onboarding = settings.loaded && !settings.onboardingDone

    LaunchedEffect(onboarding, step) {
        if (!onboarding) return@LaunchedEffect
        when (step) {
            0 -> {
                val needed = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                    ContextCompat.checkSelfPermission(appContext, Manifest.permission.POST_NOTIFICATIONS) !=
                    PackageManager.PERMISSION_GRANTED
                if (needed) notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS) else step = 1
            }
            1 -> {
                val pm = appContext.getSystemService(PowerManager::class.java)
                if (pm.isIgnoringBatteryOptimizations(appContext.packageName)) {
                    step = 2
                } else {
                    val launched = runCatching {
                        batteryRequest.launch(
                            Intent(
                                Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                                Uri.parse("package:${appContext.packageName}")
                            )
                        )
                    }.isSuccess
                    if (!launched) step = 2
                }
            }
        }
    }
    if (onboarding && step >= 2) {
        OnboardingDialog(
            onAccept = { settingsVm.finishOnboarding(accepted = true) },
            onSkip = { settingsVm.finishOnboarding(accepted = false) }
        )
    }

    val context = LocalContext.current

    LaunchedEffect(sharedUrl) {
        sharedUrl?.let {
            // Sozlamalar ochiq bo'lsa ham, ulashilgan havola Bosh sahifada ko'rinsin
            nav.popBackStack(HOME, inclusive = false)
            homeVm.onUrlChange(it, immediate = true)
            onSharedConsumed()
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = {
            SnackbarHost(snackbar) { data ->
                Snackbar(
                    snackbarData = data,
                    modifier = Modifier.padding(12.dp),
                    shape = RoundedCornerShape(16.dp),
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.92f),
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    actionColor = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) { _ ->
        val backEntry by nav.currentBackStackEntryAsState()
        val route = backEntry?.destination?.route.orEmpty()
        val miniVisible = !route.startsWith("music/") && !route.startsWith("player/")
        Box(Modifier.fillMaxSize()) {
            // Sahifalar o'ng tomondan suriladi; chapdan o'ngga surish (orqaga ishorasi) bitta qadam qaytaradi
            val slide = tween<IntOffset>(320)
            val fade = tween<Float>(320)
            NavHost(
                navController = nav,
                startDestination = HOME,
                enterTransition = { slideInHorizontally(slide) { it } + fadeIn(fade) },
                exitTransition = { slideOutHorizontally(slide) { -it / 4 } + fadeOut(fade) },
                popEnterTransition = { slideInHorizontally(slide) { -it / 4 } + fadeIn(fade) },
                popExitTransition = { slideOutHorizontally(slide) { it } + fadeOut(fade) }
            ) {
                composable(HOME) {
                    HomeScreen(
                        vm = homeVm,
                        snackbar = snackbar,
                        onOpenDownloads = { nav.navigate("downloads/${it.name}") },
                        onOpenSettings = { nav.navigate(SettingsRoutes.MAIN) },
                        onErrorAction = { action ->
                            when (action) {
                                ErrorAction.OPEN_COOKIES -> nav.navigate(SettingsRoutes.COOKIES)
                                ErrorAction.UPDATE_ENGINE -> nav.navigate(SettingsRoutes.ENGINE)
                                else -> Unit
                            }
                        }
                    )
                }
                composable("downloads/{type}") { entry ->
                    val format = runCatching { uz.vohid.vport.data.MediaFormat.valueOf(entry.arguments?.getString("type").orEmpty()) }
                        .getOrDefault(uz.vohid.vport.data.MediaFormat.MP4)
                    uz.vohid.vport.ui.LockGate(
                        enabled = settingsVm.settings.collectAsStateWithLifecycle().value.lockDownloads,
                        onBack = { nav.popBackStack() }
                    ) {
                        DownloadsScreen(
                            format = format,
                            snackbar = snackbar,
                            onErrorAction = { action, id ->
                                when (action) {
                                    ErrorAction.OPEN_COOKIES -> nav.navigate(SettingsRoutes.COOKIES)
                                    ErrorAction.UPDATE_ENGINE -> nav.navigate(SettingsRoutes.ENGINE)
                                    ErrorAction.BEST_QUALITY -> DownloadManager.retry(id, uz.vohid.vport.data.Quality.BEST)
                                    ErrorAction.NONE -> Unit
                                }
                            },
                            onPlay = { id ->
                                val isMusic = DownloadManager.items.value.firstOrNull { it.id == id }?.format == uz.vohid.vport.data.MediaFormat.MP3
                                nav.navigate(if (isMusic) "music/$id" else "player/$id")
                            },
                            onBack = { nav.popBackStack() }
                        )
                    }
                }
                composable("music/{id}") { entry ->
                    uz.vohid.vport.ui.MusicPlayerScreen(id = entry.arguments?.getString("id").orEmpty(), onBack = { nav.popBackStack() })
                }
                composable("player/{id}") { entry ->
                    PlayerScreen(id = entry.arguments?.getString("id").orEmpty(), onBack = { nav.popBackStack() })
                }
                composable(SettingsRoutes.MAIN) {
                    SettingsMainScreen(
                        vm = settingsVm,
                        onNavigate = { nav.navigate(it) },
                        onBack = { nav.popBackStack() }
                    )
                }
                composable(SettingsRoutes.APPEARANCE) { AppearanceScreen(settingsVm) { nav.popBackStack() } }
                composable(SettingsRoutes.ENGINE) {
                    EngineScreen(settingsVm, onOpenLog = { nav.navigate(SettingsRoutes.ENGINE_LOG) }) { nav.popBackStack() }
                }
                composable(SettingsRoutes.FAQ) { uz.vohid.vport.ui.FaqScreen { nav.popBackStack() } }
                composable(SettingsRoutes.LICENSES) { uz.vohid.vport.ui.LicensesScreen { nav.popBackStack() } }
                composable(SettingsRoutes.ENGINE_LOG) { uz.vohid.vport.ui.EngineLogScreen { nav.popBackStack() } }
                composable(SettingsRoutes.DIAG) {
                    uz.vohid.vport.ui.DiagnosticsScreen(
                        settingsVm,
                        onOpenGuide = { nav.navigate(SettingsRoutes.GUIDE) },
                        onOpenFaq = { nav.navigate(SettingsRoutes.FAQ) }
                    ) { nav.popBackStack() }
                }
                composable(SettingsRoutes.DOWNLOAD) {
                    DownloadHubScreen(settingsVm, onNavigate = { nav.navigate(it) }) { nav.popBackStack() }
                }
                composable(SettingsRoutes.DL_VIDEO) { DownloadSettingsScreen(settingsVm, "video") { nav.popBackStack() } }
                composable(SettingsRoutes.DL_MUSIC) { MusicSettingsScreen(settingsVm) { nav.popBackStack() } }
                composable(SettingsRoutes.DL_NETWORK) { DownloadSettingsScreen(settingsVm, "network") { nav.popBackStack() } }
                composable(SettingsRoutes.DL_LINKS) { DownloadSettingsScreen(settingsVm, "links") { nav.popBackStack() } }
                composable(SettingsRoutes.DL_COMFORT) { DownloadSettingsScreen(settingsVm, "comfort") { nav.popBackStack() } }
                composable(SettingsRoutes.PLAYER) {
                    uz.vohid.vport.ui.PlayerSettingsScreen(settingsVm) { nav.popBackStack() }
                }
                composable(SettingsRoutes.ABOUT) {
                    AboutScreen(
                        settingsVm,
                        onOpenLicenses = { nav.navigate(SettingsRoutes.LICENSES) }
                    ) { nav.popBackStack() }
                }
                composable(SettingsRoutes.PRIVACY) {
                    PrivacyScreen(
                        settingsVm,
                        onOpenCookies = { nav.navigate(SettingsRoutes.COOKIES) },
                        onBack = { nav.popBackStack() }
                    )
                }
                composable(SettingsRoutes.GUIDE) { GuideScreen { nav.popBackStack() } }
                composable(SettingsRoutes.COOKIES) {
                    CookiesScreen(
                        vm = settingsVm,
                        onOpenLogin = { nav.navigate(SettingsRoutes.login(it)) },
                        onBack = { nav.popBackStack() }
                    )
                }
                composable(
                    SettingsRoutes.LOGIN,
                    arguments = listOf(navArgument("url") { type = NavType.StringType })
                ) { entry ->
                    LoginWebScreen(startUrl = entry.arguments?.getString("url").orEmpty()) { nav.popBackStack() }
                }
            }
            if (miniVisible) {
                val onHome = route == HOME
                uz.vohid.vport.ui.MiniPlayer(
                    onOpen = { id -> nav.navigate("music/$id") },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(bottom = if (onHome) 88.dp else 0.dp)
                )
            }
        }
    }
}
