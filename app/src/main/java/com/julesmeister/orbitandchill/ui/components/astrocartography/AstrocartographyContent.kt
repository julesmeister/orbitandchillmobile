package com.julesmeister.orbitandchill.ui.components.astrocartography

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.AstrocartographyService
import com.julesmeister.orbitandchill.service.astrocartography.ParanCalculator
import com.julesmeister.orbitandchill.ui.components.astrocartography.analysis.LocationAnalysisSheet
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.BirthLocationCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.FilterSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.interpretations.InterpretationsSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.legend.LegendSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.map.Globe3DMapCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.search.CitySearch
import com.julesmeister.orbitandchill.ui.components.astrocartography.search.QuickCityChips

/**
 * Astrocartography Content - World map with planetary lines for relocation astrology
 * Now with interactive tap-to-analyze feature
 */
@Composable
fun AstrocartographyContent(
    chartData: NatalChartData,
    birthLat: Double,
    birthLng: Double,
    birthPlace: String? = null,
    birthDateTime: java.time.LocalDateTime? = null
) {
    val scrollState = rememberScrollState()
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    // Calculate astrocartography data with parans
    val astroData = remember(chartData, birthLat, birthLng, birthDateTime) {
        val baseData = AstrocartographyService.calculateAstrocartography(
            chartData, birthLat, birthLng, birthDateTime
        )
        val parans = ParanCalculator.calculateParans(baseData.planets)
        AstrocartographyResultExtended(
            birthLatitude = baseData.birthLatitude,
            birthLongitude = baseData.birthLongitude,
            planets = baseData.planets,
            parans = parans
        )
    }

    // State for filters
    var selectedPlanets by remember { mutableStateOf(setOf("Sun", "Moon", "Venus", "Mars", "Jupiter", "Saturn")) }
    var selectedLineTypes by remember { mutableStateOf(setOf(AstroLineType.MC, AstroLineType.AC)) }
    var showInterpretations by remember { mutableStateOf(true) }
    // State for location analysis dialog
    var clickedLocation by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var searchedCity by remember { mutableStateOf<WorldCity?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Text(
            text = "Astrocartography",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Planetary lines show where specific energies are strongest. " +
                   "MC = Career/Public, IC = Home/Private, AC = Self/Identity, DC = Relationships.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Parans count indicator
        if (astroData.parans.isNotEmpty()) {
            ParansIndicator(astroData.parans.size)
        }

        // City Search
        CitySearch(
            onCitySelected = { city ->
                searchedCity = city
                clickedLocation = Pair(city.latitude, city.longitude)
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Quick city chips
        QuickCityChips(
            onCitySelected = { city ->
                searchedCity = city
                clickedLocation = Pair(city.latitude, city.longitude)
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Birth location indicator with analyze button
        BirthLocationCard(
            lat = birthLat,
            lng = birthLng,
            birthPlace = birthPlace,
            onAnalyzeClick = {
                clickedLocation = Pair(birthLat, birthLng)
            }
        )

        // Filters
        FilterSection(
            selectedPlanets = selectedPlanets,
            onPlanetToggle = { planet ->
                selectedPlanets = if (planet in selectedPlanets) {
                    selectedPlanets - planet
                } else {
                    selectedPlanets + planet
                }
            },
            selectedLineTypes = selectedLineTypes,
            onLineTypeToggle = { type ->
                selectedLineTypes = if (type in selectedLineTypes) {
                    selectedLineTypes - type
                } else {
                    selectedLineTypes + type
                }
            }
        )

        // 3D Globe Map with planetary lines
        Globe3DMapCard(
            astroData = astroData,
            selectedPlanets = selectedPlanets,
            selectedLineTypes = selectedLineTypes,
            onMapTap = { lat, lng ->
                clickedLocation = Pair(lat, lng)
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Legend
        LegendSection(astroData.planets, selectedPlanets)

        // Interpretations toggle and section
        InterpretationsToggle(
            showInterpretations = showInterpretations,
            onToggle = { showInterpretations = !showInterpretations }
        )

        if (showInterpretations) {
            InterpretationsSection(
                astroData = astroData,
                selectedPlanets = selectedPlanets,
                selectedLineTypes = selectedLineTypes,
                isTablet = isTablet
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }

    // Location Analysis Bottom Sheet
    if (clickedLocation != null) {
        LocationAnalysisSheet(
            location = clickedLocation,
            astroData = astroData,
            onDismiss = { clickedLocation = null }
        )
    }
}

@Composable
private fun ParansIndicator(count: Int) {
    androidx.compose.material3.Card(
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
        ) {
            androidx.compose.material3.Text(
                text = "Found $count planetary crossing${if (count == 1) "" else "s"} (Parans)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@Composable
private fun InterpretationsToggle(
    showInterpretations: Boolean,
    onToggle: () -> Unit
) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .padding(vertical = 8.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        androidx.compose.material3.Text(
            text = "Line Interpretations",
            style = MaterialTheme.typography.titleMedium
        )
        androidx.compose.material3.Icon(
            imageVector = if (showInterpretations) {
                androidx.compose.material.icons.Icons.Default.KeyboardArrowUp
            } else {
                androidx.compose.material.icons.Icons.Default.KeyboardArrowDown
            },
            contentDescription = if (showInterpretations) "Hide" else "Show"
        )
    }
}
