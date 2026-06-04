package com.julesmeister.orbitandchill.util.preferences

import android.content.Context
import android.content.SharedPreferences

/**
 * Single source of truth for the app's SharedPreferences instance.
 * Every preferences object in this package reads and writes to the same backing file.
 */
internal object PrefsStore {
    const val PREFS_NAME = "orbit_and_chill_prefs"

    fun get(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
}
