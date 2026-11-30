package uz.vohid.vport.data

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import uz.vohid.vport.R

enum class ThemeMode(@StringRes val labelRes: Int) {
    SYSTEM(R.string.theme_mode_system_label),
    LIGHT(R.string.theme_mode_light_label),
    DARK(R.string.theme_mode_dark_label)
}

/** Ilovaning aksent rangi. [argb] null bo'lsa, oddiy (oq/qora) ko'rinish. */
enum class AccentColor(@StringRes val labelRes: Int, val argb: Long?) {
    MONO(R.string.accent_color_mono_label, null),
    BLUE(R.string.accent_color_blue_label, 0xFF3B82F6),
    GREEN(R.string.accent_color_green_label, 0xFF22A06B),
    PURPLE(R.string.accent_color_purple_label, 0xFF8B5CF6),
    ROSE(R.string.accent_color_rose_label, 0xFFEC4899),
    ORANGE(R.string.accent_color_orange_label, 0xFFF59E0B)
}

/** Hamma yuklashlar tugaganda tebranish: [pattern] — kutish/tebranish davomiyligi (ms). */
enum class DoneVibration(@StringRes val labelRes: Int, val pattern: LongArray?) {
    OFF(R.string.done_vibration_off_label, null),
    SHORT(R.string.done_vibration_short_label, longArrayOf(0, 120)),
    DOUBLE(R.string.done_vibration_double_label, longArrayOf(0, 100, 120, 100)),
    LONG(R.string.done_vibration_long_label, longArrayOf(0, 450))
}

enum class Quality(@StringRes val labelRes: Int, val height: Int?) {
    BEST(R.string.quality_best_label, null),
    P1080(R.string.quality_p1080_label, 1080),
    P720(R.string.quality_p720_label, 720),
    P480(R.string.quality_p480_label, 480),
    P360(R.string.quality_p360_label, 360)
}

/** MP3 sifati (yt-dlp --audio-quality): eng yaxshi VBR yoki aniq bitrate. */
enum class MusicQuality(@StringRes val labelRes: Int, val arg: String) {
    BEST(R.string.quality_best_label, "0"),
    K320(R.string.music_quality_k320_label, "320K"),
    K192(R.string.music_quality_k192_label, "192K"),
    K128(R.string.music_quality_k128_label, "128K")
}

/** Yuklanadigan fayl turi: video (MP4) yoki faqat ovoz (MP3). */
enum class MediaFormat(@StringRes val labelRes: Int) {
    MP4(R.string.media_format_mp4_label),
    MP3(R.string.media_format_mp3_label)
}

enum class NetworkMode(@StringRes val labelRes: Int, @StringRes val hintRes: Int) {
    ANY(R.string.network_mode_any_label, R.string.network_mode_any_hint),
    WIFI(R.string.network_mode_wifi_label, R.string.network_mode_wifi_hint),
    MOBILE(R.string.network_mode_mobile_label, R.string.network_mode_mobile_hint)
}

enum class Retention(@StringRes val labelRes: Int, val millis: Long?) {
    FOREVER(R.string.retention_forever_label, null),
    DAYS_30(R.string.retention_days_30_label, 30L * 24 * 3600 * 1000),
    DAYS_7(R.string.retention_days_7_label, 7L * 24 * 3600 * 1000),
    HOURS_24(R.string.retention_hours_24_label, 24L * 3600 * 1000)
}

/** Har bir yuklash uchun tezlik chegarasi (yt-dlp --limit-rate). */
enum class SpeedLimit(@StringRes val labelRes: Int, val arg: String?) {
    NONE(R.string.retention_forever_label, null),
    MB5(R.string.speed_limit_mb5_label, "5M"),
    MB2(R.string.speed_limit_mb2_label, "2M"),
    MB1(R.string.speed_limit_mb1_label, "1M"),
    KB500(R.string.speed_limit_kb500_label, "500K")
}

/** Fayl nomi shabloni (yt-dlp chiqish shabloni, kengaytmasiz). */
enum class FileNameTemplate(@StringRes val labelRes: Int, @StringRes val exampleRes: Int, val pattern: String) {
    TITLE_ID(R.string.file_name_template_title_id_label, R.string.file_name_template_title_id_example, "%(title).80s [%(id)s]"),
    TITLE(R.string.file_name_template_title_label, R.string.file_name_template_title_example, "%(title).80s"),
    UPLOADER_TITLE(R.string.file_name_template_uploader_title_label, R.string.file_name_template_uploader_title_example, "%(uploader|Noma'lum).40s - %(title).80s"),
    DATE_TITLE(R.string.file_name_template_date_title_label, R.string.file_name_template_date_title_example, "%(upload_date>%Y-%m-%d|Sanasiz)s - %(title).80s"),
    CUSTOM(R.string.file_name_template_custom_label, R.string.file_name_template_custom_example, "%(title).80s [%(id)s]")
}

