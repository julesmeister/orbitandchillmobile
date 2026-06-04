package com.julesmeister.orbitandchill.service.monetization

import android.content.Context
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.julesmeister.orbitandchill.util.UserPreferences

object AdManager {

    private const val TEST_DEVICE_ID = "TEST_DEVICE_ID"
    private const val TEST_BANNER_AD_UNIT = "ca-app-pub-3940256099942544/6300978111"
    private const val TEST_INTERSTITIAL_AD_UNIT = "ca-app-pub-3940256099942544/1033183712"

    private var isInitialized = false

    object AdUnits {
        const val BANNER = "ca-app-pub-7195157301940433/9119987324"
        const val INTERSTITIAL = "ca-app-pub-7195157301940433/3570247366"
        const val REWARDED = "ca-app-pub-7195157301940433/ZZZZZZZZZZ"
    }

    fun initialize(context: Context, isTestMode: Boolean = false) {
        if (isInitialized) return

        val config = if (isTestMode) {
            RequestConfiguration.Builder()
                .setTestDeviceIds(listOf(TEST_DEVICE_ID))
                .build()
        } else {
            RequestConfiguration.Builder().build()
        }

        MobileAds.setRequestConfiguration(config)
        MobileAds.initialize(context) {
            isInitialized = true
        }
    }

    fun shouldShowAds(context: Context): Boolean {
        val isPremium = UserPreferences.isSubscriptionActive(context)
        val hideAdsGlobal = UserPreferences.getHideAds(context)
        return !isPremium && !hideAdsGlobal
    }

    fun shouldShowBannerAds(context: Context): Boolean {
        return shouldShowAds(context) && UserPreferences.getAdBannerEnabled(context)
    }

    fun shouldShowInterstitialAds(context: Context): Boolean {
        return shouldShowAds(context) && UserPreferences.getAdInterstitialEnabled(context)
    }

    fun getBannerAdUnitId(context: Context): String {
        val isTestMode = UserPreferences.getAdTestMode(context)
        return if (isTestMode) TEST_BANNER_AD_UNIT else AdUnits.BANNER
    }

    fun getInterstitialAdUnitId(context: Context): String {
        val isTestMode = UserPreferences.getAdTestMode(context)
        return if (isTestMode) TEST_INTERSTITIAL_AD_UNIT else AdUnits.INTERSTITIAL
    }

    fun isReady(): Boolean = isInitialized
}