import java.io.FileInputStream
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val keystorePropsFile = rootProject.file("keystore.properties")
val keystoreProps = Properties()
if (keystorePropsFile.exists()) {
    keystoreProps.load(FileInputStream(keystorePropsFile))
}

android {
    namespace = "com.ahmed.englishzero"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ahmed.englishzero"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    // Checklist (FreeLLMAPI incident): release signing config is only CREATED
    // and ASSIGNED when keystore.properties exists; an assigned-but-empty
    // signing config fails :app:packageRelease. No file = unsigned APK.
    if (keystorePropsFile.exists()) {
        signingConfigs {
            create("release") {
                storeFile = rootProject.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            if (keystorePropsFile.exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Deliberately minimal (checklist): framework Android APIs + Kotlin stdlib
    // only. No AndroidX / Material — UI is hand-built Views with glass
    // drawables, storage is SharedPrefs, speech is framework TTS /
    // SpeechRecognizer. junit is test-scope only.
    testImplementation("junit:junit:4.13.2")
}
