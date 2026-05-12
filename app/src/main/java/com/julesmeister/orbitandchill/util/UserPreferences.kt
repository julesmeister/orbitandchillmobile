package com.julesmeister.orbitandchill.util

import android.content.Context
import android.content.SharedPreferences
import com.julesmeister.orbitandchill.data.AstroLineType

/**
 * UserPreferences - Manages app-level user preferences using SharedPreferences
 *
 * Currently stores:
 * - Last selected person ID for auto-selection on app restart
 * - Astrocartography filter preferences (planets, line types, show parans)
 */
object UserPreferences {
    private const val PREFS_NAME = "orbit_and_chill_prefs"
    private const val KEY_LAST_SELECTED_PERSON_ID = "last_selected_person_id"

    // Astrocartography filter keys
    private const val KEY_ASTRO_SELECTED_PLANETS = "astro_selected_planets"
    private const val KEY_ASTRO_SELECTED_LINE_TYPES = "astro_selected_line_types"
    private const val KEY_ASTRO_SHOW_PARANS = "astro_show_parans"

    // Default values - include Mercury for more complete local space analysis
    private val DEFAULT_PLANETS = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn")
    private val DEFAULT_LINE_TYPES = setOf(AstroLineType.MC, AstroLineType.AC)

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

    // ==================== Astrocartography Filters ====================

    /**
     * Save astrocartography selected planets
     * @param context Application context
     * @param planets Set of planet names
     */
    fun saveAstroSelectedPlanets(context: Context, planets: Set<String>) {
        getPreferences(context).edit()
            .putStringSet(KEY_ASTRO_SELECTED_PLANETS, planets)
            .apply()
    }

    /**
     * Get saved astrocartography selected planets
     * @param context Application context
     * @return Set of planet names, or default if none saved
     */
    fun getAstroSelectedPlanets(context: Context): Set<String> {
        return getPreferences(context).getStringSet(KEY_ASTRO_SELECTED_PLANETS, null)
            ?: DEFAULT_PLANETS
    }

    /**
     * Save astrocartography selected line types
     * @param context Application context
     * @param lineTypes Set of AstroLineType names
     */
    fun saveAstroSelectedLineTypes(context: Context, lineTypes: Set<AstroLineType>) {
        val typeNames = lineTypes.map { it.name }.toSet()
        getPreferences(context).edit()
            .putStringSet(KEY_ASTRO_SELECTED_LINE_TYPES, typeNames)
            .apply()
    }

    /**
     * Get saved astrocartography selected line types
     * @param context Application context
     * @return Set of AstroLineType, or default if none saved
     */
    fun getAstroSelectedLineTypes(context: Context): Set<AstroLineType> {
        val typeNames = getPreferences(context).getStringSet(KEY_ASTRO_SELECTED_LINE_TYPES, null)
        return typeNames?.mapNotNull { name ->
            try {
                AstroLineType.valueOf(name)
            } catch (e: IllegalArgumentException) {
                null
            }
        }?.toSet() ?: DEFAULT_LINE_TYPES
    }

    /**
     * Save astrocartography show parans setting
     * @param context Application context
     * @param showParans Whether to show parans
     */
    fun saveAstroShowParans(context: Context, showParans: Boolean) {
        getPreferences(context).edit()
            .putBoolean(KEY_ASTRO_SHOW_PARANS, showParans)
            .apply()
    }

    /**
     * Get saved astrocartography show parans setting
     * @param context Application context
     * @return true to show parans, false to hide (defaults to true)
     */
    fun getAstroShowParans(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_ASTRO_SHOW_PARANS, true)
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
