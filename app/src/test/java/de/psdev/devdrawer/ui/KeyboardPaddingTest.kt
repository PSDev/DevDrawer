package de.psdev.devdrawer.ui

import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class KeyboardPaddingTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private var windowHeight = 0
    private var pageHeight = 0

    private fun showKeyboard(height: Int) {
        composeTestRule.runOnIdle {
            val insets = WindowInsetsCompat.Builder()
                .setInsets(WindowInsetsCompat.Type.ime(), Insets.of(0, 0, 0, height))
                .setVisible(WindowInsetsCompat.Type.ime(), height > 0)
                .build()
            ViewCompat.dispatchApplyWindowInsets(composeTestRule.activity.window.decorView, insets)
        }
        composeTestRule.waitForIdle()
    }

    @Test
    fun `given a page above the bottom bar, when the keyboard opens, then the page ends at the keyboard`() {
        // Given
        composeTestRule.runOnUiThread { composeTestRule.activity.enableEdgeToEdge() }
        composeTestRule.setContent {
            val bottomBar = with(LocalDensity.current) { 80.toDp() }
            Box(Modifier.fillMaxSize().onSizeChanged { windowHeight = it.height }) {
                Box(Modifier.pagePadding(PaddingValues(bottom = bottomBar)).fillMaxSize().onSizeChanged { pageHeight = it.height })
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(windowHeight - 80, pageHeight)

        // When
        showKeyboard(height = 200)

        // Then (not 280: the keyboard covers the bottom bar)
        assertEquals(windowHeight - 200, pageHeight)

        // When closed, then the page ends at the bottom bar again
        showKeyboard(height = 0)
        assertEquals(windowHeight - 80, pageHeight)
    }
}
