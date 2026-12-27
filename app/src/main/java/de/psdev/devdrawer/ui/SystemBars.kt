package de.psdev.devdrawer.ui

import android.graphics.Color
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.LocalActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier

// The scrims that enableEdgeToEdge() uses by default; they only show behind the buttons of a three-button navigation.
private val lightScrim = Color.argb(0xe6, 0xFF, 0xFF, 0xFF)
private val darkScrim = Color.argb(0x80, 0x1b, 0x1b, 0x1b)

/** Keeps the system bar icons readable on the app's theme, which can differ from the system's. */
@Composable
fun SystemBarsEffect(darkTheme: Boolean) {
    val activity = LocalActivity.current as? ComponentActivity ?: return
    LaunchedEffect(activity, darkTheme) {
        activity.enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { darkTheme },
            navigationBarStyle = SystemBarStyle.auto(lightScrim, darkScrim) { darkTheme }
        )
    }
}

/** Pads a page by the Scaffold's [innerPadding], or by the keyboard where that reaches higher than the bottom bar. */
fun Modifier.pagePadding(innerPadding: PaddingValues): Modifier =
    padding(innerPadding).consumeWindowInsets(innerPadding).imePadding()
