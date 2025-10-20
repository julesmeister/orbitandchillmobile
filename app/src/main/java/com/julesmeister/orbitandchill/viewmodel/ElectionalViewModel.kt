package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import com.julesmeister.orbitandchill.service.ElectionalAstrologyService
import io.github.cosinekitty.astronomy.Time
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZoneOffset

/**
 * ViewModel for Electional Astrology screen
 */
class ElectionalViewModel(application: Application) : AndroidViewModel(application) {
    private val personDao = AppDatabase.getDatabase(application).personDao()

    private val _uiState = MutableStateFlow<ElectionalUiState>(ElectionalUiState.PersonSelection)
    val uiState: StateFlow<ElectionalUiState> = _uiState.asStateFlow()

    private val _persons = MutableStateFlow<List<Person>>(emptyList())
    val persons: StateFlow<List<Person>> = _persons.asStateFlow()

    private val _selectedPerson = MutableStateFlow<Person?>(null)
    val selectedPerson: StateFlow<Person?> = _selectedPerson.asStateFlow()

    private val _selectedGoal = MutableStateFlow<ElectionGoalType?>(null)
    val selectedGoal: StateFlow<ElectionGoalType?> = _selectedGoal.asStateFlow()

    private val _selectedTimeRange = MutableStateFlow(TimeRange.ONE_WEEK)
    val selectedTimeRange: StateFlow<TimeRange> = _selectedTimeRange.asStateFlow()

    private val _calendarMonthOffset = MutableStateFlow(0)
    val calendarMonthOffset: StateFlow<Int> = _calendarMonthOffset.asStateFlow()

    init {
        loadPersons()
    }

    /**
     * Load all persons from database
     */
    private fun loadPersons() {
        viewModelScope.launch {
            personDao.getAllPersons().collect { personList ->
                _persons.value = personList
            }
        }
    }

    /**
     * Select a person for election analysis
     */
    fun selectPerson(person: Person) {
        _selectedPerson.value = person
        _uiState.value = ElectionalUiState.GoalSelection
    }

    /**
     * Select an electional goal
     */
    fun selectGoal(goal: ElectionGoalType) {
        _selectedGoal.value = goal
    }

    /**
     * Set time range preference
     */
    fun setTimeRange(timeRange: TimeRange) {
        _selectedTimeRange.value = timeRange
    }

    /**
     * Find optimal timing windows
     */
    fun findOptimalTiming() {
        val person = _selectedPerson.value ?: return
        val goal = _selectedGoal.value ?: return

        viewModelScope.launch {
            // Set loading state on main thread first
            _uiState.value = ElectionalUiState.Loading()

            try {
                // Run heavy calculations on background thread
                val windows = withContext(Dispatchers.IO) {
                    // Convert birth time to UTC for astronomy engine
                    val timezone = ZoneId.of(person.timezone)
                    val utcDateTime = person.birthDateTime.atZone(timezone)
                        .withZoneSameInstant(ZoneOffset.UTC)

                    val astroTime = Time(
                        utcDateTime.year,
                        utcDateTime.monthValue,
                        utcDateTime.dayOfMonth,
                        utcDateTime.hour,
                        utcDateTime.minute,
                        utcDateTime.second.toDouble()
                    )

                    // Calculate natal chart first
                    val natalChartData = calculatePlanetaryPositions(
                        astroTime,
                        person.latitude,
                        person.longitude
                    )

                    // Convert planet list to map (planet name -> position)
                    // Also add angles (MC, IC, ASC, DSC) for electional analysis
                    val natalChart = natalChartData.planets.associateBy { it.name }.toMutableMap()

                    // Add MC (Midheaven)
                    natalChart["MC"] = PlanetPosition(
                        name = "MC",
                        longitude = natalChartData.midheaven,
                        sign = getZodiacSign(natalChartData.midheaven),
                        house = 10,
                        retrograde = false,
                        isPlanet = false,
                        pointType = "angle"
                    )

                    // Add IC (Imum Coeli) - opposite of MC
                    val icLongitude = (natalChartData.midheaven + 180) % 360
                    natalChart["IC"] = PlanetPosition(
                        name = "IC",
                        longitude = icLongitude,
                        sign = getZodiacSign(icLongitude),
                        house = 4,
                        retrograde = false,
                        isPlanet = false,
                        pointType = "angle"
                    )

                    // Find election windows (heavy computation) with progress tracking
                    val preferences = ElectionPreferences(
                        goalType = goal,
                        timeRange = _selectedTimeRange.value
                    )

                    ElectionalAstrologyService.findElectionWindows(
                        person = person,
                        preferences = preferences,
                        natalChart = natalChart,
                        onProgress = { currentDate, totalDays, scannedDays ->
                            // Update loading state with progress on main thread
                            launch(Dispatchers.Main) {
                                _uiState.value = ElectionalUiState.Loading(
                                    currentDate = currentDate,
                                    totalDays = totalDays,
                                    scannedDays = scannedDays
                                )
                            }
                        }
                    )
                }

                // Update UI state on main thread
                _uiState.value = ElectionalUiState.ResultsReady(
                    windows = windows,
                    person = person,
                    goal = goal
                )
            } catch (e: Exception) {
                _uiState.value = ElectionalUiState.Error(
                    "Failed to find optimal timing: ${e.message}"
                )
            }
        }
    }

