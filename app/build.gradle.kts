plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.focusguard"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.focusguard"
        minSdk = 33
        targetSdk = 36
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
    // REQUIRED: Enable ViewBinding to use binding.getRoot()
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // AndroidX Dependencies
    implementation(libs.appcompat)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Splash Screen Dependency
    implementation("androidx.core:core-splashscreen:1.0.1")

    // UI/Material Dependencies
    implementation(libs.material)
    // REQUIRED: For CardView
    implementation("androidx.cardview:cardview:1.0.0")
    // REQUIRED: Explicitly ensure Material library is included for ExposedDropdownMenu
    implementation("com.google.android.material:material:1.12.0")

    // Firebase Dependencies
    implementation(libs.firebase.firestore)

    // Testing Dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
