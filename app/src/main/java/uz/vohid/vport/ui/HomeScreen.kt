package uz.vohid.vport.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Tag
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material.icons.rounded.VideoLibrary
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import uz.vohid.vport.R
import uz.vohid.vport.VPortApp
import uz.vohid.vport.data.MediaInfo
import uz.vohid.vport.data.PlaylistEntry
import uz.vohid.vport.download.DownloadItem
import uz.vohid.vport.download.DownloadManager
import uz.vohid.vport.download.ErrorAction
import uz.vohid.vport.download.TimeRange
import uz.vohid.vport.download.errorAction
import uz.vohid.vport.download.formatBytes
import uz.vohid.vport.download.formatDuration

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    vm: HomeViewModel,
    snackbar: SnackbarHostState,
    onOpenDownloads: (uz.vohid.vport.data.MediaFormat) -> Unit,
    onOpenSettings: () -> Unit,
    onErrorAction: (ErrorAction) -> Unit = {}
) {
    val navBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val ui by vm.ui.collectAsStateWithLifecycle()
    val banner by vm.banner.collectAsStateWithLifecycle()
    val update by vm.update.collectAsStateWithLifecycle()
    var showPicker by remember { mutableStateOf(false) }
    var showNews by remember { mutableStateOf(false) }
    val hasNews by vm.hasNews.collectAsStateWithLifecycle()
    if (ui.duplicate) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = vm::dismissDuplicate,
            title = { Text(stringResource(R.string.home_screen_bu_video_avval_yuklangan)) },
            text = { Text(stringResource(R.string.home_screen_shu_havola_ilgari_yuklab_olingan_yan)) },
            confirmButton = { TextButton(onClick = { vm.download(force = true) }) { Text(stringResource(R.string.home_screen_yana_yuklash)) } },
            dismissButton = { TextButton(onClick = vm::dismissDuplicate) { Text(stringResource(R.string.common_bekor_qilish)) } }
        )
    }
    // Faqat faol yuklashlar id ro'yxati kuzatiladi: progress o'zgarganda butun sahifa emas, faqat o'sha qator qayta chiziladi
    val activeIds by remember {
        DownloadManager.items
            .map { list -> list.filter { it.isActive }.map { it.id } }
            .distinctUntilChanged()
    }.collectAsStateWithLifecycle(initialValue = emptyList())
    // Pastdagi Video / Musiqa tugmalaridagi faol yuklashlar soni
    val activeByType by remember {
        DownloadManager.items
            .map { list ->
                val active = list.filter { it.isActive }
                active.count { it.format == uz.vohid.vport.data.MediaFormat.MP4 } to active.count { it.format == uz.vohid.vport.data.MediaFormat.MP3 }
            }
            .distinctUntilChanged()
    }.collectAsStateWithLifecycle(initialValue = 0 to 0)
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val focus = LocalFocusManager.current
    val keyboard = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
    // Ma'lumot kelganda klaviatura yopiladi: "Yuklash" tugmasi va sifat tanlovi ko'rinib qoladi
    LaunchedEffect(ui.info != null) {
        if (ui.info != null) {
            keyboard?.hide()
            focus.clearFocus()
        }
    }
    val haptic = LocalHapticFeedback.current
    val engineState by produceState(0) {
        value = if (VPortApp.engineReady.isCompleted) 1 else 0
        value = if (runCatching { VPortApp.engineReady.await() }.isSuccess) 1 else 2
    }
    val imeVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0

    val pasteFromClipboard: () -> Unit = {
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        if (!vm.onPaste(clipboard.getText()?.text.orEmpty())) {
            scope.launch { snackbar.showSnackbar("Buferda havola yo'q") }
        }
    }
    LaunchedEffect(Unit) { vm.events.collect { snackbar.showSnackbar(it) } }

    if (showNews) {
        WhatsNewSheet(onSeen = vm::markNewsSeen, onDismiss = { showNews = false })
    }

    val pickInfo = ui.info
    if (showPicker && pickInfo != null && pickInfo.entries.isNotEmpty()) {
        PlaylistPickerSheet(
            entries = pickInfo.entries,
            initial = ui.selectedEntries,
            onDone = {
                vm.setSelectedEntries(it)
                showPicker = false
            },
            onDismiss = { showPicker = false }
        )
    }

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            HomeHeader(
                engineState = engineState,
                hasNews = hasNews,
                onNews = { showNews = true },
                onSettings = onOpenSettings
            )
        }
    ) { pad ->
        val side = adaptiveSidePadding()
        Box(Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .imePadding(),
                contentPadding = PaddingValues(
                    start = side,
                    end = side,
                    top = pad.calculateTopPadding() + 20.dp,
                    bottom = 104.dp + navBottom
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                update?.let { u ->
                    item(key = "update") {
                        UpdateBanner(
                            version = u.version,
                            onDownload = { openExternalUrl(context, u.url) },
                            onDismiss = vm::dismissUpdate,
                            modifier = Modifier.animateItem()
                        )
                    }
                }
                if (banner.phase != BannerPhase.HIDDEN) {
                    item(key = "engine") {
                        EngineBanner(
                            state = banner,
                            onUpdate = vm::updateEngineNow,
                            onDismiss = vm::dismissBanner,
                            modifier = Modifier.animateItem()
                        )
                    }
                }
                item(key = "url") {
                    OutlinedTextField(
                        value = ui.url,
                        onValueChange = { vm.onUrlChange(it) },
                        modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(20.dp)),
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        label = { Text(stringResource(R.string.home_screen_video_havolasi)) },
                        placeholder = { Text(stringResource(R.string.home_screen_https)) },
                        leadingIcon = { PlatformBadge(ui.url) },
                        trailingIcon = if (ui.url.isNotEmpty()) {
                            {
                                IconButton(onClick = { vm.onUrlChange("") }) {
                                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.common_tozalash))
                                }
                            }
                        } else {
                            null
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = {
                            focus.clearFocus()
                            vm.onUrlChange(ui.url, immediate = true)
                        })
                    )
                }

                item(key = "loading") {
                    AnimatedVisibility(visible = ui.fetching) { SkeletonInfo() }
                }

                item(key = "error") {
                    AnimatedVisibility(visible = ui.error != null) {
                        ErrorCard(
                            message = ui.error.orEmpty(),
                            detail = ui.errorDetail,
                            url = ui.url,
                            onRetry = vm::retryFetch,
                            onAction = onErrorAction
                        )
                    }
                }

                ui.bulk?.let { bulk ->
                    item(key = "bulk-header") {
                        BulkHeader(
                            bulk = bulk,
                            onCancel = vm::cancelBulk,
                            onAll = { vm.setAllBulk(true) },
                            onNone = { vm.setAllBulk(false) }
                        )
                    }
                    items(bulk.urls.size, key = { "bulk-$it" }, contentType = { "bulk-row" }) { i ->
                        BulkRow(
                            url = bulk.urls[i],
                            checked = i in bulk.selected,
                            selectable = bulk.selectable,
                            onToggle = { vm.toggleBulk(i) },
                            modifier = Modifier.animateItem()
                        )
                    }
                }

                item(key = "info") {
                    AnimatedVisibility(visible = ui.info != null) {
                        ui.info?.let { info ->
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                InfoCard(info)
                                OptionsCard(ui = ui, vm = vm, onPickEntries = { showPicker = true })
                            }
                        }
                    }
                }

                if (activeIds.isNotEmpty()) {
                    item(key = "active-header") {
                        Text(
                            text = stringResource(R.string.home_screen_faol_yuklashlar),
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(start = 4.dp, top = 12.dp)
                        )
                    }
                    items(activeIds, key = { it }, contentType = { "download" }) { id ->
                        ActiveDownloadRow(id = id, modifier = Modifier.animateItem())
                    }
                } else if (ui.info == null && !ui.fetching && ui.error == null) {
                    item(key = "empty") { EmptyState() }
                }
            }
            AnimatedVisibility(
                visible = !imeVisible,
                modifier = Modifier.align(Alignment.BottomCenter),
                enter = fadeIn() + slideInVertically { it },
                exit = fadeOut() + slideOutVertically { it }
            ) {
                FloatingBar(
                    onPaste = pasteFromClipboard,
                    onVideos = { onOpenDownloads(uz.vohid.vport.data.MediaFormat.MP4) },
                    onMusic = { onOpenDownloads(uz.vohid.vport.data.MediaFormat.MP3) },
                    videoActive = activeByType.first,
                    musicActive = activeByType.second,
                    downloadLabel = run {
                        val bulk = ui.bulk
                        val info = ui.info
                        when {
                            bulk != null ->
                                if (bulk.selectable) "Tanlanganlarni yuklash (${bulk.selected.size})" else "${bulk.urls.size} ta havolani yuklash"
                            info != null ->
                                if (info.isPlaylist) {
                                    "Playlistni yuklash (${ui.selectedEntries?.size ?: info.entryCount})"
                                } else if (ui.format == uz.vohid.vport.data.MediaFormat.MP3) {
                                    "MP3 yuklash"
                                } else {
                                    "Videoni yuklash"
                                }
                            else -> null
                        }
                    },
                    downloadEnabled = (ui.bulk?.selected?.isNotEmpty() ?: true) && ui.selectedEntries?.isEmpty() != true,
                    onDownload = {
                        focus.clearFocus()
                        keyboard?.hide()
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        if (ui.bulk != null) vm.downloadBulk() else vm.download()
                    }
                )
            }
        }
    }
}

