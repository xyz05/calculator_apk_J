import org.gradle.kotlin.dsl.implementation

plugins {
    alias(libs.plugins.android.application)
    kotlin("android") version "1.9.22"
}

android {
    namespace = "com.example.easycalculator"
    // FIX 1: Use the latest stable SDK version, which is 34.
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.easycalculator"
        minSdk = 23
        // Target SDK should match the compile SDK.
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

configurations.implementation {
    exclude(group = "com.google.guava", module = "listenablefuture")
}


dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.rhino)
    implementation(libs.constraintlayout)
    // The specific exclusion here is no longer needed because of the global rule above.
    implementation(libs.compiler)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
