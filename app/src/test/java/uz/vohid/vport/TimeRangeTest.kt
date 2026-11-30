package uz.vohid.vport

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import uz.vohid.vport.download.TimeRange

class TimeRangeTest {

    @Test fun parsesSupportedFormats() {
        assertEquals(90L, TimeRange.parse("90"))
        assertEquals(80L, TimeRange.parse("1:20"))
        assertEquals(3723L, TimeRange.parse("1:02:03"))
        assertEquals(80L, TimeRange.parse(" 1:20 "))
    }

    @Test fun rejectsInvalidInput() {
        assertNull(TimeRange.parse(""))
        assertNull(TimeRange.parse("a:10"))
        assertNull(TimeRange.parse("1:75"))
        assertNull(TimeRange.parse("1:2:3:4"))
        assertNull(TimeRange.parse("1::3"))
        assertNull(TimeRange.parse("-5"))
    }

    @Test fun formatsBackToText() {
        assertEquals("1:20", TimeRange.format(80))
        assertEquals("1:02:03", TimeRange.format(3723))
        assertEquals("0:05", TimeRange.format(5))
    }

    @Test fun validatesRange() {
        assertNull(TimeRange.validate(10, 20, 100))
        assertNull(TimeRange.validate(10, 20, null))
        assertNotNull(TimeRange.validate(null, 20, 100))
        assertNotNull(TimeRange.validate(10, null, 100))
        assertNotNull(TimeRange.validate(20, 10, 100))
        assertNotNull(TimeRange.validate(10, 10, 100))
        assertNotNull(TimeRange.validate(120, 130, 100))
        assertNotNull(TimeRange.validate(10, 130, 100))
    }
}
