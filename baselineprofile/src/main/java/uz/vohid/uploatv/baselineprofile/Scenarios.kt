package uz.vohid.uploatv.baselineprofile

import androidx.benchmark.macro.MacrobenchmarkScope
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until

const val APP_ID = "uz.vohid.uploatv"
private const val WAIT_MS = 3_000L

/** Birinchi ochilishdagi ruxsatlar oynasi bo'lsa, "Hozir emas" bosib yopiladi. */
fun MacrobenchmarkScope.dismissOnboarding() {
    if (device.wait(Until.hasObject(By.text("Hozir emas")), WAIT_MS)) {
        device.findObject(By.text("Hozir emas"))?.click()
        device.waitForIdle()
    }
}

private fun MacrobenchmarkScope.clickDesc(desc: String): Boolean {
    val target = device.wait(Until.findObject(By.desc(desc)), WAIT_MS) ?: return false
    target.click()
    device.waitForIdle()
    return true
}

private fun MacrobenchmarkScope.clickText(text: String): Boolean {
    val target = device.wait(Until.findObject(By.text(text)), WAIT_MS) ?: return false
    target.click()
    device.waitForIdle()
    return true
}

private fun MacrobenchmarkScope.scrollDown() {
    val w = device.displayWidth
    val h = device.displayHeight
    repeat(2) {
        device.swipe(w / 2, h * 3 / 4, w / 2, h / 4, 20)
        device.waitForIdle()
    }
}

/**
 * Asosiy ekranlar bo'ylab yuradi: Bosh sahifa, Yuklashlar, Sozlamalar va uning ichki sahifalari.
 * Topilmagan element e'tiborsiz qoldiriladi: profil to'liq bo'lmasa ham build yiqilmaydi.
 */
fun MacrobenchmarkScope.walkMainScreens() {
    // Yangiliklar oynasi
    if (clickDesc("Xabarlar")) {
        scrollDown()
        device.pressBack()
        device.waitForIdle()
    }
    // Yuklashlar
    if (clickDesc("Video yuklashlari")) {
        scrollDown()
        device.pressBack()
        device.waitForIdle()
    }
    // Sozlamalar va ichki sahifalar
    if (clickDesc("Sozlamalar")) {
        scrollDown()
        for (page in listOf("Yuklash", "Tashqi ko'rinish", "Maxfiylik", "Yuklovchi", "Ilova haqida")) {
            if (clickText(page)) {
                scrollDown()
                device.pressBack()
                device.waitForIdle()
            }
        }
        device.pressBack()
        device.waitForIdle()
    }
}
