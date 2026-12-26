package de.psdev.devdrawer.analytics

import android.app.Application
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.preference.PreferenceManager
import androidx.test.core.app.ApplicationProvider
import com.google.firebase.Firebase
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.analytics
import de.psdev.devdrawer.config.RemoteConfigService
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class TrackingServiceTest {

    private val application: Application = ApplicationProvider.getApplicationContext()
    private val sharedPreferences: SharedPreferences = PreferenceManager.getDefaultSharedPreferences(application)
    private val remoteConfigService = mockk<RemoteConfigService>()

    /** What Firebase was last told; null if nothing. */
    private var isCollecting: Boolean? = null

    @Before
    fun setUp() {
        val firebaseAnalytics = mockk<FirebaseAnalytics>(relaxed = true)
        every { firebaseAnalytics.setAnalyticsCollectionEnabled(any()) } answers { isCollecting = firstArg() }
        mockkStatic("com.google.firebase.analytics.AnalyticsKt")
        every { Firebase.analytics } returns firebaseAnalytics
        coEvery { remoteConfigService.getBoolean(TrackingService.CONFIG_KEY_ENABLED) } returns true
        coEvery { remoteConfigService.getLong(TrackingService.CONFIG_KEY_MIN_TIME) } returns MIN_TIME
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    private fun answered(optedIn: Boolean, time: Long) = sharedPreferences.edit(commit = true) {
        putBoolean(TrackingService.PREF_KEY_OPTED_IN, optedIn)
        putLong(TrackingService.PREF_KEY_OPTED_IN_TIME, time)
    }

    /** A new service stands for a start of the app: it only knows what was saved. */
    private suspend fun startApp() = TrackingService(application, remoteConfigService).also { it.checkOptIn() }

    private fun isSwitchOn() = sharedPreferences.getBoolean(TrackingService.PREF_KEY_OPTED_IN, false)

    @Test
    fun `given an expired opt-in, when checking it, then the question returns and nothing is collected`() = runTest {
        // Given
        answered(optedIn = true, time = MIN_TIME - 1)

        // When
        val service = startApp()

        // Then
        assertTrue(service.needsOptIn.value)
        assertEquals(false, isCollecting)
        assertFalse(isSwitchOn())

        // When started again without an answer, then it is still open
        assertTrue(startApp().needsOptIn.value)
        assertEquals(false, isCollecting)
    }

    @Test
    fun `given an expired opt-in, when allowing again, then the question is gone for good and analytics are collected`() = runTest {
        // Given
        answered(optedIn = true, time = MIN_TIME - 1)
        val service = startApp()

        // When
        service.optIn()

        // Then
        assertFalse(service.needsOptIn.value)
        assertEquals(true, isCollecting)
        assertTrue(isSwitchOn())
        assertFalse(startApp().needsOptIn.value)
        assertEquals(true, isCollecting)
    }

    @Test
    fun `given an expired opt-in, when declining, then the question is gone for good and nothing is collected`() = runTest {
        // Given
        answered(optedIn = true, time = MIN_TIME - 1)
        val service = startApp()

        // When
        service.optOut()

        // Then
        assertFalse(service.needsOptIn.value)
        assertFalse(startApp().needsOptIn.value)
        assertEquals(false, isCollecting)
    }

    @Test
    fun `given an old decline, when checking it, then the question does not return`() = runTest {
        // Given
        answered(optedIn = false, time = MIN_TIME - 1)

        // When
        val service = startApp()

        // Then
        assertFalse(service.needsOptIn.value)
        assertEquals(false, isCollecting)
    }

    @Test
    fun `given a recent opt-in, when checking it, then the question does not return`() = runTest {
        // Given
        answered(optedIn = true, time = MIN_TIME)

        // When
        val service = startApp()

        // Then
        assertFalse(service.needsOptIn.value)
        assertEquals(true, isCollecting)
    }

    private companion object {
        const val MIN_TIME = 1_000L
    }
}