/** yt-dlp yangilanish kanali. */
enum class EngineChannel(@StringRes val labelRes: Int, @StringRes val hintRes: Int) {
    STABLE(R.string.engine_channel_stable_label, R.string.engine_channel_stable_hint),
    NIGHTLY(R.string.engine_channel_nightly_label, R.string.engine_channel_nightly_hint),
    MASTER(R.string.engine_channel_master_label, R.string.engine_channel_master_hint)
}

/** Ko'p havola joylanganda nima qilinishi. */
enum class BulkMode(@StringRes val labelRes: Int, @StringRes val hintRes: Int) {
    INSTANT(R.string.bulk_mode_instant_label, R.string.bulk_mode_instant_hint),
    CONFIRM(R.string.bulk_mode_confirm_label, R.string.bulk_mode_confirm_hint),
    MANUAL(R.string.bulk_mode_manual_label, R.string.bulk_mode_manual_hint)
}

/** Playlistdagi bitta video (tanlash oynasi uchun). [index] 1 dan boshlanadi. */
@Immutable
data class PlaylistEntry(val index: Int, val title: String, val durationSec: Long?)

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val defaultQuality: Quality = Quality.BEST,
    /** Foydalanuvchi tanlagan papka (SAF tree URI). null bo'lsa Download/V-Port ishlatiladi. */
    val saveTreeUri: String? = null,
    /** Sozlamalar diskdan o'qib bo'lingani (birinchi kadrda noto'g'ri dialog ko'rsatmaslik uchun). */
    val loaded: Boolean = false,
    /** Birinchi ishga tushishdagi ruxsat so'rovi ko'rsatib bo'lingan. */
    val onboardingDone: Boolean = false,
    /** Foydalanuvchi yt-dlp'ni avtomatik yangilashga ruxsat bergan. */
    val autoUpdateYtdlp: Boolean = false,
    val lastUpdateMs: Long = 0L,
    /** Ilova o'zi yuklab o'rnatgan yt-dlp versiyasi (null — ilova ichidagi birinchi versiya). */
    val ytdlpVersion: String? = null,
    /** Barcha yuklashlar tugaganda bildirishnoma ko'rsatish. */
    val notifyOnDone: Boolean = true,
    /** Inkognito: yuklab olish tarixi saqlanmaydi. */
    val incognito: Boolean = false,
    /** Cookie'larni avtomatik boshqarish. */
    val autoCookies: Boolean = false,
    val ytdlpChannel: EngineChannel = EngineChannel.STABLE,
    /** Yangilashdan oldingi versiya (qaytish uchun zaxira fayl bor bo'lsa). */
    val ytdlpPrevVersion: String? = null,
    /** «O'z shablonim» uchun yozilgan shablon, masalan {uploader} - {title}. */
    val customFileName: String = "{title} [{id}]",
    /** Bildirishnoma panelida doimiy "Buferdan yuklash" tugmasi. */
    val clipShortcut: Boolean = false,
    /** Foydalanuvchi yopib qo'ygan dvigatel versiyasi: shu versiya uchun taklif qayta chiqmaydi. */
    val engineBannerDismissed: String = "",
    /** Yuklash qaysi tarmoq orqali bo'lishi. */
    val networkMode: NetworkMode = NetworkMode.ANY,
    /** Tugagan yuklashlar ro'yxati qancha vaqt saqlanadi. */
    val historyRetention: Retention = Retention.FOREVER,
    /** Bir vaqtda nechta video yuklanadi (qolganlari navbatda kutadi). */
    val maxParallel: Int = 2,
    val speedLimit: SpeedLimit = SpeedLimit.NONE,
    /** Bitta yuklash ichida bir vaqtda yuklanadigan parchalar soni (4, 8 yoki 16). */
    val fragmentThreads: Int = 4,
    /** Playlistni qayta yuklaganda avval yuklangan videolarni o'tkazib yuborish. */
    val skipDownloaded: Boolean = true,
    /** Yuklash turi: standart MP4, MP3 tanlansa faqat ovoz yuklanadi. */
    val format: MediaFormat = MediaFormat.MP4,
    /** MP3 sifati. */
    val musicQuality: MusicQuality = MusicQuality.BEST,
    /** MP3 fayliga muqova rasmini joylash. */
    val musicCover: Boolean = true,
    /** Musiqa uchun alohida papka (SAF); bo'lmasa umumiy papka yoki Download/V-Port/Musiqa. */
    val musicTreeUri: String? = null,
    val fileNameTemplate: FileNameTemplate = FileNameTemplate.TITLE_ID,
    val bulkMode: BulkMode = BulkMode.MANUAL,
    /** Yangi versiya haqida xabar berish (GitHub Releases tekshiriladi). */
    val updateCheck: Boolean = true,
    val lastUpdateCheck: Long = 0L,
    val latestVersion: String? = null,
    val latestUrl: String? = null,
    /** GitHub javobining ETag'i: o'zgarmagan bo'lsa qayta yuklanmaydi. */
    val latestEtag: String? = null,
    /** Foydalanuvchi yopib qo'ygan versiya: shu versiya haqida qayta ko'rsatilmaydi. */
    val dismissedVersion: String? = null,
    /** Oxirgi ko'rilgan "Yangiliklar" yozuvi (yangi yozuv chiqsa, belgi qayta paydo bo'ladi). */
    val changelogSeen: String = "",
    val accent: AccentColor = AccentColor.MONO,
    /** Qorong'i rejimda fon sof qora (AMOLED). */
    val amoled: Boolean = false,
    val doneVibration: DoneVibration = DoneVibration.SHORT,
    /** Qismni yuklashda aniq kesish (qayta kodlanadi, sekinroq). */
    val preciseCut: Boolean = false,
    /** Yuklash xato bilan tugaganda alohida xabar chiqarish. */
    val notifyOnError: Boolean = true,
    /** Musiqa pleeri: yangi navbat boshlanganda qo'llanadigan standart tezlik, takrorlash (0 o'chiq, 1 bitta, 2 hammasi) va aralashtirish. */
    val playerSpeed: Float = 1f,
    val playerRepeat: Int = 0,
    val playerShuffle: Boolean = false,
    /** Foydalanuvchi yozgan qo'shimcha yt-dlp argumentlari (ilg'or sozlama). */
    val extraArgs: String = "",
    /** Yuklashlar sahifalari ochilganda barmoq izi / ekran qulfi so'raladi. */
    val lockDownloads: Boolean = false,
    /** «Sozlamalar qanday tuzilgan» tushuntirishi bir marta ochilgan. */
    val settingsGuideSeen: Boolean = false,
    /** Jim soatlar: shu vaqtda natija xabarlari tovushsiz va tebranishsiz keladi. */
    val quietEnabled: Boolean = false,
    val quietStart: Int = 23 * 60,
    val quietEnd: Int = 7 * 60,
    /** Natija xabari tovushi: "" — tizim standarti, "none" — tovushsiz, boshqa — melodiya manzili. */
    val doneSound: String = "",
    val errorSound: String = "",
    /** Har video uchun emas, hamma tugaganda bitta umumiy xabar. */
    val notifySummary: Boolean = false,
    val notifyProgressActions: Boolean = true,
    val notifyResultActions: Boolean = true,
    val notifyDetail: Boolean = true
)

