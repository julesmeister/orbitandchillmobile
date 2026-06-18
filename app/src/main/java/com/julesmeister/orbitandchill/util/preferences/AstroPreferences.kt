package com.julesmeister.orbitandchill.util.preferences

import android.content.Context
import com.julesmeister.orbitandchill.data.AstroLineType
import com.julesmeister.orbitandchill.data.ChartSystemType

internal object AstroPreferences {
    private const val KEY_LAST_SELECTED_PERSON_ID = "last_selected_person_id"
    private const val KEY_ASTRO_SELECTED_PLANETS = "astro_selected_planets"
    private const val KEY_ASTRO_SELECTED_LINE_TYPES = "astro_selected_line_types"
    private const val KEY_ASTRO_SHOW_PARANS = "astro_show_parans"
    private const val KEY_ASTRO_VIEW_MODE = "astro_view_mode"
    private const val KEY_CHART_SYSTEM = "chart_system"
    private const val KEY_CHART_SELECTED_ASPECTS = "chart_selected_aspects"
    private const val KEY_CHART_SELECTED_PLANETS = "chart_selected_planets"
    private const val KEY_CHART_SHOW_CELESTIAL = "chart_show_celestial"
    private const val KEY_CHART_SHOW_NATAL = "chart_show_natal"
    private const val KEY_CHART_FILTERS_VISIBLE = "chart_filters_visible"
    private const val KEY_CHART_TAB_INDEX = "chart_tab_index"
    private const val KEY_VEDIC_ZOOM = "vedic_zoom_scale"
    private const val KEY_VEDIC_OFFSET = "vedic_time_offset"
    private const val KEY_VEDIC_LEVEL = "vedic_dasa_level"

    private val DEFAULT_PLANETS = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn")
    private val DEFAULT_LINE_TYPES = setOf(AstroLineType.MC, AstroLineType.AC)
    private val DEFAULT_CHART_ASPECTS = setOf("conjunction", "opposition", "trine", "square", "sextile")
    private val DEFAULT_CHART_PLANETS = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

    fun saveLastSelectedPersonId(context: Context, personId: String?) {
        val editor = PrefsStore.get(context).edit()
        if (personId != null) editor.putString(KEY_LAST_SELECTED_PERSON_ID, personId)
        else editor.remove(KEY_LAST_SELECTED_PERSON_ID)
        editor.apply()
    }

    fun getLastSelectedPersonId(context: Context): String? =
        PrefsStore.get(context).getString(KEY_LAST_SELECTED_PERSON_ID, null)

    fun saveAstroSelectedPlanets(context: Context, planets: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_ASTRO_SELECTED_PLANETS, planets).apply()
    }

    fun getAstroSelectedPlanets(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_ASTRO_SELECTED_PLANETS, null) ?: DEFAULT_PLANETS

    fun saveAstroSelectedLineTypes(context: Context, lineTypes: Set<AstroLineType>) {
        PrefsStore.get(context).edit()
            .putStringSet(KEY_ASTRO_SELECTED_LINE_TYPES, lineTypes.map { it.name }.toSet())
            .apply()
    }

    fun getAstroSelectedLineTypes(context: Context): Set<AstroLineType> {
        val names = PrefsStore.get(context).getStringSet(KEY_ASTRO_SELECTED_LINE_TYPES, null)
        return names?.mapNotNull { runCatching { AstroLineType.valueOf(it) }.getOrNull() }?.toSet()
            ?: DEFAULT_LINE_TYPES
    }

    fun saveAstroShowParans(context: Context, showParans: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_ASTRO_SHOW_PARANS, showParans).apply()
    }

    fun getAstroShowParans(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_ASTRO_SHOW_PARANS, true)

    fun saveAstroViewMode(context: Context, isGlobal: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_ASTRO_VIEW_MODE, isGlobal).apply()
    }

    fun getAstroViewMode(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_ASTRO_VIEW_MODE, true)

    fun saveChartSystem(context: Context, system: ChartSystemType) {
        PrefsStore.get(context).edit().putString(KEY_CHART_SYSTEM, system.name).apply()
    }

    fun getChartSystem(context: Context): ChartSystemType {
        val name = PrefsStore.get(context).getString(KEY_CHART_SYSTEM, null)
        return runCatching { name?.let { ChartSystemType.valueOf(it) } }.getOrNull()
            ?: ChartSystemType.PLACIDUS
    }

    fun saveChartSelectedAspects(context: Context, aspects: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_CHART_SELECTED_ASPECTS, aspects).apply()
    }

    fun getChartSelectedAspects(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_CHART_SELECTED_ASPECTS, null) ?: DEFAULT_CHART_ASPECTS

    fun saveChartSelectedPlanets(context: Context, planets: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_CHART_SELECTED_PLANETS, planets).apply()
    }

    fun getChartSelectedPlanets(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_CHART_SELECTED_PLANETS, null) ?: DEFAULT_CHART_PLANETS

    fun saveChartShowCelestial(context: Context, show: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_CHART_SHOW_CELESTIAL, show).apply()
    }

    fun getChartShowCelestial(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_CHART_SHOW_CELESTIAL, false)

    fun saveChartShowNatal(context: Context, show: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_CHART_SHOW_NATAL, show).apply()
    }

    fun getChartShowNatal(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_CHART_SHOW_NATAL, true)

    fun saveChartFiltersVisible(context: Context, visible: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_CHART_FILTERS_VISIBLE, visible).apply()
    }

    fun getChartFiltersVisible(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_CHART_FILTERS_VISIBLE, true)

    fun saveChartTabIndex(context: Context, index: Int) {
        PrefsStore.get(context).edit().putInt(KEY_CHART_TAB_INDEX, index).apply()
    }

    fun getChartTabIndex(context: Context): Int =
        PrefsStore.get(context).getInt(KEY_CHART_TAB_INDEX, 0)

    fun saveVedicZoomScale(context: Context, zoom: Float) {
        PrefsStore.get(context).edit().putFloat(KEY_VEDIC_ZOOM, zoom).apply()
    }

    fun getVedicZoomScale(context: Context): Float =
        PrefsStore.get(context).getFloat(KEY_VEDIC_ZOOM, 6f)

    fun saveVedicTimeOffset(context: Context, offset: Double) {
        PrefsStore.get(context).edit().putFloat(KEY_VEDIC_OFFSET, offset.toFloat()).apply()
    }

    fun getVedicTimeOffset(context: Context): Double =
        PrefsStore.get(context).getFloat(KEY_VEDIC_OFFSET, 0f).toDouble()

    fun saveVedicDasaLevel(context: Context, level: Int) {
        PrefsStore.get(context).edit().putInt(KEY_VEDIC_LEVEL, level).apply()
    }

    fun getVedicDasaLevel(context: Context): Int =
        PrefsStore.get(context).getInt(KEY_VEDIC_LEVEL, 4)
}
