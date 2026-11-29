package uz.vohid.uploatv.download

import uz.vohid.uploatv.data.FileNameTemplate

/**
 * Foydalanuvchi yozgan oddiy shablonni ({title} - {uploader}) yt-dlp chiqish shabloniga aylantiradi.
 * Xom yt-dlp sintaksisi ochilmaydi: xato yozilsa fayl nomi buzilmasligi uchun.
 */
object FileNameBuilder {
    const val MAX_LENGTH = 100

    /** (kalit, yt-dlp ifodasi, oldindan ko'rishdagi namuna, izoh) */
    data class Token(val key: String, val expr: String, val sample: String, val label: String)

    val tokens = listOf(
        Token("title", "%(title).80s", "Video nomi", "Sarlavha"),
        Token("id", "%(id)s", "dQw4w9WgXcQ", "Video ID"),
        Token("uploader", "%(uploader|Noma'lum).40s", "Kanal nomi", "Muallif"),
        Token("date", "%(upload_date>%Y-%m-%d|Sanasiz)s", "2026-11-27", "Sana"),
        Token("year", "%(upload_date>%Y|)s", "2026", "Yil"),
        Token("site", "%(extractor_key|Sayt)s", "Youtube", "Sayt"),
        Token("height", "%(height|)s", "1080", "Balandlik"),
    )

    private val FORBIDDEN = charArrayOf('/', '\\', ':', '*', '?', '"', '<', '>', '|', '\n', '\r', '\t')
    private val TOKEN_REGEX = Regex("\\{([a-z]+)\\}")

    sealed interface Check {
        data class Ok(val pattern: String) : Check
        data class Bad(val reason: String) : Check
    }

    fun check(input: String): Check {
        val t = input.trim()
        if (t.isEmpty()) return Check.Bad("Shablon bo'sh")
        if (t.length > MAX_LENGTH) return Check.Bad("Juda uzun (${MAX_LENGTH} belgigacha)")
        t.firstOrNull { it in FORBIDDEN }?.let { return Check.Bad("«$it» belgisi fayl nomida mumkin emas") }
        if (t.startsWith(".")) return Check.Bad("Nuqta bilan boshlanmasin")
        val used = TOKEN_REGEX.findAll(t).map { it.groupValues[1] }.toList()
        used.firstOrNull { u -> tokens.none { it.key == u } }?.let { return Check.Bad("Noma'lum belgi: {$it}") }
        // qolgan { yoki } belgilari xato yozilgan shablon
        if (TOKEN_REGEX.replace(t, "").any { it == '{' || it == '}' }) return Check.Bad("Qavslar noto'g'ri: {title} ko'rinishida yozing")
        if ("title" !in used && "id" !in used) return Check.Bad("Kamida {title} yoki {id} bo'lishi kerak")
        val out = StringBuilder()
        var last = 0
        for (m in TOKEN_REGEX.findAll(t)) {
            out.append(literal(t.substring(last, m.range.first)))
            out.append(tokens.first { it.key == m.groupValues[1] }.expr)
            last = m.range.last + 1
        }
        out.append(literal(t.substring(last)))
        return Check.Ok(out.toString())
    }

    /** yt-dlp shablonida % belgisi ikkilantiriladi. */
    private fun literal(s: String) = s.replace("%", "%%")

    /** Tanlangan shablon uchun haqiqiy yt-dlp ifodasi; maxsus shablon xato bo'lsa standartga qaytadi. */
    fun patternFor(template: FileNameTemplate, custom: String): String =
        if (template == FileNameTemplate.CUSTOM) {
            (check(custom) as? Check.Ok)?.pattern ?: FileNameTemplate.TITLE_ID.pattern
        } else {
            template.pattern
        }

    /** «Video nomi - Kanal nomi.mp4» ko'rinishidagi namuna. */
    fun preview(input: String): String? {
        if (check(input) !is Check.Ok) return null
        var s = input.trim()
        tokens.forEach { s = s.replace("{${it.key}}", it.sample) }
        return "$s.mp4"
    }
}
