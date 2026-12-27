package de.psdev.devdrawer.ui

import androidx.activity.ComponentActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.core.view.WindowCompat
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Robolectric's system is in light mode by default. */
@RunWith(RobolectricTestRunner::class)
class SystemBarsEffectTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private fun assertDarkIcons(expected: Boolean) = composeTestRule.runOnIdle {
        val window = composeTestRule.activity.window
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        assertEquals(expected, controller.isAppearanceLightStatusBars)
        assertEquals(expected, controller.isAppearanceLightNavigationBars)
    }

    @Test
    fun `given a light system, when the app is dark, then the system bar icons are light`() {
        // Given / When
        composeTestRule.setContent { SystemBarsEffect(darkTheme = true) }

        // Then
        assertDarkIcons(false)
    }

    @Test
    fun `given a light system, when the app changes from dark to light, then the system bar icons are dark`() {
        // Given
        var darkTheme by mutableStateOf(true)
        composeTestRule.setContent { SystemBarsEffect(darkTheme = darkTheme) }
        assertDarkIcons(false)

        // When
        darkTheme = false

        // Then
        assertDarkIcons(true)
    }
}
