package com.julesmeister.orbitandchill.data

import com.julesmeister.orbitandchill.BuildConfig

object AppConfig {
    const val BACKEND_BASE_URL = "https://orbitandchill.com"

    // Web client ID — used for requestIdToken() to obtain Google ID token (same for all builds)
    const val GOOGLE_WEB_CLIENT_ID = "737486484036-u1fcv0p907fk0sn9icp6kdcc124m7a53.apps.googleusercontent.com"

    // Android client ID — registered in Cloud Console for SHA-1 validation per build type
    // Debug:   088mbs0...  SHA-1 25:AE:4B:97:A3:97:CB:50:8A:C8:39:91:17:29:DC:67:CA:3B:F4:6C
    // Release: 94i75...    SHA-1 06:D6:2F:DD:F2:92:BB:BB:7D:2B:2E:77:B5:15:75:0A:4A:97:B8:59 (Play App Signing)
    // Both Android credentials coexist in the same GCP project for SHA-1 validation by Play Services.
    // The web client ID above is what actually gets passed to requestIdToken().
    val GOOGLE_ANDROID_CLIENT_ID: String get() = BuildConfig.GOOGLE_ANDROID_CLIENT_ID

    val APP_VERSION: String get() = BuildConfig.VERSION_NAME
}
