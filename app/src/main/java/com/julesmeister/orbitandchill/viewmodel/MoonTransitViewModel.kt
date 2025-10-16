package com.julesmeister.orbitandchill.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.MoonPhase
import com.julesmeister.orbitandchill.data.MoonTransit
import com.julesmeister.orbitandchill.service.MoonTransitService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime

/**
 * UI State for Moon Transit screen
 */
sealed class MoonTransitUiState {
    object Loading : MoonTransitUiState()
    data class Success(
        val currentPhase: MoonPhase,
        val currentSign: String,
        val transits: List<MoonTransit>,
        val calendar: List<MoonDay>
    ) : MoonTransitUiState()
    data class Error(val message: String) : MoonTransitUiState()
}

/**
 * ViewModel for Moon Transit calculations
 */
class MoonTransitViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<MoonTransitUiState>(MoonTransitUiState.Loading)
    val uiState: StateFlow<MoonTransitUiState> = _uiState.asStateFlow()

    private val _selectedDate = MutableStateFlow(LocalDateTime.now())
    val selectedDate: StateFlow<LocalDateTime> = _selectedDate.asStateFlow()

    init {
        loadMoonData()
    }

    /**
     * Load moon transit data
     */
    fun loadMoonData(daysAhead: Int = 30) {
        viewModelScope.launch(Dispatchers.Default) {
            try {
                _uiState.value = MoonTransitUiState.Loading

                val currentDate = LocalDateTime.now()

                // Calculate current moon phase
                val currentPhase = MoonTransitService.getCurrentMoonPhase(currentDate)

                // Get current moon sign
                val currentSign = MoonTransitService.getMoonSign(currentDate)

                // Calculate transits for the next period
                val transits = MoonTransitService.calculateMoonTransits(currentDate, daysAhead)

                // Generate calendar
                val calendar = MoonTransitService.generateMoonCalendar(currentDate, daysAhead)

                _uiState.value = MoonTransitUiState.Success(
                    currentPhase = currentPhase,
                    currentSign = currentSign,
                    transits = transits,
                    calendar = calendar
                )
            } catch (e: Exception) {
                _uiState.value = MoonTransitUiState.Error(
                    "Failed to calculate moon transits: ${e.message}"
                )
            }
        }
    }

    /**
     * Refresh moon data
     */
    fun refresh() {
        loadMoonData()
    }

    /**
     * Change the number of days to display
     */
    fun changeDateRange(daysAhead: Int) {
        loadMoonData(daysAhead)
    }
}
