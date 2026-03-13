package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.ui.components.qualities.*

/**
 * Houses table component for PDF export
 * Displays angular points (IC, MC, DC) and house cusps only
 */
@Composable
fun HousesTable(chartData: NatalChartData) {
    var selectedHouse by remember { mutableStateOf<HousePosition?>(null) }
    var selectedAnglePoint by remember { mutableStateOf<PlanetPosition?>(null) }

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

    // Detect tablet mode for responsive sizing
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isTablet) 16.dp else 12.dp),
        verticalArrangement = Arrangement.spacedBy(if (isTablet) 8.dp else 6.dp)
    ) {
        // Angular Points Section
        if (angularPoints.isNotEmpty()) {
            Text(
                text = "Angular Points",
                style = if (isTablet) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = if (isTablet) 4.dp else 2.dp)
            )

            angularPoints.forEach { point ->
                AnglePointRow(
                    point = point,
                    onClick = { selectedAnglePoint = it }
                )
            }
        }

        // House Cusps Section
        if (chartData.houses.isNotEmpty()) {
            Spacer(modifier = Modifier.height(if (isTablet) 8.dp else 4.dp))
            Text(
                text = "House Cusps",
                style = if (isTablet) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = if (isTablet) 4.dp else 2.dp)
            )

            chartData.houses.forEach { house ->
                HouseQualityRow(
                    house = house,
                    isTablet = isTablet,
                    onClick = { selectedHouse = it }
                )
            }
        }
    }

    // Dialogs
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
