package io.github.pranto404.reelity

import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.usage.UsageReader
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Test
import org.w3c.dom.Element

class TargetAppTest {
    @Test
    fun manifestQueriesMatchTheTargetApps() {
        val doc = DocumentBuilderFactory.newInstance().apply { isNamespaceAware = true }.newDocumentBuilder()
            .parse(File("src/main/AndroidManifest.xml"))
        val nodes = doc.getElementsByTagName("package")
        val queried = (0 until nodes.length)
            .map { (nodes.item(it) as Element).getAttributeNS("http://schemas.android.com/apk/res/android", "name") }
            .toSet()
        assertEquals(TargetApp.allPackages, queried)
    }

    @Test
    fun keysMatchTheExtensionPlatforms() {
        assertEquals(listOf("youtube", "instagram", "tiktok", "facebook"), TargetApp.entries.map { it.key })
        assertEquals(TargetApp.TIKTOK, TargetApp.ofPackage("com.ss.android.ugc.trill"))
        assertEquals(null, TargetApp.ofPackage("com.android.chrome"))
    }

    @Test
    fun sessionsAreClippedToTheWindowAndSummedPerApp() {
        val s = listOf(
            UsageReader.Session("com.google.android.youtube", 50, 150), // half before the window
            UsageReader.Session("com.google.android.youtube", 200, 260),
            UsageReader.Session("com.instagram.lite", 900, 1200), // runs past the end
            UsageReader.Session("com.whatsapp", 100, 500), // not a target app
            UsageReader.Session("com.facebook.katana", 10, 90), // ends before the window
        )
        val total = UsageReader.sumByApp(s, from = 100, to = 1000)
        assertEquals(mapOf(TargetApp.YOUTUBE to 110L, TargetApp.INSTAGRAM to 100L), total)
    }
}
