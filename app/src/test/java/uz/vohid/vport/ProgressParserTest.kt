package uz.vohid.vport

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import uz.vohid.vport.download.ProgressParser
import uz.vohid.vport.download.moveInList

class ProgressParserTest {

    @Test fun playlistItemIsParsed() {
        assertEquals(3 to 12, ProgressParser.playlistItem("[download] Downloading item 3 of 12"))
        assertNull(ProgressParser.playlistItem("[download]  45.2% of 10.00MiB"))
    }

    @Test fun speedIsNormalized() {
        assertEquals("1.25MB/s", ProgressParser.speed("[download]  45.2% of 10.00MiB at 1.25MiB/s ETA 00:05"))
        assertEquals("500KB/s", ProgressParser.speed("[download] 10% of 5MiB at 500KiB/s ETA 00:10"))
        assertNull(ProgressParser.speed("[download] Destination: video.mp4"))
    }

    @Test fun ffmpegTimeIsConvertedToSeconds() {
        assertEquals(80L, ProgressParser.ffmpegSeconds("frame=100 fps=25 time=00:01:20.50 bitrate=1000kbits/s"))
        assertEquals(3723L, ProgressParser.ffmpegSeconds("size=1kB time=01:02:03.00"))
        assertNull(ProgressParser.ffmpegSeconds("[download] 10%"))
    }

    @Test fun sectionProgressIsClamped() {
        assertEquals(0.5f, ProgressParser.sectionProgress(40, 100, 180), 1e-6f)
        assertEquals(0.99f, ProgressParser.sectionProgress(500, 100, 180), 1e-6f)
        assertEquals(0f, ProgressParser.sectionProgress(0, 50, 50), 1e-6f)
    }

    @Test fun overallProgressCountsPlaylistPosition() {
        assertEquals(0.375f, ProgressParser.overall(2, 4, 50f), 1e-6f)
        assertEquals(0.5f, ProgressParser.overall(1, 1, 50f), 1e-6f)
        assertEquals(1f, ProgressParser.overall(4, 4, 100f), 1e-6f)
    }

    @Test fun moveInListReordersAndClamps() {
        val l = listOf("a", "b", "c")
        assertEquals(listOf("c", "a", "b"), moveInList(l, "c", 0))
        assertEquals(listOf("b", "c", "a"), moveInList(l, "a", 99))
        assertEquals(listOf("c", "a", "b"), moveInList(l, "c", -5))
        assertEquals(listOf("a", "c", "b"), moveInList(l, "b", 2))
    }

    @Test fun moveInListIgnoresUnknownItem() {
        val l = listOf("a", "b")
        assertEquals(l, moveInList(l, "zzz", 0))
    }
}