/** Ma'lumot olinayotganda: tayyor kartalar shakli (joy-egalari). Kartalar chiqqanda sahifa sakramaydi. */
@Composable
private fun SkeletonInfo() {
    val transition = rememberInfiniteTransition(label = "skeleton")
    val pulse by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulse"
    )
    val block = MaterialTheme.colorScheme.surfaceContainerHighest
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = pulse }
            .semantics { contentDescription = stringResource(R.string.home_screen_malumot_olinmoqda) },
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = glassCardColors()
        ) {
            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(width = 128.dp, height = 72.dp).clip(RoundedCornerShape(12.dp)).background(block))
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SkeletonLine(1f)
                    SkeletonLine(0.6f)
                    SkeletonLine(0.35f, 10.dp)
                }
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = glassCardColors()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                SkeletonLine(0.3f, 12.dp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(4) {
                        Box(Modifier.size(width = 64.dp, height = 32.dp).clip(RoundedCornerShape(8.dp)).background(block))
                    }
                }
            }
        }
    }
}

@Composable
private fun SkeletonLine(fraction: Float, height: androidx.compose.ui.unit.Dp = 14.dp) {
    Box(
        Modifier
            .fillMaxWidth(fraction)
            .height(height)
            .clip(RoundedCornerShape(6.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHighest)
    )
}

/** Faol yuklash qatori o'z holatini o'zi kuzatadi: progress o'zgarganda faqat shu qator qayta chiziladi. */
@Composable
private fun ActiveDownloadRow(id: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val item by remember(id) {
        DownloadManager.items.map { list -> list.firstOrNull { it.id == id } }.distinctUntilChanged()
    }.collectAsStateWithLifecycle(initialValue = DownloadManager.items.value.firstOrNull { it.id == id })
    val current = item ?: return
    DownloadRow(
        item = current,
        onCancel = { DownloadManager.cancel(id) },
        onRetry = { DownloadManager.retry(id) },
        onOpen = { openFile(context, current) },
        onRemove = { DownloadManager.remove(id) },
        modifier = modifier
    )
}

@Composable
private fun ErrorCard(message: String, detail: String?, url: String, onRetry: () -> Unit, onAction: (ErrorAction) -> Unit) {
    // Sifatni almashtirish faqat yuklash qatorida mazmunli; bu yerda sifat tanlagich bor
    val action = errorAction(detail).takeIf { it != ErrorAction.BEST_QUALITY } ?: ErrorAction.NONE
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth().glass(
            RoundedCornerShape(20.dp),
            tint = MaterialTheme.colorScheme.errorContainer,
            tintAlpha = 0.65f
        ),
        shape = RoundedCornerShape(20.dp),
        colors = glassCardColors(MaterialTheme.colorScheme.onErrorContainer)
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.ErrorOutline, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            Text(message, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            Column(horizontalAlignment = Alignment.End) {
                if (action != ErrorAction.NONE) {
                    TextButton(onClick = { onAction(action) }) { Text(action.label) }
                }
                TextButton(onClick = onRetry) { Text(stringResource(R.string.home_screen_qayta)) }
                if (!detail.isNullOrBlank()) {
                    TextButton(onClick = {
                        clipboard.setText(androidx.compose.ui.text.AnnotatedString("$url\n$detail"))
                        Toast.makeText(context, context.getString(R.string.common_xato_matni_nusxalandi), Toast.LENGTH_SHORT).show()
                    }) { Text(stringResource(R.string.common_nusxalash)) }
                }
            }
        }
    }
}

