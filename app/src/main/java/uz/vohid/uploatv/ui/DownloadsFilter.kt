package uz.vohid.uploatv.ui

import uz.vohid.uploatv.download.DownloadItem

/** Yuklashlar sahifasidagi tartib: faqat tugaganlar tartiblanadi, faol yuklashlar tepada qoladi. */
enum class SortMode(val label: String) {
    NEW("Yangilari avval"),
    OLD("Eskilari avval"),
    NAME("Nomi bo'yicha"),
}

private fun norm(s: String) = s.lowercase().replace(Regex("[\\u0027\\u2019\\u02BB\\u02BC\\u2018`]"), "")

/** Sarlavha yoki muallif ichida qidiruv so'zlari (hammasi) bo'lsa mos keladi; bo'sh qidiruv hammasini o'tkazadi. */
fun matchesQuery(item: DownloadItem, query: String): Boolean {
    val tokens = norm(query).split(' ').filter { it.isNotBlank() }
    if (tokens.isEmpty()) return true
    val hay = norm("${item.title} ${item.uploader.orEmpty()}")
    return tokens.all { it in hay }
}

fun sortFinished(list: List<DownloadItem>, mode: SortMode): List<DownloadItem> = when (mode) {
    SortMode.NEW -> list.sortedByDescending { it.createdAt }
    SortMode.OLD -> list.sortedBy { it.createdAt }
    SortMode.NAME -> list.sortedBy { norm(it.title) }
}