/** Standart qiymatdan farq qiladigan sozlamalar sahifalari: "video", "network", "links", "comfort", "music", "player", "appearance", "engine". */
fun AppSettings.changedPages(): Set<String> {
    val d = AppSettings()
    return buildSet {
        if (defaultQuality != d.defaultQuality || preciseCut != d.preciseCut) add("video")
        if (networkMode != d.networkMode || maxParallel != d.maxParallel || speedLimit != d.speedLimit || fragmentThreads != d.fragmentThreads) add("network")
        if (bulkMode != d.bulkMode || skipDownloaded != d.skipDownloaded || fileNameTemplate != d.fileNameTemplate || customFileName != d.customFileName) add("links")
        if (notifyOnDone != d.notifyOnDone ||
            notifyOnError != d.notifyOnError ||
            clipShortcut != d.clipShortcut ||
            doneVibration != d.doneVibration ||
            quietEnabled != d.quietEnabled ||
            quietStart != d.quietStart ||
            quietEnd != d.quietEnd ||
            doneSound != d.doneSound ||
            errorSound != d.errorSound ||
            notifySummary != d.notifySummary ||
            notifyProgressActions != d.notifyProgressActions ||
            notifyResultActions != d.notifyResultActions ||
            notifyDetail != d.notifyDetail
        ) {
            add("comfort")
        }
        if (musicQuality != d.musicQuality || musicCover != d.musicCover) add("music")
        if (playerSpeed != d.playerSpeed || playerRepeat != d.playerRepeat || playerShuffle != d.playerShuffle) add("player")
        if (themeMode != d.themeMode || accent != d.accent || amoled != d.amoled) add("appearance")
        if (extraArgs.isNotBlank() || ytdlpChannel != d.ytdlpChannel) add("engine")
    }
}

/** Havola bo'yicha yt-dlp qaytargan qisqa ma'lumot. */
@Immutable
data class MediaInfo(
    val title: String,
    val uploader: String?,
    val thumbnail: String?,
    val durationSec: Long?,
    val isPlaylist: Boolean,
    val entryCount: Int,
    val maxHeight: Int?,
    /** Har sifat uchun taxminiy fayl hajmi (bayt); ma'lum bo'lmasa kalit yo'q. */
    val sizes: Map<Quality, Long> = emptyMap(),
    /** Playlist videolari ro'yxati (playlist bo'lmasa bo'sh). */
    val entries: List<PlaylistEntry> = emptyList()
)
