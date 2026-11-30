package io.github.pranto404.reelity

import io.github.pranto404.reelity.apps.TargetApp
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

/** The release blocker service stays narrower than the detection spike: window changes of the target apps only. */
class AppWatchConfigTest {
    private val ns = "http://schemas.android.com/apk/res/android"
    private val config = DocumentBuilderFactory.newInstance().apply { isNamespaceAware = true }.newDocumentBuilder()
        .parse(File("src/main/res/xml/app_watch_service.xml")).documentElement

    private fun attr(name: String) = config.getAttributeNS(ns, name)

    @Test
    fun onlyWindowChangesOfTheTargetApps() {
        assertEquals("typeWindowStateChanged", attr("accessibilityEventTypes"))
        assertEquals(TargetApp.allPackages, attr("packageNames").split(',').map(String::trim).toSet())
    }

    @Test
    fun cannotSeeTheScreenOrAct() {
        assertEquals("false", attr("canRetrieveWindowContent"))
        for (power in listOf("canPerformGestures", "canRequestFilterKeyEvents", "canTakeScreenshot", "isAccessibilityTool", "accessibilityFlags")) {
            assertFalse("$power must not be set", config.hasAttributeNS(ns, power))
        }
    }
}
