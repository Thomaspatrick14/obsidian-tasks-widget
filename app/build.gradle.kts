plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.thomaspatrick.obsidiantasks"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.thomaspatrick.obsidiantasks"
        minSdk = 26
        targetSdk = 34
        versionCode = 4
        versionName = "1.1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Released APKs (v1.0.x, v1.1.0) are signed with JP's original debug key. Android only updates an
    // installed app when the key matches, so builds must keep using it. The path is machine-specific and
    // lives in the user-level ~/.gradle/gradle.properties (obsidianTasksDebugKeystore=...), not in the repo.
    // Without it, Gradle's default debug key is used (fine for a fresh install, not for updates).
    signingConfigs {
        getByName("debug") {
            (project.findProperty("obsidianTasksDebugKeystore") as String?)?.let { storeFile = file(it) }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.documentfile:documentfile:1.0.1")

    // WorkManager for background WebDAV sync
    implementation("androidx.work:work-runtime-ktx:2.9.0")

    // OkHttp for Nextcloud WebDAV API
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20231013") // real org.json for JVM unit tests
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
