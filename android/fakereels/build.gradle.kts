// Test-only app that pretends to be TikTok (package com.zhiliaoapp.musically) so the emulator test can check that the
// block screen appears over a "reel app". Never shipped, never uploaded; built only by android-e2e.yml.
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "io.github.pranto404.fakereels"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.zhiliaoapp.musically"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "test"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
