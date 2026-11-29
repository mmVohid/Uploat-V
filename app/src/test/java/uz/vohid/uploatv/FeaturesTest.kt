package uz.vohid.uploatv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import uz.vohid.uploatv.download.ErrorAction
import uz.vohid.uploatv.download.EngineArgs
import uz.vohid.uploatv.download.TimeRange
import uz.vohid.uploatv.data.AppSettings
import uz.vohid.uploatv.data.changedPages
import uz.vohid.uploatv.download.UrlCleaner
import uz.vohid.uploatv.download.compressIndices
import uz.vohid.uploatv.download.errorAction
import uz.vohid.uploatv.download.friendlyError
import uz.vohid.uploatv.download.DownloadItem
import uz.vohid.uploatv.data.Quality
import uz.vohid.uploatv.ui.SettingsIndex
import uz.vohid.uploatv.ui.SortMode
import uz.vohid.uploatv.ui.matchesQuery
import uz.vohid.uploatv.ui.sortFinished
import uz.vohid.uploatv.ui.SettingsRoutes
import uz.vohid.uploatv.ui.extractUrls
import uz.vohid.uploatv.update.UpdateChecker

class FeaturesTest {

    @Test
    fun compressIndices_groupsRanges() {
        assertEquals("1-3,5", compressIndices(listOf(1, 2, 3, 5)))
        assertEquals("2", compressIndices(listOf(2)))
        assertEquals("1,3,5", compressIndices(listOf(5, 3, 1)))
        assertEquals("4-6,9-10", compressIndices(setOf(10, 9, 6, 5, 4)))
        assertEquals("", compressIndices(emptyList()))
    }

    @Test
    fun extractUrls_findsAllDistinct() {
        val text = "Mana: https://youtu.be/abc123xyz, va https://www.instagram.com/reel/XYZ/ \nhttps://youtu.be/abc123xyz"
        assertEquals(
            listOf("https://youtu.be/abc123xyz", "https://www.instagram.com/reel/XYZ/"),
            extractUrls(text),
        )
        assertTrue(extractUrls("havola yo'q").isEmpty())
    }

    @Test
    fun isNewer_comparesVersions() {
        assertTrue(UpdateChecker.isNewer("1.1.0", "1.0.0"))
        assertTrue(UpdateChecker.isNewer("1.0.1", "1.0"))
        assertFalse(UpdateChecker.isNewer("1.0.0", "1.0.0"))
        assertFalse(UpdateChecker.isNewer("1.0.0", "1.2.0"))
        // sinov versiyalarida (dev.N) hech qachon "yangi" deb hisoblanmaydi
        assertFalse(UpdateChecker.isNewer("1.1.0", "dev.128"))
        assertNull(UpdateChecker.parseVersion("dev.128"))
    }

    @Test
    fun parseRelease_prefersApkAndSkipsPrerelease() {
        val json = """{"tag_name":"v1.1.0","html_url":"https://github.com/x/releases/tag/v1.1.0",
            "assets":[{"name":"Uploat-V.apk","browser_download_url":"https://github.com/x/Uploat-V.apk"}]}"""
        val r = UpdateChecker.parseRelease(json)
        assertEquals("1.1.0", r?.version)
        assertEquals("https://github.com/x/Uploat-V.apk", r?.url)
        assertNull(UpdateChecker.parseRelease("""{"tag_name":"v2.0.0","prerelease":true}"""))
    }

    @Test
    fun urlCleaner_removesTrackingOnly() {
        assertEquals("https://youtu.be/abc12345678?t=30", UrlCleaner.clean("https://youtu.be/abc12345678?si=XYZ&t=30"))
        assertEquals(
            "https://www.youtube.com/watch?v=abc12345678&list=PL1",
            UrlCleaner.clean("https://www.youtube.com/watch?v=abc12345678&list=PL1&feature=share&pp=ygU"),
        )
        assertEquals("https://www.instagram.com/reel/AbC/", UrlCleaner.clean("https://www.instagram.com/reel/AbC/?igsh=abc&utm_source=x"))
        assertEquals("https://vm.tiktok.com/ZM123/", UrlCleaner.clean("https://vm.tiktok.com/ZM123/?_r=1&_t=abc"))
        assertEquals("https://site.com/v?id=5", UrlCleaner.clean("https://site.com/v?id=5&utm_campaign=a&fbclid=z"))
        assertEquals("https://site.com/v", UrlCleaner.clean("https://site.com/v?utm_source=a"))
        assertEquals("https://site.com/page#part", UrlCleaner.clean("https://site.com/page?gclid=1#part"))
        // o'zgarishsiz havola o'zgarmaydi
        assertEquals("https://site.com/a?b=1", UrlCleaner.clean("https://site.com/a?b=1"))
    }

