package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
 * NOW WITH: Tab navigation between Traditional View and Life Guidance View
 *
 * CONFIGURATION: Set enableLifeGuidance = true to show Life Guidance tab
 */
@Composable
fun QualitiesTable(chartData: NatalChartData) {
    // Configuration flag: Set to true to enable Life Guidance tab (line 29)
    val enableLifeGuidance = false

    val recomposeStart = System.currentTimeMillis()
    android.util.Log.d("PERF_COMPOSE", "🔄 QualitiesTable START - ${chartData.planets.size} planets")

    var selectedQuality by remember { mutableStateOf<Pair<PlanetPosition, DignityType?>?>(null) }
    var selectedHouse by remember { mutableStateOf<HousePosition?>(null) }
    var selectedAnglePoint by remember { mutableStateOf<PlanetPosition?>(null) }
    // Tab state: 0 = Traditional View, 1 = Life Guidance View
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = if (enableLifeGuidance) listOf("Traditional", "Life Guidance") else listOf("Traditional")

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

    // Data is already loaded by ChartViewModel, no artificial delay needed
    // Show loading only during actual data computation
    val isLoading = false

    if (isLoading) {
        // Loading state with centered circular progress indicator
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                WavyCircularProgressIndicator(
                    modifier = Modifier.size(48.dp),
                    strokeWidth = 4.dp,
                    progressColor = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                )
                Text(
                    text = "Loading qualities...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Split button style tabs (only show if Life Guidance is enabled)
            if (enableLifeGuidance) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .height(48.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    tabs.forEachIndexed { index, title ->
                        Surface(
                            onClick = { selectedTab = index },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(
                                topStart = if (index == 0) 16.dp else 4.dp,
                                bottomStart = if (index == 0) 16.dp else 4.dp,
                                topEnd = if (index == tabs.size - 1) 16.dp else 4.dp,
                                bottomEnd = if (index == tabs.size - 1) 16.dp else 4.dp
                            ),
                            color = if (selectedTab == index)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surfaceContainerHigh
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedTab == index)
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    else
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Content based on selected tab (only show TraditionalQualitiesView if Life Guidance disabled)
            android.util.Log.d("PERF_COMPOSE", "⏱️ QualitiesTable recomposition took ${System.currentTimeMillis() - recomposeStart}ms")
            if (enableLifeGuidance) {
                when (selectedTab) {
                    0 -> TraditionalQualitiesView(
                        allPlanets = allPlanets,
                        allHouses = allHouses,
                        angularPoints = angularPoints,
                        onPlanetClick = { planet, dignity -> selectedQuality = Pair(planet, dignity) },
                        onHouseClick = { selectedHouse = it },
                        onAnglePointClick = { selectedAnglePoint = it }
                    )
                    1 -> LifeGuidanceView(
                        planets = allPlanets
                    )
                }
            } else {
                // Life Guidance disabled - only show Traditional view
                TraditionalQualitiesView(
                    allPlanets = allPlanets,
                    allHouses = allHouses,
                    angularPoints = angularPoints,
                    onPlanetClick = { planet, dignity -> selectedQuality = Pair(planet, dignity) },
                    onHouseClick = { selectedHouse = it },
                    onAnglePointClick = { selectedAnglePoint = it }
                )
            }
        }
    }

    // Dialogs remain outside
    selectedQuality?.let { (planet, dignity) ->
        DignityInfoDialog(
            planet = planet,
            dignity = dignity,
            houses = allHouses,
            onDismiss = { selectedQuality = null }
        )
    }

    selectedHouse?.let { house ->
        HouseCuspInfoDialog(
            house = house,
            onDismiss = { selectedHouse = null }
        )
    }

    selectedAnglePoint?.let { point ->
        AnglePointInfoDialog(
            point = point,
            onDismiss = { selectedAnglePoint = null }
        )
    }
}

/**
 * Traditional Qualities View - Uses parent LazyColumn for scrolling
 */
@Composable
private fun TraditionalQualitiesView(
    allPlanets: List<PlanetPosition>,
    allHouses: List<HousePosition>,
    angularPoints: List<PlanetPosition>,
    onPlanetClick: (PlanetPosition, DignityType?) -> Unit,
    onHouseClick: (HousePosition) -> Unit,
    onAnglePointClick: (PlanetPosition) -> Unit
) {
    // Calculate isTablet ONCE for all rows
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Planetary Qualities Header
        Text(
            text = "Planetary Qualities",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        // Planetary Qualities List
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
                    houses = allHouses,
                    isTablet = isTablet,  // Pass down calculated value
                    onClick = onPlanetClick
                )
            }
        }

        // Angular Points Section
        if (angularPoints.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Angular Points",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            angularPoints.forEach { point ->
                AnglePointRow(
                    point = point,
                    onClick = onAnglePointClick
                )
            }
        }

        // House Cusps Section
        if (allPlanets.isNotEmpty() && allHouses.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "House Cusps",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        if (allHouses.isNotEmpty()) {
            allHouses.forEach { house ->
                HouseQualityRow(
                    house = house,
                    onClick = onHouseClick
                )
            }
        }
    }
}
