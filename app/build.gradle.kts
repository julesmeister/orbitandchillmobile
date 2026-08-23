import java.util.Properties
import org.gradle.api.provider.ValueSource
import org.gradle.api.provider.ValueSourceParameters

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp") version "2.0.21-1.0.28"
}

val secretsFile = rootProject.file("secrets.properties")
val appSecrets = Properties().apply {
    if (secretsFile.exists()) {
        load(secretsFile.inputStream())
    }
}

val secrets = mutableMapOf<String, String>().apply {
    val secretsFile = rootProject.file("secrets.properties")
    if (secretsFile.exists()) {
        secretsFile.readLines().forEach { line ->
            val trimmed = line.trim()
            if (trimmed.isNotEmpty() && !trimmed.startsWith("#") && trimmed.contains("=")) {
                val eq = trimmed.indexOf("=")
                val key = trimmed.substring(0, eq).trim()
                val value = trimmed.substring(eq + 1).trim()
                put(key, value)
            }
        }
    }
}

abstract class GitCommitCountValueSource : ValueSource<Int, ValueSourceParameters.None> {
    override fun obtain(): Int {
        return try {
            val process = ProcessBuilder("git", "rev-list", "--count", "HEAD")
                .redirectErrorStream(true)
                .start()
            process.inputStream.reader().readText().trim().toInt()
        } catch (e: Exception) { 1 }
    }
}

val gitCommitCountProvider = providers.of(GitCommitCountValueSource::class.java) {}

android {
    namespace = "com.julesmeister.orbitandchill"
    compileSdk {
        version = release(36)
    }

    signingConfigs {
        create("release") {
            val keystoreFile = appSecrets.getProperty("KEYSTORE_FILE", "")
            if (keystoreFile.isNotEmpty()) {
                storeFile = file(keystoreFile)
                storePassword = appSecrets.getProperty("KEYSTORE_PASSWORD", "")
                keyAlias = appSecrets.getProperty("KEY_ALIAS", "")
                keyPassword = appSecrets.getProperty("KEY_PASSWORD", "")
            }
        }
    }

    defaultConfig {
        applicationId = "com.julesmeister.orbitandchill"
        minSdk = 29
        targetSdk = 36
        versionName = "3.2"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField("String", "TURSO_DATABASE_URL", "\"${appSecrets.getProperty("TURSO_DATABASE_URL", System.getenv("TURSO_DATABASE_URL") ?: "")}\"")
        buildConfigField("String", "TURSO_AUTH_TOKEN", "\"${appSecrets.getProperty("TURSO_AUTH_TOKEN", System.getenv("TURSO_AUTH_TOKEN") ?: "")}\"")
        buildConfigField("String", "GOOGLE_ANDROID_CLIENT_ID", "\"737486484036-088mbs0n05s604ps6fer0o1ol1hj1fhe.apps.googleusercontent.com\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
            buildConfigField("String", "GOOGLE_ANDROID_CLIENT_ID", "\"737486484036-94i75dh203grsht0auoqvgq4g8jom5tf.apps.googleusercontent.com\"")
            ndk {
                debugSymbolLevel = "SYMBOL_TABLE"
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    lint {
        disable += "NotificationPermission"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation("androidx.compose.material:material-icons-extended:1.7.6")
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)

    // Astronomy Engine for celestial calculations (major planets)
    implementation("com.github.cosinekitty:astronomy:v2.1.19")

    // MapLibre Native for 3D globe visualization
    implementation("org.maplibre.gl:android-sdk:11.11.0")

    // Google Places Compose for location autocomplete
    implementation("com.google.maps.android:places-compose:0.1.3")
    implementation("com.google.android.libraries.places:places:4.1.0")

    // Google Play Services Location for current location
    implementation("com.google.android.gms:play-services-location:21.3.0")

    // Google Mobile Ads (AdMob)
    implementation("com.google.android.gms:play-services-ads:23.5.0")

    // Google Sign-In
    implementation("com.google.android.gms:play-services-auth:21.2.0")

    // Google Play Billing for subscriptions
    implementation("com.android.billingclient:billing:9.0.0")

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // Gson for JSON serialization (chart data caching)
    implementation("com.google.code.gson:gson:2.11.0")

    // OkHttp for HTTP client (Turso database)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // iText for PDF generation
    implementation("com.itextpdf:itext7-core:7.2.5")

    // Glance for home screen widgets (Compose-based)
    implementation("androidx.glance:glance:1.1.1")
    implementation("androidx.glance:glance-appwidget:1.1.1")

    // WorkManager for widget periodic updates
    implementation("androidx.work:work-runtime-ktx:2.10.0")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}

androidComponents {
    onVariants(selector().all()) { variant ->
        variant.outputs.forEach { output ->
            output.versionCode.set(gitCommitCountProvider)
        }
    }
}