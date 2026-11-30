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
                        Text(stringResource(R.string.settings_engine_yt_dlp), style = MaterialTheme.typography.titleMedium)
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
                            stringResource(R.string.settings_engine_yangilanmoqda),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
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
                title = "Avtomatik yangilash",
                subtitle = "Kuniga bir marta, internet sarflaydi",
                checked = settings.autoUpdateYtdlp,
                onChange = vm::setAutoUpdate,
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
                        title = { Text(stringResource(R.string.settings_engine_oldingi_versiyaga_qaytish)) },
                        text = { Text("Yuklovchi $prev versiyasiga qaytariladi. Yangi versiya yuklashni buzgan bo'lsa shu yordam beradi. Avtomatik yangilash keyingi kunga qadar o'tkazib yuboriladi.") },
                        confirmButton = {
                            TextButton(onClick = { confirmRollback = false; vm.rollbackEngine() }) { Text(stringResource(R.string.common_qaytarish)) }
                        },
                        dismissButton = { TextButton(onClick = { confirmRollback = false }) { Text(stringResource(R.string.common_bekor_qilish)) } },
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
                ) { Text(stringResource(R.string.common_saqlash)) }
            }
        }
        }
        Caption("Faqat mutaxassislar uchun: yt-dlp'ga qo'shimcha buyruq yozish. Noto'g'ri yozilsa yuklash buziladi, shunda ↺ bilan tozalang.")

        CollapsibleSection("Jonli log", startExpanded = false) {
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
}

// ======================= Yuklash =======================
