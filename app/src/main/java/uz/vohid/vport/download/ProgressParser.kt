package uz.vohid.vport.download

/** yt-dlp va ffmpeg chiqish qatorlaridan yuklash holatini ajratadi (Android'ga bog'liq emas, unit test qilinadi). */
object ProgressParser {
    private val ITEM_REGEX = Regex("""Downloading item (\d+) of (\d+)""")
    private val SPEED_REGEX = Regex("""\bat\s+(\d+(?:\.\d+)?\s?[KMGT]?i?B/s)""")
    private val FFMPEG_TIME_REGEX = Regex("""time=(\d+):(\d{2}):(\d{2})""")

    /** "Downloading item 3 of 12" -> (3, 12). */
    fun playlistItem(line: String): Pair<Int, Int>? = ITEM_REGEX.find(line)?.let { it.groupValues[1].toInt() to it.groupValues[2].toInt() }

    /** "at 1.25MiB/s" -> "1.25MB/s". */
    fun speed(line: String): String? = SPEED_REGEX.find(line)?.groupValues?.get(1)?.replace("iB", "B")

    /** ffmpeg "time=00:01:20" -> 80 soniya. */
    fun ffmpegSeconds(line: String): Long? = FFMPEG_TIME_REGEX.find(line)?.destructured?.let { (h, m, s) -> h.toLong() * 3600 + m.toLong() * 60 + s.toLong() }

    /** Videoning bir qismi yuklanganda taraqqiyot (0..0.99). */
    fun sectionProgress(doneSec: Long, start: Long, end: Long): Float = (doneSec.toFloat() / (end - start).coerceAtLeast(1L)).coerceIn(0f, 0.99f)

    /** Playlistda umumiy taraqqiyot (0..1): [index] hozirgi video (1 dan), [percent] uning foizi. */
    fun overall(index: Int, total: Int, percent: Float): Float = if (total > 1) ((index - 1) + percent / 100f) / total else percent / 100f
}

/** [item] ni ro'yxatda [toIndex] o'ringa o'tkazadi; ro'yxatda bo'lmasa, ro'yxat o'zgarmaydi. */
fun <T> moveInList(list: List<T>, item: T, toIndex: Int): List<T> {
    if (item !in list) return list
    val m = list.toMutableList()
    m.remove(item)
    m.add(toIndex.coerceIn(0, m.size), item)
    return m
}
