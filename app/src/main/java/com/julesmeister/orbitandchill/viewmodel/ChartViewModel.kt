package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.julesmeister.orbitandchill.data.AppDatabase
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PlanetPosition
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

    private val gson = Gson()
    private val personDao = AppDatabase.getDatabase(application).personDao()

    init {
        // Auto-load last selected person on initialization
        loadLastSelectedPerson()
    }

    /**
     * Helper function to deserialize cached chart data from Person entity
     */
    private fun loadCachedChartData(person: Person): NatalChartData? {
        return try {
            if (person.cachedPlanets != null && person.cachedHouses != null &&
                person.cachedAspects != null && person.cachedAscendant != null &&
                person.cachedMidheaven != null) {

                val planetsType = object : TypeToken<List<PlanetPosition>>() {}.type
                val housesType = object : TypeToken<List<HousePosition>>() {}.type
                val aspectsType = object : TypeToken<List<ChartAspect>>() {}.type

                NatalChartData(
                    planets = gson.fromJson(person.cachedPlanets, planetsType),
                    houses = gson.fromJson(person.cachedHouses, housesType),
                    aspects = gson.fromJson(person.cachedAspects, aspectsType),
                    ascendant = person.cachedAscendant,
                    midheaven = person.cachedMidheaven
                )
            } else {
                null
            }
        } catch (e: Exception) {
            println("Failed to load cached chart data: ${e.message}")
            null
        }
    }

    /**
     * Helper function to save calculated chart data to Person entity
     */
    private suspend fun saveCachedChartData(person: Person, chartData: NatalChartData) {
        try {
            val updatedPerson = person.copy(
                cachedPlanets = gson.toJson(chartData.planets),
                cachedHouses = gson.toJson(chartData.houses),
                cachedAspects = gson.toJson(chartData.aspects),
                cachedAscendant = chartData.ascendant,
                cachedMidheaven = chartData.midheaven,
                chartCalculatedAt = System.currentTimeMillis()
            )
            personDao.updatePerson(updatedPerson)
            // Update local state with cached person
            _selectedPerson.value = updatedPerson
            println("Chart data cached successfully for ${person.name}")
        } catch (e: Exception) {
            println("Failed to cache chart data: ${e.message}")
        }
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

                // Try to load from cache first
                val cachedChartData = loadCachedChartData(person)

                val chartData = if (cachedChartData != null) {
                    println("✅ Loaded chart data from cache for ${person.name}")
                    cachedChartData
                } else {
                    println("⚙️ Calculating new chart data for ${person.name}")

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
                    val newChartData = calculatePlanetaryPositions(
                        astroTime = astroTime,
                        latitude = person.latitude,
                        longitude = person.longitude
                    )

                    // Save to cache for next time
                    saveCachedChartData(person, newChartData)

                    newChartData
                }

                // Generate SVG (always regenerate SVG as it's fast)
                val chartSvg = generateNatalChartSVG(chartData, width = 800, height = 800)

                _chartUiState.value = ChartUiState.Success(chartData, chartSvg)
            } catch (e: Exception) {
                _chartUiState.value = ChartUiState.Error(e.message ?: "Unknown error occurred")
            }
        }
    }

    /**
     * Update transit time preferences for the current person
     * Persists the selected transit date/time and time span to the database
     */
    fun updateTransitPreferences(
        transitDateTime: java.time.LocalDateTime,
        timeSpan: String
    ) {
        val person = _selectedPerson.value ?: return

        viewModelScope.launch {
            try {
                val updatedPerson = person.copy(
                    selectedTransitDateTime = transitDateTime,
                    selectedTransitTimeSpan = timeSpan
                )
                personDao.updatePerson(updatedPerson)
                _selectedPerson.value = updatedPerson
                println("Transit preferences saved: $transitDateTime, $timeSpan")
            } catch (e: Exception) {
                println("Failed to save transit preferences: ${e.message}")
            }
        }
    }
}
