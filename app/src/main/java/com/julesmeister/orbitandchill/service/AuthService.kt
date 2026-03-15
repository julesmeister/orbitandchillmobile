package com.julesmeister.orbitandchill.service

import android.content.Context
import android.util.Base64
import com.julesmeister.orbitandchill.data.AuthConfig
import dev.turingcomplete.kotlinonetimepassword.HmacAlgorithm
import dev.turingcomplete.kotlinonetimepassword.TimeBasedOneTimePasswordConfig
import dev.turingcomplete.kotlinonetimepassword.TimeBasedOneTimePasswordGenerator
import java.util.concurrent.TimeUnit

/**
 * Service for TOTP (Time-based One-Time Password) authentication
 * Compatible with Google Authenticator
 */
object AuthService {
    private const val PREFS_NAME = "auth_prefs"
    private const val KEY_AUTHENTICATED = "is_authenticated"
    private const val KEY_AUTH_TIMESTAMP = "auth_timestamp"
    private const val AUTH_VALIDITY_DAYS = 30 // Session lasts 1 month

    /**
     * TOTP configuration matching Google Authenticator defaults:
     * - 30 second time step
     * - 6 digit codes
     * - SHA1 algorithm
     */
    private val config = TimeBasedOneTimePasswordConfig(
        timeStep = 30,
        timeStepUnit = TimeUnit.SECONDS,
        codeDigits = 6,
        hmacAlgorithm = HmacAlgorithm.SHA1
    )

    /**
     * Simple Base32 decoder (RFC 4648)
     */
    private fun decodeBase32(input: String): ByteArray {
        val base32Chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567"
        val cleanInput = input.uppercase().replace("=", "")
        val output = mutableListOf<Byte>()
        var buffer = 0
        var bitsLeft = 0

        for (char in cleanInput) {
            val value = base32Chars.indexOf(char)
            if (value < 0) continue

            buffer = (buffer shl 5) or value
            bitsLeft += 5

            if (bitsLeft >= 8) {
                output.add((buffer shr (bitsLeft - 8)).toByte())
                bitsLeft -= 8
            }
        }

        return output.toByteArray()
    }

    /**
     * Verify a 6-digit code against the shared secret.
     * Accepts current, previous, and next time steps to handle clock drift.
     */
    fun verifyCode(code: String): Boolean {
        if (code.length != 6 || !code.all { it.isDigit() }) {
            return false
        }

        return try {
            val currentTime = System.currentTimeMillis()
            val secretBytes = decodeBase32(AuthConfig.SHARED_SECRET)
            val generator = TimeBasedOneTimePasswordGenerator(secretBytes, config)

            // Check current, previous (-30s), and next (+30s) time steps
            // This handles clock drift between device and authenticator app
            val timeStepMs = 30_000L
            listOf(currentTime - timeStepMs, currentTime, currentTime + timeStepMs)
                .any { generator.generate(it) == code }
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Mark user as authenticated and save session
     */
    fun saveAuthSession(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().apply {
            putBoolean(KEY_AUTHENTICATED, true)
            putLong(KEY_AUTH_TIMESTAMP, System.currentTimeMillis())
            apply()
        }
    }

    /**
     * Check if user has valid authentication session
     */
    fun isAuthenticated(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val isAuth = prefs.getBoolean(KEY_AUTHENTICATED, false)
        val timestamp = prefs.getLong(KEY_AUTH_TIMESTAMP, 0)

        if (!isAuth) return false

        // Check if session has expired (1 month = 30 days)
        val daysSinceAuth = (System.currentTimeMillis() - timestamp) / (1000 * 60 * 60 * 24)
        return daysSinceAuth < AUTH_VALIDITY_DAYS
    }

    /**
     * Clear authentication session (logout)
     */
    fun clearAuthSession(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().apply {
            clear()
            apply()
        }
    }

    /**
     * Generate QR code URL for Google Authenticator
     * Format: otpauth://totp/AppName:UserName?secret=SECRET&issuer=AppName
     */
    fun getQRCodeUrl(): String {
        return "otpauth://totp/${AuthConfig.APP_NAME}?secret=${AuthConfig.SHARED_SECRET}&issuer=${AuthConfig.ISSUER}&algorithm=SHA1&digits=6&period=30"
    }
}
