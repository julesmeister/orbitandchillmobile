package com.julesmeister.orbitandchill.data.turso

/**
 * Configuration for Turso database connection
 *
 * To set up:
 * 1. Create account at https://turso.tech
 * 2. Create database: turso db create orbitandchill
 * 3. Get connection details: turso db show orbitandchill
 * 4. Create auth token: turso db tokens create orbitandchill
 */
object TursoConfig {

    private const val DEFAULT_DATABASE_URL = ""
    private const val DEFAULT_AUTH_TOKEN = ""

    var databaseUrl: String = DEFAULT_DATABASE_URL
    var authToken: String = DEFAULT_AUTH_TOKEN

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
