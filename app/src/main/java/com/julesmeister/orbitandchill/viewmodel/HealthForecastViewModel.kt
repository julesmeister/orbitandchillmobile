package com.julesmeister.orbitandchill.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.HealthForecastService
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime

/**
 * Health Forecast ViewModel
 * Manages health forecast generation and persistence
 */
class HealthForecastViewModel(
    private val forecastDao: HealthForecastDao
) : ViewModel() {

    private val _uiState = MutableStateFlow<HealthForecastUiState>(HealthForecastUiState.Empty)
    val uiState: StateFlow<HealthForecastUiState> = _uiState.asStateFlow()

    /**
     * Generate health forecasts for a person
     */
    fun generateForecasts(
        person: Person,
        natalChart: NatalChartData,
        timeFrame: ForecastTimeFrame
    ) {
        viewModelScope.launch {
            try {
                _uiState.value = HealthForecastUiState.Loading

                // Generate forecasts using service
                val forecasts = HealthForecastService.generateForecasts(
                    person = person,
                    natalChart = natalChart,
                    timeFrame = timeFrame,
                    startDate = LocalDateTime.now()
                )

                // Save to database
                forecastDao.deleteAllForPerson(person.id)
                forecastDao.insertAll(forecasts)

                _uiState.value = HealthForecastUiState.Success(forecasts)
            } catch (e: Exception) {
                _uiState.value = HealthForecastUiState.Error(
                    e.message ?: "Failed to generate forecasts"
                )
            }
        }
    }

    /**
     * Load saved forecasts for a person
     */
    fun loadForecasts(personId: String) {
        viewModelScope.launch {
            try {
                _uiState.value = HealthForecastUiState.Loading

                forecastDao.getForecastsForPerson(personId)
                    .collect { forecasts ->
                        _uiState.value = if (forecasts.isEmpty()) {
                            HealthForecastUiState.Empty
                        } else {
                            HealthForecastUiState.Success(forecasts)
                        }
                    }
            } catch (e: Exception) {
                _uiState.value = HealthForecastUiState.Error(
                    e.message ?: "Failed to load forecasts"
                )
            }
        }
    }

    /**
     * Get critical forecasts (High or Critical severity)
     */
    fun getCriticalForecasts(personId: String): Flow<List<HealthForecast>> {
        return forecastDao.getCriticalForecasts(personId)
    }

    /**
     * Delete past forecasts
     */
    fun deletePastForecasts(personId: String) {
        viewModelScope.launch {
            forecastDao.deletePastForecasts(personId, LocalDateTime.now())
        }
    }
}

/**
 * Health Forecast UI State
 */
sealed class HealthForecastUiState {
    object Empty : HealthForecastUiState()
    object Loading : HealthForecastUiState()
    data class Success(val forecasts: List<HealthForecast>) : HealthForecastUiState()
    data class Error(val message: String) : HealthForecastUiState()
}