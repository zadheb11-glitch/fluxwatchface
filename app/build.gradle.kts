plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.fluxface"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.fluxface"
        minSdk = 33
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
