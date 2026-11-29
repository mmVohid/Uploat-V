package uz.vohid.uploatv.baselineprofile

import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Ilovaning haqiqiy ishlatilishidan Baseline Profile hosil qiladi (`./gradlew :app:generateBaselineProfile`). */
@RunWith(AndroidJUnit4::class)
class BaselineProfileGenerator {
    @get:Rule
    val rule = BaselineProfileRule()

    @Test
    fun generate() = rule.collect(
        packageName = APP_ID,
        includeInStartupProfile = true,
    ) {
        pressHome()
        startActivityAndWait()
        dismissOnboarding()
        walkMainScreens()
    }
}
