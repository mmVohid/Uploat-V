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

@Composable
fun PlayerSettingsScreen(vm: SettingsViewModel, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    SettingsPage(title = "Pleer", onBack = onBack, onReset = { vm.resetPage("player") }, changed = "player" in settings.changedPages()) {
        SectionLabel("Standart tezlik")
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val speeds = uz.vohid.vport.data.PLAYER_SPEEDS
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
                Text(stringResource(R.string.settings_player_appearance_rang_mavzusi), style = MaterialTheme.typography.titleMedium)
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
                    uz.vohid.vport.data.AccentColor.entries.forEach { accent ->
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
internal fun AccentSwatch(accent: uz.vohid.vport.data.AccentColor, selected: Boolean, onClick: () -> Unit) {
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
internal fun ThemePreview(mode: ThemeMode, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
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
internal fun MiniScreen(light: Boolean, modifier: Modifier = Modifier) {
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
