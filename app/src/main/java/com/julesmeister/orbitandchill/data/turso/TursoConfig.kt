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
    
    /**
     * Turso database URL
     * Format: https://{database-name}-{organization}.turso.io
     * 
     * Store this in local.properties or BuildConfig for security
     */
    val DATABASE_URL: String
        get() = BuildConfig.TURSO_DATABASE_URL ?: ""
    
    /**
     * Turso authentication token
     * Generated with: turso db tokens create orbitandchill
     * 
     * Store this in local.properties or BuildConfig for security
     */
    val AUTH_TOKEN: String
        get() = BuildConfig.TURSO_AUTH_TOKEN ?: ""
    
    /**
     * Check if Turso is configured
     */
    fun isConfigured(): Boolean {
        return DATABASE_URL.isNotBlank() && AUTH_TOKEN.isNotBlank()
    }
    
    /**
     * Get authorization header for HTTP requests
     */
    fun getAuthorizationHeader(): String {
        return "Bearer $AUTH_TOKEN"
    }
    
    companion object {
        // HTTP client configuration
        const val CONNECT_TIMEOUT_MS = 30_000L
        const val READ_TIMEOUT_MS = 30_000L
        const val MAX_RETRY_ATTEMPTS = 3
        
        // Sync configuration
        const val SYNC_BATCH_SIZE = 50
        const val MAX_SYNC_ITEMS_PER_REQUEST = 100
    }
}
