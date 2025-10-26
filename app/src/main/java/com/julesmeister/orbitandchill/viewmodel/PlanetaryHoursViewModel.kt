package com.julesmeister.orbitandchill.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId

data class PlanetaryHoursUiState(
    val planetaryHoursData: PlanetaryHoursData? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val latitude: Double = 14.5995,  // Manila default
    val longitude: Double = 120.9842,
    val timezone: ZoneId = ZoneId.systemDefault(),
    val locationName: String = "Current Location",
    val selectedDate: LocalDate = LocalDate.now(),
    val autoRefresh: Boolean = true
)

class PlanetaryHoursViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PlanetaryHoursUiState())
    val uiState: StateFlow<PlanetaryHoursUiState> = _uiState

    init {
        loadPlanetaryHours()
        startAutoRefresh()
    }

    fun loadPlanetaryHours() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val data = PlanetaryHoursService.calculatePlanetaryHours(
                    latitude = _uiState.value.latitude,
                    longitude = _uiState.value.longitude,
                    date = _uiState.value.selectedDate,
                    timezone = _uiState.value.timezone,
                    locationName = _uiState.value.locationName
                )
                _uiState.value = _uiState.value.copy(
                    planetaryHoursData = data,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun updateLocation(latitude: Double, longitude: Double, timezone: ZoneId, locationName: String) {
        _uiState.value = _uiState.value.copy(
            latitude = latitude,
            longitude = longitude,
            timezone = timezone,
            locationName = locationName
        )
        loadPlanetaryHours()
    }

    fun selectDate(date: LocalDate) {
        _uiState.value = _uiState.value.copy(selectedDate = date)
        loadPlanetaryHours()
    }

    fun toggleAutoRefresh() {
        _uiState.value = _uiState.value.copy(autoRefresh = !_uiState.value.autoRefresh)
    }

    private fun startAutoRefresh() {
        viewModelScope.launch {
            while (true) {
                delay(60000) // Refresh every minute
                if (_uiState.value.autoRefresh && _uiState.value.selectedDate == LocalDate.now()) {
                    loadPlanetaryHours()
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
    }
}
