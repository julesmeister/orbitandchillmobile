package com.julesmeister.orbitandchill.data.turso

import com.julesmeister.orbitandchill.BuildConfig

/**
 * Configuration for Turso database connection
 *
 * Values are loaded from BuildConfig (injected via secrets.properties at build time).
 * Falls back to empty strings if not configured, which makes isConfigured() return false.
 *
 * To set up:
 * 1. Create account at https://turso.tech
 * 2. Create database: turso db create orbitandchill
 * 3. Get connection details: turso db show orbitandchill
 * 4. Create auth token: turso db tokens create orbitandchill
 * 5. Add TURSO_DATABASE_URL and TURSO_AUTH_TOKEN to secrets.properties
 */
object TursoConfig {

    var databaseUrl: String = BuildConfig.TURSO_DATABASE_URL
    var authToken: String = BuildConfig.TURSO_AUTH_TOKEN

    val DATABASE_URL: String
        get() = databaseUrl

    val AUTH_TOKEN: String
        get() = authToken

    fun isConfigured(): Boolean {
        return DATABASE_URL.isNotBlank() && AUTH_TOKEN.isNotBlank()
    }

    fun getAuthorizationHeader(): String {
        return "Bearer $AUTH_TOKEN"
    }

    const val CONNECT_TIMEOUT_MS = 30_000L
    const val READ_TIMEOUT_MS = 30_000L
    const val MAX_RETRY_ATTEMPTS = 3

    const val SYNC_BATCH_SIZE = 50
    const val MAX_SYNC_ITEMS_PER_REQUEST = 100
}
