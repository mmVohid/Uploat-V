package uz.vohid.vport.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Autorenew
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import uz.vohid.vport.R
import uz.vohid.vport.data.changedPages

@Composable
fun EngineScreen(vm: SettingsViewModel, onOpenLog: () -> Unit, onBack: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val engine by vm.engine.collectAsStateWithLifecycle()

    SettingsPage(title = stringResource(R.string.common_yuklovchi), onBack = onBack, onReset = { vm.resetPage("engine") }, changed = "engine" in settings.changedPages()) {
        SettingsCard {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RowIcon(Icons.Rounded.Memory)
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(stringResource(R.string.settings_engine_yt_dlp), style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Versiya: ${engine.version ?: "…"}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
                        }
                    )
                }
                if (engine.updating) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        LinearProgressIndicator(Modifier.fillMaxWidth())
                        Text(
                            stringResource(R.string.settings_engine_yangilanmoqda),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    FilledTonalButton(onClick = vm::updateEngine, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.settings_engine_yangilash))
                    }
                }
            }
        }

        SectionLabel("Yangilanish")
        SettingsCard {
            SwitchRow(
                icon = Icons.Rounded.Autorenew,
                title = stringResource(R.string.settings_engine_avtomatik_yangilash),
                subtitle = stringResource(R.string.settings_engine_kuniga_bir_marta_internet_sarflaydi),
                checked = settings.autoUpdateYtdlp,
                onChange = vm::setAutoUpdate
            )
            RowDivider()
        }
        CollapsibleSection("Yangilanish kanali", summary = settings.ytdlpChannel.label, startExpanded = false) {
            SettingsCard {
                uz.vohid.vport.data.EngineChannel.entries.forEachIndexed { i, c ->
                    if (i > 0) RowDivider()
                    ChoiceRow(
                        title = c.label,
                        subtitle = c.hint,
                        selected = settings.ytdlpChannel == c,
                        onClick = { vm.setYtdlpChannel(c) }
                    )
                }
                settings.ytdlpPrevVersion?.let { prev ->
                    RowDivider()
                    var confirmRollback by remember { mutableStateOf(false) }
                    TextButton(
                        onClick = { confirmRollback = true },
                        enabled = !engine.updating,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    ) { Text("Oldingi versiyaga qaytish ($prev)") }
                    if (confirmRollback) {
                        androidx.compose.material3.AlertDialog(
                            onDismissRequest = { confirmRollback = false },
                            title = { Text(stringResource(R.string.settings_engine_oldingi_versiyaga_qaytish)) },
                            text = { Text("Yuklovchi $prev versiyasiga qaytariladi. Yangi versiya yuklashni buzgan bo'lsa shu yordam beradi. Avtomatik yangilash keyingi kunga qadar o'tkazib yuboriladi.") },
                            confirmButton = {
                                TextButton(onClick = {
                                    confirmRollback = false
                                    vm.rollbackEngine()
                                }) { Text(stringResource(R.string.common_qaytarish)) }
                            },
                            dismissButton = { TextButton(onClick = { confirmRollback = false }) { Text(stringResource(R.string.common_bekor_qilish)) } }
                        )
                    }
                }
            }
        }
        Caption("Kanalni almashtirgandan keyin tepadagi «Yangilash» ni bosing. Sayt o'zgarib video yuklanmay qolsa, avval yuklovchini (yt-dlp) yangilang")

        CollapsibleSection("Qo'shimcha argumentlar", startExpanded = false) {
            SettingsCard {
                var text by remember { mutableStateOf(settings.extraArgs) }
                LaunchedEffect(settings.extraArgs) { text = settings.extraArgs }
                val blockedArgs = remember(text) { uz.vohid.vport.download.EngineArgs.blocked(uz.vohid.vport.download.EngineArgs.split(text)) }
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = text,
                        onValueChange = { text = it.take(500) },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(stringResource(R.string.settings_engine_yt_dlp_argumentlari)) },
                        placeholder = { Text(stringResource(R.string.settings_engine_sleep_requests_1_geo_bypass)) },
                        isError = blockedArgs.isNotEmpty(),
                        supportingText = {
                            Text(
                                if (blockedArgs.isNotEmpty()) "Ruxsat etilmagan: ${blockedArgs.joinToString(" ")}" else "Har yuklashga oxirida qo'shiladi"
                            )
                        },
                        minLines = 2,
                        maxLines = 4
                    )
                    FilledTonalButton(
                        onClick = { vm.setExtraArgs(text) },
                        enabled = text.trim() != settings.extraArgs && blockedArgs.isEmpty(),
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                    ) { Text(stringResource(R.string.common_saqlash)) }
                }
            }
        }
        Caption("Faqat mutaxassislar uchun: yt-dlp'ga qo'shimcha buyruq yozish. Noto'g'ri yozilsa yuklash buziladi, shunda ↺ bilan tozalang.")

        CollapsibleSection("Jonli log", startExpanded = false) {
            SettingsCard {
                ActionRow(
                    icon = Icons.Rounded.Code,
                    title = stringResource(R.string.settings_engine_yt_dlp_chiqishini_korish),
                    subtitle = stringResource(R.string.settings_engine_yuklash_paytida_dvigatel_yozgan_qato),
                    onClick = onOpenLog
                )
            }
        }
    }
}

// ======================= Yuklash =======================
