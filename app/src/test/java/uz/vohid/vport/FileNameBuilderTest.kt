package uz.vohid.vport

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import uz.vohid.vport.download.FileNameBuilder
import uz.vohid.vport.download.FileNameBuilder.Check

class FileNameBuilderTest {

    private fun bad(s: String) = check(FileNameBuilder.check(s) is Check.Bad) { "«$s» xato bo'lishi kerak edi" }
    private fun check(ok: Boolean, msg: () -> String) = assertTrue(msg(), ok)

    @Test fun validTemplateBecomesPattern() {
        val r = FileNameBuilder.check("{uploader} - {title}") as Check.Ok
        assertEquals("%(uploader|Noma'lum).40s - %(title).80s", r.pattern)
    }

    @Test fun percentInLiteralIsEscaped() {
        val r = FileNameBuilder.check("100% {title}") as Check.Ok
        assertTrue(r.pattern.startsWith("100%% "))
    }

    @Test fun rejectsEmptyForbiddenAndUnknown() {
        bad("")
        bad("   ")
        bad("{title}/{id}")
        bad("{title}:{id}")
        bad(".{title}")
        bad("{nomalum} {title}")
        bad("{title")
        bad("{uploader}")
    }

    @Test fun rejectsTooLong() {
        bad("{title}" + "x".repeat(FileNameBuilder.MAX_LENGTH))
    }

    @Test fun previewUsesSamplesAndAddsExtension() {
        assertEquals("Kanal nomi - Video nomi.mp4", FileNameBuilder.preview("{uploader} - {title}"))
        assertNull(FileNameBuilder.preview("{uploader}"))
    }
}