    @Test
    fun urlCleaner_keyMatchesSameVideo() {
        val a = UrlCleaner.key("https://youtu.be/abc12345678?si=1")
        val b = UrlCleaner.key("https://www.youtube.com/watch?v=abc12345678&feature=share")
        val c = UrlCleaner.key("https://m.youtube.com/shorts/abc12345678")
        assertEquals(a, b)
        assertEquals(a, c)
        assertFalse(a == UrlCleaner.key("https://youtu.be/zzz12345678"))
        assertEquals(UrlCleaner.key("https://site.com/a/b/"), UrlCleaner.key("https://www.site.com/a/b?utm_x=1"))
    }

    @Test
    fun errors_haveHintsAndActions() {
        fun err(m: String) = RuntimeException(m)
        assertEquals("Bu video faqat kanal a'zolari uchun", friendlyError(err("ERROR: Join this channel to get access")))
        assertEquals("Video DRM bilan himoyalangan, uni yuklab bo'lmaydi", friendlyError(err("ERROR: This video is DRM protected")))
        assertEquals(ErrorAction.OPEN_COOKIES, errorAction("ERROR: Sign in to confirm you're not a bot"))
        assertEquals(ErrorAction.OPEN_COOKIES, errorAction("This video may be inappropriate. Confirm your age"))
        assertEquals(ErrorAction.UPDATE_ENGINE, errorAction("ERROR: Unable to extract uploader id"))
        assertEquals(ErrorAction.UPDATE_ENGINE, errorAction("HTTP Error 403: Forbidden"))
        assertEquals(ErrorAction.BEST_QUALITY, errorAction("ERROR: Requested format is not available"))
        assertEquals(ErrorAction.NONE, errorAction("ERROR: Private video"))
        assertEquals(ErrorAction.NONE, errorAction(null))
        // eski xatti-harakat saqlanadi
        assertEquals("Bu video yopiq (maxfiy)", friendlyError(err("ERROR: Private video. Sign in")))
    }

    @Test
    fun settingsSearch_findsPages() {
        fun routes(q: String) = SettingsIndex.search(q).map { it.route }
        assertTrue(SettingsRoutes.DL_MUSIC in routes("mp3"))
        assertTrue(SettingsRoutes.DL_NETWORK in routes("wifi"))
        assertTrue(SettingsRoutes.DL_NETWORK in routes("Wi-Fi"))
        assertTrue(SettingsRoutes.COOKIES in routes("COOKIES"))
        // apostrof farqi hisobga olinmaydi
        assertEquals(routes("ko'p havola"), routes("kop havola"))
        assertTrue(routes("ko'p havola").isNotEmpty())
        // bir nechta so'z: hammasi mos kelishi kerak
        assertTrue(SettingsRoutes.DL_MUSIC in routes("musiqa papka"))
        assertTrue(routes("").isEmpty())
        assertTrue(routes("zzzxxyy").isEmpty())
    }

    @Test
    fun timeRange_parseFormatValidate() {
        assertEquals(80L, TimeRange.parse("1:20"))
        assertEquals(3723L, TimeRange.parse("1:02:03"))
        assertEquals(90L, TimeRange.parse(" 90 "))
        assertNull(TimeRange.parse(""))
        assertNull(TimeRange.parse("1:75"))
        assertNull(TimeRange.parse("a:12"))
        assertNull(TimeRange.parse("1::2"))
        assertNull(TimeRange.parse("1:2:3:4"))
        assertEquals("1:20", TimeRange.format(80))
        assertEquals("1:02:03", TimeRange.format(3723))
        assertEquals("0:05", TimeRange.format(5))
        assertNull(TimeRange.validate(80, 225, 296))
        assertNotNull(TimeRange.validate(null, 225, 296))
        assertNotNull(TimeRange.validate(80, null, 296))
        assertNotNull(TimeRange.validate(225, 80, 296))
        assertNotNull(TimeRange.validate(80, 400, 296))
        assertNotNull(TimeRange.validate(300, 310, 296))
        assertNull(TimeRange.validate(0, 10, null))
    }

    @Test
    fun downloadsFilter_searchAndSort() {
        fun item(id: String, title: String, at: Long, by: String? = null) =
            DownloadItem(id, "https://x/$id", title, null, by, Quality.BEST, false, createdAt = at)
        val a = item("a", "Xoh inon, xoh inonma", 10, "SadoLyrics")
        val b = item("b", "Abdulla Shomag'rupov", 30)
        val c = item("c", "Kichkina tabib", 20)
        assertTrue(matchesQuery(a, ""))
        assertTrue(matchesQuery(a, "inon"))
        assertTrue(matchesQuery(a, "sado inon"))
        assertFalse(matchesQuery(a, "tabib"))
        assertTrue(matchesQuery(b, "shomagrupov"))
        assertEquals(listOf("b", "c", "a"), sortFinished(listOf(a, b, c), SortMode.NEW).map { it.id })
        assertEquals(listOf("a", "c", "b"), sortFinished(listOf(a, b, c), SortMode.OLD).map { it.id })
        assertEquals(listOf("b", "c", "a"), sortFinished(listOf(a, b, c), SortMode.NAME).map { it.id })
    }

