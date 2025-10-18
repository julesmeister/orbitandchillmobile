package com.julesmeister.orbitandchill.data

/**
 * Single shared secret for all authorized users
 * Base32-encoded: "orbitandchillinfernal"
 */
object AuthConfig {
    /**
     * Shared TOTP secret for all users
     * This is the Base32 encoding of "orbitandchillinfernal"
     */
    const val SHARED_SECRET = "NRXXEZLNEBUXA43VOJUXI4TJMVZA"

    /**
     * App name displayed in Google Authenticator
     */
    const val APP_NAME = "Orbit & Chill"

    /**
     * Issuer name for TOTP
     */
    const val ISSUER = "OrbitAndChill"
}
