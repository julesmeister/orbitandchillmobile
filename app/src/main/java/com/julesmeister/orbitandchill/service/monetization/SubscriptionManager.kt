package com.julesmeister.orbitandchill.service.monetization

import android.content.Context
import com.julesmeister.orbitandchill.util.UserPreferences

/**
 * SubscriptionManager - Handles local subscription logic and pricing display
 */
class SubscriptionManager(private val context: Context) {
    
    fun setSkuList(list: List<String>) {
        // Implementation for future Google Play Billing integration
    }
    
    val expiryTimeMillis: Long
        get() = UserPreferences.getSubscriptionExpiry(context)

    /**
     * Get formatted price string based on user's person count
     * Currently using local calculation before Play Billing is integrated
     */
    fun getFormattedPrice(): String {
        val price = UserPreferences.getSubscriptionPrice(context)
        return "PHP $price"
    }

    /**
     * Activate subscription locally (called after successful payment)
     */
    fun activateSubscription(days: Int = 30) {
        val expiry = System.currentTimeMillis() + (days.toLong() * 24 * 60 * 60 * 1000)
        UserPreferences.setSubscriptionActive(context, true)
        UserPreferences.setSubscriptionExpiry(context, expiry)
    }
}
