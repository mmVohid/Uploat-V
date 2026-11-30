package uz.vohid.vport

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import uz.vohid.vport.download.CookieParser

class CookieParserTest {

    private val now = 1_800_000_000L

    @Test fun parsesNetscapeLines() {
        val text = ".example.com\tTRUE\t/\tTRUE\t${now + 1000}\tsid\tabc"
        val r = CookieParser.parse(text, now)
        assertEquals(1, r.cookies.size)
        assertTrue(r.cookies.containsKey(".example.com|sid"))
        assertEquals(0, r.skipped)
        assertEquals(0, r.expired)
    }

    @Test fun keepsHttpOnlyAndSkipsComments() {
        val text = "# Netscape HTTP Cookie File\n#HttpOnly_.example.com\tTRUE\t/\tTRUE\t0\tsess\tv\n"
        val r = CookieParser.parse(text, now)
        assertEquals(1, r.cookies.size)
        assertTrue(r.cookies.containsKey(".example.com|sess"))
    }

    @Test fun countsExpiredAndBrokenLines() {
        val text = listOf(
            ".a.com\tTRUE\t/\tFALSE\t${now - 10}\told\t1",
            "buzilgan qator",
            ".b.com\tMAYBE\t/\tFALSE\t0\tx\t1",
            ".c.com\tTRUE\t/\tFALSE\t0\tok\t1",
        ).joinToString("\n")
        val r = CookieParser.parse(text, now)
        assertEquals(1, r.expired)
        assertEquals(2, r.skipped)
        assertEquals(setOf(".c.com|ok"), r.cookies.keys)
    }

    @Test fun laterDuplicateWins() {
        val text = ".a.com\tTRUE\t/\tFALSE\t0\tn\tone\n.a.com\tTRUE\t/\tFALSE\t0\tn\ttwo"
        val r = CookieParser.parse(text, now)
        assertEquals(1, r.cookies.size)
        assertTrue(r.cookies.values.single().endsWith("two"))
    }
}
