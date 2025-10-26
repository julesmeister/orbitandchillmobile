package com.julesmeister.orbitandchill.ui.screens.synastry.composite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.service.CompositeChartService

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

    // Animation state
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    fun dismissWithAnimation() {
        visible = false
    }

    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(300)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            // Blurred animated background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF6B21A8).copy(alpha = 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble - fully rounded
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    Color(0xFF6B21A8).copy(alpha = 0.95f),
                                    Color(0xFF6B21A8).copy(alpha = 0.85f)
                                )
                            ),
                            shape = RoundedCornerShape(32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            val degreeInSign = (planet.longitude % 30).toInt()
                            val minuteInSign = (((planet.longitude % 30) - degreeInSign) * 60).toInt()

                            Text(
                                text = "Composite ${planet.name.replaceFirstChar { it.uppercase() }} in ${planet.sign.replaceFirstChar { it.uppercase() }}",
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
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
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

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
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
