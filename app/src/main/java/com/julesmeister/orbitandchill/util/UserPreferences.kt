package com.julesmeister.orbitandchill.util

import android.content.Context
import com.julesmeister.orbitandchill.data.AstroLineType
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.RegionPricing
import com.julesmeister.orbitandchill.util.preferences.AdManagementPreferences
import com.julesmeister.orbitandchill.util.preferences.AstroPreferences
import com.julesmeister.orbitandchill.util.preferences.PrefsStore
import com.julesmeister.orbitandchill.util.preferences.SettingsVisibilityPreferences
import com.julesmeister.orbitandchill.util.preferences.SubscriptionPreferences

/**
 * Public facade for all user preferences. Delegates to focused internal objects
 * in the `preferences/` subpackage so that the implementation is split across files
 * but the API surface remains a single object.
 */
object UserPreferences {

    // ==================== Person / Chart ====================
    fun saveLastSelectedPersonId(context: Context, personId: String?) =
        AstroPreferences.saveLastSelectedPersonId(context, personId)

    fun getLastSelectedPersonId(context: Context): String? =
        AstroPreferences.getLastSelectedPersonId(context)

    fun saveChartSystem(context: Context, system: ChartSystemType) =
        AstroPreferences.saveChartSystem(context, system)

    fun getChartSystem(context: Context): ChartSystemType =
        AstroPreferences.getChartSystem(context)

    fun saveChartSelectedAspects(context: Context, aspects: Set<String>) =
        AstroPreferences.saveChartSelectedAspects(context, aspects)

    fun getChartSelectedAspects(context: Context): Set<String> =
        AstroPreferences.getChartSelectedAspects(context)

    fun saveChartSelectedPlanets(context: Context, planets: Set<String>) =
        AstroPreferences.saveChartSelectedPlanets(context, planets)

    fun getChartSelectedPlanets(context: Context): Set<String> =
        AstroPreferences.getChartSelectedPlanets(context)

    fun saveChartShowCelestial(context: Context, show: Boolean) =
        AstroPreferences.saveChartShowCelestial(context, show)

    fun getChartShowCelestial(context: Context): Boolean =
        AstroPreferences.getChartShowCelestial(context)

    fun saveChartShowNatal(context: Context, show: Boolean) =
        AstroPreferences.saveChartShowNatal(context, show)

    fun getChartShowNatal(context: Context): Boolean =
        AstroPreferences.getChartShowNatal(context)

    fun saveChartFiltersVisible(context: Context, visible: Boolean) =
        AstroPreferences.saveChartFiltersVisible(context, visible)

    fun getChartFiltersVisible(context: Context): Boolean =
        AstroPreferences.getChartFiltersVisible(context)

    // ==================== Astrocartography ====================
    fun saveAstroSelectedPlanets(context: Context, planets: Set<String>) =
        AstroPreferences.saveAstroSelectedPlanets(context, planets)

    fun getAstroSelectedPlanets(context: Context): Set<String> =
        AstroPreferences.getAstroSelectedPlanets(context)

    fun saveAstroSelectedLineTypes(context: Context, lineTypes: Set<AstroLineType>) =
        AstroPreferences.saveAstroSelectedLineTypes(context, lineTypes)

    fun getAstroSelectedLineTypes(context: Context): Set<AstroLineType> =
        AstroPreferences.getAstroSelectedLineTypes(context)

    fun saveAstroShowParans(context: Context, showParans: Boolean) =
        AstroPreferences.saveAstroShowParans(context, showParans)

    fun getAstroShowParans(context: Context): Boolean =
        AstroPreferences.getAstroShowParans(context)

    fun saveAstroViewMode(context: Context, isGlobal: Boolean) =
        AstroPreferences.saveAstroViewMode(context, isGlobal)

    fun getAstroViewMode(context: Context): Boolean =
        AstroPreferences.getAstroViewMode(context)

    // ==================== Subscription ====================
    fun setSubscriptionActive(context: Context, active: Boolean) =
        SubscriptionPreferences.setSubscriptionActive(context, active)

    fun isSubscriptionActive(context: Context): Boolean =
        SubscriptionPreferences.isSubscriptionActive(context)

    fun setSubscriptionExpiry(context: Context, expiryTimestamp: Long) =
        SubscriptionPreferences.setSubscriptionExpiry(context, expiryTimestamp)

    fun getSubscriptionExpiry(context: Context): Long =
        SubscriptionPreferences.getSubscriptionExpiry(context)

