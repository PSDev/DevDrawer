package de.psdev.devdrawer.widgets.ui.setup

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import de.psdev.devdrawer.ui.theme.DevDrawerTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class WidgetSetupScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun showPattern(pattern: String) = composeTestRule.setContent {
        DevDrawerTheme {
            WidgetSetup(state = WidgetSetupState(isLoading = false, source = SetupSource.PATTERN, pattern = pattern))
        }
    }

    @Test
    fun `given an invalid pattern, when shown, then it says so and Done is disabled`() {
        // Given / When
        showPattern("com.(")

        // Then
        composeTestRule.onNodeWithText("Not a valid pattern").assertExists()
        composeTestRule.onNodeWithText("Done").assertIsNotEnabled()
    }

    @Test
    fun `given a valid pattern that matches no app yet, when shown, then Done is enabled`() {
        // Given / When
        showPattern("com.mycompany.*")

        // Then
        composeTestRule.onNodeWithText("Not a valid pattern").assertDoesNotExist()
        composeTestRule.onNodeWithText("Done").assertIsEnabled()
    }

    @Test
    fun `given no pattern yet, when shown, then Done is disabled without an error`() {
        // Given / When
        showPattern(" ")

        // Then
        composeTestRule.onNodeWithText("Not a valid pattern").assertDoesNotExist()
        composeTestRule.onNodeWithText("Done").assertIsNotEnabled()
    }
}
