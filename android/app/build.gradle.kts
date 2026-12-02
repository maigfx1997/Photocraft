plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "ai.storyteller.photocraft.android"
    compileSdk = 35
    defaultConfig {
        applicationId = "ai.storyteller.photocraft.android"
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "0.23.1"
    }
}
dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