@Composable
private fun InfoCard(info: MediaInfo) {
    Card(
        modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = glassCardColors()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Thumbnail(info.thumbnail, modifier = Modifier.size(width = 128.dp, height = 72.dp))
            Spacer(Modifier.width(14.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = info.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                info.uploader?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                val meta = if (info.isPlaylist) {
                    "Playlist · ${info.entryCount} ta video"
                } else {
                    info.durationSec?.let { formatDuration(it) }
                }
                meta?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun OptionsCard(ui: HomeUi, vm: HomeViewModel, onPickEntries: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = glassCardColors()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            // Tur: video (MP4) yoki faqat ovoz (MP3). Tanlov faqat shu yuklash uchun
            androidx.compose.material3.SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                listOf(uz.vohid.vport.data.MediaFormat.MP4 to "Video", uz.vohid.vport.data.MediaFormat.MP3 to "Musiqa").forEachIndexed { i, (f, label) ->
                    SegmentedButton(
                        selected = ui.format == f,
                        onClick = { vm.setFormat(f) },
                        shape = androidx.compose.material3.SegmentedButtonDefaults.itemShape(i, 2),
                        icon = {}
                    ) {
                        // Ikona va yozuv bitta qatorda: aks holda ustma-ust tushadi
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (f == uz.vohid.vport.data.MediaFormat.MP3) Icons.Rounded.MusicNote else Icons.Rounded.Movie,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(label, maxLines = 1)
                        }
                    }
                }
            }
            if (ui.format == uz.vohid.vport.data.MediaFormat.MP3) {
                Text(
                    text = stringResource(R.string.home_screen_faqat_ovoz_mp3_eng_yaxshi_sifat),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Text(
                    text = stringResource(R.string.home_screen_video_sifati),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ui.availableQualities.forEach { q ->
                        val size = ui.info?.sizes?.get(q)
                        FilterChip(
                            selected = ui.quality == q,
                            onClick = { vm.setQuality(q) },
                            label = { Text(if (size != null) "${q.label} · ~${formatBytes(size)}" else q.label) }
                        )
                    }
                }
            }

            val info = ui.info
            // Videoning bir qismini yuklash (faqat bitta video uchun)
            if (info != null && !info.isPlaylist && (info.durationSec ?: 0L) > 1L) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.home_screen_faqat_bir_qismini_yuklash), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            stringResource(R.string.home_screen_boshlanish_va_tugash_vaqtini_ozingiz),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = ui.sectionOn, onCheckedChange = vm::setSectionOn)
                }
                if (ui.sectionOn) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedTextField(
                            value = ui.sectionStart,
                            onValueChange = vm::setSectionStart,
                            label = { Text(stringResource(R.string.home_screen_boshlanish)) },
                            placeholder = { Text("0:00") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = ui.sectionEnd,
                            onValueChange = vm::setSectionEnd,
                            label = { Text(stringResource(R.string.home_screen_tugash)) },
                            placeholder = { Text(TimeRange.format(info.durationSec ?: 0L)) },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Text(
                        "Video uzunligi ${TimeRange.format(info.durationSec ?: 0L)}. Vaqt 1:20 yoki 1:02:03 ko'rinishida yoziladi",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (info != null && info.isPlaylist && info.entries.isNotEmpty()) {
                val picked = ui.selectedEntries
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(role = Role.Button, onClick = onPickEntries)
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.home_screen_videolarni_tanlash), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = if (picked == null) "Hammasi (${info.entryCount})" else "${picked.size} / ${info.entryCount} tanlangan",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
                }
            }

            if (info != null && info.isPlaylist) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.home_screen_yuklanganlarini_otkazib_yuborish), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            stringResource(R.string.home_screen_avval_yuklangan_videolar_qayta_tushm),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = ui.skipDownloaded, onCheckedChange = vm::setSkipDownloaded)
                }
            }

            if (ui.hasVideoAndList) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.home_screen_butun_playlistni_yuklash), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            stringResource(R.string.home_screen_havola_playlist_ichidagi_videoga_teg),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = ui.wholePlaylist, onCheckedChange = vm::setWholePlaylist)
                }
            }
        }
    }
}

