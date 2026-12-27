package de.psdev.devdrawer

import de.psdev.devdrawer.analytics.AnalyticsOptInCard
import android.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import de.psdev.devdrawer.appwidget.SortOrder
import de.psdev.devdrawer.database.Widget
import de.psdev.devdrawer.database.WidgetProfile
import de.psdev.devdrawer.profiles.DeleteDialogState
import de.psdev.devdrawer.profiles.WidgetInUseErrorAlertDialog
import de.psdev.devdrawer.profiles.ui.editor.AddAppSignatureFilterSheet
import de.psdev.devdrawer.profiles.ui.editor.AddAppSignaturePackageFilterDialogViewModel
import de.psdev.devdrawer.profiles.ui.editor.PackagePatternSheet
import de.psdev.devdrawer.profiles.ui.editor.PatternPreview
import de.psdev.devdrawer.settings.ListPreference
import de.psdev.devdrawer.ui.theme.DevDrawerTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Dialog text comes from string resources, so it is translated: under a German locale every dialog reads German.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "de")
class DialogStringResourcesTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val widgetProfile = WidgetProfile(name = "Arbeit")

    @Test
    fun `given a German locale, when showing the analytics opt-in card, then it reads German`() {
        // Given / When
        composeTestRule.setContent {
            DevDrawerTheme { AnalyticsOptInCard(onOptIn = {}, onOptOut = {}) }
        }

        // Then
        assertTexts("Nutzungsanalyse", "Erlauben", "Nein danke")
        composeTestRule.onNodeWithText("Keine personenbezogenen Daten", substring = true).assertExists()
        composeTestRule.onNodeWithText("wie du die App nutzt, zum Beispiel wenn du ein Profil anlegst oder löschst", substring = true).assertExists()
    }

    @Test
    fun `given a German locale, when showing the profile in use error, then it reads German`() {
        // Given
        val state = DeleteDialogState.InUseError(
            widgetProfile = widgetProfile,
            widgets = listOf(Widget(1, "Widget 1", Color.BLACK, widgetProfile.id))
        )

        // When
        composeTestRule.setContent {
            DevDrawerTheme { WidgetInUseErrorAlertDialog(state = state) }
        }

        // Then
        assertTexts("Profil kann nicht gelöscht werden, da es noch von Widgets verwendet wird", "Schließen")
        composeTestRule.onNodeWithText("Das Profil Arbeit wird verwendet von:", substring = true).assertExists()
    }

    @Test
    fun `given a German locale, when opening a list preference, then the default dialog title reads German`() {
        // Given
        composeTestRule.setContent {
            DevDrawerTheme {
                ListPreference(
                    label = "Sortierung",
                    values = mapOf(SortOrder.LAST_UPDATED to "Zuletzt aktualisiert"),
                    currentValue = SortOrder.LAST_UPDATED
                )
            }
        }

        // When
        composeTestRule.onNodeWithText("Sortierung").performClick()

        // Then
        assertTexts("Option auswählen")
    }

    @Test
    fun `given a German locale, when a filter sheet fails to load or a pattern is invalid, then the message reads German`() {
        // Given / When
        composeTestRule.setContent {
            DevDrawerTheme {
                AddAppSignatureFilterSheet(
                    viewState = AddAppSignaturePackageFilterDialogViewModel.ViewState.Error("kaputt")
                )
                PackagePatternSheet(
                    preview = PatternPreview(pattern = "com.("),
                    onPatternChange = {},
                    onAdd = {},
                    onDismiss = {}
                )
            }
        }
        composeTestRule.onNodeWithText("Paketfilter").performTextInput("com.(")

        // Then
        assertTexts("Fehler: kaputt", "Kein gültiges Muster")
    }

    private fun assertTexts(vararg texts: String) {
        texts.forEach { composeTestRule.onNodeWithText(it).assertExists() }
    }
}
