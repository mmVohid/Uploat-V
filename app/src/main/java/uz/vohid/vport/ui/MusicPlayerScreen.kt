package uz.vohid.vport.ui

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.QueueMusic
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.RepeatOne
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import uz.vohid.vport.R
import uz.vohid.vport.data.MediaFormat
import uz.vohid.vport.download.DownloadItem
import uz.vohid.vport.download.DownloadManager
import uz.vohid.vport.download.Status
import uz.vohid.vport.download.TimeRange
import uz.vohid.vport.media.PlayerConnection

/** Musiqa navbati: tugagan MP3 yuklashlar, yangilari avval. */
fun musicQueue(items: List<DownloadItem>): List<DownloadItem> = items.filter { it.format == MediaFormat.MP3 && it.status == Status.DONE && it.savedUri != null && !it.playlist }
    .sortedByDescending { it.createdAt }

private fun DownloadItem.toMediaItem(): MediaItem = MediaItem.Builder()
    .setMediaId(id)
    .setUri(Uri.parse(savedUri))
    .setMediaMetadata(
        MediaMetadata.Builder()
            .setTitle(title)
            .setArtist(uploader)
            .setArtworkUri(thumbnail?.let(Uri::parse))
            .build()
    )
    .build()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MusicPlayerScreen(id: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val items by DownloadManager.items.collectAsStateWithLifecycle()
    val st by PlayerConnection.state.collectAsStateWithLifecycle()
    val sleepEnd by PlayerConnection.sleepEnd.collectAsStateWithLifecycle()
    val queue = remember(items) { musicQueue(items) }
    var position by remember { mutableLongStateOf(0L) }
    var dragging by remember { mutableStateOf(false) }
    var dragValue by remember { mutableFloatStateOf(0f) }
    var showQueue by remember { mutableStateOf(false) }
    var speedMenu by remember { mutableStateOf(false) }
    var sleepMenu by remember { mutableStateOf(false) }

    // Tanlangan trekni boshlash: shu trek allaqachon chalinayotgan bo'lsa, qayta boshlanmaydi
    LaunchedEffect(id) {
        val prefs = uz.vohid.vport.data.SettingsRepository(context.applicationContext).settings.first()
        PlayerConnection.connect(context) { c ->
            val q = musicQueue(DownloadManager.items.value)
            val start = q.indexOfFirst { it.id == id }
            if (start >= 0 && c.currentMediaItem?.mediaId != id) {
                // Standart sozlamalar faqat yangi navbat boshlanganda qo'llanadi
                c.setPlaybackSpeed(prefs.playerSpeed)
                c.repeatMode = when (prefs.playerRepeat) {
                    1 -> Player.REPEAT_MODE_ONE
                    2 -> Player.REPEAT_MODE_ALL
                    else -> Player.REPEAT_MODE_OFF
                }
                c.shuffleModeEnabled = prefs.playerShuffle
                c.setMediaItems(q.map { it.toMediaItem() }, start, 0L)
                c.prepare()
                c.play()
            }
        }
    }

    // Joylashuvni yangilab turish (faqat chalinayotganda)
    LaunchedEffect(st.playing, st.mediaId) {
        while (true) {
            val c = PlayerConnection.controller
            if (c != null && !dragging) position = c.currentPosition.coerceAtLeast(0L)
            if (!st.playing) break
            delay(250)
        }
    }

    val shownId = st.mediaId ?: id
    val current = queue.firstOrNull { it.id == shownId }
    val duration = st.durationMs
    val title = current?.title ?: st.title.ifBlank { "Fayl topilmadi" }
    val artist = current?.uploader ?: st.artist
    val art = current?.thumbnail ?: st.artwork

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.common_orqaga)) }
            Text(stringResource(R.string.music_player_screen_musiqa), style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(start = 4.dp).weight(1f))
            IconButton(onClick = { showQueue = true }) { Icon(Icons.Rounded.QueueMusic, contentDescription = stringResource(R.string.music_player_screen_navbat)) }
        }
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .widthIn(max = 360.dp)
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(28.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (art != null) {
                    AsyncImage(model = art, contentDescription = title, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                } else {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, modifier = Modifier.size(96.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Spacer(Modifier.height(28.dp))
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, maxLines = 2, overflow = TextOverflow.Ellipsis)
            if (!artist.isNullOrBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(artist, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
        Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
            val shown = if (dragging) dragValue else position.toFloat()
            Slider(
                value = if (duration > 0) shown.coerceIn(0f, duration.toFloat()) else 0f,
                onValueChange = {
                    dragging = true
                    dragValue = it
                },
                onValueChangeFinished = {
                    PlayerConnection.controller?.seekTo(dragValue.toLong())
                    position = dragValue.toLong()
                    dragging = false
                },
                valueRange = 0f..(if (duration > 0) duration.toFloat() else 1f),
                enabled = duration > 0
            )
            Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(TimeRange.format((shown / 1000).toLong()), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(TimeRange.format((duration / 1000).coerceAtLeast(0L)), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { PlayerConnection.controller?.seekToPreviousMediaItem() }, enabled = st.hasPrev, modifier = Modifier.size(64.dp)) {
                Icon(Icons.Rounded.SkipPrevious, contentDescription = stringResource(R.string.music_player_screen_oldingisi), modifier = Modifier.size(36.dp))
            }
            Spacer(Modifier.size(16.dp))
            Box(
                modifier = Modifier.size(76.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = { PlayerConnection.controller?.let { if (it.isPlaying) it.pause() else it.play() } },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        if (st.playing) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = if (st.playing) "To'xtatish" else "Ijro etish",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }
            Spacer(Modifier.size(16.dp))
            IconButton(onClick = { PlayerConnection.controller?.seekToNextMediaItem() }, enabled = st.hasNext, modifier = Modifier.size(64.dp)) {
                Icon(Icons.Rounded.SkipNext, contentDescription = stringResource(R.string.music_player_screen_keyingisi), modifier = Modifier.size(36.dp))
            }
        }
        // Qo'shimcha boshqaruv: aralashtirish, takrorlash, tezlik, uyqu taymeri
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp, top = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val on = MaterialTheme.colorScheme.primary
            val off = MaterialTheme.colorScheme.onSurfaceVariant
            IconButton(onClick = { PlayerConnection.controller?.let { it.shuffleModeEnabled = !it.shuffleModeEnabled } }) {
                Icon(Icons.Rounded.Shuffle, contentDescription = stringResource(R.string.music_player_screen_aralashtirish), tint = if (st.shuffle) on else off)
            }
            IconButton(onClick = {
                PlayerConnection.controller?.let {
                    it.repeatMode = when (it.repeatMode) {
                        Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
                        Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
                        else -> Player.REPEAT_MODE_OFF
                    }
                }
            }) {
                Icon(
                    if (st.repeat == Player.REPEAT_MODE_ONE) Icons.Rounded.RepeatOne else Icons.Rounded.Repeat,
                    contentDescription = stringResource(R.string.music_player_screen_takrorlash),
                    tint = if (st.repeat == Player.REPEAT_MODE_OFF) off else on
                )
            }
            Box {
                IconButton(onClick = { speedMenu = true }) {
                    Icon(Icons.Rounded.Speed, contentDescription = stringResource(R.string.music_player_screen_tezlik), tint = if (st.speed != 1f) on else off)
                }
                DropdownMenu(expanded = speedMenu, onDismissRequest = { speedMenu = false }) {
                    listOf(0.75f, 1f, 1.25f, 1.5f, 2f).forEach { sp ->
                        DropdownMenuItem(
                            text = { Text("${sp}x", color = if (sp == st.speed) on else MaterialTheme.colorScheme.onSurface) },
                            onClick = {
                                PlayerConnection.controller?.setPlaybackSpeed(sp)
                                speedMenu = false
                            }
                        )
                    }
                }
            }
            Box {
                IconButton(onClick = { sleepMenu = true }) {
                    Icon(Icons.Rounded.Bedtime, contentDescription = stringResource(R.string.music_player_screen_uyqu_taymeri), tint = if (sleepEnd != null) on else off)
                }
                DropdownMenu(expanded = sleepMenu, onDismissRequest = { sleepMenu = false }) {
                    listOf(15, 30, 45, 60).forEach { m ->
                        DropdownMenuItem(text = { Text("$m daqiqadan keyin to'xtatish") }, onClick = {
                            PlayerConnection.setSleepTimer(m)
                            sleepMenu = false
                        })
                    }
                    if (sleepEnd != null) {
                        DropdownMenuItem(text = { Text(stringResource(R.string.music_player_screen_taymerni_ochirish)) }, onClick = {
                            PlayerConnection.setSleepTimer(null)
                            sleepMenu = false
                        })
                    }
                }
            }
        }
    }

    if (showQueue) {
        ModalBottomSheet(onDismissRequest = { showQueue = false }) {
            val listState = rememberLazyListState(initialFirstVisibleItemIndex = (st.index - 2).coerceAtLeast(0))
            Text("Navbat · ${st.queue.size} ta", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
            LazyColumn(state = listState, modifier = Modifier.navigationBarsPadding()) {
                itemsIndexed(st.queue, key = { i, e -> "$i-${e.id}" }) { i, e ->
                    val active = i == st.index
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Button) {
                                PlayerConnection.controller?.run {
                                    seekToDefaultPosition(i)
                                    play()
                                }
                            }
                            .padding(horizontal = 24.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            if (active) Icons.Rounded.PlayArrow else Icons.Rounded.MusicNote,
                            contentDescription = null,
                            tint = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            e.title,
                            modifier = Modifier.padding(start = 16.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}

/** Boshqa sahifalarda pastda ko'rinadigan kichik pleer: bosilsa to'liq pleer ochiladi. */
@Composable
fun MiniPlayer(onOpen: (String) -> Unit, modifier: Modifier = Modifier) {
    val st by PlayerConnection.state.collectAsStateWithLifecycle()
    if (!st.hasMedia) return
    val side = adaptiveSidePadding()
    Surface(
        modifier = modifier
            .padding(horizontal = side, vertical = 8.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(role = Role.Button) { st.mediaId?.let(onOpen) },
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 6.dp,
        shadowElevation = 8.dp
    ) {
        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (st.artwork != null) {
                    AsyncImage(model = st.artwork, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                } else {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null)
                }
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(st.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (st.artist.isNotBlank()) {
                    Text(st.artist, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            IconButton(onClick = { PlayerConnection.controller?.let { if (it.isPlaying) it.pause() else it.play() } }) {
                Icon(if (st.playing) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = if (st.playing) "To'xtatish" else "Ijro etish")
            }
            IconButton(onClick = { PlayerConnection.stop() }) {
                Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.common_yopish))
            }
        }
    }
}