private val URL_REGEX = Regex("""https?://\S+""")

@Composable
private fun HomeHeader(engineState: Int, hasNews: Boolean, onNews: () -> Unit, onSettings: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(start = 20.dp, end = 16.dp, top = 12.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.common_v_port),
            style = MaterialTheme.typography.headlineLarge.copy(
                color = scheme.onSurface,
                fontWeight = FontWeight.ExtraBold
            ),
            modifier = Modifier.weight(1f)
        )
        // Holat faqat muammo bo'lganda ko'rsatiladi
        AnimatedVisibility(visible = engineState == 2, enter = fadeIn(), exit = fadeOut()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(
                    modifier = Modifier
                        .glass(RoundedCornerShape(50), tintAlpha = 0.45f)
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(scheme.error))
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.home_screen_yuklovchi_xatosi), style = MaterialTheme.typography.labelLarge)
                }
                Spacer(Modifier.width(10.dp))
            }
        }
        NewsButton(hasNews = hasNews, onClick = onNews)
        Spacer(Modifier.width(8.dp))
        // Sozlamalar yuqorida, yangiliklar yonida: pastdagi panel kundalik amallarga qoladi
        Box(
            modifier = Modifier
                .size(44.dp)
                .glass(CircleShape, tint = scheme.primaryContainer, tintAlpha = 0.4f),
            contentAlignment = Alignment.Center
        ) {
            IconButton(onClick = onSettings, modifier = Modifier.size(44.dp)) {
                Icon(Icons.Rounded.Settings, contentDescription = stringResource(R.string.common_sozlamalar), tint = scheme.primary, modifier = Modifier.size(22.dp))
            }
        }
    }
}

