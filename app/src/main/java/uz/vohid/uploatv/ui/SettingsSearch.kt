package uz.vohid.uploatv.ui

/** Sozlamalar ichidagi qidiruv natijasi: bosilganda tegishli sahifa ochiladi. */
data class SettingsEntry(val title: String, val path: String, val route: String, val keywords: String = "")

object SettingsIndex {
    val entries: List<SettingsEntry> = listOf(
        SettingsEntry("Standart video sifati", "Yuklash › Video", SettingsRoutes.DL_VIDEO, "1080p 720p 480p 360p sifat video"),
        SettingsEntry("Saqlash joyi (video)", "Yuklash › Video", SettingsRoutes.DL_VIDEO, "papka joy fayl saqlash"),
        SettingsEntry("MP3 sifati", "Yuklash › Musiqa", SettingsRoutes.DL_MUSIC, "musiqa mp3 bitrate kbps 320 192 128 audio ovoz"),
        SettingsEntry("Muqova rasmi", "Yuklash › Musiqa", SettingsRoutes.DL_MUSIC, "musiqa mp3 rasm cover muqova metadata nom ijrochi"),
        SettingsEntry("Musiqa papkasi", "Yuklash › Musiqa", SettingsRoutes.DL_MUSIC, "musiqa mp3 papka joy saqlash"),
        SettingsEntry("Tarmoq: Wi-Fi yoki mobil", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "wifi mobil internet tarmoq"),
        SettingsEntry("Bir vaqtda yuklashlar soni", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "parallel navbat tezlik"),
        SettingsEntry("Tezlik chegarasi", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "limit tezlik sekin"),
        SettingsEntry("Parcha oqimlari", "Yuklash › Tarmoq va tezlik", SettingsRoutes.DL_NETWORK, "fragment oqim 4 8 16 tezlik"),
        SettingsEntry("Ko'p havola rejimi", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "bulk bir nechta havola joylash"),
        SettingsEntry("Playlist: yuklanganlarini o'tkazish", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "playlist arxiv yangi video takror"),
        SettingsEntry("Yodlangan videolarni tozalash", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "playlist arxiv tozalash"),
        SettingsEntry("Fayl nomi shabloni", "Yuklash › Havolalar va fayl nomi", SettingsRoutes.DL_LINKS, "nom shablon fayl"),
        SettingsEntry("Batareya cheklovisiz ishlash", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "batareya optimallashtirish fon"),
        SettingsEntry("Bildirishnomada «Buferdan yuklash»", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "bildirishnoma bufer tugma plitka"),
        SettingsEntry("Bildirishnomalar", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "xabar bildirishnoma ruxsat"),
        SettingsEntry("Tugash signali (tebranish)", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "vibratsiya tebranish signal"),
        SettingsEntry("Keshni tozalash", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "kesh xotira tozalash vaqtinchalik"),
        SettingsEntry("Inkognito rejimi", "Maxfiylik", SettingsRoutes.PRIVACY, "inkognito maxfiy tarix"),
        SettingsEntry("Tarixni saqlash muddati", "Maxfiylik", SettingsRoutes.PRIVACY, "tarix muddat o'chirish"),
        SettingsEntry("Cookies va akkauntlar", "Maxfiylik › Cookies", SettingsRoutes.COOKIES, "cookies kuki akkaunt kirish login yosh cheklov"),
        SettingsEntry("Mavzu: yorug' yoki qorong'i", "Tashqi ko'rinish", SettingsRoutes.APPEARANCE, "mavzu tema qorong'i yorug' dark"),
        SettingsEntry("Aksent rangi", "Tashqi ko'rinish", SettingsRoutes.APPEARANCE, "rang aksent ko'k yashil"),
        SettingsEntry("AMOLED (sof qora fon)", "Tashqi ko'rinish", SettingsRoutes.APPEARANCE, "amoled qora fon"),
        SettingsEntry("yt-dlp yangilash", "Yuklovchi", SettingsRoutes.ENGINE, "dvigatel yuklovchi yangilash versiya yt-dlp"),
        SettingsEntry("Aniq kesish (qismni yuklash)", "Yuklash › Video", SettingsRoutes.DL_VIDEO, "qism kesish keyframe aniq tez bo'lak"),
        SettingsEntry("Xatolik haqida xabar", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "xato bildirishnoma xabar muvaffaqiyatsiz"),
        SettingsEntry("Band joy (video va musiqa hajmi)", "Yuklash › Qulaylik va xotira", SettingsRoutes.DL_COMFORT, "xotira hajm joy megabayt gigabayt"),
        SettingsEntry("Pleer: standart tezlik", "Pleer", SettingsRoutes.PLAYER, "musiqa tezlik 1.5x 2x ijro"),
        SettingsEntry("Pleer: takrorlash", "Pleer", SettingsRoutes.PLAYER, "musiqa takrorlash repeat bitta hammasi"),
        SettingsEntry("Pleer: aralashtirish", "Pleer", SettingsRoutes.PLAYER, "musiqa shuffle aralashtirish tasodifiy"),
        SettingsEntry("Yangiliklar", "Ilova haqida", SettingsRoutes.ABOUT, "yangilik versiya o'zgarishlar"),
        SettingsEntry("Ilova yangilanishini tekshirish", "Ilova haqida", SettingsRoutes.ABOUT, "yangilanish versiya reliz"),
        SettingsEntry("Yordam va qo'llanma", "Ilova haqida › Yordam", SettingsRoutes.GUIDE, "yordam qo'llanma yo'riqnoma"),
        SettingsEntry("Xato jurnali", "Ilova haqida", SettingsRoutes.ABOUT, "xato jurnal log"),
    )

    /** Apostrof, tire va registr farqlarini yo'qotadi: "Ko'p" va "kop" bir xil topiladi. */
    fun normalize(s: String): String =
        s.lowercase().replace(Regex("[\\u0027\\u2019\\u02BB\\u02BC\\u2018`\\-\\u2011]"), "").replace("o\u02BB", "o")

    /** Har bir so'z sarlavha, yo'l yoki kalit so'zlar ichida bo'lsa, qator mos keladi. Sarlavhadan boshlanganlar oldinda. */
    fun search(query: String): List<SettingsEntry> {
        val tokens = normalize(query).split(' ', '\t').filter { it.isNotBlank() }
        if (tokens.isEmpty()) return emptyList()
        return entries
            .filter { e ->
                val hay = normalize("${e.title} ${e.path} ${e.keywords}")
                tokens.all { it in hay }
            }
            .sortedBy { e -> if (normalize(e.title).startsWith(tokens.first())) 0 else 1 }
    }
}
