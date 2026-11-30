plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("androidx.baselineprofile")
}

android {
    namespace = "uz.vohid.vport"
    compileSdk = 35

    defaultConfig {
        applicationId = "uz.vohid.vport"
        minSdk = 29
        targetSdk = 35
        // versionCode: CI build raqami (har build'da oshadi, eski versiya ustiga o'rnatish mumkin).
        // versionName: release tagidan (masalan v1.0.0 -> 1.0.0). Tag bo'lmasa, sinov build'i.
        val build = System.getenv("GITHUB_RUN_NUMBER")?.toIntOrNull() ?: 1
        versionCode = build
        versionName = System.getenv("VERSION_NAME")?.takeIf { it.isNotBlank() } ?: "dev.$build"

        // yt-dlp + Python + ffmpeg juda og'ir, shu sabab faqat arm64 (deyarli barcha zamonaviy telefonlar)
        // Baseline Profile emulyatorda (x86_64) olinadi: -Pabi=x86_64. Oddiy build'larda o'zgarmaydi.
        ndk { abiFilters += listOf(providers.gradleProperty("abi").getOrElse("arm64-v8a")) }
    }

    // Doimiy imzo kaliti: CI uni GitHub Secrets'dan oladi (KEYSTORE_FILE, KEYSTORE_PASSWORD).
    // Kalit bo'lmasa (masalan, lokal build), debug kaliti ishlatiladi.
    val releaseKeystore = System.getenv("KEYSTORE_FILE")?.takeIf { it.isNotBlank() }?.let { file(it) }
    val releasePassword = System.getenv("KEYSTORE_PASSWORD")?.trim()?.takeIf { it.isNotEmpty() }
    val hasReleaseKey = releaseKeystore?.exists() == true && releasePassword != null

    signingConfigs {
        if (hasReleaseKey) {
            create("vport") {
                storeFile = releaseKeystore
                storePassword = releasePassword
                keyAlias = "uploatv"
                keyPassword = releasePassword
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName(if (hasReleaseKey) "vport" else "debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }

    testOptions { unitTests.isReturnDefaultValues = true }

    // Android Lint: hisobot HTML va SARIF ko'rinishida. Hozircha build'ni to'xtatmaydi (CI: lint.yml)
    lint {
        abortOnError = false
        checkDependencies = false
        htmlReport = true
        sarifReport = true
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        // yt-dlp ishlashi uchun native kutubxonalar diskka chiqarilishi shart
        jniLibs { useLegacyPackaging = true }
    }
}

dependencies {
    baselineProfile(project(":baselineprofile"))
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.fragment:fragment-ktx:1.8.5")
    implementation("androidx.biometric:biometric:1.1.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    implementation("androidx.navigation:navigation-compose:2.8.5")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    val composeBom = platform("androidx.compose:compose-bom:2025.03.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")

    implementation("io.coil-kt:coil-compose:2.7.0")
    // Ilova ichidagi pleer
    implementation("androidx.media3:media3-exoplayer:1.5.1")
    implementation("androidx.media3:media3-ui:1.5.1")
    implementation("androidx.media3:media3-session:1.5.1")
    // Baseline Profile'ni o'rnatish (Play Store'siz o'rnatilganda ham ishlaydi)
    implementation("androidx.profileinstaller:profileinstaller:1.4.1")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20240303")

    val ytdl = "0.17.3"
    implementation("io.github.junkfood02.youtubedl-android:library:$ytdl")
    implementation("io.github.junkfood02.youtubedl-android:ffmpeg:$ytdl")
}
