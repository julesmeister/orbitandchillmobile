package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.AppDatabase
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import com.julesmeister.orbitandchill.service.generateNatalChartSVG
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.ZoneId
import java.util.*

sealed class ChartUiState {
    object Empty : ChartUiState()
    object Loading : ChartUiState()
    data class Success(val chartData: NatalChartData, val chartSvg: String) : ChartUiState()
    data class Error(val message: String) : ChartUiState()
}

class ChartViewModel(application: Application) : AndroidViewModel(application) {
    private val _selectedPerson = MutableStateFlow<Person?>(null)
    val selectedPerson: StateFlow<Person?> = _selectedPerson

    private val _chartUiState = MutableStateFlow<ChartUiState>(ChartUiState.Empty)
    val chartUiState: StateFlow<ChartUiState> = _chartUiState

    init {
        // Auto-load last selected person on initialization
        loadLastSelectedPerson()
    }

    /**
     * Load the last selected person from SharedPreferences
     */
    private fun loadLastSelectedPerson() {
        viewModelScope.launch {
            try {
                val lastPersonId = UserPreferences.getLastSelectedPersonId(getApplication())
                if (lastPersonId != null) {
                    // Fetch person from database
                    val personDao = AppDatabase.getDatabase(getApplication()).personDao()
                    val person = personDao.getPersonById(lastPersonId)
                    if (person != null) {
                        _selectedPerson.value = person
                        calculateChart(person)
                    }
                }
            } catch (e: Exception) {
                // If loading fails, just start with empty state
                println("Failed to load last selected person: ${e.message}")
            }
        }
    }

    fun selectPerson(person: Person?) {
        _selectedPerson.value = person

        // Save to SharedPreferences
        UserPreferences.saveLastSelectedPersonId(getApplication(), person?.id)

        if (person != null) {
            calculateChart(person)
        } else {
            _chartUiState.value = ChartUiState.Empty
        }
    }

    private fun calculateChart(person: Person) {
        viewModelScope.launch {
            try {
                _chartUiState.value = ChartUiState.Loading

                // Debug person data
                println("=== PERSON DATA DEBUG ===")
                println("Person: ${person.name}")
                println("Birth DateTime: ${person.birthDateTime}")
                println("Birth Place: ${person.birthPlace}")
                println("Latitude: ${person.latitude}")
                println("Longitude: ${person.longitude}")
                println("System Timezone: ${ZoneId.systemDefault()}")
                println("========================")

                // Convert LocalDateTime to UTC for astronomy calculations
                // The astronomy Time constructor expects UTC time, not local time
                val zoneId = try {
                    ZoneId.of(person.timezone)
                } catch (e: Exception) {
                    println("Invalid timezone '${person.timezone}', using UTC")
                    ZoneId.of("UTC")
                }

                // Convert local birth time to UTC
                val zonedDateTime = person.birthDateTime.atZone(zoneId)
                val utcDateTime = zonedDateTime.withZoneSameInstant(ZoneId.of("UTC"))

                println("Local time: ${person.birthDateTime} (${person.timezone})")
                println("UTC time: $utcDateTime")

                // Create astronomy Time with UTC values
                val astroTime = io.github.cosinekitty.astronomy.Time(
                    utcDateTime.year,
                    utcDateTime.monthValue,
                    utcDateTime.dayOfMonth,
                    utcDateTime.hour,
                    utcDateTime.minute,
                    utcDateTime.second.toDouble()
                )

                println("Astronomy Time - TT: ${astroTime.tt}, UT: ${astroTime.ut}")

                // Calculate natal chart using astronomy Time directly
                val chartData = calculatePlanetaryPositions(
                    astroTime = astroTime,
                    latitude = person.latitude,
                    longitude = person.longitude
                )

                // Generate SVG
                val chartSvg = generateNatalChartSVG(chartData, width = 800, height = 800)

                _chartUiState.value = ChartUiState.Success(chartData, chartSvg)
            } catch (e: Exception) {
                _chartUiState.value = ChartUiState.Error(e.message ?: "Unknown error occurred")
            }
        }
    }
}
