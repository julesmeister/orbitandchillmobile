package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.CompatibilityService
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import com.julesmeister.orbitandchill.service.biwheel.generateSynastryChartSVG
import io.github.cosinekitty.astronomy.Time
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.ZoneId
import java.time.ZoneOffset

data class SynastryResult(
    val chart1: NatalChartData,
    val chart2: NatalChartData,
    val compatibility: CompatibilityService.CompatibilityScore,
    val chartSvg: String
)

sealed class SynastryUiState {
    data object Idle : SynastryUiState()
    data object Loading : SynastryUiState()
    data class Success(
        val chartSvg: String,
        val chart1: NatalChartData,
        val chart2: NatalChartData,
        val compatibility: CompatibilityService.CompatibilityScore
    ) : SynastryUiState()
    data class Error(val message: String) : SynastryUiState()
}

class SynastryViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("synastry_prefs", android.content.Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow<SynastryUiState>(SynastryUiState.Idle)
    val uiState: StateFlow<SynastryUiState> = _uiState

    private val _selectedPerson1Id = MutableStateFlow<String?>(null)
    val selectedPerson1Id: StateFlow<String?> = _selectedPerson1Id

    private val _selectedPerson2Id = MutableStateFlow<String?>(null)
    val selectedPerson2Id: StateFlow<String?> = _selectedPerson2Id

    init {
        // Restore saved selections
        _selectedPerson1Id.value = prefs.getString("person1_id", null)
        _selectedPerson2Id.value = prefs.getString("person2_id", null)
    }

    fun selectPerson1(personId: String?) {
        _selectedPerson1Id.value = personId
        prefs.edit().putString("person1_id", personId).apply()
    }

    fun selectPerson2(personId: String?) {
        _selectedPerson2Id.value = personId
        prefs.edit().putString("person2_id", personId).apply()
    }

    fun analyzeSynastry(person1: Person, person2: Person) {
        viewModelScope.launch {
            _uiState.value = SynastryUiState.Loading

            try {
                val result = withContext(Dispatchers.Default) {
                    // Convert person 1 birth time to UTC
                    val timezone1 = ZoneId.of(person1.timezone)
                    val utcDateTime1 = person1.birthDateTime.atZone(timezone1).withZoneSameInstant(ZoneOffset.UTC)
                    val astroTime1 = Time(
                        utcDateTime1.year,
                        utcDateTime1.monthValue,
                        utcDateTime1.dayOfMonth,
                        utcDateTime1.hour,
                        utcDateTime1.minute,
                        utcDateTime1.second.toDouble()
                    )

                    // Convert person 2 birth time to UTC
                    val timezone2 = ZoneId.of(person2.timezone)
                    val utcDateTime2 = person2.birthDateTime.atZone(timezone2).withZoneSameInstant(ZoneOffset.UTC)
                    val astroTime2 = Time(
                        utcDateTime2.year,
                        utcDateTime2.monthValue,
                        utcDateTime2.dayOfMonth,
                        utcDateTime2.hour,
                        utcDateTime2.minute,
                        utcDateTime2.second.toDouble()
                    )

                    // Calculate both charts
                    val chart1 = calculatePlanetaryPositions(
                        astroTime = astroTime1,
                        latitude = person1.latitude,
                        longitude = person1.longitude
                    )

                    val chart2 = calculatePlanetaryPositions(
                        astroTime = astroTime2,
                        latitude = person2.latitude,
                        longitude = person2.longitude
                    )

                    // Calculate compatibility
                    val compatibility = CompatibilityService.calculateCompatibility(chart1, chart2)

                    // Generate synastry bi-wheel chart
                    val chartSvg = generateSynastryChartSVG(
                        chart1 = chart1,
                        chart2 = chart2,
                        person1Name = person1.name,
                        person2Name = person2.name,
                        isDarkMode = false
                    )

                    SynastryResult(chart1, chart2, compatibility, chartSvg)
                }

                _uiState.value = SynastryUiState.Success(
                    chartSvg = result.chartSvg,
                    chart1 = result.chart1,
                    chart2 = result.chart2,
                    compatibility = result.compatibility
                )
            } catch (e: Exception) {
                _uiState.value = SynastryUiState.Error(
                    "Failed to calculate synastry: ${e.message}"
                )
            }
        }
    }

    fun reset() {
        _uiState.value = SynastryUiState.Idle
    }
}