    fun setPurchaseToken(context: Context, token: String) =
        SubscriptionPreferences.setPurchaseToken(context, token)

    fun getPurchaseToken(context: Context): String? =
        SubscriptionPreferences.getPurchaseToken(context)

    fun setCloudSynced(context: Context, synced: Boolean) =
        SubscriptionPreferences.setCloudSynced(context, synced)

    fun isCloudSynced(context: Context): Boolean =
        SubscriptionPreferences.isCloudSynced(context)

    fun setRegionPricingList(context: Context, pricing: List<RegionPricing>) =
        SubscriptionPreferences.setRegionPricingList(context, pricing)

    fun getRegionPricingList(context: Context): List<RegionPricing> =
        SubscriptionPreferences.getRegionPricingList(context)

    fun getCurrentRegionPricing(context: Context): RegionPricing =
        SubscriptionPreferences.getCurrentRegionPricing(context)

    fun getSubscriptionPrice(context: Context): Int =
        SubscriptionPreferences.getSubscriptionPrice(context)

    // ==================== Settings Visibility ====================
    fun setHideExportPdf(context: Context, hide: Boolean) =
        SettingsVisibilityPreferences.setHideExportPdf(context, hide)

    fun getHideExportPdf(context: Context): Boolean =
        SettingsVisibilityPreferences.getHideExportPdf(context)

    fun setHideExportCareerPdf(context: Context, hide: Boolean) =
        SettingsVisibilityPreferences.setHideExportCareerPdf(context, hide)

    fun getHideExportCareerPdf(context: Context): Boolean =
        SettingsVisibilityPreferences.getHideExportCareerPdf(context)

    fun setHideExportCareerImage(context: Context, hide: Boolean) =
        SettingsVisibilityPreferences.setHideExportCareerImage(context, hide)

    fun getHideExportCareerImage(context: Context): Boolean =
        SettingsVisibilityPreferences.getHideExportCareerImage(context)

    fun setHideAds(context: Context, hide: Boolean) =
        SettingsVisibilityPreferences.setHideAds(context, hide)

    fun getHideAds(context: Context): Boolean =
        SettingsVisibilityPreferences.getHideAds(context)

    fun setNotificationsEnabled(context: Context, enabled: Boolean) =
        SettingsVisibilityPreferences.setNotificationsEnabled(context, enabled)

    fun getNotificationsEnabled(context: Context): Boolean =
        SettingsVisibilityPreferences.getNotificationsEnabled(context)

    fun setIsAdmin(context: Context, isAdmin: Boolean) =
        SettingsVisibilityPreferences.setIsAdmin(context, isAdmin)

    fun getIsAdmin(context: Context): Boolean =
        SettingsVisibilityPreferences.getIsAdmin(context)

    fun setCopyEnabled(context: Context, enabled: Boolean) =
        SettingsVisibilityPreferences.setCopyEnabled(context, enabled)

    fun getCopyEnabled(context: Context): Boolean =
        SettingsVisibilityPreferences.getCopyEnabled(context)

    // ==================== Ad Management (Admin) ====================
    fun setAdBannerEnabled(context: Context, enabled: Boolean) =
        AdManagementPreferences.setAdBannerEnabled(context, enabled)

    fun getAdBannerEnabled(context: Context): Boolean =
        AdManagementPreferences.getAdBannerEnabled(context)

    fun setAdInterstitialEnabled(context: Context, enabled: Boolean) =
        AdManagementPreferences.setAdInterstitialEnabled(context, enabled)

    fun getAdInterstitialEnabled(context: Context): Boolean =
        AdManagementPreferences.getAdInterstitialEnabled(context)

    fun setAdRewardEnabled(context: Context, enabled: Boolean) =
        AdManagementPreferences.setAdRewardEnabled(context, enabled)

    fun getAdRewardEnabled(context: Context): Boolean =
        AdManagementPreferences.getAdRewardEnabled(context)

    fun setAdFrequencyMinutes(context: Context, minutes: Int) =
        AdManagementPreferences.setAdFrequencyMinutes(context, minutes)

    fun getAdFrequencyMinutes(context: Context): Int =
        AdManagementPreferences.getAdFrequencyMinutes(context)

    fun setAdTestMode(context: Context, enabled: Boolean) =
        AdManagementPreferences.setAdTestMode(context, enabled)

    fun getAdTestMode(context: Context): Boolean =
        AdManagementPreferences.getAdTestMode(context)

    // ==================== Misc ====================
    fun clearAll(context: Context) {
        PrefsStore.get(context).edit().clear().apply()
    }
}
