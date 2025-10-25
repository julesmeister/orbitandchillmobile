package com.julesmeister.orbitandchill.util

import android.util.Log
import com.julesmeister.orbitandchill.BuildConfig

/**
 * Debug logging utility that only logs in debug builds
 * Prevents performance degradation from excessive logging in production
 */
object DebugLog {
    private const val ENABLE_LOGGING = false // Set to false to disable all debug logs

    fun d(tag: String, message: String) {
        if (BuildConfig.DEBUG && ENABLE_LOGGING) {
            Log.d(tag, message)
        }
    }

    fun v(tag: String, message: String) {
        if (BuildConfig.DEBUG && ENABLE_LOGGING) {
            Log.v(tag, message)
        }
    }

    fun i(tag: String, message: String) {
        if (BuildConfig.DEBUG && ENABLE_LOGGING) {
            Log.i(tag, message)
        }
    }

    fun w(tag: String, message: String) {
        // Always show warnings
        Log.w(tag, message)
    }

    fun e(tag: String, message: String, throwable: Throwable? = null) {
        // Always show errors
        if (throwable != null) {
            Log.e(tag, message, throwable)
        } else {
            Log.e(tag, message)
        }
    }
}