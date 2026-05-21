package com.julesmeister.orbitandchill.util

import android.content.Context
import android.content.SharedPreferences
import com.julesmeister.orbitandchill.data.AstroLineType
import com.julesmeister.orbitandchill.data.ChartSystemType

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

    // Astro view mode key (global/local)
    private const val KEY_ASTRO_VIEW_MODE = "astro_view_mode"

    // Chart system key
    private const val KEY_CHART_SYSTEM = "chart_system"

    // Settings visibility keys
    private const val KEY_HIDE_EXPORT_PDF = "hide_export_pdf"
    private const val KEY_HIDE_EXPORT_CAREER_PDF = "hide_export_career_pdf"
    private const val KEY_HIDE_EXPORT_CAREER_IMAGE = "hide_export_career_image"
    private const val KEY_HIDE_ADS = "hide_ads"
    private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
    private const val KEY_IS_ADMIN = "is_admin"
    private const val KEY_COPY_ENABLED = "copy_enabled"
    
    // Ad Control keys
    private const val KEY_AD_BANNER_ENABLED = "ad_banner_enabled"
    private const val KEY_AD_INTERSTITIAL_ENABLED = "ad_interstitial_enabled"
    private const val KEY_AD_REWARD_ENABLED = "ad_reward_enabled"
    private const val KEY_AD_FREQUENCY_MINUTES = "ad_frequency_minutes"
    private const val KEY_AD_TEST_MODE = "ad_test_mode"

    // Subscription keys
    private const val KEY_SUBSCRIPTION_ACTIVE = "subscription_active"
    private const val KEY_PERSON_COUNT = "person_count"
    private const val KEY_SUBSCRIPTION_EXPIRY = "subscription_expiry"

    // Pricing constants
    private const val BASE_PRICE_PHP = 100
    private const val ADDITIONAL_PERSON_PRICE_PHP = 50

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

    // ==================== Astro View Mode ====================

    fun saveAstroViewMode(context: Context, isGlobal: Boolean) {
        getPreferences(context).edit()
            .putBoolean(KEY_ASTRO_VIEW_MODE, isGlobal)
            .apply()
    }

    fun getAstroViewMode(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_ASTRO_VIEW_MODE, true)
    }

    // ==================== Chart System ====================

    /**
     * Save the selected chart system
     * @param context Application context
     * @param system The chart system type to save
     */
    fun saveChartSystem(context: Context, system: ChartSystemType) {
        getPreferences(context).edit()
            .putString(KEY_CHART_SYSTEM, system.name)
            .apply()
    }

    /**
     * Get the saved chart system
     * @param context Application context
     * @return The saved chart system type, or PLACIDUS as default
     */
    fun getChartSystem(context: Context): ChartSystemType {
        val systemName = getPreferences(context).getString(KEY_CHART_SYSTEM, null)
        return try {
            systemName?.let { ChartSystemType.valueOf(it) } ?: ChartSystemType.PLACIDUS
        } catch (e: IllegalArgumentException) {
            ChartSystemType.PLACIDUS
        }
    }

    // ==================== Subscription & Monetization ====================

    /**
     * Set subscription active status
     * @param context Application context
     * @param active Whether subscription is active
     */
    fun setSubscriptionActive(context: Context, active: Boolean) {
        getPreferences(context).edit()
            .putBoolean(KEY_SUBSCRIPTION_ACTIVE, active)
            .apply()
    }

    /**
     * Check if user has active subscription
     * @param context Application context
     * @return true if subscription is active
     */
    fun isSubscriptionActive(context: Context): Boolean {
        val expiry = getPreferences(context).getLong(KEY_SUBSCRIPTION_EXPIRY, 0L)
        val isActive = getPreferences(context).getBoolean(KEY_SUBSCRIPTION_ACTIVE, false)
        val isNotExpired = expiry == 0L || System.currentTimeMillis() < expiry
        return isActive && isNotExpired
    }

    /**
     * Save person count for subscription pricing
     * @param context Application context
     * @param count Number of persons
     */
    fun setPersonCount(context: Context, count: Int) {
        getPreferences(context).edit()
            .putInt(KEY_PERSON_COUNT, count)
            .apply()
    }

    /**
     * Get saved person count
     * @param context Application context
     * @return Number of persons
     */
    fun getPersonCount(context: Context): Int {
        return getPreferences(context).getInt(KEY_PERSON_COUNT, 0)
    }

    /**
     * Calculate subscription price based on person count
     * @param context Application context
     * @return Price in PHP
     */
    fun getSubscriptionPrice(context: Context): Int {
        val personCount = getPersonCount(context)
        val additionalPersons = maxOf(0, personCount - 1)
        return BASE_PRICE_PHP + (additionalPersons * ADDITIONAL_PERSON_PRICE_PHP)
    }

    /**
     * Save subscription expiry timestamp
     * @param context Application context
     * @param expiryTimestamp Unix timestamp in milliseconds
     */
    fun setSubscriptionExpiry(context: Context, expiryTimestamp: Long) {
        getPreferences(context).edit()
            .putLong(KEY_SUBSCRIPTION_EXPIRY, expiryTimestamp)
            .apply()
    }

    /**
     * Get subscription expiry timestamp
     * @param context Application context
     * @return Expiry timestamp or 0 if none
     */
    fun getSubscriptionExpiry(context: Context): Long {
        return getPreferences(context).getLong(KEY_SUBSCRIPTION_EXPIRY, 0L)
    }

    // ==================== Settings Visibility ====================

    fun setHideExportPdf(context: Context, hide: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_HIDE_EXPORT_PDF, hide).apply()
    }

    fun getHideExportPdf(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_HIDE_EXPORT_PDF, false)
    }

    fun setHideExportCareerPdf(context: Context, hide: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_HIDE_EXPORT_CAREER_PDF, hide).apply()
    }

    fun getHideExportCareerPdf(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_HIDE_EXPORT_CAREER_PDF, false)
    }

    fun setHideExportCareerImage(context: Context, hide: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_HIDE_EXPORT_CAREER_IMAGE, hide).apply()
    }

    fun getHideExportCareerImage(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_HIDE_EXPORT_CAREER_IMAGE, false)
    }

    fun setHideAds(context: Context, hide: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_HIDE_ADS, hide).apply()
    }

    fun getHideAds(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_HIDE_ADS, false)
    }

    fun setNotificationsEnabled(context: Context, enabled: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply()
    }

    fun getNotificationsEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_NOTIFICATIONS_ENABLED, false)
    }

    fun setIsAdmin(context: Context, isAdmin: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_IS_ADMIN, isAdmin).apply()
    }

    fun getIsAdmin(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_IS_ADMIN, false)
    }

    fun setCopyEnabled(context: Context, enabled: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_COPY_ENABLED, enabled).apply()
    }

    fun getCopyEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_COPY_ENABLED, true)
    }

    // ==================== Ad Management (Admin) ====================

    fun setAdBannerEnabled(context: Context, enabled: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_AD_BANNER_ENABLED, enabled).apply()
    }

    fun getAdBannerEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_AD_BANNER_ENABLED, true)
    }

    fun setAdInterstitialEnabled(context: Context, enabled: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_AD_INTERSTITIAL_ENABLED, enabled).apply()
    }

    fun getAdInterstitialEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_AD_INTERSTITIAL_ENABLED, true)
    }

    fun setAdRewardEnabled(context: Context, enabled: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_AD_REWARD_ENABLED, enabled).apply()
    }

    fun getAdRewardEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_AD_REWARD_ENABLED, true)
    }

    fun setAdFrequencyMinutes(context: Context, minutes: Int) {
        getPreferences(context).edit().putInt(KEY_AD_FREQUENCY_MINUTES, minutes).apply()
    }

    fun getAdFrequencyMinutes(context: Context): Int {
        return getPreferences(context).getInt(KEY_AD_FREQUENCY_MINUTES, 15)
    }

    fun setAdTestMode(context: Context, enabled: Boolean) {
        getPreferences(context).edit().putBoolean(KEY_AD_TEST_MODE, enabled).apply()
    }

    fun getAdTestMode(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_AD_TEST_MODE, false)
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
