package uz.vohid.vport.download

/** cookies.txt (Netscape formati) faylini tahlil qiladi. Brauzer kengaytmalari shu formatda eksport qiladi. */
object CookieParser {
    data class Parsed(
        /** "domen|nom" -> fayl qatori */
        val cookies: LinkedHashMap<String, String>,
        val skipped: Int,
        val expired: Int
    )

    const val MAX_BYTES = 2L * 1024 * 1024

    fun parse(text: String, nowSec: Long = System.currentTimeMillis() / 1000): Parsed {
        val map = LinkedHashMap<String, String>()
        var skipped = 0
        var expired = 0
        for (raw in text.lineSequence()) {
            var line = raw.trimEnd('\r', '\n')
            if (line.isBlank()) continue
            // HttpOnly cookie'lar "#HttpOnly_" bilan boshlanadi: bu izoh emas
            if (line.startsWith("#HttpOnly_")) {
                line = line.removePrefix("#HttpOnly_")
            } else if (line.startsWith("#")) {
                continue
            }
            var parts = line.split("\t")
            if (parts.size < 7) parts = line.trim().split(Regex("\\s+"), limit = 7)
            if (parts.size < 7) {
                skipped++
                continue
            }
            val domain = parts[0].trim()
            val name = parts[5]
            val flag = parts[1].uppercase()
            val secure = parts[3].uppercase()
            val expiry = parts[4].trim().toLongOrNull()
            if (domain.isEmpty() ||
                name.isEmpty() ||
                !domain.contains('.') ||
                flag !in setOf("TRUE", "FALSE") ||
                secure !in setOf("TRUE", "FALSE") ||
                expiry == null
            ) {
                skipped++
                continue
            }
            if (expiry in 1 until nowSec) {
                expired++
                continue
            }
            map["$domain|$name"] = listOf(domain, flag, parts[2], secure, expiry.toString(), name, parts[6]).joinToString("\t")
        }
        return Parsed(map, skipped, expired)
    }
}