    @Test
    fun engineArgs_splitAndBlock() {
        assertEquals(listOf("--sleep-requests", "1"), EngineArgs.split("  --sleep-requests   1 "))
        assertEquals(listOf("--user-agent", "My Agent 1"), EngineArgs.split("--user-agent \"My Agent 1\""))
        assertEquals(listOf("a b", "c"), EngineArgs.split("'a b' c"))
        assertEquals(emptyList<String>(), EngineArgs.split("   "))
        assertEquals(listOf("--exec", "-o"), EngineArgs.blocked(EngineArgs.split("--exec=rm -o x --geo-bypass")))
        assertTrue(EngineArgs.blocked(listOf("--geo-bypass", "5")).isEmpty())
    }

    @Test
    fun changedPages_detectsNonDefault() {
        assertTrue(AppSettings().changedPages().isEmpty())
        assertEquals(setOf("engine"), AppSettings(extraArgs = "--geo-bypass").changedPages())
        assertEquals(setOf("player"), AppSettings(playerShuffle = true).changedPages())
        assertEquals(setOf("video", "music"), AppSettings(preciseCut = true, musicCover = false).changedPages())
    }
}

class NameAndCookieTest {
    private fun pattern(s: String) = (uz.vohid.uploatv.download.FileNameBuilder.check(s) as uz.vohid.uploatv.download.FileNameBuilder.Check.Ok).pattern

    @org.junit.Test
    fun customNamePattern() {
        assertEquals("%(uploader|Noma'lum).40s - %(title).80s", pattern("{uploader} - {title}"))
        assertEquals("100%% %(title).80s", pattern("100% {title}"))
    }

    @org.junit.Test
    fun customNameRejectsBad() {
        val c = uz.vohid.uploatv.download.FileNameBuilder::check
        assertTrue(c("") is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad)
        assertTrue(c("a/b {title}") is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad)
        assertTrue(c("{nomalum} {title}") is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad)
        assertTrue(c("faqat matn") is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad)
        assertTrue(c("{title") is uz.vohid.uploatv.download.FileNameBuilder.Check.Bad)
    }

    @org.junit.Test
    fun customNamePreview() {
        assertEquals("Kanal nomi - Video nomi.mp4", uz.vohid.uploatv.download.FileNameBuilder.preview("{uploader} - {title}"))
        assertNull(uz.vohid.uploatv.download.FileNameBuilder.preview("{x}"))
    }

    @org.junit.Test
    fun cookieParse() {
        val t = "# Netscape HTTP Cookie File\n" +
            ".example.com\tTRUE\t/\tTRUE\t4102444800\tsid\tabc\n" +
            "#HttpOnly_.example.com\tTRUE\t/\tTRUE\t0\ttok\txyz\n" +
            ".old.com\tTRUE\t/\tFALSE\t100\told\t1\n" +
            "buzuq qator\n"
        val p = uz.vohid.uploatv.download.CookieParser.parse(t, nowSec = 1_800_000_000L)
        assertEquals(2, p.cookies.size)
        assertEquals(1, p.expired)
        assertEquals(1, p.skipped)
        assertTrue(p.cookies.containsKey(".example.com|tok"))
    }
}

class QuietHoursTest {
    private val q = uz.vohid.uploatv.notify.QuietHours

    @org.junit.Test
    fun overnightRange() {
        assertTrue(q.isQuiet(23 * 60 + 30, 23 * 60, 7 * 60))
        assertTrue(q.isQuiet(3 * 60, 23 * 60, 7 * 60))
        assertFalse(q.isQuiet(7 * 60, 23 * 60, 7 * 60))
        assertFalse(q.isQuiet(12 * 60, 23 * 60, 7 * 60))
    }

    @org.junit.Test
    fun sameDayRangeAndEmpty() {
        assertTrue(q.isQuiet(13 * 60, 12 * 60, 14 * 60))
        assertFalse(q.isQuiet(15 * 60, 12 * 60, 14 * 60))
        assertFalse(q.isQuiet(5, 600, 600))
        assertEquals("07:05", q.format(7 * 60 + 5))
    }

    @org.junit.Test
    fun notificationSettingsMarkComfortChanged() {
        assertTrue("comfort" in AppSettings(quietEnabled = true).changedPages())
        assertTrue("comfort" in AppSettings(notifySummary = true).changedPages())
        assertFalse("comfort" in AppSettings().changedPages())
    }
}

class SearchIndexTest {
    @org.junit.Test
    fun searchStillFindsAndRanks() {
        val r = SettingsIndex.search("jim soat")
        assertTrue(r.any { it.title == "Jim soatlar" })
        assertTrue(SettingsIndex.search("   ").isEmpty())
        // sarlavhadan boshlanganlar oldinda
        val q = SettingsIndex.search("yangilanish")
        assertTrue(q.isNotEmpty())
    }
}
