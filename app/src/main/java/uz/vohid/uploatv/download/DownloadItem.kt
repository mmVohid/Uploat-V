package uz.vohid.uploatv.download

import org.json.JSONObject
import uz.vohid.uploatv.data.MediaFormat
import uz.vohid.uploatv.data.Quality

enum class Status { QUEUED, RUNNING, DONE, FAILED, CANCELED }

data class DownloadItem(
    val id: String,
    val url: String,
    val title: String,
    val thumbnail: String?,
    val uploader: String?,
    val quality: Quality,
    val playlist: Boolean,
    /** Playlistdan tanlangan videolar, yt-dlp formatida ("1-3,5"); null = hammasi. */
    val playlistItems: String? = null,
    /** Playlistda avval yuklangan videolar o'tkazib yuboriladi (faqat yangilari tushadi). */
    val skipDownloaded: Boolean = false,
    /** Shu yuklash qaysi turda olinadi: sozlama keyin o'zgarsa ham bu yuklash o'z turida qoladi. */
    val format: MediaFormat = MediaFormat.MP4,
    /** Faqat videoning bir qismi yuklanadi: boshlanish va tugash (soniya); null = butun video. */
    val sectionStart: Long? = null,
    val sectionEnd: Long? = null,
    /** Foydalanuvchi pauza qilgan: status CANCELED, lekin yarim fayl saqlanadi va davom ettiriladi. */
    val paused: Boolean = false,
    val status: Status = Status.QUEUED,
    val progress: Float = 0f,
    val detail: String = "",
    val error: String? = null,
    /** Texnik xato matni (nusxalash uchun). */
    val errorDetail: String? = null,
    val savedUri: String? = null,
    val mime: String? = null,
    /** Fayl saqlangan joy (ko'rsatish uchun), masalan "Download/Uploat-V". */
    val savedTo: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    /** Inkognito rejimida yuklangan: tarixga saqlanmaydi. */
    val incognito: Boolean = false,
) {
    val isActive get() = status == Status.QUEUED || status == Status.RUNNING

    /** "1:20–3:45" ko'rinishida; butun video bo'lsa null. */
    val sectionLabel: String?
        get() = if (sectionStart != null && sectionEnd != null) "${TimeRange.format(sectionStart)}–${TimeRange.format(sectionEnd)}" else null

    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("url", url)
        put("title", title)
        put("thumbnail", thumbnail)
        put("uploader", uploader)
        put("quality", quality.name)
        put("playlist", playlist)
        put("playlistItems", playlistItems)
        put("skipDownloaded", skipDownloaded)
        put("format", format.name)
        put("sectionStart", sectionStart ?: JSONObject.NULL)
        put("sectionEnd", sectionEnd ?: JSONObject.NULL)
        put("paused", paused)
        put("status", status.name)
        put("detail", detail)
        put("error", error)
        put("errorDetail", errorDetail)
        put("savedUri", savedUri)
        put("mime", mime)
        put("savedTo", savedTo)
        put("createdAt", createdAt)
    }

    companion object {
        fun fromJson(o: JSONObject): DownloadItem {
            fun s(k: String): String? = if (o.isNull(k)) null else o.optString(k).takeIf { it.isNotEmpty() }
            return DownloadItem(
                id = o.getString("id"),
                url = o.getString("url"),
                title = o.optString("title", "Nomsiz"),
                thumbnail = s("thumbnail"),
                uploader = s("uploader"),
                quality = runCatching { Quality.valueOf(o.optString("quality")) }.getOrDefault(Quality.BEST),
                playlist = o.optBoolean("playlist"),
                playlistItems = s("playlistItems"),
                skipDownloaded = o.optBoolean("skipDownloaded"),
                format = runCatching { MediaFormat.valueOf(o.optString("format")) }.getOrDefault(MediaFormat.MP4),
                sectionStart = if (o.has("sectionStart") && !o.isNull("sectionStart")) o.getLong("sectionStart") else null,
                sectionEnd = if (o.has("sectionEnd") && !o.isNull("sectionEnd")) o.getLong("sectionEnd") else null,
                paused = o.optBoolean("paused", false),
                status = runCatching { Status.valueOf(o.optString("status")) }.getOrDefault(Status.FAILED),
                progress = if (o.optString("status") == Status.DONE.name) 1f else 0f,
                detail = o.optString("detail"),
                error = s("error"),
                errorDetail = s("errorDetail"),
                savedUri = s("savedUri"),
                mime = s("mime"),
                savedTo = s("savedTo"),
                createdAt = o.optLong("createdAt"),
            )
        }
    }
}
