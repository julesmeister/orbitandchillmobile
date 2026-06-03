package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.RegionPricing
import com.julesmeister.orbitandchill.data.turso.AppConfigRepositoryTurso
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AdSettings(
    val bannerEnabled: Boolean = true,
    val interstitialEnabled: Boolean = true,
    val rewardEnabled: Boolean = true,
    val adFrequencyMinutes: Int = 15,
    val testMode: Boolean = false
)

data class GlobalSettings(
    val hideAds: Boolean = false,
    val hideExportPdf: Boolean = false,
    val hideExportCareerPdf: Boolean = false,
    val hideExportCareerImage: Boolean = false
)

class AppConfigViewModel(application: Application) : AndroidViewModel(application) {
    private val context = application.applicationContext
    private val repo = AppConfigRepositoryTurso()

    private val _pricingList = MutableStateFlow<List<RegionPricing>>(emptyList())
    val pricingList: StateFlow<List<RegionPricing>> = _pricingList.asStateFlow()

    private val _adSettings = MutableStateFlow(AdSettings())
    val adSettings: StateFlow<AdSettings> = _adSettings.asStateFlow()

    private val _globalSettings = MutableStateFlow(GlobalSettings())
    val globalSettings: StateFlow<GlobalSettings> = _globalSettings.asStateFlow()

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadFromTurso()
    }

    fun loadFromTurso() {
        viewModelScope.launch {
            _loading.value = true
            try {
                val pricing = repo.getRegionPricingList()
                val hideAds = repo.getBoolean("hide_ads", UserPreferences.getHideAds(context))
                val hideExportPdf = repo.getBoolean("hide_export_pdf", UserPreferences.getHideExportPdf(context))
                val hideExportCareerPdf = repo.getBoolean("hide_export_career_pdf", UserPreferences.getHideExportCareerPdf(context))
                val hideExportCareerImage = repo.getBoolean("hide_export_career_image", UserPreferences.getHideExportCareerImage(context))
                val adBanner = repo.getBoolean("ad_banner_enabled", UserPreferences.getAdBannerEnabled(context))
                val adInterstitial = repo.getBoolean("ad_interstitial_enabled", UserPreferences.getAdInterstitialEnabled(context))
                val adReward = repo.getBoolean("ad_reward_enabled", UserPreferences.getAdRewardEnabled(context))
                val adFreq = repo.getInt("ad_frequency_minutes", UserPreferences.getAdFrequencyMinutes(context))
                val adTest = repo.getBoolean("ad_test_mode", UserPreferences.getAdTestMode(context))

                _pricingList.value = pricing
                _adSettings.value = AdSettings(adBanner, adInterstitial, adReward, adFreq, adTest)
                _globalSettings.value = GlobalSettings(hideAds, hideExportPdf, hideExportCareerPdf, hideExportCareerImage)

                UserPreferences.setRegionPricingList(context, pricing)
                UserPreferences.setHideAds(context, hideAds)
                UserPreferences.setHideExportPdf(context, hideExportPdf)
                UserPreferences.setHideExportCareerPdf(context, hideExportCareerPdf)
                UserPreferences.setHideExportCareerImage(context, hideExportCareerImage)
                UserPreferences.setAdBannerEnabled(context, adBanner)
                UserPreferences.setAdInterstitialEnabled(context, adInterstitial)
                UserPreferences.setAdRewardEnabled(context, adReward)
                UserPreferences.setAdFrequencyMinutes(context, adFreq)
                UserPreferences.setAdTestMode(context, adTest)

                _error.value = null
            } catch (e: Exception) {
                _pricingList.value = UserPreferences.getRegionPricingList(context)
                _adSettings.value = AdSettings(
                    bannerEnabled = UserPreferences.getAdBannerEnabled(context),
                    interstitialEnabled = UserPreferences.getAdInterstitialEnabled(context),
                    rewardEnabled = UserPreferences.getAdRewardEnabled(context),
                    adFrequencyMinutes = UserPreferences.getAdFrequencyMinutes(context),
                    testMode = UserPreferences.getAdTestMode(context)
                )
                _globalSettings.value = GlobalSettings(
                    hideAds = UserPreferences.getHideAds(context),
                    hideExportPdf = UserPreferences.getHideExportPdf(context),
                    hideExportCareerPdf = UserPreferences.getHideExportCareerPdf(context),
                    hideExportCareerImage = UserPreferences.getHideExportCareerImage(context)
                )
                _error.value = "Using local settings: ${e.message}"
            }
            _loading.value = false
        }
    }

    // Pricing
    fun savePricingList(pricing: List<RegionPricing>) {
        _pricingList.value = pricing
        viewModelScope.launch {
            try {
                repo.setRegionPricingList(pricing)
                UserPreferences.setRegionPricingList(context, pricing)
            } catch (_: Exception) {
                UserPreferences.setRegionPricingList(context, pricing)
            }
        }
    }

    // Ad settings
    fun updateBannerEnabled(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(bannerEnabled = enabled)
        viewModelScope.launch {
            try {
                repo.setBoolean("ad_banner_enabled", enabled)
                UserPreferences.setAdBannerEnabled(context, enabled)
            } catch (_: Exception) {
                UserPreferences.setAdBannerEnabled(context, enabled)
            }
        }
    }

    fun updateInterstitialEnabled(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(interstitialEnabled = enabled)
        viewModelScope.launch {
            try {
                repo.setBoolean("ad_interstitial_enabled", enabled)
                UserPreferences.setAdInterstitialEnabled(context, enabled)
            } catch (_: Exception) {
                UserPreferences.setAdInterstitialEnabled(context, enabled)
            }
        }
    }

    fun updateRewardEnabled(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(rewardEnabled = enabled)
        viewModelScope.launch {
            try {
                repo.setBoolean("ad_reward_enabled", enabled)
                UserPreferences.setAdRewardEnabled(context, enabled)
            } catch (_: Exception) {
                UserPreferences.setAdRewardEnabled(context, enabled)
            }
        }
    }

    fun updateAdFrequency(minutes: Int) {
        _adSettings.value = _adSettings.value.copy(adFrequencyMinutes = minutes)
        viewModelScope.launch {
            try {
                repo.setInt("ad_frequency_minutes", minutes)
                UserPreferences.setAdFrequencyMinutes(context, minutes)
            } catch (_: Exception) {
                UserPreferences.setAdFrequencyMinutes(context, minutes)
            }
        }
    }

    fun updateTestMode(enabled: Boolean) {
        _adSettings.value = _adSettings.value.copy(testMode = enabled)
        viewModelScope.launch {
            try {
                repo.setBoolean("ad_test_mode", enabled)
                UserPreferences.setAdTestMode(context, enabled)
            } catch (_: Exception) {
                UserPreferences.setAdTestMode(context, enabled)
            }
        }
    }

    // Global settings
    fun updateHideAds(hide: Boolean) {
        _globalSettings.value = _globalSettings.value.copy(hideAds = hide)
        viewModelScope.launch {
            try {
                repo.setBoolean("hide_ads", hide)
                UserPreferences.setHideAds(context, hide)
            } catch (_: Exception) {
                UserPreferences.setHideAds(context, hide)
            }
        }
    }

    fun updateHideExportPdf(hide: Boolean) {
        _globalSettings.value = _globalSettings.value.copy(hideExportPdf = hide)
        viewModelScope.launch {
            try {
                repo.setBoolean("hide_export_pdf", hide)
                UserPreferences.setHideExportPdf(context, hide)
            } catch (_: Exception) {
                UserPreferences.setHideExportPdf(context, hide)
            }
        }
    }

    fun updateHideExportCareerPdf(hide: Boolean) {
        _globalSettings.value = _globalSettings.value.copy(hideExportCareerPdf = hide)
        viewModelScope.launch {
            try {
                repo.setBoolean("hide_export_career_pdf", hide)
                UserPreferences.setHideExportCareerPdf(context, hide)
            } catch (_: Exception) {
                UserPreferences.setHideExportCareerPdf(context, hide)
            }
        }
    }

    fun updateHideExportCareerImage(hide: Boolean) {
        _globalSettings.value = _globalSettings.value.copy(hideExportCareerImage = hide)
        viewModelScope.launch {
            try {
                repo.setBoolean("hide_export_career_image", hide)
                UserPreferences.setHideExportCareerImage(context, hide)
            } catch (_: Exception) {
                UserPreferences.setHideExportCareerImage(context, hide)
            }
        }
    }
}
