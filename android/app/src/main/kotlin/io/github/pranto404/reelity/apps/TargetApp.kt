package io.github.pranto404.reelity.apps

import android.content.Context
import android.content.pm.PackageManager

/**
 * The four reel apps Reelity looks after, with every package that belongs to each (ARCHITECTURE section 3).
 * [key] matches the platform keys of the extension (`youtube`, `instagram`, `tiktok`, `facebook`).
 * The package list must stay equal to the `<queries>` list in AndroidManifest.xml (TargetAppTest checks it).
 */
enum class TargetApp(val key: String, val label: String, val packages: List<String>) {
    YOUTUBE("youtube", "YouTube", listOf("com.google.android.youtube")),
    INSTAGRAM("instagram", "Instagram", listOf("com.instagram.android", "com.instagram.lite")),
    TIKTOK("tiktok", "TikTok", listOf("com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.zhiliaoapp.musically.go")),
    FACEBOOK("facebook", "Facebook", listOf("com.facebook.katana", "com.facebook.lite")),
    ;

    /** Whether any package of this app is installed (visible through the manifest's `<queries>`). */
    fun isInstalled(context: Context): Boolean = packages.any { pkg ->
        try {
            @Suppress("DEPRECATION")
            context.packageManager.getPackageInfo(pkg, 0)
            true
        } catch (_: PackageManager.NameNotFoundException) {
            false
        }
    }

    companion object {
        fun ofPackage(pkg: String?): TargetApp? = entries.firstOrNull { pkg in it.packages }
        fun ofKey(key: String?): TargetApp? = entries.firstOrNull { it.key == key }
        val allPackages: Set<String> = entries.flatMap { it.packages }.toSet()
    }
}
