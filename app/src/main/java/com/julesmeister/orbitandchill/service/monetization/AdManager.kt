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
        const val BANNER = "ca-app-pub-xxxxxxxxxxxxxxxx/yyyyyyyyyy"
        const val INTERSTITIAL = "ca-app-pub-xxxxxxxxxxxxxxxx/yyyyyyyyyy"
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
        return !UserPreferences.isSubscriptionActive(context) && !UserPreferences.getHideAds(context)
    }

    fun getBannerAdUnitId(isTestMode: Boolean): String {
        return if (isTestMode) TEST_BANNER_AD_UNIT else AdUnits.BANNER
    }

    fun getInterstitialAdUnitId(isTestMode: Boolean): String {
        return if (isTestMode) TEST_INTERSTITIAL_AD_UNIT else AdUnits.INTERSTITIAL
    }

    fun isReady(): Boolean = isInitialized
}