    /**
     * Generate calendar view for a specific month
     */
    fun generateCalendarView(monthOffset: Int = 0) {
        val person = _selectedPerson.value ?: return
        val goal = _selectedGoal.value ?: return

        viewModelScope.launch {
            try {
                // Run calculations on background thread
                val (dayRatings, targetMonth) = withContext(Dispatchers.IO) {
                    // Convert birth time to UTC for astronomy engine
                    val timezone = ZoneId.of(person.timezone)
                    val utcDateTime = person.birthDateTime.atZone(timezone)
                        .withZoneSameInstant(ZoneOffset.UTC)

                    val astroTime = Time(
                        utcDateTime.year,
                        utcDateTime.monthValue,
                        utcDateTime.dayOfMonth,
                        utcDateTime.hour,
                        utcDateTime.minute,
                        utcDateTime.second.toDouble()
                    )

                    // Calculate natal chart
                    val natalChartData = calculatePlanetaryPositions(
                        astroTime,
                        person.latitude,
                        person.longitude
                    )

                    // Convert planet list to map (planet name -> position)
                    // Also add angles (MC, IC, ASC, DSC) for electional analysis
                    val natalChart = natalChartData.planets.associateBy { it.name }.toMutableMap()

                    // Add MC (Midheaven)
                    natalChart["MC"] = PlanetPosition(
                        name = "MC",
                        longitude = natalChartData.midheaven,
                        sign = getZodiacSign(natalChartData.midheaven),
                        house = 10,
                        retrograde = false,
                        isPlanet = false,
                        pointType = "angle"
                    )

                    // Add IC (Imum Coeli) - opposite of MC
                    val icLongitude = (natalChartData.midheaven + 180) % 360
                    natalChart["IC"] = PlanetPosition(
                        name = "IC",
                        longitude = icLongitude,
                        sign = getZodiacSign(icLongitude),
                        house = 4,
                        retrograde = false,
                        isPlanet = false,
                        pointType = "angle"
                    )

                    // Get current month + offset
                    val targetMonth = LocalDate.now().plusMonths(monthOffset.toLong())
                    val startDate = targetMonth.withDayOfMonth(1)
                    val endDate = targetMonth.withDayOfMonth(targetMonth.lengthOfMonth())

                    // Analyze each day
                    val dayRatings = mutableListOf<DayRating>()
                    var currentDate = startDate
                    while (!currentDate.isAfter(endDate)) {
                        val rating = ElectionalAstrologyService.analyzeDayForGoal(
                            person = person,
                            date = currentDate,
                            goalType = goal,
                            natalChart = natalChart
                        )
                        dayRatings.add(rating)
                        currentDate = currentDate.plusDays(1)
                    }

                    Pair(dayRatings, targetMonth)
                }

                // Update UI state on main thread
                _uiState.value = ElectionalUiState.CalendarView(
                    month = targetMonth,
                    dayRatings = dayRatings,
                    person = person,
                    goal = goal
                )
                _calendarMonthOffset.value = monthOffset
            } catch (e: Exception) {
                _uiState.value = ElectionalUiState.Error(
                    "Failed to generate calendar: ${e.message}"
                )
            }
        }
    }

    /**
     * Navigate to next month in calendar
     */
    fun nextMonth() {
        generateCalendarView(_calendarMonthOffset.value + 1)
    }

    /**
     * Navigate to previous month in calendar
     */
    fun previousMonth() {
        val newOffset = _calendarMonthOffset.value - 1
        if (newOffset >= 0) {
            generateCalendarView(newOffset)
        }
    }

    /**
     * Reset to person selection
     */
    fun reset() {
        _selectedPerson.value = null
        _selectedGoal.value = null
        _selectedTimeRange.value = TimeRange.ONE_WEEK
        _calendarMonthOffset.value = 0
        _uiState.value = ElectionalUiState.PersonSelection
    }

    /**
     * Go back to goal selection
     */
    fun backToGoalSelection() {
        _uiState.value = ElectionalUiState.GoalSelection
    }

    /**
     * Helper function to get zodiac sign from longitude
     */
    private fun getZodiacSign(longitude: Double): String {
        val signs = listOf(
            "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
            "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
        )
        val index = (longitude / 30.0).toInt() % 12
        return signs[index]
    }
}

/**
 * UI state for electional astrology screen
 */
sealed class ElectionalUiState {
    object PersonSelection : ElectionalUiState()
    object GoalSelection : ElectionalUiState()

    data class Loading(
        val currentDate: LocalDate? = null,
        val totalDays: Int = 0,
        val scannedDays: Int = 0
    ) : ElectionalUiState()

    data class ResultsReady(
        val windows: List<ElectionWindow>,
        val person: Person,
        val goal: ElectionGoalType
    ) : ElectionalUiState()

    data class CalendarView(
        val month: LocalDate,
        val dayRatings: List<DayRating>,
        val person: Person,
        val goal: ElectionGoalType
    ) : ElectionalUiState()

    data class Error(val message: String) : ElectionalUiState()
}
