package io.github.pranto404.reelity

import java.io.File
import org.junit.Assert.assertFalse
import org.junit.Test

/**
 * The app people download must not contain an accessibility service: Play Protect blocks sideloaded apps that use
 * one (and SMS or notification access) in many countries. Only the debug build's Detection lab may have it.
 */
class NoAccessibilityTest {
    @Test
    fun mainManifestHasNoAccessibilityOrSmsOrNotificationListener() {
        val manifest = File("src/main/AndroidManifest.xml").readText()
        for (banned in listOf("BIND_ACCESSIBILITY_SERVICE", "accessibilityservice", "RECEIVE_SMS", "READ_SMS", "BIND_NOTIFICATION_LISTENER_SERVICE")) {
            assertFalse("$banned in src/main/AndroidManifest.xml", manifest.contains(banned))
        }
    }

    @Test
    fun releaseSourcesUseNoAccessibilityApi() {
        val code = File("src/main/kotlin").walkTopDown().filter { it.extension == "kt" }.joinToString("\n") { it.readText() }
        assertFalse(code.contains("AccessibilityService"))
    }
}
