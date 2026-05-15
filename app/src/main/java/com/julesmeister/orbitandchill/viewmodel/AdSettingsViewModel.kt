package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AdSettings(
    val bannerEnabled: Boolean = true,
    val interstitialEnabled: Boolean = true,
    val rewardEnabled: Boolean = true,
    val adFrequencyMinutes: Int = 15,
    val testMode: Boolean = false
)

class AdSettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val context = application.applicationContext
    private val _adSettings = MutableStateFlow(
        AdSettings(
            bannerEnabled = UserPreferences.getAdBannerEnabled(context),
            interstitialEnabled = UserPreferences.getAdInterstitialEnabled(context),
            rewardEnabled = UserPreferences.getAdRewardEnabled(context),
            adFrequencyMinutes = UserPreferences.getAdFrequencyMinutes(context),
            testMode = UserPreferences.getAdTestMode(context)
        )
    )
    val adSettings: StateFlow<AdSettings> = _adSettings.asStateFlow()

    fun updateBannerEnabled(enabled: Boolean) {
        UserPreferences.setAdBannerEnabled(context, enabled)
        _adSettings.value = _adSettings.value.copy(bannerEnabled = enabled)
    }

    fun updateInterstitialEnabled(enabled: Boolean) {
        UserPreferences.setAdInterstitialEnabled(context, enabled)
        _adSettings.value = _adSettings.value.copy(interstitialEnabled = enabled)
    }

    fun updateRewardEnabled(enabled: Boolean) {
        UserPreferences.setAdRewardEnabled(context, enabled)
        _adSettings.value = _adSettings.value.copy(rewardEnabled = enabled)
    }

    fun updateAdFrequency(minutes: Int) {
        UserPreferences.setAdFrequencyMinutes(context, minutes)
        _adSettings.value = _adSettings.value.copy(adFrequencyMinutes = minutes)
    }

    fun updateTestMode(enabled: Boolean) {
        UserPreferences.setAdTestMode(context, enabled)
        _adSettings.value = _adSettings.value.copy(testMode = enabled)
    }
}

