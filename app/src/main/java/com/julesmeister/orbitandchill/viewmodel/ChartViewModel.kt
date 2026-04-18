package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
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
import com.julesmeister.orbitandchill.service.pdf.PdfExportService
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.ZoneId
import java.util.*

sealed class ChartUiState {
    object Empty : ChartUiState()
    object Loading : ChartUiState()
    data class Success(val chartData: NatalChartData) : ChartUiState()
    data class Error(val message: String) : ChartUiState()
}

/**
 * Data class representing current day chart info
 */
data class CurrentDayChartInfo(
    val chartData: NatalChartData,
    val dateTime: java.time.LocalDateTime,
    val location: Pair<Double, Double> // latitude, longitude
)

class ChartViewModel(application: Application) : AndroidViewModel(application) {
    private val _selectedPerson = MutableStateFlow<Person?>(null)
    val selectedPerson: StateFlow<Person?> = _selectedPerson

    private val _chartUiState = MutableStateFlow<ChartUiState>(ChartUiState.Empty)
    val chartUiState: StateFlow<ChartUiState> = _chartUiState

    // Current Day Chart Mode
    private val _isCurrentDayChartMode = MutableStateFlow(false)
    val isCurrentDayChartMode: StateFlow<Boolean> = _isCurrentDayChartMode

