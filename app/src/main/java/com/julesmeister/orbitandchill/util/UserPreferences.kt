package com.julesmeister.orbitandchill.util

import android.content.Context
import android.content.SharedPreferences

/**
 * UserPreferences - Manages app-level user preferences using SharedPreferences
 *
 * Currently stores:
 * - Last selected person ID for auto-selection on app restart
 */
object UserPreferences {
    private const val PREFS_NAME = "orbit_and_chill_prefs"
    private const val KEY_LAST_SELECTED_PERSON_ID = "last_selected_person_id"

    private fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Save the last selected person ID
     * @param context Application context
     * @param personId The person ID to save, or null to clear
     */
    fun saveLastSelectedPersonId(context: Context, personId: String?) {
        val prefs = getPreferences(context)
        val editor = prefs.edit()

        if (personId != null) {
            editor.putString(KEY_LAST_SELECTED_PERSON_ID, personId)
        } else {
            editor.remove(KEY_LAST_SELECTED_PERSON_ID)
        }

        editor.apply()
    }

    /**
     * Get the last selected person ID
     * @param context Application context
     * @return The last selected person ID, or null if none saved
     */
    fun getLastSelectedPersonId(context: Context): String? {
        val prefs = getPreferences(context)
        return prefs.getString(KEY_LAST_SELECTED_PERSON_ID, null)
    }

    /**
     * Clear all preferences
     * @param context Application context
     */
    fun clearAll(context: Context) {
        val prefs = getPreferences(context)
        prefs.edit().clear().apply()
    }
}
