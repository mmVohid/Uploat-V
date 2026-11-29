package uz.vohid.uploatv.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

/** Sozlamalar ichidagi qidiruv natijasi: bosilganda tegishli sahifa ochiladi. */
data class SettingsEntry(
    val title: String,
    val path: String,
    val route: String,
    val keywords: String = "",
    /** Sahifa ichidagi bo'lim sarlavhasi: qidiruvdan ochilganda shu joyga o'tkazilib, ajratib ko'rsatiladi. */
    val section: String = "",
)

/** Qidiruvdan ochilgan sahifada qaysi bo'lim ajratib ko'rsatilishi (bir martalik). */
object SettingsFocus {
    var section by androidx.compose.runtime.mutableStateOf<String?>(null)
}

object SettingsIndex {
    val entries: List<SettingsEntry> = listOf(
        SettingsEntry("Standart video sifati", "Yuklash › Video", SettingsRoutes.DL_VIDEO, "1080p 720p 480p 360p sifat video", section = "Video"),
        SettingsEntry("Saqlash joyi (video)", "Yuklash › Video", SettingsRoutes.DL_VIDEO, "papka joy fayl saqlash", section = "Video"),
        SettingsEntry("MP3 sifati", "Yuklash › Musiqa", SettingsRoutes.DL_MUSIC, "musiqa mp3 bitrate kbps 320 192 128 audio ovoz", section = "Sifat"),
        SettingsEntry("Muqova rasmi", "Yuklash › Musiqa", SettingsRoutes.DL_MUSIC, "musiqa mp3 rasm cover muqova metadata nom ijrochi", section = "Muqova va ma'lumot"),
        SettingsEntry("Musiqa papkasi", "Yuklash › Musiqa", SettingsRoutes.DL_MUSIC, "musiqa mp3 papka joy saqlash", section = "Saqlash joyi"),
        SettingsEntry("Tarmoq: Wi-Fi yoki mobil", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "wifi mobil internet tarmoq", section = "Tarmoq"),
        SettingsEntry("Bir vaqtda yuklashlar soni", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "parallel navbat tezlik", section = "Tarmoq"),
        SettingsEntry("Tezlik chegarasi", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "limit tezlik sekin", section = "Tezlik"),
        SettingsEntry("Parcha oqimlari", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "fragment oqim 4 8 16 tezlik", section = "Tezlik"),
        SettingsEntry("Ko'p havola rejimi", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "bulk bir nechta havola joylash", section = "Ko'p havola"),
        SettingsEntry("Playlist: yuklanganlarini o'tkazish", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "playlist arxiv yangi video takror", section = "Playlist"),
        SettingsEntry("Yodlangan videolarni tozalash", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "playlist arxiv tozalash", section = "Playlist"),
        SettingsEntry("Fayl nomi shabloni", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "nom shablon fayl", section = "Fayl nomi"),
        SettingsEntry("Batareya cheklovisiz ishlash", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "batareya optimallashtirish fon", section = "Qulaylik"),
        SettingsEntry("Bildirishnomada «Buferdan yuklash»", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "bildirishnoma bufer tugma plitka", section = "Qulaylik"),
        SettingsEntry("Bildirishnomalar", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "xabar bildirishnoma ruxsat", section = "Bildirishnomalar"),
        SettingsEntry("Bildirishnoma tovushi", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "tovush melodiya ovoz signal xabar", section = "Tovush"),
        SettingsEntry("Jim soatlar", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "jim tun uyqu bezovta qilmang tovushsiz vaqt", section = "Jim soatlar"),
        SettingsEntry("Hamma tugaganda bitta xabar", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "umumiy xabar yig'ma navbat", section = "Xabar ko'rinishi"),
        SettingsEntry("Xabarda tugmalar (Pauza, Ochish, Ulashish)", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "tugma pauza bekor ochish ulashish davom", section = "Xabar ko'rinishi"),
        SettingsEntry("Tugash signali (tebranish)", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "vibratsiya tebranish signal", section = "Tugash signali"),
        SettingsEntry("Keshni tozalash", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "kesh xotira tozalash vaqtinchalik", section = "Kesh"),
        SettingsEntry("Inkognito rejimi", "Maxfiylik", SettingsRoutes.PRIVACY, "inkognito maxfiy tarix"),
        SettingsEntry("Tarixni saqlash muddati", "Maxfiylik", SettingsRoutes.PRIVACY, "tarix muddat o'chirish", section = "Tarix"),
        SettingsEntry("Yuklashlarni qulflash", "Maxfiylik", SettingsRoutes.PRIVACY, "qulf pin barmoq izi parol biometrik himoya", section = "Qulf"),
        SettingsEntry("Cookies va akkauntlar", "Maxfiylik › Cookies", SettingsRoutes.COOKIES, "cookies kuki akkaunt kirish login yosh cheklov"),
        SettingsEntry("Mavzu: yorug' yoki qorong'i", "Tashqi ko'rinish", SettingsRoutes.APPEARANCE, "mavzu tema qorong'i yorug' dark"),
        SettingsEntry("Aksent rangi", "Tashqi ko'rinish", SettingsRoutes.APPEARANCE, "rang aksent ko'k yashil", section = "Aksent rangi"),
        SettingsEntry("AMOLED (sof qora fon)", "Tashqi ko'rinish", SettingsRoutes.APPEARANCE, "amoled qora fon", section = "Qorong'i rejim"),
        SettingsEntry("Yangilanish kanali (Barqaror / Nightly / Master)", "Yuklovchi", SettingsRoutes.ENGINE, "kanal nightly master barqaror stable yt-dlp", section = "Yangilanish kanali"),
        SettingsEntry("Oldingi yt-dlp versiyasiga qaytish", "Yuklovchi", SettingsRoutes.ENGINE, "qaytish rollback eski versiya yt-dlp", section = "Yangilanish kanali"),
        SettingsEntry("cookies.txt import", "Maxfiylik › Cookies", SettingsRoutes.COOKIES, "cookie import fayl txt netscape", section = "Fayldan import"),
        SettingsEntry("yt-dlp yangilash", "Yuklovchi", SettingsRoutes.ENGINE, "dvigatel yuklovchi yangilash versiya yt-dlp", section = "Yangilanish"),
        SettingsEntry("Aniq kesish (qismni yuklash)", "Yuklash › Video", SettingsRoutes.DL_VIDEO, "qism kesish keyframe aniq tez bo'lak", section = "Qismni yuklash"),
        SettingsEntry("Xatolik haqida xabar", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "xato bildirishnoma xabar muvaffaqiyatsiz", section = "Bildirishnomalar"),
        SettingsEntry("Band joy (video va musiqa hajmi)", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "xotira hajm joy megabayt gigabayt", section = "Xotira"),
        SettingsEntry("Pleer: standart tezlik", "Pleer", SettingsRoutes.PLAYER, "musiqa tezlik 1.5x 2x ijro", section = "Standart tezlik"),
        SettingsEntry("Pleer: takrorlash", "Pleer", SettingsRoutes.PLAYER, "musiqa takrorlash repeat bitta hammasi", section = "Takrorlash"),
        SettingsEntry("Pleer: aralashtirish", "Pleer", SettingsRoutes.PLAYER, "musiqa shuffle aralashtirish tasodifiy", section = "Tartib"),
        SettingsEntry("Qo'shimcha yt-dlp argumentlari", "Yuklovchi", SettingsRoutes.ENGINE, "argument buyruq konsol ilg'or qo'shimcha", section = "Qo'shimcha argumentlar"),
        SettingsEntry("Jonli log (yt-dlp chiqishi)", "Yuklovchi", SettingsRoutes.ENGINE, "log konsol chiqish jurnal", section = "Jonli log"),
        SettingsEntry("Sozlamalar qanday tuzilgan (tushuntirish)", "Sozlamalar", SettingsRoutes.MAIN, "yordam tushuntirish qo'llanma bo'lim nima uchun"),
        SettingsEntry("Muammolarni tekshirish", "Sozlamalar", SettingsRoutes.DIAG, "tekshirish tashxis muammo ruxsat diagnostika"),
        SettingsEntry("Telegramda xato yuborish", "Muammolarni tekshirish › Xato jurnali", SettingsRoutes.DIAG, "xato yuborish telegram bot jurnal", section = "Yordam va aloqa"),
        SettingsEntry("Telegram kanal", "Ilova haqida › Yangilanishlar", SettingsRoutes.ABOUT, "telegram kanal yangilik e'lon aloqa", section = "Yangilanishlar"),
        SettingsEntry("Loyihani qo'llab-quvvatlash", "Ilova haqida", SettingsRoutes.ABOUT, "qo'llab quvvatlash yordam ulashish yulduzcha star homiy sponsor donat", section = "Loyihani qo'llab-quvvatlash"),
        SettingsEntry("Ko'p so'raladigan savollar (FAQ)", "Muammolarni tekshirish › Yordam", SettingsRoutes.FAQ, "savol javob faq yordam nega yuklanmadi muqova fayl qayerda"),
        SettingsEntry("Ilovani yangilash (APK yuklash)", "Ilova haqida", SettingsRoutes.ABOUT, "yangilash yangi versiya apk o'rnatish yuklab olish"),
        SettingsEntry("Ochiq manba litsenziyalari", "Ilova haqida", SettingsRoutes.LICENSES, "litsenziya kutubxona ochiq manba yt-dlp ffmpeg"),
        SettingsEntry("Maxfiylik: ma'lumotlar qayerda", "Maxfiylik", SettingsRoutes.PRIVACY, "maxfiylik kuzatuv hisob ma'lumot", section = "Dastur maxfiyligi"),
        SettingsEntry("Statistika: yuklangan fayllar soni", "Ilova haqida", SettingsRoutes.ABOUT, "statistika soni video musiqa yuklangan", section = "Statistika"),
        SettingsEntry("Versiya tafsiloti (qurilma ma'lumoti)", "Ilova haqida", SettingsRoutes.ABOUT, "versiya build qurilma android tafsilot"),
        SettingsEntry("Muallif", "Ilova haqida", SettingsRoutes.ABOUT, "muallif vohid github dasturchi", section = "Muallif"),
        SettingsEntry("Yangiliklar", "Ilova haqida", SettingsRoutes.ABOUT, "yangilik versiya o'zgarishlar"),
        SettingsEntry("Ilova yangilanishini tekshirish", "Ilova haqida", SettingsRoutes.ABOUT, "yangilanish versiya reliz", section = "Yangilanishlar"),
        SettingsEntry("Yordam va qo'llanma", "Muammolarni tekshirish › Yordam", SettingsRoutes.GUIDE, "yordam qo'llanma yo'riqnoma", section = "Yordam va aloqa"),
        SettingsEntry("Xato jurnali", "Muammolarni tekshirish", SettingsRoutes.DIAG, "xato jurnal log", section = "Yordam va aloqa"),
        SettingsEntry("Muammo haqida xabar berish (Issues)", "Muammolarni tekshirish › Yordam", SettingsRoutes.DIAG, "issues github xabar taklif muammo", section = "Yordam va aloqa"),
    )

    /** Apostrof, tire va registr farqlarini yo'qotadi: "Ko'p" va "kop" bir xil topiladi. */
    fun normalize(s: String): String =
        s.lowercase().replace(Regex("[\\u0027\\u2019\\u02BB\\u02BC\\u2018`\\-\\u2011]"), "").replace("o\u02BB", "o")

    /** Har bir so'z sarlavha, yo'l yoki kalit so'zlar ichida bo'lsa, qator mos keladi. Sarlavhadan boshlanganlar oldinda. */
    fun search(query: String): List<SettingsEntry> {
        val tokens = normalize(query).split(' ', '\t').filter { it.isNotBlank() }
        if (tokens.isEmpty()) return emptyList()
        return entries.indices
            .filter { i -> tokens.all { it in haystacks[i] } }
            .sortedBy { i -> if (titles[i].startsWith(tokens.first())) 0 else 1 }
            .map { entries[it] }
    }

    // Normalizatsiya bir marta hisoblanadi: har harf bosilganda qayta ishlanmaydi
    private val haystacks: List<String> by lazy { entries.map { normalize("${it.title} ${it.path} ${it.keywords}") } }
    private val titles: List<String> by lazy { entries.map { normalize(it.title) } }
}
