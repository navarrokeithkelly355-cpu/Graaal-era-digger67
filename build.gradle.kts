plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.graaleradigger.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.graaleradigger.app"
        minSdk = 24
        targetSdk = 32
        versionCode = 1
        versionName = "1.0"
    }
}
