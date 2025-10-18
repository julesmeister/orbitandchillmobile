package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.ui.components.qualities.*

/**
 * Main qualities table component
 * Displays planetary qualities, angular points, and house cusps
 */
@Composable
fun QualitiesTable(chartData: NatalChartData) {
    var selectedQuality by remember { mutableStateOf<Pair<PlanetPosition, DignityType?>?>(null) }
    var selectedHouse by remember { mutableStateOf<HousePosition?>(null) }
    var selectedAnglePoint by remember { mutableStateOf<PlanetPosition?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Define planet order with Ascendant after Moon
    val planetOrder = listOf("Sun", "Moon", "Ascendant", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

    // Create Ascendant as a PlanetPosition
    val ascendantSign = getZodiacSign(chartData.ascendant)
    val ascendantHouse = chartData.houses.indexOfFirst { house ->
        val nextHouseCusp = chartData.houses.getOrNull((chartData.houses.indexOf(house) + 1) % 12)?.cusp ?: (house.cusp + 30) % 360
        chartData.ascendant >= house.cusp && (if (nextHouseCusp > house.cusp) chartData.ascendant < nextHouseCusp else true)
    } + 1

    val ascendantPlanet = PlanetPosition(
        name = "Ascendant",
        longitude = chartData.ascendant,
        sign = ascendantSign,
        house = if (ascendantHouse > 0) ascendantHouse else 1,
        retrograde = false
    )

    // Insert Ascendant after Moon in the planets list
    val planetsWithAscendant = buildList {
        val sunIndex = chartData.planets.indexOfFirst { it.name.equals("Sun", ignoreCase = true) }
        val moonIndex = chartData.planets.indexOfFirst { it.name.equals("Moon", ignoreCase = true) }

        if (sunIndex >= 0) add(chartData.planets[sunIndex])
        if (moonIndex >= 0) add(chartData.planets[moonIndex])
        add(ascendantPlanet) // Add Ascendant after Moon

        // Add remaining planets in order
        chartData.planets.filter { planet ->
            !planet.name.equals("Sun", ignoreCase = true) &&
            !planet.name.equals("Moon", ignoreCase = true)
        }.sortedBy { planet ->
            planetOrder.indexOf(planet.name.replaceFirstChar { it.uppercase() }).takeIf { it >= 0 } ?: Int.MAX_VALUE
        }.forEach { add(it) }
    }

    // Create angular points (IC, MC, DC)
    val ic = (chartData.ascendant + 270) % 360  // IC = ASC + 270° (opposite of MC)
    val dc = (chartData.ascendant + 180) % 360  // DC = ASC + 180°
    val mc = chartData.midheaven

    val angularPoints = listOf(
        PlanetPosition(
            name = "IC",
            longitude = ic,
            sign = getZodiacSign(ic),
            house = 4,
            retrograde = false
        ),
        PlanetPosition(
            name = "MC",
            longitude = mc,
            sign = getZodiacSign(mc),
            house = 10,
            retrograde = false
        ),
        PlanetPosition(
            name = "DC",
            longitude = dc,
            sign = getZodiacSign(dc),
            house = 7,
            retrograde = false
        )
    )

    val allPlanets = planetsWithAscendant
    val allHouses = chartData.houses

    // Simulate loading delay to allow UI to render smoothly
    LaunchedEffect(chartData) {
        isLoading = true
        kotlinx.coroutines.delay(100) // Small delay to show loading indicator
        isLoading = false
    }

    if (isLoading) {
        // Loading state with centered circular progress indicator
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(48.dp),
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = 4.dp
            )
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Planetary Qualities",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            if (allPlanets.isEmpty()) {
                Text(
                    text = "No planetary data found",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            } else {
                allPlanets.forEach { planet ->
                    QualityRow(
                        planet = planet,
                        houses = allHouses,  // Pass houses data for rulership detection
                        onClick = { planetPos, dignity ->
                            selectedQuality = Pair(planetPos, dignity)
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // Angular Points section
            if (angularPoints.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Angular Points",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                angularPoints.forEach { point ->
                    AnglePointRow(
                        point = point,
                        onClick = { selectedAnglePoint = it }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // Add divider between angular points and houses
            if (allPlanets.isNotEmpty() && allHouses.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "House Cusps",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            // Show houses
            if (allHouses.isNotEmpty()) {
                allHouses.forEach { house ->
                    HouseQualityRow(
                        house = house,
                        onClick = { selectedHouse = it }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }

    // Show dialog when a quality is selected
    selectedQuality?.let { (planet, dignity) ->
        DignityInfoDialog(
            planet = planet,
            dignity = dignity,
            houses = allHouses,  // Pass houses for rulership info
            onDismiss = { selectedQuality = null }
        )
    }

    // Show dialog when a house is selected
    selectedHouse?.let { house ->
        HouseCuspInfoDialog(
            house = house,
            onDismiss = { selectedHouse = null }
        )
    }

    // Show dialog when an angular point is selected
    selectedAnglePoint?.let { point ->
        AnglePointInfoDialog(
            point = point,
            onDismiss = { selectedAnglePoint = null }
        )
    }
}