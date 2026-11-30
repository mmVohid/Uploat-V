package uz.vohid.vport.data

import androidx.compose.runtime.Immutable

enum class ThemeMode(val label: String) {
    SYSTEM("Tizim"),
    LIGHT("Yorug'"),
    DARK("Qorong'i")
}

/** Ilovaning aksent rangi. [argb] null bo'lsa, oddiy (oq/qora) ko'rinish. */
enum class AccentColor(val label: String, val argb: Long?) {
    MONO("Oddiy", null),
    BLUE("Ko'k", 0xFF3B82F6),
    GREEN("Yashil", 0xFF22A06B),
    PURPLE("Binafsha", 0xFF8B5CF6),
    ROSE("Pushti", 0xFFEC4899),
    ORANGE("To'q sariq", 0xFFF59E0B)
}

/** Hamma yuklashlar tugaganda tebranish: [pattern] — kutish/tebranish davomiyligi (ms). */
enum class DoneVibration(val label: String, val pattern: LongArray?) {
    OFF("O'chiq", null),
    SHORT("Qisqa", longArrayOf(0, 120)),
    DOUBLE("2 marta", longArrayOf(0, 100, 120, 100)),
    LONG("Uzun", longArrayOf(0, 450))
}

enum class Quality(val label: String, val height: Int?) {
    BEST("Eng yaxshi", null),
    P1080("1080p", 1080),
    P720("720p", 720),
    P480("480p", 480),
    P360("360p", 360)
}

/** MP3 sifati (yt-dlp --audio-quality): eng yaxshi VBR yoki aniq bitrate. */
enum class MusicQuality(val label: String, val arg: String) {
    BEST("Eng yaxshi", "0"),
    K320("320 kbps", "320K"),
    K192("192 kbps", "192K"),
    K128("128 kbps", "128K")
}

/** Yuklanadigan fayl turi: video (MP4) yoki faqat ovoz (MP3). */
enum class MediaFormat(val label: String) {
    MP4("MP4"),
    MP3("MP3")
}

enum class NetworkMode(val label: String, val hint: String) {
    ANY("Wi‑Fi va mobil internet", "Qaysi biri ulangan bo'lsa, o'sha orqali yuklanadi"),
    WIFI("Faqat Wi‑Fi", "Mobil internet sarflanmaydi. Wi‑Fi'ga ulansangiz yuklash davom etadi"),
    MOBILE("Faqat mobil internet", "Wi‑Fi'da yuklanmaydi. Mobil internet yoqilganda davom etadi")
}

enum class Retention(val label: String, val millis: Long?) {
    FOREVER("Cheksiz", null),
    DAYS_30("30 kun", 30L * 24 * 3600 * 1000),
    DAYS_7("7 kun", 7L * 24 * 3600 * 1000),
    HOURS_24("24 soat", 24L * 3600 * 1000)
}

/** Har bir yuklash uchun tezlik chegarasi (yt-dlp --limit-rate). */
enum class SpeedLimit(val label: String, val arg: String?) {
    NONE("Cheksiz", null),
    MB5("5 MB/s", "5M"),
    MB2("2 MB/s", "2M"),
    MB1("1 MB/s", "1M"),
    KB500("500 KB/s", "500K")
}

/** Fayl nomi shabloni (yt-dlp chiqish shabloni, kengaytmasiz). */
enum class FileNameTemplate(val label: String, val example: String, val pattern: String) {
    TITLE_ID("Sarlavha [id]", "Video nomi [dQw4w9WgXcQ].mp4", "%(title).80s [%(id)s]"),
    TITLE("Faqat sarlavha", "Video nomi.mp4", "%(title).80s"),
    UPLOADER_TITLE("Muallif – Sarlavha", "Kanal nomi - Video nomi.mp4", "%(uploader|Noma'lum).40s - %(title).80s"),
    DATE_TITLE("Sana – Sarlavha", "2026-11-27 - Video nomi.mp4", "%(upload_date>%Y-%m-%d|Sanasiz)s - %(title).80s"),
    CUSTOM("O'z shablonim", "Quyida o'zingiz yozasiz", "%(title).80s [%(id)s]")
}

/** yt-dlp yangilanish kanali. */
enum class EngineChannel(val label: String, val hint: String) {
    STABLE("Barqaror", "Sinalgan reliz. Ko'pchilik uchun eng ma'qul"),
    NIGHTLY("Nightly", "Har kuni chiqadi, sayt tuzatishlari tezroq keladi, ba'zan beqaror"),
    MASTER("Master", "Eng yangi tuzatishlar, har o'zgarishdan keyin yig'iladi. Eng xavfli")
}

/** Ko'p havola joylanganda nima qilinishi. */
enum class BulkMode(val label: String, val hint: String) {
    INSTANT("Darrov", "Topilgan hamma havola darrov navbatga qo'shiladi"),
    CONFIRM("Tasdiq bilan", "Ro'yxat chiqadi, tasdiqlasangiz hammasi yuklanadi"),
    MANUAL("Qo'lda", "Ro'yxatdan kerakli havolalarni o'zingiz tanlaysiz")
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
