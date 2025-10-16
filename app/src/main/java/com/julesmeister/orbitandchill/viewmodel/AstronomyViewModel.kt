package com.julesmeister.orbitandchill.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.AstronomyInfo
import com.julesmeister.orbitandchill.service.AstronomyService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AstronomyUiState(
    val astronomyInfo: AstronomyInfo? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val latitude: Double = 40.7128,
    val longitude: Double = -74.0060
)

class AstronomyViewModel : ViewModel() {
    private val astronomyService = AstronomyService()
    private val _uiState = MutableStateFlow(AstronomyUiState())
    val uiState: StateFlow<AstronomyUiState> = _uiState

    init {
        loadAstronomyData()
    }

    fun loadAstronomyData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val info = astronomyService.getAstronomyInfo(
                    latitude = _uiState.value.latitude,
                    longitude = _uiState.value.longitude
                )
                _uiState.value = _uiState.value.copy(
                    astronomyInfo = info,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun updateLocation(latitude: Double, longitude: Double) {
        _uiState.value = _uiState.value.copy(latitude = latitude, longitude = longitude)
        loadAstronomyData()
    }
}