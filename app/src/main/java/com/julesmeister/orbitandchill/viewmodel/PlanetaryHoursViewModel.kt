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
import java.time.LocalDateTime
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

    fun goToPreviousDay() {
        val newDate = _uiState.value.selectedDate.minusDays(1)
        _uiState.value = _uiState.value.copy(selectedDate = newDate)
        loadPlanetaryHours()
    }

    fun goToNextDay() {
        val newDate = _uiState.value.selectedDate.plusDays(1)
        _uiState.value = _uiState.value.copy(selectedDate = newDate)
        loadPlanetaryHours()
    }

    fun resetToToday() {
        _uiState.value = _uiState.value.copy(selectedDate = LocalDate.now())
        loadPlanetaryHours()
    }

    private fun startAutoRefresh() {
        viewModelScope.launch {
            while (true) {
                // Smart refresh: only reload when the hour changes, not every minute
                val currentData = _uiState.value.planetaryHoursData
                val nextHourEnd = currentData?.currentHour?.endTime

                if (nextHourEnd != null && _uiState.value.selectedDate == LocalDate.now()) {
                    // Calculate exact time until next hour ends
                    val now = LocalDateTime.now(_uiState.value.timezone)
                    val secondsUntilNextHour = java.time.Duration.between(now, nextHourEnd).seconds

                    if (secondsUntilNextHour > 0) {
                        // Wait until the hour changes, then refresh
                        delay(secondsUntilNextHour * 1000 + 1000) // Add 1s buffer

                        // Only refresh if we're still on today's date and auto-refresh is enabled
                        if (_uiState.value.autoRefresh && _uiState.value.selectedDate == LocalDate.now()) {
                            loadPlanetaryHours()
                        }
                    } else {
                        // Hour already passed, refresh immediately
                        if (_uiState.value.autoRefresh) {
                            loadPlanetaryHours()
                        }
                        delay(5000) // Wait 5 seconds before checking again
                    }
                } else {
                    // No data yet or viewing historical date, wait and check
                    delay(30000) // Check every 30 seconds
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        // Clear cache when ViewModel is destroyed to free memory
        PlanetaryHoursService.clearCache()
    }
}
