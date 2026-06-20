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
    private const val KEY_VEDIC_SHOW_DETAILS = "vedic_show_details"
    private const val KEY_VEDIC_SHOW_BINDU = "vedic_show_bindu"
    private const val KEY_SYNASTRY_SELECTED_ASPECT_TYPES = "synastry_selected_aspect_types"
    private const val KEY_SYNASTRY_SELECTED_TONE = "synastry_selected_tone"
    private const val KEY_SYNASTRY_FILTERS_VISIBLE = "synastry_filters_visible"
    private const val KEY_SYNASTRY_RESULTS_TAB_INDEX = "synastry_results_tab_index"
    private const val KEY_SYNASTRY_RESULTS_SHOW_VEDIC = "synastry_results_show_vedic"
    private const val KEY_SYNASTRY_RESULTS_SELECTED_ASPECTS = "synastry_results_selected_aspects"
    private const val KEY_COMPOSITE_SUB_TAB = "composite_sub_tab"
    private const val KEY_COMPOSITE_SELECTED_ASPECTS = "composite_selected_aspects"
    private const val KEY_COMPOSITE_SELECTED_PLANETS = "composite_selected_planets"
    private const val KEY_COMPOSITE_SELECTED_ASPECT_TYPES = "composite_selected_aspect_types"
    private const val KEY_COMPOSITE_SELECTED_TONE = "composite_selected_tone"
    private const val KEY_COMPOSITE_FILTERS_VISIBLE = "composite_filters_visible"

    private val DEFAULT_PLANETS = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn")
    private val DEFAULT_LINE_TYPES = setOf(AstroLineType.MC, AstroLineType.AC)
    private val DEFAULT_CHART_ASPECTS = setOf("conjunction", "opposition", "trine", "square", "sextile")
    private val DEFAULT_CHART_PLANETS = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")
    private val DEFAULT_SYNASTRY_ASPECT_TYPES = setOf("conjunction", "opposition", "trine", "square", "sextile")
    private const val DEFAULT_SYNASTRY_TONE = "all"
    private val DEFAULT_COMPOSITE_PLANETS = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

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
        PrefsStore.get(context).getFloat(KEY_VEDIC_OFFSET, -1f).toDouble()

    fun saveVedicDasaLevel(context: Context, level: Int) {
        PrefsStore.get(context).edit().putInt(KEY_VEDIC_LEVEL, level).apply()
    }

    fun getVedicDasaLevel(context: Context): Int =
        PrefsStore.get(context).getInt(KEY_VEDIC_LEVEL, 4)

    fun saveSynastrySelectedAspectTypes(context: Context, aspectTypes: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_SYNASTRY_SELECTED_ASPECT_TYPES, aspectTypes).apply()
    }

    fun getSynastrySelectedAspectTypes(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_SYNASTRY_SELECTED_ASPECT_TYPES, null) ?: DEFAULT_SYNASTRY_ASPECT_TYPES

    fun saveSynastrySelectedTone(context: Context, tone: String) {
        PrefsStore.get(context).edit().putString(KEY_SYNASTRY_SELECTED_TONE, tone).apply()
    }

    fun getSynastrySelectedTone(context: Context): String =
        PrefsStore.get(context).getString(KEY_SYNASTRY_SELECTED_TONE, null) ?: DEFAULT_SYNASTRY_TONE

    fun saveSynastryFiltersVisible(context: Context, visible: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_SYNASTRY_FILTERS_VISIBLE, visible).apply()
    }

    fun getSynastryFiltersVisible(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_SYNASTRY_FILTERS_VISIBLE, true)

    fun saveSynastryResultsTabIndex(context: Context, index: Int) {
        PrefsStore.get(context).edit().putInt(KEY_SYNASTRY_RESULTS_TAB_INDEX, index).apply()
    }

    fun getSynastryResultsTabIndex(context: Context): Int =
        PrefsStore.get(context).getInt(KEY_SYNASTRY_RESULTS_TAB_INDEX, 0)

    fun saveSynastryResultsShowVedic(context: Context, show: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_SYNASTRY_RESULTS_SHOW_VEDIC, show).apply()
    }

    fun getSynastryResultsShowVedic(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_SYNASTRY_RESULTS_SHOW_VEDIC, false)

    fun saveSynastryResultsSelectedAspects(context: Context, aspects: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_SYNASTRY_RESULTS_SELECTED_ASPECTS, aspects).apply()
    }

    fun getSynastryResultsSelectedAspects(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_SYNASTRY_RESULTS_SELECTED_ASPECTS, null) ?: DEFAULT_CHART_ASPECTS

    fun saveCompositeSubTab(context: Context, index: Int) {
        PrefsStore.get(context).edit().putInt(KEY_COMPOSITE_SUB_TAB, index).apply()
    }

    fun getCompositeSubTab(context: Context): Int =
        PrefsStore.get(context).getInt(KEY_COMPOSITE_SUB_TAB, 0)

    fun saveCompositeSelectedAspects(context: Context, aspects: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_COMPOSITE_SELECTED_ASPECTS, aspects).apply()
    }

    fun getCompositeSelectedAspects(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_COMPOSITE_SELECTED_ASPECTS, null) ?: DEFAULT_CHART_ASPECTS

    fun saveCompositeSelectedPlanets(context: Context, planets: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_COMPOSITE_SELECTED_PLANETS, planets).apply()
    }

    fun getCompositeSelectedPlanets(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_COMPOSITE_SELECTED_PLANETS, null) ?: DEFAULT_COMPOSITE_PLANETS

    fun saveCompositeSelectedAspectTypes(context: Context, aspectTypes: Set<String>) {
        PrefsStore.get(context).edit().putStringSet(KEY_COMPOSITE_SELECTED_ASPECT_TYPES, aspectTypes).apply()
    }

    fun getCompositeSelectedAspectTypes(context: Context): Set<String> =
        PrefsStore.get(context).getStringSet(KEY_COMPOSITE_SELECTED_ASPECT_TYPES, null) ?: DEFAULT_SYNASTRY_ASPECT_TYPES

    fun saveCompositeSelectedTone(context: Context, tone: String) {
        PrefsStore.get(context).edit().putString(KEY_COMPOSITE_SELECTED_TONE, tone).apply()
    }

    fun getCompositeSelectedTone(context: Context): String =
        PrefsStore.get(context).getString(KEY_COMPOSITE_SELECTED_TONE, null) ?: DEFAULT_SYNASTRY_TONE

    fun saveCompositeFiltersVisible(context: Context, visible: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_COMPOSITE_FILTERS_VISIBLE, visible).apply()
    }

    fun getCompositeFiltersVisible(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_COMPOSITE_FILTERS_VISIBLE, true)

    fun saveVedicShowDetails(context: Context, show: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_VEDIC_SHOW_DETAILS, show).apply()
    }

    fun getVedicShowDetails(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_VEDIC_SHOW_DETAILS, false)

    fun saveVedicShowBindu(context: Context, show: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_VEDIC_SHOW_BINDU, show).apply()
    }

    fun getVedicShowBindu(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_VEDIC_SHOW_BINDU, false)
}
