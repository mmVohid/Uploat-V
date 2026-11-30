package uz.vohid.vport

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import uz.vohid.vport.data.MediaFormat
import uz.vohid.vport.data.Quality
import uz.vohid.vport.download.DownloadItem
import uz.vohid.vport.download.NetworkModeException
import uz.vohid.vport.download.Status
import uz.vohid.vport.data.NetworkMode

class DownloadItemTest {

    private fun sample(status: Status = Status.DONE) = DownloadItem(
        id = "id-1",
        url = "https://youtu.be/abc12345678",
        title = "Sinov video",
        thumbnail = "https://img.example/t.jpg",
        uploader = "Muallif",
        quality = Quality.P720,
        playlist = true,
        playlistItems = "1-3,5",
        skipDownloaded = true,
        format = MediaFormat.MP3,
        sectionStart = 80,
        sectionEnd = 225,
        paused = true,
        status = status,
        detail = "tayyor",
        error = "xato",
        errorDetail = "texnik matn",
        savedUri = "content://media/1",
        mime = "audio/mpeg",
        savedTo = "Download/V-Port",
        createdAt = 1_700_000_000_000L,
    )

    @Test fun jsonRoundTripKeepsPersistedFields() {
        val back = DownloadItem.fromJson(JSONObject(sample().toJson().toString()))
        assertEquals(sample(), back.copy(progress = 0f))
    }

    @Test fun doneItemsRestoreWithFullProgress() {
        assertEquals(1f, DownloadItem.fromJson(sample(Status.DONE).toJson()).progress, 0f)
        assertEquals(0f, DownloadItem.fromJson(sample(Status.FAILED).toJson()).progress, 0f)
    }

    @Test fun incognitoFlagIsNeverWrittenToHistory() {
        val json = sample().copy(incognito = true).toJson()
        assertFalse(json.has("incognito"))
        assertFalse(DownloadItem.fromJson(json).incognito)
    }

    @Test fun missingOrUnknownValuesFallBackToSafeDefaults() {
        val o = JSONObject().put("id", "1").put("url", "https://site.com/v")
            .put("quality", "NOPE").put("format", "NOPE").put("status", "NOPE")
        val item = DownloadItem.fromJson(o)
        assertEquals("Nomsiz", item.title)
        assertEquals(Quality.BEST, item.quality)
        assertEquals(MediaFormat.MP4, item.format)
        assertEquals(Status.FAILED, item.status)
        assertNull(item.thumbnail)
        assertNull(item.sectionStart)
        assertNull(item.sectionEnd)
        assertFalse(item.paused)
    }

    @Test fun activeOnlyWhileQueuedOrRunning() {
        assertTrue(sample(Status.QUEUED).isActive)
        assertTrue(sample(Status.RUNNING).isActive)
        assertFalse(sample(Status.DONE).isActive)
        assertFalse(sample(Status.FAILED).isActive)
        assertFalse(sample(Status.CANCELED).isActive)
    }

    @Test fun sectionLabelNeedsBothEnds() {
        assertEquals("1:20–3:45", sample().sectionLabel)
        assertNull(sample().copy(sectionEnd = null).sectionLabel)
        assertNull(sample().copy(sectionStart = null).sectionLabel)
    }

    @Test fun networkModeMessagesDifferPerMode() {
        val wifi = NetworkModeException(NetworkMode.WIFI).message
        val mobile = NetworkModeException(NetworkMode.MOBILE).message
        assertTrue(wifi!!.contains("Wi"))
        assertTrue(mobile!!.contains("mobil"))
        assertFalse(wifi == mobile)
    }
}
