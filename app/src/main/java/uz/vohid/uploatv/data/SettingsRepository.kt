package uz.vohid.uploatv.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {

    companion object {
        private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        @Volatile
        private var hot: StateFlow<AppSettings>? = null

        /**
         * Butun jarayon uchun bitta umumiy sozlamalar oqimi: ilova ochilishida fonda oldindan yuklanadi,
         * ekranlar va ViewModel'lar har biri alohida xaritalamaydi. Yozishdan keyin o'qish aniq bo'lishi
         * kerak joylarda (masalan, `first()`) oddiy [settings] ishlatiladi.
         */
        fun shared(context: Context): StateFlow<AppSettings> = hot ?: synchronized(this) {
            hot ?: SettingsRepository(context.applicationContext).settings
                .stateIn(scope, SharingStarted.Eagerly, AppSettings())
                .also { hot = it }
        }
    }

    private object Keys {
        val THEME = stringPreferencesKey("theme")
        val QUALITY = stringPreferencesKey("default_quality")
        val SAVE_TREE = stringPreferencesKey("save_tree_uri")
        val ONBOARDING = booleanPreferencesKey("onboarding_done")
        val AUTO_UPDATE = booleanPreferencesKey("auto_update_ytdlp")
        val LAST_UPDATE = longPreferencesKey("last_update_ms")
        val YTDLP_VERSION = stringPreferencesKey("ytdlp_version")
        val NOTIFY_DONE = booleanPreferencesKey("notify_on_done")
        val INCOGNITO = booleanPreferencesKey("incognito")
        val AUTO_COOKIES = booleanPreferencesKey("auto_cookies")
        val YTDLP_NIGHTLY = booleanPreferencesKey("ytdlp_nightly")
        val YTDLP_CHANNEL = stringPreferencesKey("ytdlp_channel")
        val YTDLP_PREV = stringPreferencesKey("ytdlp_prev_version")
        val CUSTOM_NAME = stringPreferencesKey("custom_file_name")
        val WIFI_ONLY = booleanPreferencesKey("wifi_only") // eski sozlama: faqat ko'chirish uchun
        val NETWORK_MODE = stringPreferencesKey("network_mode")
        val ENGINE_BANNER_DISMISSED = stringPreferencesKey("engine_banner_dismissed")
        val RETENTION = stringPreferencesKey("history_retention")
        val CLIP_SHORTCUT = booleanPreferencesKey("clip_shortcut")
        val MAX_PARALLEL = intPreferencesKey("max_parallel")
        val BULK_MODE = stringPreferencesKey("bulk_mode")
        val UPDATE_CHECK = booleanPreferencesKey("update_check")
        val LAST_APP_UPDATE_CHECK = longPreferencesKey("last_app_update_check")
        val LATEST_VERSION = stringPreferencesKey("latest_version")
        val LATEST_URL = stringPreferencesKey("latest_url")
        val CHANGELOG_SEEN = stringPreferencesKey("changelog_seen")
        val ACCENT = stringPreferencesKey("accent_color")
        val AMOLED = booleanPreferencesKey("amoled")
        val DONE_VIBRATION = stringPreferencesKey("done_vibration")
        val LATEST_ETAG = stringPreferencesKey("latest_etag")
        val DISMISSED_VERSION = stringPreferencesKey("dismissed_version")
        val SPEED_LIMIT = stringPreferencesKey("speed_limit")
        val FRAGMENT_THREADS = intPreferencesKey("fragment_threads")
        val SKIP_DOWNLOADED = booleanPreferencesKey("skip_downloaded")
        val FORMAT = stringPreferencesKey("media_format")
        val MUSIC_QUALITY = stringPreferencesKey("music_quality")
        val MUSIC_COVER = booleanPreferencesKey("music_cover")
        val MUSIC_TREE = stringPreferencesKey("music_tree")
        val FILE_TEMPLATE = stringPreferencesKey("file_name_template")
        val PRECISE_CUT = booleanPreferencesKey("precise_cut")
        val NOTIFY_ERROR = booleanPreferencesKey("notify_on_error")
        val QUIET_ON = booleanPreferencesKey("quiet_on")
        val QUIET_START = intPreferencesKey("quiet_start")
        val QUIET_END = intPreferencesKey("quiet_end")
        val DONE_SOUND = stringPreferencesKey("done_sound")
        val ERROR_SOUND = stringPreferencesKey("error_sound")
        val NOTIFY_SUMMARY = booleanPreferencesKey("notify_summary")
        val NOTIFY_PROGRESS_ACTIONS = booleanPreferencesKey("notify_progress_actions")
        val NOTIFY_RESULT_ACTIONS = booleanPreferencesKey("notify_result_actions")
        val NOTIFY_DETAIL = booleanPreferencesKey("notify_detail")
        val PLAYER_SPEED = floatPreferencesKey("player_speed")
        val PLAYER_REPEAT = intPreferencesKey("player_repeat")
        val PLAYER_SHUFFLE = booleanPreferencesKey("player_shuffle")
        val EXTRA_ARGS = stringPreferencesKey("extra_args")
        val LOCK_DOWNLOADS = booleanPreferencesKey("lock_downloads")
        val GUIDE_SEEN = booleanPreferencesKey("settings_guide_seen")
    }

    val settings: Flow<AppSettings> = context.dataStore.data.map { p ->
        AppSettings(
            themeMode = p[Keys.THEME].toEnum(ThemeMode.SYSTEM),
            defaultQuality = p[Keys.QUALITY].toEnum(Quality.BEST),
            saveTreeUri = p[Keys.SAVE_TREE],
            loaded = true,
            onboardingDone = p[Keys.ONBOARDING] ?: false,
            autoUpdateYtdlp = p[Keys.AUTO_UPDATE] ?: false,
            lastUpdateMs = p[Keys.LAST_UPDATE] ?: 0L,
            ytdlpVersion = p[Keys.YTDLP_VERSION],
            notifyOnDone = p[Keys.NOTIFY_DONE] ?: true,
            incognito = p[Keys.INCOGNITO] ?: false,
            autoCookies = p[Keys.AUTO_COOKIES] ?: false,
            ytdlpChannel = p[Keys.YTDLP_CHANNEL].toEnum(if (p[Keys.YTDLP_NIGHTLY] == true) EngineChannel.NIGHTLY else EngineChannel.STABLE),
            ytdlpPrevVersion = p[Keys.YTDLP_PREV],
            customFileName = p[Keys.CUSTOM_NAME] ?: "{title} [{id}]",
            networkMode = p[Keys.NETWORK_MODE].toEnum(
                if (p[Keys.WIFI_ONLY] == true) NetworkMode.WIFI else NetworkMode.ANY,
            ),
            engineBannerDismissed = p[Keys.ENGINE_BANNER_DISMISSED] ?: "",
            historyRetention = p[Keys.RETENTION].toEnum(Retention.FOREVER),
            clipShortcut = p[Keys.CLIP_SHORTCUT] ?: false,
            maxParallel = (p[Keys.MAX_PARALLEL] ?: 2).coerceIn(1, 3),
            bulkMode = p[Keys.BULK_MODE].toEnum(BulkMode.MANUAL),
            updateCheck = p[Keys.UPDATE_CHECK] ?: true,
            lastUpdateCheck = p[Keys.LAST_APP_UPDATE_CHECK] ?: 0L,
            latestVersion = p[Keys.LATEST_VERSION],
            latestUrl = p[Keys.LATEST_URL],
            changelogSeen = p[Keys.CHANGELOG_SEEN] ?: "",
            accent = p[Keys.ACCENT].toEnum(AccentColor.MONO),
            amoled = p[Keys.AMOLED] ?: false,
            doneVibration = p[Keys.DONE_VIBRATION].toEnum(DoneVibration.SHORT),
            latestEtag = p[Keys.LATEST_ETAG],
            dismissedVersion = p[Keys.DISMISSED_VERSION],
            speedLimit = p[Keys.SPEED_LIMIT].toEnum(SpeedLimit.NONE),
            skipDownloaded = p[Keys.SKIP_DOWNLOADED] ?: true,
            // Sozlamalarda tanlov hozircha yo'q: tur har yuklashda (pastdagi tugma, ulashish varianti) belgilanadi.
            // Kalit va setFormat saqlab qolingan, tanlov qaytarilsa shu yerda o'qiladi.
            format = MediaFormat.MP4,
            musicQuality = p[Keys.MUSIC_QUALITY].toEnum(MusicQuality.BEST),
            musicCover = p[Keys.MUSIC_COVER] ?: true,
            musicTreeUri = p[Keys.MUSIC_TREE],
            fragmentThreads = (p[Keys.FRAGMENT_THREADS] ?: 4).takeIf { it in FRAGMENT_OPTIONS } ?: 4,
            fileNameTemplate = p[Keys.FILE_TEMPLATE].toEnum(FileNameTemplate.TITLE_ID),
            preciseCut = p[Keys.PRECISE_CUT] ?: false,
            notifyOnError = p[Keys.NOTIFY_ERROR] ?: true,
            quietEnabled = p[Keys.QUIET_ON] ?: false,
            quietStart = (p[Keys.QUIET_START] ?: (23 * 60)).coerceIn(0, 1439),
            quietEnd = (p[Keys.QUIET_END] ?: (7 * 60)).coerceIn(0, 1439),
            doneSound = p[Keys.DONE_SOUND] ?: "",
            errorSound = p[Keys.ERROR_SOUND] ?: "",
            notifySummary = p[Keys.NOTIFY_SUMMARY] ?: false,
            notifyProgressActions = p[Keys.NOTIFY_PROGRESS_ACTIONS] ?: true,
            notifyResultActions = p[Keys.NOTIFY_RESULT_ACTIONS] ?: true,
            notifyDetail = p[Keys.NOTIFY_DETAIL] ?: true,
            playerSpeed = (p[Keys.PLAYER_SPEED] ?: 1f).takeIf { it in PLAYER_SPEEDS } ?: 1f,
            playerRepeat = (p[Keys.PLAYER_REPEAT] ?: 0).coerceIn(0, 2),
            playerShuffle = p[Keys.PLAYER_SHUFFLE] ?: false,
            extraArgs = p[Keys.EXTRA_ARGS] ?: "",
            lockDownloads = p[Keys.LOCK_DOWNLOADS] ?: false,
            settingsGuideSeen = p[Keys.GUIDE_SEEN] ?: false,
        )
    }

    /** Birinchi ishga tushishdagi so'rov yakunlandi; [autoUpdate] — yt-dlp yangilashga ruxsat. */
    suspend fun finishOnboarding(autoUpdate: Boolean, autoCookies: Boolean) = context.dataStore.edit {
        it[Keys.ONBOARDING] = true
        it[Keys.AUTO_UPDATE] = autoUpdate
        it[Keys.AUTO_COOKIES] = autoCookies
    }
    suspend fun setYtdlpChannel(c: EngineChannel) = context.dataStore.edit {
        it[Keys.YTDLP_CHANNEL] = c.name
        it.remove(Keys.YTDLP_NIGHTLY)
    }
    suspend fun setYtdlpPrevVersion(v: String?) = context.dataStore.edit { if (v == null) it.remove(Keys.YTDLP_PREV) else it[Keys.YTDLP_PREV] = v }
    suspend fun setCustomFileName(v: String) = context.dataStore.edit { it[Keys.CUSTOM_NAME] = v }
    suspend fun setEngineBannerDismissed(tag: String) = context.dataStore.edit { it[Keys.ENGINE_BANNER_DISMISSED] = tag }
    suspend fun setNetworkMode(m: NetworkMode) = context.dataStore.edit { it[Keys.NETWORK_MODE] = m.name }
    suspend fun setRetention(r: Retention) = context.dataStore.edit { it[Keys.RETENTION] = r.name }
    suspend fun setBulkMode(m: BulkMode) = context.dataStore.edit { it[Keys.BULK_MODE] = m.name }
    suspend fun setUpdateCheck(on: Boolean) = context.dataStore.edit { it[Keys.UPDATE_CHECK] = on }
    suspend fun setLatestRelease(version: String, url: String, etag: String?) = context.dataStore.edit {
        it[Keys.LATEST_VERSION] = version
        it[Keys.LATEST_URL] = url
        if (etag != null) it[Keys.LATEST_ETAG] = etag else it.remove(Keys.LATEST_ETAG)
        it[Keys.LAST_APP_UPDATE_CHECK] = System.currentTimeMillis()
    }

    /** Tekshiruv bo'ldi, lekin o'zgarish yo'q: faqat vaqt belgilanadi. */
    suspend fun touchUpdateCheck() = context.dataStore.edit {
        it[Keys.LAST_APP_UPDATE_CHECK] = System.currentTimeMillis()
    }
    suspend fun setAccent(a: AccentColor) = context.dataStore.edit { it[Keys.ACCENT] = a.name }
    suspend fun setAmoled(on: Boolean) = context.dataStore.edit { it[Keys.AMOLED] = on }
    suspend fun setDoneVibration(v: DoneVibration) = context.dataStore.edit { it[Keys.DONE_VIBRATION] = v.name }
    suspend fun setChangelogSeen(id: String) = context.dataStore.edit { it[Keys.CHANGELOG_SEEN] = id }
    suspend fun dismissUpdate(version: String) = context.dataStore.edit { it[Keys.DISMISSED_VERSION] = version }
    suspend fun setMaxParallel(n: Int) = context.dataStore.edit { it[Keys.MAX_PARALLEL] = n.coerceIn(1, 3) }
    suspend fun setFragmentThreads(n: Int) = context.dataStore.edit { it[Keys.FRAGMENT_THREADS] = n.takeIf { v -> v in FRAGMENT_OPTIONS } ?: 4 }
    suspend fun setMusicQuality(q: MusicQuality) = context.dataStore.edit { it[Keys.MUSIC_QUALITY] = q.name }
    suspend fun setMusicCover(on: Boolean) = context.dataStore.edit { it[Keys.MUSIC_COVER] = on }
    suspend fun setMusicTree(uri: String?) = context.dataStore.edit {
        if (uri == null) it.remove(Keys.MUSIC_TREE) else it[Keys.MUSIC_TREE] = uri
    }
    suspend fun setFormat(f: MediaFormat) = context.dataStore.edit { it[Keys.FORMAT] = f.name }
    suspend fun setSkipDownloaded(on: Boolean) = context.dataStore.edit { it[Keys.SKIP_DOWNLOADED] = on }
    suspend fun setSpeedLimit(l: SpeedLimit) = context.dataStore.edit { it[Keys.SPEED_LIMIT] = l.name }
    suspend fun setFileNameTemplate(t: FileNameTemplate) = context.dataStore.edit { it[Keys.FILE_TEMPLATE] = t.name }
    suspend fun setPreciseCut(on: Boolean) = context.dataStore.edit { it[Keys.PRECISE_CUT] = on }
    suspend fun setNotifyOnError(on: Boolean) = context.dataStore.edit { it[Keys.NOTIFY_ERROR] = on }
    suspend fun setQuietEnabled(on: Boolean) = context.dataStore.edit { it[Keys.QUIET_ON] = on }
    suspend fun setQuietStart(min: Int) = context.dataStore.edit { it[Keys.QUIET_START] = min.coerceIn(0, 1439) }
    suspend fun setQuietEnd(min: Int) = context.dataStore.edit { it[Keys.QUIET_END] = min.coerceIn(0, 1439) }
    suspend fun setDoneSound(v: String) = context.dataStore.edit { it[Keys.DONE_SOUND] = v }
    suspend fun setErrorSound(v: String) = context.dataStore.edit { it[Keys.ERROR_SOUND] = v }
    suspend fun setNotifySummary(on: Boolean) = context.dataStore.edit { it[Keys.NOTIFY_SUMMARY] = on }
    suspend fun setNotifyProgressActions(on: Boolean) = context.dataStore.edit { it[Keys.NOTIFY_PROGRESS_ACTIONS] = on }
    suspend fun setNotifyResultActions(on: Boolean) = context.dataStore.edit { it[Keys.NOTIFY_RESULT_ACTIONS] = on }
    suspend fun setNotifyDetail(on: Boolean) = context.dataStore.edit { it[Keys.NOTIFY_DETAIL] = on }
    suspend fun setPlayerSpeed(v: Float) = context.dataStore.edit { it[Keys.PLAYER_SPEED] = v.takeIf { s -> s in PLAYER_SPEEDS } ?: 1f }
    suspend fun setPlayerRepeat(v: Int) = context.dataStore.edit { it[Keys.PLAYER_REPEAT] = v.coerceIn(0, 2) }
    suspend fun setPlayerShuffle(on: Boolean) = context.dataStore.edit { it[Keys.PLAYER_SHUFFLE] = on }
    /** Barcha sahifalarni standart holatga qaytaradi (papkalar, akkauntlar va maxfiylikka tegilmaydi). */
    suspend fun resetAll() {
        listOf("video", "network", "links", "comfort", "music", "player", "appearance", "engine").forEach { resetPage(it) }
    }

    /** Sahifadagi sozlamalarni standart holatga qaytaradi (papkalar va akkauntlarga tegilmaydi). */
    suspend fun resetPage(page: String) = context.dataStore.edit { p ->
        val keys: List<androidx.datastore.preferences.core.Preferences.Key<*>> = when (page) {
            "video" -> listOf(Keys.QUALITY, Keys.PRECISE_CUT)
            "network" -> listOf(Keys.NETWORK_MODE, Keys.MAX_PARALLEL, Keys.SPEED_LIMIT, Keys.FRAGMENT_THREADS)
            "links" -> listOf(Keys.BULK_MODE, Keys.SKIP_DOWNLOADED, Keys.FILE_TEMPLATE, Keys.CUSTOM_NAME)
            "comfort" -> listOf(
                Keys.NOTIFY_DONE, Keys.NOTIFY_ERROR, Keys.CLIP_SHORTCUT, Keys.DONE_VIBRATION,
                Keys.QUIET_ON, Keys.QUIET_START, Keys.QUIET_END, Keys.DONE_SOUND, Keys.ERROR_SOUND,
                Keys.NOTIFY_SUMMARY, Keys.NOTIFY_PROGRESS_ACTIONS, Keys.NOTIFY_RESULT_ACTIONS, Keys.NOTIFY_DETAIL,
            )
            "music" -> listOf(Keys.MUSIC_QUALITY, Keys.MUSIC_COVER)
            "player" -> listOf(Keys.PLAYER_SPEED, Keys.PLAYER_REPEAT, Keys.PLAYER_SHUFFLE)
            "appearance" -> listOf(Keys.THEME, Keys.ACCENT, Keys.AMOLED)
            "engine" -> listOf(Keys.EXTRA_ARGS, Keys.YTDLP_CHANNEL, Keys.YTDLP_NIGHTLY)
            else -> emptyList()
        }
        keys.forEach { p.remove(it) }
    }
    suspend fun setSettingsGuideSeen() = context.dataStore.edit { it[Keys.GUIDE_SEEN] = true }
    suspend fun setLockDownloads(on: Boolean) = context.dataStore.edit { it[Keys.LOCK_DOWNLOADS] = on }
    suspend fun setExtraArgs(v: String) = context.dataStore.edit { it[Keys.EXTRA_ARGS] = v.trim().take(500) }
    suspend fun setClipShortcut(on: Boolean) = context.dataStore.edit { it[Keys.CLIP_SHORTCUT] = on }
    suspend fun setAutoCookies(on: Boolean) = context.dataStore.edit { it[Keys.AUTO_COOKIES] = on }

    suspend fun setAutoUpdate(on: Boolean) = context.dataStore.edit { it[Keys.AUTO_UPDATE] = on }
    suspend fun setLastUpdate(ms: Long) = context.dataStore.edit { it[Keys.LAST_UPDATE] = ms }
    suspend fun setIncognito(on: Boolean) = context.dataStore.edit { it[Keys.INCOGNITO] = on }
    suspend fun setNotifyOnDone(on: Boolean) = context.dataStore.edit { it[Keys.NOTIFY_DONE] = on }
    suspend fun setYtdlpVersion(v: String) = context.dataStore.edit { it[Keys.YTDLP_VERSION] = v }

    suspend fun setTheme(mode: ThemeMode) = context.dataStore.edit { it[Keys.THEME] = mode.name }
    suspend fun setDefaultQuality(q: Quality) = context.dataStore.edit { it[Keys.QUALITY] = q.name }

    /** null — standart papka (Download/Uploat-V). */
    suspend fun setSaveTree(uri: String?) = context.dataStore.edit {
        if (uri == null) it.remove(Keys.SAVE_TREE) else it[Keys.SAVE_TREE] = uri
    }
}

private inline fun <reified T : Enum<T>> String?.toEnum(default: T): T =
    this?.let { name -> enumValues<T>().firstOrNull { it.name == name } } ?: default

/** Pleer tezligi variantlari. */
val PLAYER_SPEEDS = listOf(0.75f, 1f, 1.25f, 1.5f, 2f)

/** Ruxsat etilgan parcha oqimlari soni. */
val FRAGMENT_OPTIONS = listOf(4, 8, 16)
