// File: Gradle Scripts/build.gradle.kts (Project: GameHub)

plugins {
    // Correctly reference the plugins defined in libs.versions.toml
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}