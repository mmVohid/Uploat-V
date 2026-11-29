package uz.vohid.uploatv.download

/** Foydalanuvchi yozgan qo'shimcha yt-dlp argumentlarini bo'laklarga ajratadi va xavfli bo'lganlarini aniqlaydi. */
object EngineArgs {
    /** Bo'shliq bo'yicha ajratadi; "..." va '...' ichidagi bo'shliqlar saqlanadi, \ belgisi keyingi belgini himoya qiladi. */
    fun split(text: String): List<String> {
        val out = mutableListOf<String>()
        val cur = StringBuilder()
        var quote: Char? = null
        var started = false
        var i = 0
        while (i < text.length) {
            val c = text[i]
            when {
                c == '\\' && i + 1 < text.length && quote != '\'' -> {
                    cur.append(text[++i])
                    started = true
                }
                quote != null -> if (c == quote) quote = null else cur.append(c)
                c == '"' || c == '\'' -> {
                    quote = c
                    started = true
                }
                c.isWhitespace() -> if (started) {
                    out += cur.toString()
                    cur.clear()
                    started = false
                }
                else -> {
                    cur.append(c)
                    started = true
                }
            }
            i++
        }
        if (started) out += cur.toString()
        return out
    }

    /** Ilova ishini buzadigan yoki telefonda buyruq ishga tushiradigan variantlar rad etiladi. */
    private val BLOCKED = setOf(
        "--exec", "--exec-before-download", "-o", "--output", "-P", "--paths",
        "--config-locations", "--config-location", "--plugin-dirs", "--batch-file", "-a",
        "--download-archive", "--cookies", "--no-playlist", "--yes-playlist",
    )

    fun blocked(args: List<String>): List<String> =
        args.filter { it.startsWith("-") }.map { it.substringBefore('=') }.filter { it in BLOCKED }.distinct()
}
