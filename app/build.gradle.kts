plugins {
    id("com.android.application")
    kotlin("android")
    // this lets us use @Parcelize for the Parcelable model
    kotlin("plugin.parcelize")
}

android {
    namespace = "com.example.mytraveljournal"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.mytraveljournal"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // this generates the binding classes for our XML layouts
    buildFeatures {
        viewBinding = true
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
    // Core + UI libraries
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Unit tests
    testImplementation("junit:junit:4.13.2")

    // Instrumented tests
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    // RecyclerViewActions comes from espresso-contrib
    androidTestImplementation("androidx.test.espresso:espresso-contrib:3.5.1")
}