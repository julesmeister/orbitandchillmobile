package com.julesmeister.orbitandchill.viewmodel

import androidx.lifecycle.ViewModel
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

class AdSettingsViewModel : ViewModel() {
    private val _adSettings = MutableStateFlow(AdSettings())
    val adSettings: StateFlow<AdSettings> = _adSettings.asStateFlow()

    fun updateBannerEnabled(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(bannerEnabled = enabled)
    }

    fun updateInterstitialEnabled(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(interstitialEnabled = enabled)
    }

    fun updateRewardEnabled(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(rewardEnabled = enabled)
    }

    fun updateAdFrequency(minutes: Int) {
        _adSettings.value = _adSettings.value.copy(adFrequencyMinutes = minutes)
    }

    fun updateTestMode(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(testMode = enabled)
    }
}
