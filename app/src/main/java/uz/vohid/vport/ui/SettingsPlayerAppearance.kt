package uz.vohid.vport.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import uz.vohid.vport.R
import uz.vohid.vport.data.ThemeMode
import uz.vohid.vport.data.changedPages

@Composable
fun PlayerSettingsScreen(vm: SettingsViewModel, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    SettingsPage(title = stringResource(R.string.common_pleer), onBack = onBack, onReset = { vm.resetPage("player") }, changed = "player" in settings.changedPages()) {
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
                            icon = {}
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
                            icon = {}
                        ) { Text(label, maxLines = 1) }
                    }
                }
            }
        }

        SectionLabel("Tartib")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Shuffle,
                title = stringResource(R.string.settings_player_appearance_aralashtirib_chalish),
                subtitle = stringResource(R.string.settings_player_appearance_yangi_navbat_boshlanganda_treklar_ta),
                checked = settings.playerShuffle,
                onChange = vm::setPlayerShuffle
            )
        }
    }
}

// ======================= Ko'rinish =======================

@Composable
fun AppearanceScreen(vm: SettingsViewModel, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()

    SettingsPage(title = stringResource(R.string.common_tashqi_korinish), onBack = onBack, onReset = { vm.resetPage("appearance") }, changed = "appearance" in settings.changedPages()) {
        SettingsCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(stringResource(R.string.settings_player_appearance_rang_mavzusi), style = MaterialTheme.typography.titleMedium)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ThemeMode.entries.forEach { mode ->
                        ThemePreview(
                            mode = mode,
                            selected = settings.themeMode == mode,
                            onClick = { vm.setTheme(mode) },
                            modifier = Modifier.weight(1f)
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
                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
                            onClick = { vm.setAccent(accent) }
                        )
                    }
                }
                Text(
                    text = settings.accent.label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Caption("Tugmalar, jarayon chiziqlari va belgilar shu rangda ko'rinadi")

        SectionLabel("Qorong'i rejim")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.DarkMode,
                title = stringResource(R.string.settings_player_appearance_toza_qora_amoled),
                subtitle = stringResource(R.string.settings_player_appearance_qorongi_rejimda_fon_sof_qora_boladi),
                checked = settings.amoled,
                onChange = vm::setAmoled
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
        contentAlignment = Alignment.Center
    ) {
        if (selected) Icon(Icons.Rounded.Check, contentDescription = accent.label, tint = mark, modifier = Modifier.size(20.dp))
    }
}

/** Mavzuning kichik ko'rinishi: bosilganda tanlanadi, tanlangani rangli ramka va ✓ bilan ajraladi. */
@Composable
internal fun ThemePreview(mode: ThemeMode, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val borderColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        label = "themeBorder"
    )
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier.selectable(selected = selected, role = Role.RadioButton, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.72f)
                .clip(shape)
                .border(if (selected) 2.dp else 1.dp, borderColor, shape)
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
                    modifier = Modifier.align(Alignment.TopEnd).padding(6.dp).size(20.dp)
                )
            }
        }
        Text(
            text = mode.label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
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
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(Modifier.fillMaxWidth(0.55f).height(6.dp).background(line, RoundedCornerShape(3.dp)))
        Box(Modifier.fillMaxWidth().height(22.dp).background(card, RoundedCornerShape(6.dp)))
        Box(Modifier.fillMaxWidth().height(22.dp).background(card, RoundedCornerShape(6.dp)))
        Box(Modifier.fillMaxWidth(0.7f).height(22.dp).background(card, RoundedCornerShape(6.dp)))
    }
}

// ======================= Yuklovchi =======================
