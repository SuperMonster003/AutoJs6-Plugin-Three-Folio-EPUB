package io.github.supermonster003.autojs6.plugin.three.folio.epub

import android.app.UiModeManager
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Build
import android.os.SystemClock
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.folio.epub.settings.AppNightMode
import io.github.supermonster003.autojs6.plugin.three.folio.epub.settings.AppPreferenceStore
import io.github.supermonster003.autojs6.plugin.three.folio.epub.settings.SettingsActivity
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The night mode recorded with the system on API 31+ and the host copy of the next process. AutoJs6
 * is replaced at the reader; the appearance and the copy are put back afterwards. The cases that end
 * in following the system matter in a process that started under a recorded mode: run
 * `-e held DARK|LIGHT -e class ...#hold` before each of them, in its own process.
 */
@RunWith(AndroidJUnit4::class)
class ApplicationNightModeDeviceTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val context: Context = instrumentation.targetContext
    private val held = InstrumentationRegistry.getArguments().getString("held")
    private var before: AppNightMode? = null
    private var initial: HostAppearance? = null
    private lateinit var reader: (Context) -> HostAppearance?

    @Before
    fun remember() {
        assumeTrue("UiModeManager.setApplicationNightMode needs API 31", Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
        before = AppPreferenceStore(context).nightMode()
        reader = HostAppearance.reader
        initial = HostAppearanceCopy.load(context)
        HostAppearance.reader = { initial }
    }

    @After
    fun restore() {
        if (!::reader.isInitialized || held != null) return
        HostAppearance.reader = { initial }
        choose(checkNotNull(before))
        reload()
        open()
        HostAppearance.reader = reader
    }

    @Test
    fun theChosenModeAndFollowingTheSystemAreRecorded() {
        assumeTrue(held == null)
        choose(AppNightMode.DARK)
        assertTrue(open())
        assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModeSync.appliedForTest)

        choose(AppNightMode.LIGHT)
        assertFalse(open())
        assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModeSync.appliedForTest)

        choose(AppNightMode.SYSTEM)
        assertSystem(open())
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
    }

    @Test
    fun followingAutoJs6RecordsItsAppearanceAndKeepsItWhileItIsNotReadable() {
        assumeTrue(held == null)
        choose(AppNightMode.AUTOJS6)
        host(dark = true)
        assertTrue(open())
        assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModeSync.appliedForTest)
        assertEquals(true, HostAppearanceCopy.load(context)?.darkMode)

        // The official AutoJs6 of the device is installed, so this one is only not readable for now.
        if (hostInstalled()) {
            HostAppearance.reader = { null }
            reload()
            assertNull(HostAppearanceCopy.load(context))
            open()
            assertEquals(UiModeManager.MODE_NIGHT_YES, ApplicationNightModeSync.appliedForTest)
        }

        host(dark = false)
        assertFalse(open())
        assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModeSync.appliedForTest)

        hostFollowingTheSystem()
        assertSystem(open())
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
    }

    @Test
    fun aHostThatChangedSinceTheLastReadIsFollowed() {
        assumeTrue(held == null)
        choose(AppNightMode.AUTOJS6)
        host(dark = true)
        HostAppearance.reader = { result(dark = false) }
        assertFalse(open())
        assertEquals(UiModeManager.MODE_NIGHT_NO, ApplicationNightModeSync.appliedForTest)
        assertEquals(false, HostAppearanceCopy.load(context)?.darkMode)
    }

    @Test
    fun choosingToFollowTheSystemInTheSettingsDrawsTheSystem() {
        assumeTrue(held == null)
        // Starts as the process was left by hold(): drawn in the recorded mode.
        assertSystem(open { choose(AppNightMode.SYSTEM); it.recreate() })
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
        assertFalse(onMain { ApplicationNightModeSync.pending(context) })
    }

    @Test
    fun aHostThatBeginsToFollowTheSystemDrawsTheSystem() {
        assumeTrue(held == null)
        HostAppearance.reader = { result(systemNight(), followsSystem = true) }
        choose(AppNightMode.AUTOJS6)
        assertSystem(open())
        assertEquals(UiModeManager.MODE_NIGHT_AUTO, ApplicationNightModeSync.appliedForTest)
        assertFalse(onMain { ApplicationNightModeSync.pending(context) })
    }

    /** Records [held] as the appearance of AutoJs6 for the next process (device scripts only). */
    @Test
    fun hold() {
        assumeTrue("only with -e held", held != null)
        choose(AppNightMode.AUTOJS6)
        host(dark = held == "DARK")
        assertEquals(held == "DARK", open())
    }

    private fun choose(choice: AppNightMode) {
        AppPreferenceStore(context).saveNightMode(choice)
    }

    private fun host(dark: Boolean) {
        HostAppearance.reader = { result(dark) }
        reload()
    }

    private fun hostFollowingTheSystem() {
        HostAppearance.reader = { result(systemNight(), followsSystem = true) }
        reload()
    }

    private fun result(dark: Boolean, followsSystem: Boolean = false) = HostAppearance("en", dark, followsSystem = followsSystem)

    /** The initial read of the process may still be running: refresh() skips while one is in flight. */
    private fun reload() = repeat(2) {
        HostAppearance.refresh(context)
        SystemClock.sleep(SETTLE_MILLIS / 2)
    }

    private fun <T> onMain(block: () -> T): T {
        var value: Result<T>? = null
        instrumentation.runOnMainSync { value = runCatching(block) }
        return checkNotNull(value).getOrThrow()
    }

    private fun hostInstalled() = runCatching { context.packageManager.getApplicationInfo("org.autojs.autojs6", 0).enabled }.getOrDefault(false)

    /** What an AutoJs6 that follows the system reports as its night mode. */
    private fun systemNight() = context.getSystemService(UiModeManager::class.java).nightMode == UiModeManager.MODE_NIGHT_YES

    private fun assertSystem(dark: Boolean) {
        // Automatic schedules depend on the time of day; only the fixed system modes are compared.
        when (context.getSystemService(UiModeManager::class.java).nightMode) {
            UiModeManager.MODE_NIGHT_YES -> assertTrue("system dark", dark)
            UiModeManager.MODE_NIGHT_NO -> assertFalse("system light", dark)
            else -> Unit
        }
    }

    /** Opens the screen, lets the host refresh settle, runs [change]; whether the screen is drawn dark. */
    private fun open(change: ((SettingsActivity) -> Unit)? = null): Boolean {
        var dark = false
        ActivityScenario.launch<SettingsActivity>(Intent(context, SettingsActivity::class.java)).use { scenario ->
            SystemClock.sleep(SETTLE_MILLIS)
            if (change != null) {
                scenario.onActivity(change)
                SystemClock.sleep(2 * SETTLE_MILLIS)
            }
            scenario.onActivity {
                dark = it.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
                assertEquals("the palette follows the configuration", dark, androidx.core.graphics.ColorUtils.calculateLuminance(it.appPalette.background or -0x1000000) < 0.5)
            }
        }
        return dark
    }

    private companion object {
        const val SETTLE_MILLIS = 1_500L
    }
}
