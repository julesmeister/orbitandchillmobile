package com.julesmeister.orbitandchill.util.preferences

import android.content.Context

internal object PremiumUrgePreferences {
    private const val KEY_LAST_URGE_SHOWN = "premium_urge_last_shown"

    fun shouldShowUrge(context: Context, intervalMs: Long = 4 * 60 * 60 * 1000L): Boolean {
        val lastShown = PrefsStore.get(context).getLong(KEY_LAST_URGE_SHOWN, 0L)
        return System.currentTimeMillis() - lastShown >= intervalMs
    }

    fun markUrgeShown(context: Context) {
        PrefsStore.get(context).edit().putLong(KEY_LAST_URGE_SHOWN, System.currentTimeMillis()).apply()
    }
}