@Composable
private fun FloatingBar(
    onPaste: () -> Unit,
    onVideos: () -> Unit,
    onMusic: () -> Unit,
    videoActive: Int,
    musicActive: Int,
    /** null bo'lsa — oddiy panel; bo'lmasa asosiy tugma "yuklash" ga aylanadi. */
    downloadLabel: String?,
    downloadEnabled: Boolean,
    onDownload: () -> Unit
) {
    val pasteSource = remember { MutableInteractionSource() }
    val downloadSource = remember { MutableInteractionSource() }
    val setSource = remember { MutableInteractionSource() }
    val dlSource = remember { MutableInteractionSource() }
    val side = adaptiveSidePadding()
    Row(
        modifier = Modifier
            .navigationBarsPadding()
            .padding(horizontal = side, vertical = 12.dp)
            .fillMaxWidth()
            .glass(RoundedCornerShape(32.dp), tintAlpha = 0.88f)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Crossfade(targetState = downloadLabel, modifier = Modifier.weight(1f), label = "mainAction") { label ->
            if (label == null) {
                Button(
                    onClick = onPaste,
                    interactionSource = pasteSource,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .pressScale(pasteSource)
                ) {
                    Icon(Icons.Rounded.ContentPaste, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.home_screen_havolani_joylash), style = MaterialTheme.typography.titleMedium, maxLines = 1)
                }
            } else {
                Button(
                    onClick = onDownload,
                    enabled = downloadEnabled,
                    interactionSource = downloadSource,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .pressScale(downloadSource)
                ) {
                    Icon(Icons.Rounded.Download, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(label, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                }
            }
        }
        if (downloadLabel == null) {
            FilledTonalIconButton(
                onClick = onMusic,
                interactionSource = dlSource,
                modifier = Modifier
                    .size(52.dp)
                    .pressScale(dlSource)
            ) {
                BadgedBox(badge = { if (musicActive > 0) Badge { Text("$musicActive") } }) {
                    Icon(Icons.Rounded.LibraryMusic, contentDescription = stringResource(R.string.home_screen_musiqa_yuklashlari))
                }
            }
            FilledTonalIconButton(
                onClick = onVideos,
                interactionSource = setSource,
                modifier = Modifier
                    .size(52.dp)
                    .pressScale(setSource)
            ) {
                BadgedBox(badge = { if (videoActive > 0) Badge { Text("$videoActive") } }) {
                    Icon(Icons.Rounded.VideoLibrary, contentDescription = stringResource(R.string.home_screen_video_yuklashlari))
                }
            }
        }
    }
}

/** Havola domeniga qarab platforma belgisi; noma'lum bo'lsa oddiy havola ikonkasi. */
@Composable
private fun PlatformBadge(url: String) {
    val scheme = MaterialTheme.colorScheme
    val host = if (url.isBlank()) null else runCatching { Uri.parse(url.trim()).host?.lowercase() }.getOrNull()
    val (color, icon) = when {
        host == null -> null to Icons.Rounded.Link
        "youtube" in host || "youtu.be" in host -> Color(0xFFFF0033) to Icons.Rounded.PlayArrow
        "instagram" in host -> Color(0xFFE1306C) to Icons.Rounded.CameraAlt
        "tiktok" in host -> Color(0xFF00BFB3) to Icons.Rounded.MusicNote
        "facebook" in host || "fb.watch" in host -> Color(0xFF1877F2) to Icons.Rounded.ThumbUp
        "twitter" in host || host == "x.com" || host.endsWith(".x.com") -> Color(0xFF1D9BF0) to Icons.Rounded.Tag
        else -> scheme.primary to Icons.Rounded.Public
    }
    if (color == null) {
        Icon(icon, contentDescription = null)
    } else {
        Box(
            Modifier.size(28.dp).clip(CircleShape).background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun UpdateBanner(version: String, onDownload: () -> Unit, onDismiss: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().glass(
            RoundedCornerShape(20.dp),
            tint = MaterialTheme.colorScheme.primaryContainer,
            tintAlpha = 0.85f
        ),
        shape = RoundedCornerShape(20.dp),
        colors = glassCardColors(MaterialTheme.colorScheme.onPrimaryContainer)
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.SystemUpdate, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.home_screen_yangi_versiya_bor), style = MaterialTheme.typography.titleSmall)
                Text("v$version", style = MaterialTheme.typography.bodySmall)
            }
            TextButton(onClick = onDownload) { Text(stringResource(R.string.home_screen_yuklab_olish)) }
            IconButton(onClick = onDismiss) { Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.common_yopish)) }
        }
    }
}

