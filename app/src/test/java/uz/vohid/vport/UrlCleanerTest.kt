package uz.vohid.vport

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test
import uz.vohid.vport.download.UrlCleaner

class UrlCleanerTest {

    @Test fun youtubeKeepsOnlyVideoParams() {
        assertEquals(
            "https://www.youtube.com/watch?v=abc123DEF45&t=30",
            UrlCleaner.clean("https://www.youtube.com/watch?v=abc123DEF45&si=XYZ&t=30&utm_source=x"),
        )
    }

    @Test fun instagramAndTiktokDropAllParams() {
        assertEquals("https://www.instagram.com/reel/Cxyz/", UrlCleaner.clean("https://www.instagram.com/reel/Cxyz/?igsh=abc"))
        assertEquals("https://www.tiktok.com/@u/video/1", UrlCleaner.clean("https://www.tiktok.com/@u/video/1?is_from_webapp=1"))
    }

    @Test fun otherSitesKeepUsefulParamsButLoseTracking() {
        assertEquals("https://example.com/v?id=5", UrlCleaner.clean("https://example.com/v?id=5&fbclid=1&utm_campaign=a"))
    }

    @Test fun urlWithoutQueryIsUnchanged() {
        assertEquals("https://example.com/video", UrlCleaner.clean("  https://example.com/video  "))
    }

    @Test fun sameYoutubeVideoGivesSameKey() {
        val a = UrlCleaner.key("https://youtu.be/abc123DEF45?si=1")
        val b = UrlCleaner.key("https://www.youtube.com/watch?v=abc123DEF45")
        val c = UrlCleaner.key("https://www.youtube.com/shorts/abc123DEF45")
        assertEquals("yt:abc123DEF45", a)
        assertEquals(a, b)
        assertEquals(a, c)
    }

    @Test fun differentVideosGiveDifferentKeys() {
        assertNotEquals(
            UrlCleaner.key("https://www.youtube.com/watch?v=aaaaaaaaaaa"),
            UrlCleaner.key("https://www.youtube.com/watch?v=bbbbbbbbbbb"),
        )
    }
}
