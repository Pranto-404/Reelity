package io.github.pranto404.reelity

import java.io.File
import org.junit.Assert.assertFalse
import org.junit.Test

/**
 * The Lite app (and the shared code) must not contain an accessibility service: Play Protect blocks sideloaded apps that use
 * one (and SMS or notification access) in many countries. Only the debug build's Detection lab may have it.
 */
class NoAccessibilityTest {
    @Test
    fun mainManifestHasNoAccessibilityOrSmsOrNotificationListener() {
        val manifest = File("src/main/AndroidManifest.xml").readText() + File("src/lite/AndroidManifest.xml").readText()
        for (banned in listOf("BIND_ACCESSIBILITY_SERVICE", "accessibilityservice", "RECEIVE_SMS", "READ_SMS", "BIND_NOTIFICATION_LISTENER_SERVICE")) {
            assertFalse("$banned in the main or lite manifest", manifest.contains(banned))
        }
    }

    @Test
    fun releaseSourcesUseNoAccessibilityApi() {
        val code = listOf("src/main/kotlin", "src/lite/kotlin").map(::File).flatMap { it.walkTopDown().toList() }.asSequence().filter { it.extension == "kt" }.joinToString("\n") { it.readText() }
        assertFalse(code.contains("AccessibilityService"))
    }
}
