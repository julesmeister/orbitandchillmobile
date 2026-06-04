package com.julesmeister.orbitandchill.util.preferences

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.julesmeister.orbitandchill.data.RegionPricing
import com.julesmeister.orbitandchill.data.detectUserRegion

internal object SubscriptionPreferences {
    private const val KEY_SUBSCRIPTION_ACTIVE = "subscription_active"
    private const val KEY_SUBSCRIPTION_EXPIRY = "subscription_expiry"
    private const val KEY_PURCHASE_TOKEN = "purchase_token"
    private const val KEY_CLOUD_SYNCED = "cloud_synced"
    private const val KEY_REGION_PRICING = "region_pricing_json"

    private val gson = Gson()
    private val regionPricingType = object : TypeToken<List<RegionPricing>>() {}.type

    fun setSubscriptionActive(context: Context, active: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_SUBSCRIPTION_ACTIVE, active).apply()
    }

    fun isSubscriptionActive(context: Context): Boolean {
        val prefs = PrefsStore.get(context)
        val expiry = prefs.getLong(KEY_SUBSCRIPTION_EXPIRY, 0L)
        val isActive = prefs.getBoolean(KEY_SUBSCRIPTION_ACTIVE, false)
        val isNotExpired = expiry == 0L || System.currentTimeMillis() < expiry
        return isActive && isNotExpired
    }

    fun setSubscriptionExpiry(context: Context, expiryTimestamp: Long) {
        PrefsStore.get(context).edit().putLong(KEY_SUBSCRIPTION_EXPIRY, expiryTimestamp).apply()
    }

    fun getSubscriptionExpiry(context: Context): Long =
        PrefsStore.get(context).getLong(KEY_SUBSCRIPTION_EXPIRY, 0L)

    fun setPurchaseToken(context: Context, token: String) {
        PrefsStore.get(context).edit().putString(KEY_PURCHASE_TOKEN, token).apply()
    }

    fun getPurchaseToken(context: Context): String? =
        PrefsStore.get(context).getString(KEY_PURCHASE_TOKEN, null)

    fun setCloudSynced(context: Context, synced: Boolean) {
        PrefsStore.get(context).edit().putBoolean(KEY_CLOUD_SYNCED, synced).apply()
    }

    fun isCloudSynced(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_CLOUD_SYNCED, false)

    fun setRegionPricingList(context: Context, pricing: List<RegionPricing>) {
        PrefsStore.get(context).edit()
            .putString(KEY_REGION_PRICING, gson.toJson(pricing))
            .apply()
    }

    fun getRegionPricingList(context: Context): List<RegionPricing> {
        val json = PrefsStore.get(context).getString(KEY_REGION_PRICING, null)
        return if (json != null) {
            runCatching { gson.fromJson<List<RegionPricing>>(json, regionPricingType) }
                .getOrNull() ?: defaultRegionPricing()
        } else {
            defaultRegionPricing()
        }
    }

    fun getCurrentRegionPricing(context: Context): RegionPricing {
        val tiers = getRegionPricingList(context)
        val userRegion = detectUserRegion(context)
        tiers.find { it.regionName.equals(userRegion, ignoreCase = true) }?.let { return it }
        return tiers.find { it.isDefault } ?: tiers.first()
    }

    fun getSubscriptionPrice(context: Context): Int =
        getCurrentRegionPricing(context).calculatePrice(0)

    private fun defaultRegionPricing(): List<RegionPricing> = listOf(
        RegionPricing(
            regionName = "Global Default",
            basePrice = 100,
            additionalPrice = 50,
            currency = "PHP",
            isDefault = true
        )
    )
}
