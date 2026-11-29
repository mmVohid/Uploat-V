package uz.vohid.uploatv.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.yausername.youtubedl_android.YoutubeDL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uz.vohid.uploatv.UploatApp
import uz.vohid.uploatv.download.DownloadManager
import uz.vohid.uploatv.download.EngineUpdater
import uz.vohid.uploatv.download.formatBytes
import java.io.File
import uz.vohid.uploatv.data.AppSettings
import uz.vohid.uploatv.data.Quality
import uz.vohid.uploatv.data.SettingsRepository
import uz.vohid.uploatv.data.ThemeMode

data class EngineUi(
    val version: String? = null,
    val updating: Boolean = false,
    val message: String? = null,
    val messageOk: Boolean = true,
)

/** "Yangilanishni tekshirish" holati (Ilova haqida sahifasi). */
data class UpdateCheckUi(val checking: Boolean = false, val message: String? = null)

data class CacheUi(
    val bytes: Long? = null,
    val busy: Boolean = false,
    val message: String? = null,
)

class SettingsViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = SettingsRepository(app)

    val settings: StateFlow<AppSettings> = SettingsRepository.shared(app)

    private val _engine = MutableStateFlow(EngineUi())
    val engine: StateFlow<EngineUi> = _engine.asStateFlow()

    private val _cache = MutableStateFlow(CacheUi())
    val cache: StateFlow<CacheUi> = _cache.asStateFlow()

    private val _updateCheck = MutableStateFlow(UpdateCheckUi())
    val updateCheck: StateFlow<UpdateCheckUi> = _updateCheck.asStateFlow()

    init {
        loadVersion()
    }

    fun setAccent(a: uz.vohid.uploatv.data.AccentColor) = viewModelScope.launch { repo.setAccent(a) }
    fun markSettingsGuideSeen() = viewModelScope.launch { repo.setSettingsGuideSeen() }
    fun setLockDownloads(on: Boolean) = viewModelScope.launch { repo.setLockDownloads(on) }
    fun setExtraArgs(v: String) = viewModelScope.launch { repo.setExtraArgs(v) }
    fun resetPage(page: String) = viewModelScope.launch { repo.resetPage(page) }
    fun resetAll() = viewModelScope.launch { repo.resetAll() }
    fun setAmoled(on: Boolean) = viewModelScope.launch { repo.setAmoled(on) }
    fun setDoneVibration(v: uz.vohid.uploatv.data.DoneVibration) = viewModelScope.launch { repo.setDoneVibration(v) }

    fun markNewsSeen() {
        viewModelScope.launch { repo.setChangelogSeen(Changelog.LATEST_ID) }
    }

    fun setPreciseCut(on: Boolean) = viewModelScope.launch { repo.setPreciseCut(on) }
    fun setNotifyOnError(on: Boolean) = viewModelScope.launch { repo.setNotifyOnError(on) }
    fun setQuietEnabled(on: Boolean) = viewModelScope.launch { repo.setQuietEnabled(on) }
    fun setQuietStart(min: Int) = viewModelScope.launch { repo.setQuietStart(min) }
    fun setQuietEnd(min: Int) = viewModelScope.launch { repo.setQuietEnd(min) }
    fun setDoneSound(v: String) = viewModelScope.launch { repo.setDoneSound(v) }
    fun setErrorSound(v: String) = viewModelScope.launch { repo.setErrorSound(v) }
    fun setNotifySummary(on: Boolean) = viewModelScope.launch { repo.setNotifySummary(on) }
    fun setNotifyProgressActions(on: Boolean) = viewModelScope.launch { repo.setNotifyProgressActions(on) }
    fun setNotifyResultActions(on: Boolean) = viewModelScope.launch { repo.setNotifyResultActions(on) }
    fun setNotifyDetail(on: Boolean) = viewModelScope.launch { repo.setNotifyDetail(on) }
    fun setPlayerSpeed(v: Float) = viewModelScope.launch { repo.setPlayerSpeed(v) }
    fun setPlayerRepeat(v: Int) = viewModelScope.launch { repo.setPlayerRepeat(v) }
    fun setPlayerShuffle(on: Boolean) = viewModelScope.launch { repo.setPlayerShuffle(on) }

    /** Tarixdagi yuklab olingan fayllarning jami hajmi (video, musiqa). */
    data class StorageUi(val video: Long? = null, val music: Long? = null)
    private val _storage = MutableStateFlow(StorageUi())
    val storage: StateFlow<StorageUi> = _storage.asStateFlow()

    fun refreshStorage() {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            val resolver = getApplication<Application>().contentResolver
            fun size(uri: String): Long = runCatching {
                resolver.query(android.net.Uri.parse(uri), arrayOf(android.provider.OpenableColumns.SIZE), null, null, null)?.use {
                    if (it.moveToFirst() && !it.isNull(0)) it.getLong(0) else 0L
                } ?: 0L
            }.getOrDefault(0L)
            val done = uz.vohid.uploatv.download.DownloadManager.items.value
                .filter { it.status == uz.vohid.uploatv.download.Status.DONE && it.savedUri != null && !it.playlist }
            val music = done.filter { it.format == uz.vohid.uploatv.data.MediaFormat.MP3 }.sumOf { size(it.savedUri!!) }
            val video = done.filter { it.format != uz.vohid.uploatv.data.MediaFormat.MP3 }.sumOf { size(it.savedUri!!) }
            _storage.value = StorageUi(video, music)
        }
    }

    fun setMusicQuality(q: uz.vohid.uploatv.data.MusicQuality) = viewModelScope.launch { repo.setMusicQuality(q) }
    fun setMusicCover(on: Boolean) = viewModelScope.launch { repo.setMusicCover(on) }
    fun setMusicTree(uri: String?) = viewModelScope.launch { repo.setMusicTree(uri) }
    fun setFormat(f: uz.vohid.uploatv.data.MediaFormat) = viewModelScope.launch { repo.setFormat(f) }
    fun setSkipDownloaded(on: Boolean) = viewModelScope.launch { repo.setSkipDownloaded(on) }
    fun setFragmentThreads(n: Int) = viewModelScope.launch { repo.setFragmentThreads(n) }
    fun setBulkMode(m: uz.vohid.uploatv.data.BulkMode) = viewModelScope.launch { repo.setBulkMode(m) }
    fun setUpdateCheck(on: Boolean) = viewModelScope.launch { repo.setUpdateCheck(on) }

    /** Qo'lda tekshirish: natija matn sifatida ko'rsatiladi. */
    fun checkUpdateNow() {
        if (_updateCheck.value.checking) return
        viewModelScope.launch {
            _updateCheck.value = UpdateCheckUi(checking = true)
            val saved = repo.settings.first()
            val latest = when (val r = uz.vohid.uploatv.update.UpdateChecker.check(saved.latestEtag)) {
                is uz.vohid.uploatv.update.UpdateChecker.Result.Fresh -> r.release?.also {
                    repo.setLatestRelease(it.version, it.url, r.etag)
                }
                uz.vohid.uploatv.update.UpdateChecker.Result.NotModified -> {
                    repo.touchUpdateCheck()
                    val v = saved.latestVersion
                    val u = saved.latestUrl
                    if (v != null && u != null) uz.vohid.uploatv.update.UpdateChecker.Release(v, u) else null
                }
                uz.vohid.uploatv.update.UpdateChecker.Result.Failed -> null
            }
            val current = uz.vohid.uploatv.BuildConfig.VERSION_NAME
            val message = when {
                latest == null -> "Tekshirib bo'lmadi. Internetni tekshiring"
                else -> {
                    when {
                        uz.vohid.uploatv.update.UpdateChecker.isNewer(latest.version, current) ->
                            "Yangi versiya bor: v${latest.version}"
                        uz.vohid.uploatv.update.UpdateChecker.parseVersion(current) == null ->
                            "Sinov versiyasi. Oxirgi reliz: v${latest.version}"
                        else -> "Eng so'nggi versiya o'rnatilgan"
                    }
                }
            }
            _updateCheck.value = UpdateCheckUi(message = message)
        }
    }

    fun setTheme(mode: ThemeMode) = viewModelScope.launch { repo.setTheme(mode) }
    fun setDefaultQuality(q: Quality) = viewModelScope.launch { repo.setDefaultQuality(q) }
    fun setNotifyOnDone(on: Boolean) = viewModelScope.launch { repo.setNotifyOnDone(on) }
    fun setSaveTree(uri: String?) = viewModelScope.launch { repo.setSaveTree(uri) }
    fun setIncognito(on: Boolean) = viewModelScope.launch { repo.setIncognito(on) }
    fun setYtdlpChannel(c: uz.vohid.uploatv.data.EngineChannel) = viewModelScope.launch { repo.setYtdlpChannel(c) }
    fun setCustomFileName(v: String) = viewModelScope.launch { repo.setCustomFileName(v.trim()) }

    fun rollbackEngine() {
        if (_engine.value.updating) return
        _engine.update { it.copy(updating = true, message = null) }
        viewModelScope.launch {
            val result = EngineUpdater.rollback(getApplication())
            _engine.update { it.copy(updating = false, message = result.message, messageOk = result.ok) }
            loadVersion()
        }
    }
    fun setClipShortcut(on: Boolean) = viewModelScope.launch {
        repo.setClipShortcut(on)
        uz.vohid.uploatv.quick.QuickNotifications.syncShortcut(getApplication(), on)
    }
    fun setMaxParallel(n: Int) = viewModelScope.launch { repo.setMaxParallel(n) }
    fun setSpeedLimit(l: uz.vohid.uploatv.data.SpeedLimit) = viewModelScope.launch { repo.setSpeedLimit(l) }
    fun setFileNameTemplate(t: uz.vohid.uploatv.data.FileNameTemplate) = viewModelScope.launch { repo.setFileNameTemplate(t) }
    fun setAutoCookies(on: Boolean) = viewModelScope.launch { repo.setAutoCookies(on) }
    fun setNetworkMode(m: uz.vohid.uploatv.data.NetworkMode) = viewModelScope.launch { repo.setNetworkMode(m) }
    fun setRetention(r: uz.vohid.uploatv.data.Retention) = viewModelScope.launch {
        repo.setRetention(r)
        DownloadManager.cleanup()
    }

    // ---------- Kesh ----------

    private fun cacheDirs(): List<File> {
        val app = getApplication<Application>()
        return listOf(app.cacheDir, File(app.getExternalFilesDir(null) ?: app.filesDir, "tmp"))
    }

    fun refreshCache() {
        viewModelScope.launch {
            val size = withContext(Dispatchers.IO) {
                cacheDirs().sumOf { dir -> dir.walkTopDown().filter { it.isFile }.sumOf { it.length() } }
            }
            _cache.update { it.copy(bytes = size) }
        }
    }

    fun clearCache() {
        if (_cache.value.busy) return
        if (DownloadManager.items.value.any { it.isActive }) {
            _cache.update { it.copy(message = "Yuklash davom etayotganda keshni tozalab bo'lmaydi") }
            return
        }
        _cache.update { it.copy(busy = true, message = null) }
        viewModelScope.launch {
            val freed = withContext(Dispatchers.IO) {
                var total = 0L
                val dirs = cacheDirs()
                dirs.forEach { dir ->
                    total += dir.walkTopDown().filter { it.isFile }.sumOf { it.length() }
                }
                // Papkalarning o'zi qoladi, ichidagilari o'chadi
                dirs[0].listFiles()?.forEach { it.deleteRecursively() }
                dirs[1].deleteRecursively()
                total
            }
            _cache.update { CacheUi(bytes = 0L, busy = false, message = "${formatBytes(freed)} tozalandi") }
        }
    }

    private fun loadVersion() {
        viewModelScope.launch {
            // Ilova o'zi yangilagan versiya bo'lsa shuni, bo'lmasa ilova ichidagi versiyani ko'rsatamiz
            val own = repo.settings.first().ytdlpVersion
            val v = own ?: withContext(Dispatchers.IO) {
                runCatching {
                    UploatApp.awaitEngine()
                    YoutubeDL.getInstance().version(getApplication())
                }.getOrNull()
            }
            _engine.update { it.copy(version = v ?: "noma'lum") }
        }
    }

    fun updateEngine() {
        if (_engine.value.updating) return
        _engine.update { it.copy(updating = true, message = null) }
        viewModelScope.launch {
            val result = EngineUpdater.update(getApplication())
            _engine.update { it.copy(updating = false, message = result.message, messageOk = result.ok) }
            loadVersion()
        }
    }

    fun setAutoUpdate(on: Boolean) = viewModelScope.launch { repo.setAutoUpdate(on) }

    /**
     * Birinchi ishga tushishdagi so'rov javobi. [accepted] bo'lsa yt-dlp avtomatik yangilanadi
     * va hozir ham bir marta yangilanadi.
     */
    fun finishOnboarding(accepted: Boolean) {
        viewModelScope.launch { repo.finishOnboarding(autoUpdate = accepted, autoCookies = accepted) }
        if (accepted) EngineUpdater.updateInBackground(getApplication())
    }
}
