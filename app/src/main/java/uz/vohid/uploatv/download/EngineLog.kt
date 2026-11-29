package uz.vohid.uploatv.download

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** yt-dlp chiqargan oxirgi qatorlar (Sozlamalar › Yuklovchi › Jonli log). */
object EngineLog {
    private const val MAX = 400
    private val progress = Regex("""^\[download]\s+\d+(\.\d+)?%""")
    private val _lines = MutableStateFlow<List<String>>(emptyList())
    val lines: StateFlow<List<String>> = _lines.asStateFlow()

    @Synchronized
    fun add(line: String) {
        val l = line.trim()
        if (l.isEmpty()) return
        val cur = _lines.value
        // Foiz qatorlari tez-tez keladi: oxirgisi yangisiga almashtiriladi
        val next = if (progress.containsMatchIn(l) && cur.lastOrNull()?.let { progress.containsMatchIn(it) } == true) {
            cur.dropLast(1) + l
        } else {
            cur + l
        }
        _lines.value = if (next.size > MAX) next.takeLast(MAX) else next
    }

    fun clear() {
        _lines.value = emptyList()
    }
}