private fun openExternalUrl(context: android.content.Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.common_brauzer_topilmadi), Toast.LENGTH_SHORT).show()
    }
}

@Composable
private fun BulkHeader(bulk: BulkUi, onCancel: () -> Unit, onAll: () -> Unit, onNone: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().glass(RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = glassCardColors()
    ) {
        Column(Modifier.padding(start = 16.dp, top = 12.dp, end = 8.dp, bottom = 8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("${bulk.urls.size} ta havola topildi", style = MaterialTheme.typography.titleSmall)
                    Text(
                        text = if (bulk.selectable) "Kerakli havolalarni belgilang" else "Hammasi navbatga qo'shiladi",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TextButton(onClick = onCancel) { Text(stringResource(R.string.common_bekor_qilish)) }
            }
            if (bulk.selectable) {
                Row {
                    TextButton(onClick = onAll) { Text(stringResource(R.string.home_screen_hammasi)) }
                    TextButton(onClick = onNone) { Text(stringResource(R.string.home_screen_hech_biri)) }
                }
            }
        }
    }
}

@Composable
private fun BulkRow(url: String, checked: Boolean, selectable: Boolean, onToggle: () -> Unit, modifier: Modifier = Modifier) {
    val host = runCatching { Uri.parse(url).host }.getOrNull() ?: url
    Row(
        modifier = modifier
            .fillMaxWidth()
            .glass(RoundedCornerShape(16.dp))
            .let { if (selectable) it.toggleable(value = checked, role = Role.Checkbox, onValueChange = { onToggle() }) else it }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (selectable) {
            Checkbox(checked = checked, onCheckedChange = null)
            Spacer(Modifier.width(12.dp))
        }
        PlatformBadge(url)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(host, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(
                url,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/** Playlistdan kerakli videolarni belgilash oynasi. Hammasi belgilangan bo'lsa, null qaytadi (= hammasi). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlaylistPickerSheet(
    entries: List<PlaylistEntry>,
    initial: Set<Int>?,
    onDone: (Set<Int>?) -> Unit,
    onDismiss: () -> Unit
) {
    var selected by remember { mutableStateOf(initial ?: entries.map { it.index }.toSet()) }
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(stringResource(R.string.home_screen_videolarni_tanlang), style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                Text(
                    "${selected.size} / ${entries.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Row(Modifier.padding(horizontal = 12.dp)) {
                TextButton(onClick = { selected = entries.map { it.index }.toSet() }) { Text(stringResource(R.string.home_screen_hammasi)) }
                TextButton(onClick = { selected = emptySet() }) { Text(stringResource(R.string.home_screen_hech_biri)) }
            }
            LazyColumn(Modifier.weight(1f, fill = false)) {
                items(entries, key = { it.index }, contentType = { "entry" }) { e ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .toggleable(
                                value = e.index in selected,
                                role = Role.Checkbox,
                                onValueChange = { on -> selected = if (on) selected + e.index else selected - e.index }
                            )
                            .padding(horizontal = 20.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(checked = e.index in selected, onCheckedChange = null)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "${e.index}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.width(28.dp)
                        )
                        Column(Modifier.weight(1f)) {
                            Text(e.title, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            e.durationSec?.let {
                                Text(
                                    formatDuration(it),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
            Button(
                onClick = { onDone(if (selected.size == entries.size) null else selected) },
                enabled = selected.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .height(52.dp)
            ) {
                Text("Tayyor (${selected.size})", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun EmptyState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        androidx.compose.foundation.Image(
            bitmap = androidx.compose.ui.graphics.ImageBitmap.imageResource(uz.vohid.vport.R.drawable.vohid_logo),
            contentDescription = null,
            modifier = Modifier.size(132.dp),
            // Piksel uslubi tiniq qolishi uchun yumshatilmaydi
            filterQuality = androidx.compose.ui.graphics.FilterQuality.None
        )
        Spacer(Modifier.height(4.dp))
        Text(stringResource(R.string.home_screen_havola_qoshing), style = MaterialTheme.typography.titleMedium)
        Text(
            text = stringResource(R.string.home_screen_havolani_nusxalang_va_pastdagi_tugma),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 24.dp),
            textAlign = TextAlign.Center
        )
    }
}

internal fun shareFile(context: android.content.Context, item: DownloadItem) {
    val uri = item.savedUri?.let(Uri::parse) ?: return
    val send = Intent(Intent.ACTION_SEND)
        .setType(item.mime ?: "video/*")
        .putExtra(Intent.EXTRA_STREAM, uri)
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    val chooser = Intent.createChooser(send, "Ulashish").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(chooser)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.home_screen_ulashish_uchun_ilova_topilmadi), Toast.LENGTH_SHORT).show()
    }
}

/** Bir nechta faylni birdan ulashadi (Yuklashlardagi tanlash rejimi). */
internal fun shareFiles(context: android.content.Context, items: List<DownloadItem>) {
    val uris = items.mapNotNull { it.savedUri?.let(Uri::parse) }
    if (uris.isEmpty()) {
        Toast.makeText(context, context.getString(R.string.home_screen_ulashish_uchun_fayl_yoq), Toast.LENGTH_SHORT).show()
        return
    }
    val kinds = items.mapNotNull { it.mime?.substringBefore('/') }.distinct()
    val type = if (kinds.size == 1) "${kinds[0]}/*" else "*/*"
    val send = if (uris.size == 1) {
        Intent(Intent.ACTION_SEND).putExtra(Intent.EXTRA_STREAM, uris[0])
    } else {
        Intent(Intent.ACTION_SEND_MULTIPLE).putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(uris))
    }.setType(type).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    val chooser = Intent.createChooser(send, "Ulashish").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(chooser)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.home_screen_ulashish_uchun_ilova_topilmadi), Toast.LENGTH_SHORT).show()
    }
}

internal fun openFile(context: android.content.Context, item: DownloadItem) {
    val uri = item.savedUri?.let(Uri::parse) ?: return
    val intent = Intent(Intent.ACTION_VIEW)
        .setDataAndType(uri, item.mime ?: "*/*")
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.home_screen_faylni_ochadigan_ilova_topilmadi), Toast.LENGTH_SHORT).show()
    }
}