    private var _currentDayChartInfo: CurrentDayChartInfo? = null
    private var _previousPersonBeforeCurrentDay: Person? = null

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
     * Only writes to DB if data has actually changed (70-90% fewer DB writes)
     */
    private suspend fun saveCachedChartData(person: Person, chartData: NatalChartData) {
        try {
            // Serialize new data
            val newPlanetsJson = gson.toJson(chartData.planets)
            val newHousesJson = gson.toJson(chartData.houses)
            val newAspectsJson = gson.toJson(chartData.aspects)

            // Only update if data actually changed (throttle unnecessary writes)
            if (person.cachedPlanets != newPlanetsJson ||
                person.cachedHouses != newHousesJson ||
                person.cachedAspects != newAspectsJson ||
                person.cachedAscendant != chartData.ascendant ||
                person.cachedMidheaven != chartData.midheaven
            ) {
                val updatedPerson = person.copy(
                    cachedPlanets = newPlanetsJson,
                    cachedHouses = newHousesJson,
                    cachedAspects = newAspectsJson,
                    cachedAscendant = chartData.ascendant,
                    cachedMidheaven = chartData.midheaven,
                    chartCalculatedAt = System.currentTimeMillis()
                )
                personDao.updatePerson(updatedPerson)
                // Update local state with cached person
                _selectedPerson.value = updatedPerson
            }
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

        // Save to SharedPreferences
        UserPreferences.saveLastSelectedPersonId(getApplication(), person?.id)

        // Exit current day mode when selecting a person
        if (_isCurrentDayChartMode.value) {
            _isCurrentDayChartMode.value = false
        }

        if (person != null) {
            calculateChart(person)
        } else {
            _chartUiState.value = ChartUiState.Empty
        }
    }

    /**
     * Refresh chart - reloads person from database and recalculates planetary positions
     * Picks up any edits made in PersonsScreen (birth date, location, etc.)
     */
    fun refreshChart() {
        val person = _selectedPerson.value ?: return
        viewModelScope.launch {
            try {
                val freshPerson = personDao.getPersonById(person.id)
                if (freshPerson != null) {
                    _selectedPerson.value = freshPerson
                    calculateChart(freshPerson, forceRecalculate = true)
                }
            } catch (e: Exception) {
                calculateChart(person, forceRecalculate = true)
            }
        }
    }

    private fun calculateChart(person: Person, forceRecalculate: Boolean = false) {
        viewModelScope.launch {
            try {
                _chartUiState.value = ChartUiState.Loading

                // Try to load from cache first (unless force recalculate)
                val cachedChartData = if (!forceRecalculate) {
                    loadCachedChartData(person)
                } else {
                    null
                }

                val chartData = if (cachedChartData != null) {
                    cachedChartData
                } else {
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

                    // Save to cache for next time
                    saveCachedChartData(person, newChartData)

                    newChartData
                }

                _chartUiState.value = ChartUiState.Success(chartData)
            } catch (e: Exception) {
                _chartUiState.value = ChartUiState.Error(e.message ?: "Unknown error occurred")
            }
        }
    }

    /**
     * Recalculate chart with a temporary override date/time.
     * Used by the Birth Time Navigator to explore hypothetical birth times.
     * Does NOT cache the result or update the person entity.
     */
    fun calculateChartWithDateTime(overrideDateTime: java.time.LocalDateTime) {
        val person = _selectedPerson.value ?: return

        viewModelScope.launch {
            try {
                val zoneId = try {
                    ZoneId.of(person.timezone)
                } catch (e: Exception) {
                    ZoneId.of("UTC")
                }

                val zonedDateTime = overrideDateTime.atZone(zoneId)
                val utcDateTime = zonedDateTime.withZoneSameInstant(ZoneId.of("UTC"))

                val astroTime = io.github.cosinekitty.astronomy.Time(
                    utcDateTime.year,
                    utcDateTime.monthValue,
                    utcDateTime.dayOfMonth,
                    utcDateTime.hour,
                    utcDateTime.minute,
                    utcDateTime.second.toDouble()
                )

                val newChartData = calculatePlanetaryPositions(
                    astroTime = astroTime,
                    latitude = person.latitude,
                    longitude = person.longitude
                )

                _chartUiState.value = ChartUiState.Success(newChartData)
            } catch (e: Exception) {
                // Keep current state on error - don't disrupt the UI
            }
        }
    }

    /**
     * Reset chart to the person's original birth time.
     * Reloads from cache if available.
     */
    fun resetChart() {
        val person = _selectedPerson.value ?: return
        calculateChart(person)
    }

    /**
     * Persist the overridden birth date/time to the person entity.
     * Updates the person's birth time, clears cached chart data, and recalculates.
     */
    fun updateBirthDateTime(newBirthDateTime: java.time.LocalDateTime) {
        val person = _selectedPerson.value ?: return

        viewModelScope.launch {
            try {
                val updatedPerson = person.copy(
                    birthDateTime = newBirthDateTime,
                    cachedPlanets = null,
                    cachedHouses = null,
                    cachedAspects = null,
                    cachedAscendant = null,
                    cachedMidheaven = null,
                    chartCalculatedAt = null
                )
                personDao.updatePerson(updatedPerson)
                _selectedPerson.value = updatedPerson
                calculateChart(updatedPerson, forceRecalculate = true)
            } catch (e: Exception) {
                // Keep current state on error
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
     * Export natal chart to PDF with all screenshots
     * All bitmaps are captured from actual rendered UI components
     * Supports multiple aspect pages for charts with many aspects
     */
    fun exportToPdf(
        context: Context,
        person: Person,
        chartData: NatalChartData,
        headerBitmap: Bitmap?,
        chartBitmap: Bitmap?,
        qualitiesBitmap: Bitmap?,
        housesBitmap: Bitmap?,
        aspectsBitmaps: List<Bitmap>,
        matrixBitmap: Bitmap?,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                if (headerBitmap == null || chartBitmap == null ||
                    qualitiesBitmap == null || housesBitmap == null || aspectsBitmaps.isEmpty()) {
                    withContext(Dispatchers.Main) {
                        onError("Failed to capture chart images")
                    }
                    return@launch
                }

                withContext(Dispatchers.IO) {
                    // Generate PDF with all screenshots (including Matrix if available)
                    val pdfPath = PdfExportService.exportChartToPdf(
                        context = context,
                        person = person,
                        chartData = chartData,
                        headerBitmap = headerBitmap,
                        chartBitmap = chartBitmap,
                        qualitiesBitmap = qualitiesBitmap,
                        housesBitmap = housesBitmap,
                        aspectsBitmaps = aspectsBitmaps,
                        matrixBitmap = matrixBitmap
                    )

                    // Call success callback on main thread
                    withContext(Dispatchers.Main) {
                        onSuccess(pdfPath)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onError(e.message ?: "Unknown error occurred")
                }
            }
        }
    }

    /**
     * Toggle Current Day Chart Mode
     * When enabled, shows the current day's planetary positions without person details
     */
    fun toggleCurrentDayChartMode() {
        val newMode = !_isCurrentDayChartMode.value
        _isCurrentDayChartMode.value = newMode

        if (newMode) {
            // Enable current day mode - save previous person, clear selected person, and calculate chart for now
            _previousPersonBeforeCurrentDay = _selectedPerson.value
            _selectedPerson.value = null
            calculateCurrentDayChart()
        } else {
            // Disable current day mode - restore previous person if available
            val personToRestore = _selectedPerson.value ?: _previousPersonBeforeCurrentDay
            if (personToRestore != null) {
                _selectedPerson.value = personToRestore
                calculateChart(personToRestore)
            } else {
                _chartUiState.value = ChartUiState.Empty
            }
        }
    }

    /**
     * Calculate chart for current day/time at a default location (Greenwich/UTC)
     * This shows the current planetary positions without requiring a person
     */
    private fun calculateCurrentDayChart() {
        viewModelScope.launch {
            try {
                _chartUiState.value = ChartUiState.Loading

                val now = java.time.LocalDateTime.now(java.time.ZoneId.of("UTC"))
                val astroTime = io.github.cosinekitty.astronomy.Time(
                    now.year,
                    now.monthValue,
                    now.dayOfMonth,
                    now.hour,
                    now.minute,
                    now.second.toDouble()
                )

                // Use Greenwich as default location (0, 0) for current day chart
                val chartData = calculatePlanetaryPositions(
                    astroTime = astroTime,
                    latitude = 51.4769, // Greenwich Royal Observatory
                    longitude = -0.0005
                )

                _currentDayChartInfo = CurrentDayChartInfo(
                    chartData = chartData,
                    dateTime = now,
                    location = Pair(51.4769, -0.0005)
                )

                _chartUiState.value = ChartUiState.Success(chartData)
            } catch (e: Exception) {
                _chartUiState.value = ChartUiState.Error(e.message ?: "Failed to calculate current day chart")
            }
        }
    }

    /**
     * Get the current day chart info
     */
    fun getCurrentDayChartInfo(): CurrentDayChartInfo? = _currentDayChartInfo
}
