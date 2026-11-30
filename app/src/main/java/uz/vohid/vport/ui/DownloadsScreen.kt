package uz.vohid.vport.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.DragHandle
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SelectAll
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import uz.vohid.vport.R
import uz.vohid.vport.download.DownloadItem
import uz.vohid.vport.download.DownloadManager
import uz.vohid.vport.download.ErrorAction
import uz.vohid.vport.download.Status

/** Barcha yuklashlar: faol va tugaganlar. Tugaganlarni chapga surib o'chirish mumkin. */
@Composable
fun DownloadsScreen(
    format: uz.vohid.vport.data.MediaFormat,
    snackbar: SnackbarHostState,
    onErrorAction: (ErrorAction, String) -> Unit,
    onPlay: (String) -> Unit,
    onBack: () -> Unit
) {
    val allItems by DownloadManager.items.collectAsStateWithLifecycle()
    val isMusic = format == uz.vohid.vport.data.MediaFormat.MP3
    // Video va musiqa alohida sahifalarda ko'rsatiladi
    val items = remember(allItems, format) { allItems.filter { it.format == format } }
    val queue by DownloadManager.queue.collectAsStateWithLifecycle()
    val currentQueue by rememberUpdatedState(queue)
    val hasMini by uz.vohid.vport.media.PlayerConnection.state.collectAsStateWithLifecycle().let { s -> remember { derivedStateOf { s.value.hasMedia } } }
    var query by rememberSaveable { mutableStateOf("") }
    var searching by rememberSaveable { mutableStateOf(false) }
    var sort by rememberSaveable { mutableStateOf(SortMode.NEW) }
    var selected by remember { mutableStateOf(emptySet<String>()) }
    var confirmDelete by remember { mutableStateOf(false) }
    var deleteFiles by remember { mutableStateOf(false) }
    val ordered = remember(items, queue, sort, query) {
        orderForScreen(items, queue, sort).filter { matchesQuery(it, query) }
    }
    val selectionMode = selected.isNotEmpty()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val searchFocus = remember { androidx.compose.ui.focus.FocusRequester() }
    // O'chib ketgan yoki yana faol bo'lgan yuklashlar tanlovdan chiqariladi
    LaunchedEffect(items) {
        val ok = items.filter { !it.isActive }.map { it.id }.toSet()
        if (!ok.containsAll(selected)) selected = selected.filter { it in ok }.toSet()
    }
    androidx.activity.compose.BackHandler(enabled = selectionMode) { selected = emptySet() }
    androidx.activity.compose.BackHandler(enabled = searching && !selectionMode) {
        searching = false
        query = ""
    }
    LaunchedEffect(searching) { if (searching) runCatching { searchFocus.requestFocus() } }
    val listState = rememberLazyListState()
    var draggedId by remember { mutableStateOf<String?>(null) }
    var dragOffset by remember { mutableFloatStateOf(0f) }
    val navBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    // Sudralayotgan qator boshqa navbatdagi qator ustiga yetganda ular o'rin almashadi
    val onDragBy: (String, Float) -> Unit = { id, dy ->
        dragOffset += dy
        val infos = listState.layoutInfo.visibleItemsInfo
        val me = infos.firstOrNull { it.key == id }
        if (me != null) {
            val center = me.offset + me.size / 2f + dragOffset
            val q = currentQueue
            val target = infos.firstOrNull { info ->
                val k = info.key as? String
                k != null && k != id && k in q && center >= info.offset && center <= info.offset + info.size
            }
            if (target != null) {
                DownloadManager.moveInQueue(id, q.indexOf(target.key as String))
                dragOffset -= (target.offset - me.offset)
            }
        }
    }
    if (confirmDelete) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("${selected.size} ta yozuv o'chirilsinmi?") },
            text = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .toggleable(value = deleteFiles, role = Role.Checkbox, onValueChange = { deleteFiles = it }),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    androidx.compose.material3.Checkbox(checked = deleteFiles, onCheckedChange = null)
                    Text(stringResource(R.string.downloads_screen_telefondagi_fayllar_ham_ochirilsin))
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val ids = selected
                    confirmDelete = false
                    selected = emptySet()
                    scope.launch {
                        if (deleteFiles) ids.forEach { DownloadManager.deleteFile(it) }
                        ids.forEach { DownloadManager.remove(it) }
                        snackbar.showSnackbar("${ids.size} ta o'chirildi")
                    }
                }) { Text(stringResource(R.string.common_ochirish)) }
            },
            dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text(stringResource(R.string.common_bekor_qilish)) } }
        )
    }
    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Column(Modifier.statusBarsPadding()) {
                if (selectionMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 4.dp, end = 8.dp, top = 8.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { selected = emptySet() }) {
                            Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.downloads_screen_tanlovni_bekor_qilish))
                        }
                        Text(
                            text = stringResource(R.string.downloads_screen_ta_tanlandi, selected.size),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f).padding(start = 4.dp)
                        )
                        IconButton(onClick = { selected = ordered.filter { !it.isActive }.map { it.id }.toSet() }) {
                            Icon(Icons.Rounded.SelectAll, contentDescription = stringResource(R.string.downloads_screen_hammasini_tanlash))
                        }
                        IconButton(onClick = { shareFiles(context, items.filter { it.id in selected }) }) {
                            Icon(Icons.Rounded.Share, contentDescription = stringResource(R.string.common_ulashish))
                        }
                        IconButton(onClick = {
                            deleteFiles = false
                            confirmDelete = true
                        }) {
                            Icon(Icons.Rounded.Delete, contentDescription = stringResource(R.string.common_ochirish))
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 4.dp, end = 4.dp, top = 8.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.common_orqaga))
                        }
                        Text(
                            text = if (isMusic) "Musiqa yuklashlari" else "Video yuklashlari",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            modifier = Modifier.weight(1f).padding(start = 4.dp)
                        )
                        if (items.isNotEmpty()) {
                            IconButton(onClick = {
                                searching = !searching
                                if (!searching) query = ""
                            }) {
                                Icon(Icons.Rounded.Search, contentDescription = stringResource(R.string.downloads_screen_qidirish))
                            }
                            var sortMenu by remember { mutableStateOf(false) }
                            Box {
                                IconButton(onClick = { sortMenu = true }) {
                                    Icon(Icons.Rounded.FilterList, contentDescription = stringResource(R.string.downloads_screen_tartiblash))
                                }
                                androidx.compose.material3.DropdownMenu(expanded = sortMenu, onDismissRequest = { sortMenu = false }) {
                                    SortMode.entries.forEach { m ->
                                        androidx.compose.material3.DropdownMenuItem(
                                            text = {
                                                Text(
                                                    m.label,
                                                    color = if (m == sort) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                                )
                                            },
                                            trailingIcon = {
                                                if (m == sort) Icon(Icons.Rounded.Check, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                            },
                                            onClick = {
                                                sort = m
                                                sortMenu = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        if (items.any { !it.isActive }) {
                            IconButton(onClick = { DownloadManager.clearFinished(format) }) {
                                Icon(Icons.Rounded.DeleteSweep, contentDescription = stringResource(R.string.downloads_screen_tugaganlarni_tozalash))
                            }
                        }
                    }
                }
                AnimatedVisibility(visible = searching && !selectionMode) {
                    androidx.compose.material3.OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp)
                            .focusRequester(searchFocus),
                        placeholder = { Text(stringResource(R.string.downloads_screen_nom_yoki_muallif_boyicha_qidirish)) },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        trailingIcon = {
                            if (query.isNotEmpty()) {
                                IconButton(onClick = { query = "" }) { Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.common_tozalash)) }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }
        }
    ) { pad ->
        if (items.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(pad), contentAlignment = Alignment.Center) {
                androidx.compose.foundation.layout.Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        Modifier.size(88.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.CloudDownload,
                            contentDescription = null,
                            modifier = Modifier.size(44.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Text(if (isMusic) "Hozircha musiqa yo'q" else "Hozircha video yo'q", style = MaterialTheme.typography.titleMedium)
                    Text(
                        if (isMusic) "Yuklangan musiqalar shu yerda chiqadi" else "Yuklangan videolar shu yerda chiqadi",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            val side = adaptiveSidePadding()
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = side,
                    end = side,
                    top = pad.calculateTopPadding() + 8.dp,
                    bottom = 24.dp + navBottom + if (hasMini) 80.dp else 0.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (ordered.isEmpty()) {
                    item(key = "empty") {
                        Text(
                            stringResource(R.string.common_hech_narsa_topilmadi),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(top = 32.dp)
                        )
                    }
                }
                itemsIndexed(ordered, key = { _, it -> it.id }, contentType = { _, _ -> "download" }) { index, item ->
                    val pos = queue.indexOf(item.id).takeIf { it >= 0 && item.status == Status.QUEUED }?.plus(1)
                    val dragged = draggedId == item.id
                    val handle: (@Composable () -> Unit)? = if (pos != null && queue.size > 1) {
                        {
                            DragHandleBox(
                                onStart = {
                                    draggedId = item.id
                                    dragOffset = 0f
                                },
                                onDrag = { onDragBy(item.id, it) },
                                onEnd = {
                                    draggedId = null
                                    dragOffset = 0f
                                }
                            )
                        }
                    } else {
                        null
                    }
                    SwipeDownloadRow(
                        item = item,
                        index = index,
                        snackbar = snackbar,
                        onErrorAction = { onErrorAction(it, item.id) },
                        onPlay = { onPlay(item.id) },
                        queuePos = pos,
                        onMoveToFront = { DownloadManager.moveToFront(item.id) },
                        dragHandle = handle,
                        selectionMode = selectionMode,
                        selected = item.id in selected,
                        onToggle = {
                            if (!item.isActive) selected = if (item.id in selected) selected - item.id else selected + item.id
                        },
                        modifier = if (dragged) {
                            Modifier.zIndex(1f).graphicsLayer {
                                translationY = dragOffset
                                scaleX = 1.03f
                                scaleY = 1.03f
                            }
                        } else {
                            Modifier.animateItem()
                        }
                    )
                }
            }
        }
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun SwipeDownloadRow(
    item: DownloadItem,
    index: Int,
    snackbar: SnackbarHostState,
    onErrorAction: (ErrorAction) -> Unit,
    queuePos: Int?,
    onPlay: () -> Unit,
    onMoveToFront: () -> Unit,
    dragHandle: (@Composable () -> Unit)?,
    selectionMode: Boolean,
    selected: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart && !item.isActive) {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                DownloadManager.remove(item.id)
                scope.launch {
                    val result = snackbar.showSnackbar(
                        message = stringResource(R.string.downloads_screen_ochirildi),
                        actionLabel = stringResource(R.string.common_qaytarish),
                        duration = SnackbarDuration.Short
                    )
                    if (result == SnackbarResult.ActionPerformed) DownloadManager.restore(item)
                }
                true
            } else {
                false
            }
        }
    )
    SwipeToDismissBox(
        state = dismissState,
        modifier = modifier,
        enableDismissFromStartToEnd = false,
        enableDismissFromEndToStart = !item.isActive && !selectionMode,
        backgroundContent = {
            // Karta yarim shaffof: fon faqat surish paytida chizilsin, aks holda orqadan ko'rinib turadi
            if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.errorContainer)
                        .padding(end = 24.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Icon(
                        Icons.Rounded.Delete,
                        contentDescription = stringResource(R.string.common_ochirish),
                        tint = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }
    ) {
        var shown by rememberSaveable(item.id) { mutableStateOf(index > 6) }
        LaunchedEffect(item.id) {
            if (!shown) {
                delay(index * 60L)
                shown = true
            }
        }
        AnimatedVisibility(
            visible = shown,
            enter = fadeIn(tween(350)) + slideInVertically(tween(350)) { it / 4 }
        ) {
            Box(
                Modifier.combinedClickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onLongClickLabel = stringResource(R.string.a11y_select_item),
                    onClick = { if (selectionMode) onToggle() },
                    // Uzoq bosilsa, tugagan yuklash tanlanadi va tanlash rejimi yoqiladi
                    onLongClick = {
                        if (!item.isActive) {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onToggle()
                        }
                    }
                )
            ) {
                DownloadRow(
                    item = item,
                    onCancel = { DownloadManager.cancel(item.id) },
                    onRetry = { DownloadManager.retry(item.id) },
                    onOpen = { openFile(context, item) },
                    onRemove = { DownloadManager.remove(item.id) },
                    onErrorAction = onErrorAction,
                    // Bitta video fayli ilova ichida ijro etiladi; playlist yoki boshqa turdagi fayllar tashqi ilovada
                    onPlay = if (!item.playlist && (item.mime?.startsWith("video") == true || item.mime?.startsWith("audio") == true)) onPlay else null,
                    queuePos = queuePos,
                    onMoveToFront = onMoveToFront,
                    dragHandle = dragHandle
                )
                if (selectionMode) {
                    // Tanlash rejimida ichki tugmalar bosilmaydi: butun karta tanlash uchun
                    Box(
                        Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null, role = Role.Checkbox) { onToggle() }
                    )
                }
                if (selected) {
                    Box(
                        Modifier
                            .matchParentSize()
                            .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(20.dp))
                    )
                    Box(
                        Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                            .size(24.dp)
                            .background(MaterialTheme.colorScheme.primary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = stringResource(R.string.downloads_screen_tanlangan), tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

/** Ekrandagi tartib: avval ishlayotganlar, keyin navbat tartibida kutayotganlar, so'ng tugaganlar. */
private fun orderForScreen(items: List<DownloadItem>, queue: List<String>, sort: SortMode): List<DownloadItem> {
    val byId = items.associateBy { it.id }
    val running = items.filter { it.status == Status.RUNNING }
    val queued = queue.mapNotNull { byId[it] }.filter { it.status == Status.QUEUED }
    val queuedIds = queued.map { it.id }.toSet()
    // Ma'lumoti olinayotgan (hali navbatga kirmagan) yuklashlar navbat oxirida turadi
    val pending = items.filter { it.status == Status.QUEUED && it.id !in queuedIds }
    val rest = sortFinished(items.filter { !it.isActive }, sort)
    return running + queued + pending + rest
}

/** Navbatdagi qatorni ushlab sudrash uchun tutqich. */
@Composable
private fun DragHandleBox(onStart: () -> Unit, onDrag: (Float) -> Unit, onEnd: () -> Unit) {
    val start by rememberUpdatedState(onStart)
    val drag by rememberUpdatedState(onDrag)
    val end by rememberUpdatedState(onEnd)
    Box(
        modifier = Modifier
            .size(48.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { start() },
                    onDrag = { change, amount ->
                        change.consume()
                        drag(amount.y)
                    },
                    onDragEnd = { end() },
                    onDragCancel = { end() }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Rounded.DragHandle,
            contentDescription = stringResource(R.string.downloads_screen_tartibni_ozgartirish_sudrang),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
