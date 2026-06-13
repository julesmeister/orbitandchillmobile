package com.julesmeister.orbitandchill.data

import com.julesmeister.orbitandchill.BuildConfig

object AppConfig {
    const val BACKEND_BASE_URL = "https://orbitandchill.com"
    const val GOOGLE_WEB_CLIENT_ID = "737486484036-u1fcv0p907fk0sn9icp6kdcc124m7a53.apps.googleusercontent.com"
    val APP_VERSION: String get() = BuildConfig.VERSION_NAME
}
