import java.util.Properties

plugins {
    id("com.android.application")
    kotlin("android")
}

val keystoreProperties = Properties().apply {
    val keystoreFile = rootProject.file("keystore/keystore.properties")
    if (keystoreFile.exists()) {
        load(keystoreFile.inputStream())
    }
}

android {
    namespace = "com.zirakusa.trophytruck"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.zirakusa.trophytruck"
        minSdk = 26
        targetSdk = 35
        versionCode = 4
        versionName = "1.0.3"

    }

    signingConfigs {
        if (keystoreProperties.isNotEmpty()) {
            create("debugKeystore") {
                storeFile = rootProject.file("${keystoreProperties["KEYSTORE_FILE"]}")
                storePassword = keystoreProperties["KEYSTORE_PASSWORD"].toString()
                keyAlias = keystoreProperties["KEY_ALIAS"].toString()
                keyPassword = keystoreProperties["KEY_PASSWORD"].toString()
            }
        }
    }

    buildTypes {
        debug {
            if (keystoreProperties.isNotEmpty()) {
                signingConfig = signingConfigs.getByName("debugKeystore")
            }
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // La clave de la familia (la misma que la Tienda): keystore.properties si está, si no la de depuración.
            signingConfig = if (keystoreProperties.isNotEmpty()) signingConfigs.getByName("debugKeystore") else signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }



    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation("androidx.activity:activity-ktx:1.10.1")
    // Sirve la web empaquetada en assets/web por https, sin internet.
    implementation("androidx.webkit:webkit:1.14.0")
}

kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21) } }
