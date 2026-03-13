package com.julesmeister.orbitandchill.ui.screens.synastry.composite

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CompositeChartService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.ui.components.qualities.getZodiacSign
import com.julesmeister.orbitandchill.ui.components.qualities.QualityRow
import com.julesmeister.orbitandchill.ui.components.qualities.AnglePointRow
import com.julesmeister.orbitandchill.ui.components.qualities.HouseQualityRow
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Composite Qualities View - displays planetary qualities for composite chart
 * Tailored specifically for composite astrology (the relationship as an entity)
 */
@Composable
fun CompositeQualitiesView(
    compositeChart: CompositeChartService.CompositeChartData,
    person1Name: String,
    person2Name: String
) {
    var selectedPlanet by remember { mutableStateOf<PlanetPosition?>(null) }
    var selectedHouse by remember { mutableStateOf<HousePosition?>(null) }
    var selectedAnglePoint by remember { mutableStateOf<PlanetPosition?>(null) }

    // Define planet order with Ascendant after Moon
    val planetOrder = listOf("Sun", "Moon", "Ascendant", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

    // Create Composite Ascendant as a PlanetPosition
    val ascendantSign = getZodiacSign(compositeChart.compositeAscendant)
    val ascendantHouse = compositeChart.compositeHouses.indexOfFirst { house ->
        val nextHouseCusp = compositeChart.compositeHouses.getOrNull((compositeChart.compositeHouses.indexOf(house) + 1) % 12)?.cusp ?: (house.cusp + 30) % 360
        compositeChart.compositeAscendant >= house.cusp && (if (nextHouseCusp > house.cusp) compositeChart.compositeAscendant < nextHouseCusp else true)
    } + 1

    val ascendantPlanet = PlanetPosition(
        name = "Ascendant",
        longitude = compositeChart.compositeAscendant,
        sign = ascendantSign,
        house = if (ascendantHouse > 0) ascendantHouse else 1,
        retrograde = false
    )

    // Helper function to calculate which house a planet falls into
    fun calculateHouseForPlanet(longitude: Double, houses: List<HousePosition>): Int {
        if (houses.isEmpty()) return 1

        // Normalize longitude to 0-360
        val normalizedLongitude = longitude % 360

        // Find which house this planet falls into
        for (i in houses.indices) {
            val currentHouse = houses[i]
            val nextHouse = houses.getOrNull((i + 1) % 12)

            val currentCusp = currentHouse.cusp
            val nextCusp = nextHouse?.cusp ?: (currentCusp + 360) % 360

            // Handle wrap-around at 0/360 degrees
            val isInHouse = if (nextCusp > currentCusp) {
                normalizedLongitude >= currentCusp && normalizedLongitude < nextCusp
            } else {
                normalizedLongitude >= currentCusp || normalizedLongitude < nextCusp
            }

            if (isInHouse) {
                return currentHouse.number
            }
        }

        return 1 // Default to 1st house if not found
    }

    // Insert Ascendant after Moon in the planets list with correct house assignments
    val planetsWithAscendant = buildList {
        val sunIndex = compositeChart.compositePlanets.indexOfFirst { it.name.equals("Sun", ignoreCase = true) }
        val moonIndex = compositeChart.compositePlanets.indexOfFirst { it.name.equals("Moon", ignoreCase = true) }

        // Add Sun with correct house
        if (sunIndex >= 0) {
            val sun = compositeChart.compositePlanets[sunIndex]
            add(sun.copy(house = calculateHouseForPlanet(sun.longitude, compositeChart.compositeHouses)))
        }

        // Add Moon with correct house
        if (moonIndex >= 0) {
            val moon = compositeChart.compositePlanets[moonIndex]
            add(moon.copy(house = calculateHouseForPlanet(moon.longitude, compositeChart.compositeHouses)))
        }

        add(ascendantPlanet) // Add Ascendant after Moon

        // Add remaining planets in order with correct house assignments
        compositeChart.compositePlanets.filter { planet ->
            !planet.name.equals("Sun", ignoreCase = true) &&
            !planet.name.equals("Moon", ignoreCase = true)
        }.sortedBy { planet ->
            planetOrder.indexOf(planet.name.capitalizedFirst()).takeIf { it >= 0 } ?: Int.MAX_VALUE
        }.forEach { planet ->
            add(planet.copy(house = calculateHouseForPlanet(planet.longitude, compositeChart.compositeHouses)))
        }
    }

    // Create angular points (IC, MC, DC)
    val ic = (compositeChart.compositeAscendant + 270) % 360
    val dc = (compositeChart.compositeAscendant + 180) % 360
    val mc = compositeChart.compositeMidheaven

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

    // Calculate isTablet
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Header explaining composite qualities
        Text(
            text = "Composite Chart Qualities",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "These placements describe the relationship itself as a living entity",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Planetary Qualities Section
        Text(
            text = "Planetary Qualities",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        if (planetsWithAscendant.isEmpty()) {
            Text(
                text = "No planetary data found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            planetsWithAscendant.forEach { planet ->
                QualityRow(
                    planet = planet,
                    houses = compositeChart.compositeHouses,
                    isTablet = isTablet,
                    onClick = { _, _ -> selectedPlanet = planet }
                )
            }
        }

        // Angular Points Section
        if (angularPoints.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Angular Points",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            angularPoints.forEach { point ->
                AnglePointRow(
                    point = point,
                    onClick = { selectedAnglePoint = point }
                )
            }
        }

        // House Cusps Section
        if (compositeChart.compositeHouses.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "House Cusps",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            compositeChart.compositeHouses.forEach { house ->
                HouseQualityRow(
                    house = house,
                    onClick = { selectedHouse = house }
                )
            }
        }
    }

    // Dialogs for composite-specific interpretations
    selectedPlanet?.let { planet ->
        CompositePlanetQualityDialog(
            planet = planet,
            person1Name = person1Name,
            person2Name = person2Name,
            houses = compositeChart.compositeHouses,
            onDismiss = { selectedPlanet = null }
        )
    }

    selectedHouse?.let { house ->
        CompositeHouseCuspDialog(
            house = house,
            person1Name = person1Name,
            person2Name = person2Name,
            onDismiss = { selectedHouse = null }
        )
    }

    selectedAnglePoint?.let { point ->
        CompositeAnglePointDialog(
            point = point,
            person1Name = person1Name,
            person2Name = person2Name,
            onDismiss = { selectedAnglePoint = null }
        )
    }
}
