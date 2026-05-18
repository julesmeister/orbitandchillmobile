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
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.chartsystem.ChartSystemConverter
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

class ChartViewModel(application: Application) : AndroidViewModel(application) {
    private val _selectedPerson = MutableStateFlow<Person?>(null)
    val selectedPerson: StateFlow<Person?> = _selectedPerson

    private val _chartUiState = MutableStateFlow<ChartUiState>(ChartUiState.Empty)
    val chartUiState: StateFlow<ChartUiState> = _chartUiState

    // Current Day Chart Mode
    private val _isCurrentDayChartMode = MutableStateFlow(false)
    val isCurrentDayChartMode: StateFlow<Boolean> = _isCurrentDayChartMode

    // Chart System (PLACIDUS, DRACONIAN, VEDIC)
    private val _chartSystem = MutableStateFlow(ChartSystemType.PLACIDUS)
    val chartSystem: StateFlow<ChartSystemType> = _chartSystem

    // Tropical chart data (source of truth for conversions)
    private var _tropicalChartData: NatalChartData? = null

    private var _currentDayChartInfo: CurrentDayChartInfo? = null
    private var _previousPersonBeforeCurrentDay: Person? = null

    private val gson = Gson()
    private val personDao = AppDatabase.getDatabase(application).personDao()

    init {
        // Load saved chart system and last selected person on initialization
        loadChartSystem()
        loadLastSelectedPersonOrDefaultToCurrentDay()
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
     * If no person exists, default to showing current day chart
     */
    private fun loadLastSelectedPersonOrDefaultToCurrentDay() {
        viewModelScope.launch {
            try {
                val lastPersonId = UserPreferences.getLastSelectedPersonId(getApplication())
                if (lastPersonId != null) {
                    // Fetch person from database
                    val person = personDao.getPersonById(lastPersonId)
                    if (person != null) {
                        _selectedPerson.value = person
                        calculateChart(person)
                        return@launch
                    }
                }
                // No person found - show current day chart by default
                _isCurrentDayChartMode.value = true
                calculateCurrentDayChart()
            } catch (e: Exception) {
                // If loading fails, show current day chart
                _isCurrentDayChartMode.value = true
                calculateCurrentDayChart()
            }
        }
    }

    /**
     * Load the saved chart system from SharedPreferences
     */
    private fun loadChartSystem() {
        try {
            val savedSystem = UserPreferences.getChartSystem(getApplication())
            _chartSystem.value = savedSystem
        } catch (e: Exception) {
            // If loading fails, use default (PLACIDUS)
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
            _chartUiState.value = ChartUiState.Loading
            calculateChartInternal(
                person = person,
                forceRecalculate = forceRecalculate,
                loadCachedChartData = { p -> loadCachedChartData(p) },
                saveCachedChartData = { p, data -> saveCachedChartData(p, data) }
            ).onSuccess { tropicalData ->
                // Store tropical data as source of truth
                _tropicalChartData = tropicalData
                // Convert to current chart system
                val convertedData = ChartSystemConverter.convert(tropicalData, _chartSystem.value)
                _chartUiState.value = ChartUiState.Success(convertedData)
            }.onFailure { e ->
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
            calculateChartWithDateTimeInternal(
                person = person,
                overrideDateTime = overrideDateTime
            ).onSuccess { tropicalData ->
                // Store tropical data as source of truth
                _tropicalChartData = tropicalData
                // Convert to current chart system
                val convertedData = ChartSystemConverter.convert(tropicalData, _chartSystem.value)
                _chartUiState.value = ChartUiState.Success(convertedData)
            }.onFailure {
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
            exportChartToPdfInternal(
                context = context,
                person = person,
                chartData = chartData,
                headerBitmap = headerBitmap,
                chartBitmap = chartBitmap,
                qualitiesBitmap = qualitiesBitmap,
                housesBitmap = housesBitmap,
                aspectsBitmaps = aspectsBitmaps,
                matrixBitmap = matrixBitmap
            ).onSuccess { pdfPath ->
                onSuccess(pdfPath)
            }.onFailure { e ->
                onError(e.message ?: "Failed to export PDF")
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
            _chartUiState.value = ChartUiState.Loading
            calculateCurrentDayChartInternal().onSuccess { info ->
                _currentDayChartInfo = info
                // Store tropical data as source of truth
                _tropicalChartData = info.chartData
                // Convert to current chart system
                val convertedData = ChartSystemConverter.convert(info.chartData, _chartSystem.value)
                _chartUiState.value = ChartUiState.Success(convertedData)
            }.onFailure { e ->
                _chartUiState.value = ChartUiState.Error(e.message ?: "Failed to calculate current day chart")
            }
        }
    }

    /**
     * Get the current day chart info
     */
    fun getCurrentDayChartInfo(): CurrentDayChartInfo? = _currentDayChartInfo

    /**
     * Change the chart system (PLACIDUS, DRACONIAN, VEDIC)
     * Converts the stored tropical chart data to the target system.
     * No recalculation needed — conversion is instant.
     */
    fun setChartSystem(system: ChartSystemType) {
        _chartSystem.value = system
        UserPreferences.saveChartSystem(getApplication(), system)
        val tropicalData = _tropicalChartData ?: return
        val convertedData = ChartSystemConverter.convert(tropicalData, system)
        if (_chartUiState.value is ChartUiState.Success) {
            _chartUiState.value = ChartUiState.Success(convertedData)
        }
    }
}
