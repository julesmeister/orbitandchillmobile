package com.julesmeister.orbitandchill.ui.screens.synastry.composite

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.service.CompositeChartService
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Dialog showing composite planet info - bubble format matching Chart tab
 */
@Composable
fun CompositePlanetInfoDialog(
    person1Name: String,
    person2Name: String,
    planetName: String,
    compositeChart: CompositeChartService.CompositeChartData,
    onDismiss: () -> Unit,
    onAspectClick: (ChartAspect) -> Unit
) {
    val planet = compositeChart.compositePlanets.find {
        it.name.equals(planetName, ignoreCase = true)
    } ?: return

    // Find all aspects involving this planet
    val planetAspects = compositeChart.compositeAspects.filter {
        it.planet1.equals(planetName, ignoreCase = true) ||
                it.planet2.equals(planetName, ignoreCase = true)
    }

    // Find house placement
    val house = findHouseForLongitude(planet.longitude, compositeChart.compositeHouses)

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = Color(0xFF6B21A8),
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                val degreeInSign = (planet.longitude % 30).toInt()
                val minuteInSign = (((planet.longitude % 30) - degreeInSign) * 60).toInt()

                Text(
                    text = "Composite ${planet.name.capitalizedFirst()} in ${planet.sign.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "$person1Name + $person2Name",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f)
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Degree position
                Text(
                    text = "${degreeInSign}° ${minuteInSign}'",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f),
                    fontWeight = FontWeight.Medium
                )

                if (house != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "House ${house.number}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            // Composite interpretation bubble
            if (house != null) {
                CompositePlacementBubble(
                    planetName = planetName,
                    sign = planet.sign,
                    houseNumber = house.number,
                    visible = visible
                )
            }

            // Aspects bubble
            if (planetAspects.isNotEmpty()) {
                CompositeAspectsBubble(
                    planetAspects = planetAspects,
                    onAspectClick = onAspectClick,
                    delay = 100,
                    visible = visible
                )
            }
        }
    )
}

/**
 * Find which house a longitude falls into
 */
private fun findHouseForLongitude(
    longitude: Double,
    houses: List<HousePosition>
): HousePosition? {
    val sortedHouses = houses.sortedBy { it.number }

    for (i in sortedHouses.indices) {
        val currentHouse = sortedHouses[i]
        val nextHouse = sortedHouses.getOrNull((i + 1) % sortedHouses.size)

        if (nextHouse != null) {
            val start = currentHouse.cusp
            val end = nextHouse.cusp

            val isInHouse = if (start < end) {
                longitude >= start && longitude < end
            } else {
                // Wraps around 0°
                longitude >= start || longitude < end
            }

            if (isInHouse) {
                return currentHouse
            }
        }
    }

    return sortedHouses.firstOrNull()
}
