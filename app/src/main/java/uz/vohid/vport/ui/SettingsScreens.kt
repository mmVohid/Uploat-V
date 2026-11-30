package uz.vohid.vport.ui

import android.net.Uri
import android.os.Build
import androidx.compose.animation.core.animateFloat
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Help
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import uz.vohid.vport.BuildConfig
import uz.vohid.vport.R
import uz.vohid.vport.data.changedPages
import uz.vohid.vport.download.CookieStore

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
    var showGuide by remember { mutableStateOf(false) }
    if (showGuide) {
        SettingsGuideSheet(
            onDismiss = { showGuide = false },
            onOpen = { route ->
                showGuide = false
                onNavigate(route)
            }
        )
    }
    SettingsPage(
        title = stringResource(R.string.common_sozlamalar),
        onBack = onBack,
        extraActions = {
            // Birinchi kirganda e'tiborni tortadi: nuqta va yengil pulsatsiya; bir marta ochilgach tinchiydi
            val unseen = settings.loaded && !settings.settingsGuideSeen
            val pulse by androidx.compose.animation.core.rememberInfiniteTransition(label = "guidePulse").animateFloat(
                initialValue = 1f,
                targetValue = if (unseen) 1.18f else 1f,
                animationSpec = androidx.compose.animation.core.infiniteRepeatable(
                    androidx.compose.animation.core.tween(900),
                    androidx.compose.animation.core.RepeatMode.Reverse
                ),
                label = "guidePulseScale"
            )
            IconButton(onClick = {
                showGuide = true
                vm.markSettingsGuideSeen()
            }) {
                androidx.compose.material3.BadgedBox(badge = { if (unseen) androidx.compose.material3.Badge() }) {
                    Icon(
                        Icons.Rounded.Help,
                        contentDescription = stringResource(R.string.settings_screens_sozlamalar_nima_uchun_tushuntirish),
                        modifier = Modifier.graphicsLayer {
                            scaleX = pulse
                            scaleY = pulse
                        }
                    )
                }
            }
        }
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.settings_screens_sozlamalardan_qidirish)) },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) { Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.common_tozalash)) }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp)
        )
        val searchContext = LocalContext.current
        val results = remember(query) { SettingsIndex.search(query) { searchContext.getString(it) } }
        if (query.isNotBlank()) {
            if (results.isEmpty()) {
                Text(
                    text = stringResource(R.string.common_hech_narsa_topilmadi),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp)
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
                            }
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
                    title = stringResource(R.string.common_yuklash),
                    subtitle = downloadSubtitle,
                    onClick = { onNavigate(SettingsRoutes.DOWNLOAD) }
                )
                CategoryDivider()
                CategoryRow(
                    icon = Icons.Rounded.Shield,
                    title = stringResource(R.string.common_maxfiylik),
                    subtitle = privacySubtitle,
                    onClick = { onNavigate(SettingsRoutes.PRIVACY) }
                )
            }
            CategoryGroup {
                CategoryRow(
                    icon = Icons.Rounded.MusicNote,
                    title = stringResource(R.string.common_pleer),
                    subtitle = "Tezlik ${settings.playerSpeed}x · Takrorlash ${when (settings.playerRepeat) {
                        1 -> "bitta"
                        2 -> "hammasi"
                        else -> "o'chiq"
                    }}",
                    onClick = { onNavigate(SettingsRoutes.PLAYER) },
                    changed = "player" in settings.changedPages()
                )
                CategoryDivider()
                CategoryRow(
                    icon = Icons.Rounded.Palette,
                    title = stringResource(R.string.common_tashqi_korinish),
                    subtitle = buildString {
                        append(settings.themeMode.label)
                        append(" · ").append(settings.accent.label)
                        if (settings.amoled) append(" · AMOLED")
                    },
                    onClick = { onNavigate(SettingsRoutes.APPEARANCE) },
                    changed = "appearance" in settings.changedPages()
                )
                CategoryDivider()
                CategoryRow(
                    icon = Icons.Rounded.Memory,
                    title = stringResource(R.string.common_yuklovchi),
                    subtitle = "yt-dlp ${engine.version ?: ""}".trim(),
                    onClick = { onNavigate(SettingsRoutes.ENGINE) },
                    changed = "engine" in settings.changedPages()
                )
            }
            CategoryGroup {
                CategoryRow(
                    icon = Icons.Rounded.Build,
                    title = stringResource(R.string.common_muammolarni_tekshirish),
                    subtitle = stringResource(R.string.settings_screens_ruxsatlar_internet_xotira_yordam),
                    onClick = { onNavigate(SettingsRoutes.DIAG) }
                )
                CategoryDivider()
                CategoryRow(
                    icon = Icons.Rounded.Info,
                    title = stringResource(R.string.common_ilova_haqida),
                    subtitle = stringResource(R.string.settings_screens_versiya, BuildConfig.VERSION_NAME),
                    onClick = { onNavigate(SettingsRoutes.ABOUT) }
                )
            }
            var confirmAll by remember { mutableStateOf(false) }
            TextButton(
                onClick = { confirmAll = true },
                enabled = settings.changedPages().isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) { Text(stringResource(R.string.settings_screens_hamma_sozlamalarni_standartga_qaytar)) }
            if (confirmAll) {
                androidx.compose.material3.AlertDialog(
                    onDismissRequest = { confirmAll = false },
                    title = { Text(stringResource(R.string.settings_screens_hammasi_standartga_qaytarilsinmi)) },
                    text = { Text(stringResource(R.string.settings_screens_yuklash_pleer_tashqi_korinish_va_yuk)) },
                    confirmButton = {
                        TextButton(onClick = {
                            confirmAll = false
                            vm.resetAll()
                        }) { Text(stringResource(R.string.common_qaytarish)) }
                    },
                    dismissButton = { TextButton(onClick = { confirmAll = false }) { Text(stringResource(R.string.common_bekor_qilish)) } }
                )
            }
        }
    }
}

internal fun searchIcon(route: String): ImageVector = when {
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
