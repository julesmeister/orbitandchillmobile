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

    // SVG cache that persists across navigation - keyed by cache key string
    // Cleared when person changes via selectPerson()
    private val svgCache = mutableMapOf<String, String>()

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
        } catch (e: Exception) {
            // Silently fail - caching is not critical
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
            }
        }
    }

    fun selectPerson(person: Person?) {
        _selectedPerson.value = person

        // Clear SVG cache when person changes
        svgCache.clear()
        android.util.Log.d("PERF", "🗑️ SVG cache cleared for person change")

        // Save to SharedPreferences
        UserPreferences.saveLastSelectedPersonId(getApplication(), person?.id)

        if (person != null) {
            calculateChart(person)
        } else {
            _chartUiState.value = ChartUiState.Empty
        }
    }

    /**
     * Refresh chart - recalculates planetary positions and clears cache
     * Useful for forcing a fresh calculation without changing person details
     */
    fun refreshChart() {
        val person = _selectedPerson.value
        if (person != null) {
            calculateChart(person, forceRecalculate = true)
        }
    }

    private fun calculateChart(person: Person, forceRecalculate: Boolean = false) {
        viewModelScope.launch {
            try {
                val startTime = System.currentTimeMillis()
                _chartUiState.value = ChartUiState.Loading
                android.util.Log.d("PERF", "⏱️ Chart calculation started for ${person.name}")

                // Try to load from cache first (unless force recalculate)
                // TEMPORARY: Force recalculation to test new Placidus formula
                val cacheStartTime = System.currentTimeMillis()
                val cachedChartData = null  // Force recalculation for testing
                // val cachedChartData = if (!forceRecalculate) {
                //     loadCachedChartData(person)
                // } else {
                //     null
                // }
                android.util.Log.d("PERF", "⏱️ Cache load took ${System.currentTimeMillis() - cacheStartTime}ms - ${if (cachedChartData != null) "HIT" else "MISS (FORCED)"}")

                val chartData = if (cachedChartData != null) {
                    cachedChartData
                } else {
                    val calcStartTime = System.currentTimeMillis()
                    android.util.Log.d("PERF", "⏱️ Starting planetary calculations...")
                    // Convert LocalDateTime to UTC for astronomy calculations
                    // The astronomy Time constructor expects UTC time, not local time
                    val zoneId = try {
                        ZoneId.of(person.timezone)
                    } catch (e: Exception) {
                        ZoneId.of("UTC")
                    }

                    // Convert local birth time to UTC
                    val zonedDateTime = person.birthDateTime.atZone(zoneId)
                    val utcDateTime = zonedDateTime.withZoneSameInstant(ZoneId.of("UTC"))

                    // Create astronomy Time with UTC values
                    val astroTime = io.github.cosinekitty.astronomy.Time(
                        utcDateTime.year,
                        utcDateTime.monthValue,
                        utcDateTime.dayOfMonth,
                        utcDateTime.hour,
                        utcDateTime.minute,
                        utcDateTime.second.toDouble()
                    )

                    // Calculate natal chart using astronomy Time directly
                    val newChartData = calculatePlanetaryPositions(
                        astroTime = astroTime,
                        latitude = person.latitude,
                        longitude = person.longitude
                    )
                    android.util.Log.d("PERF", "⏱️ Planetary calculations took ${System.currentTimeMillis() - calcStartTime}ms")

                    // Save to cache for next time
                    val cacheWriteStart = System.currentTimeMillis()
                    saveCachedChartData(person, newChartData)
                    android.util.Log.d("PERF", "⏱️ Cache write took ${System.currentTimeMillis() - cacheWriteStart}ms")

                    newChartData
                }

                // Generate SVG (always regenerate SVG as it's fast)
                val svgStartTime = System.currentTimeMillis()
                val chartSvg = generateNatalChartSVG(chartData, width = 800, height = 800)
                android.util.Log.d("PERF", "⏱️ SVG generation took ${System.currentTimeMillis() - svgStartTime}ms")

                _chartUiState.value = ChartUiState.Success(chartData, chartSvg)
                android.util.Log.d("PERF", "⏱️ TOTAL chart calculation took ${System.currentTimeMillis() - startTime}ms")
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
            } catch (e: Exception) {
                // Silently fail - transit preferences are not critical
            }
        }
    }

    /**
     * Get cached SVG or null if not cached
     */
    fun getCachedSvg(cacheKey: String): String? {
        val cached = svgCache[cacheKey]
        android.util.Log.d("PERF", "📦 SVG cache ${if (cached != null) "HIT" else "MISS"} for key: ${cacheKey.take(50)}...")
        return cached
    }

    /**
     * Cache an SVG for future use
     */
    fun cacheSvg(cacheKey: String, svg: String) {
        svgCache[cacheKey] = svg
        android.util.Log.d("PERF", "💾 SVG cached (${svgCache.size} total) for key: ${cacheKey.take(50)}...")
    }
}
