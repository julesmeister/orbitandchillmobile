package com.julesmeister.orbitandchill.util.preferences

import android.content.Context

internal object AdManagementPreferences {
    private const val KEY_AD_BANNER_ENABLED = "ad_banner_enabled"
    private const val KEY_AD_INTERSTITIAL_ENABLED = "ad_interstitial_enabled"
    private const val KEY_AD_REWARD_ENABLED = "ad_reward_enabled"
    private const val KEY_AD_FREQUENCY_MINUTES = "ad_frequency_minutes"
    private const val KEY_AD_TEST_MODE = "ad_test_mode"

    fun setAdBannerEnabled(context: Context, enabled: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_AD_BANNER_ENABLED, enabled).apply().let {}

    fun getAdBannerEnabled(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_AD_BANNER_ENABLED, true)

    fun setAdInterstitialEnabled(context: Context, enabled: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_AD_INTERSTITIAL_ENABLED, enabled).apply().let {}

    fun getAdInterstitialEnabled(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_AD_INTERSTITIAL_ENABLED, true)

    fun setAdRewardEnabled(context: Context, enabled: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_AD_REWARD_ENABLED, enabled).apply().let {}

    fun getAdRewardEnabled(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_AD_REWARD_ENABLED, true)

    fun setAdFrequencyMinutes(context: Context, minutes: Int) =
        PrefsStore.get(context).edit().putInt(KEY_AD_FREQUENCY_MINUTES, minutes).apply().let {}

    fun getAdFrequencyMinutes(context: Context): Int =
        PrefsStore.get(context).getInt(KEY_AD_FREQUENCY_MINUTES, 15)

    fun setAdTestMode(context: Context, enabled: Boolean) =
        PrefsStore.get(context).edit().putBoolean(KEY_AD_TEST_MODE, enabled).apply().let {}

    fun getAdTestMode(context: Context): Boolean =
        PrefsStore.get(context).getBoolean(KEY_AD_TEST_MODE, false)
}
