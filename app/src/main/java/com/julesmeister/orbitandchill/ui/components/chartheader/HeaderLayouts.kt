package com.julesmeister.orbitandchill.ui.components.chartheader

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.PlanetDominanceService
import java.time.format.DateTimeFormatter

/**
 * Tablet chart header layout with detailed information
 * @param isCompact true for portrait mode (smaller text/spacing), false for landscape (full size)
 */
@Composable
fun TabletChartHeader(person: Person, chartData: NatalChartData?, isCompact: Boolean = false) {
    // Calculate dominant planets with remember to ensure proper evaluation
    val dominantPlanets = remember(chartData) {
        chartData?.let { chart ->
            PlanetDominanceService.getTopDominantPlanets(chart, 3)
        } ?: emptyList()
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Person name (top)
        Text(
            text = "${person.name}'s Natal Chart",
            style = if (isCompact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.9f)
        )

        Spacer(modifier = Modifier.height(if (isCompact) 12.dp else 16.dp))

        // Birth date/time (large main text)
        val dateFormatter = DateTimeFormatter.ofPattern(if (isCompact) "MMM d, yyyy" else "MMMM d, yyyy")
        val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")
        val date = person.birthDateTime.format(dateFormatter)
        val time = person.birthDateTime.format(timeFormatter)

        Text(
            text = date,
            style = if (isCompact) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            text = time,
            style = if (isCompact) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Medium,
            color = Color.White.copy(alpha = 0.95f)
        )

        Spacer(modifier = Modifier.height(if (isCompact) 12.dp else 20.dp))

        // Bottom info row
        val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            // Left: Location and coordinates
            Column(
                modifier = Modifier
                    .weight(0.6f, fill = false)
            ) {
                Text(
                    text = person.birthPlace,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${String.format("%.2f", person.latitude)}°, ${String.format("%.2f", person.longitude)}°",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.7f)
                )

                // Sun Sign moved below location
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = sunSign,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }

            // Right: Dominant Planets - always show the column
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Label
                Text(
                    text = "Dominant Planets",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White.copy(alpha = 0.7f)
                )

                // Planet chips stacked vertically
                if (dominantPlanets.isNotEmpty()) {
                    dominantPlanets.forEachIndexed { index, planet ->
                        com.julesmeister.orbitandchill.ui.components.chartheader.DominantPlanetChip(
                            planet = planet,
                            rank = index + 1,
                            isCompact = isCompact
                        )
                    }
                } else {
                    Text(
                        text = "Calculating...",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.5f)
                    )
                }
            }
        }
    }
}

/**
 * Phone chart header layout with compact information
 */
@Composable
fun PhoneChartHeader(person: Person, chartData: NatalChartData?) {
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")
    val date = person.birthDateTime.format(dateFormatter)
    val time = person.birthDateTime.format(timeFormatter)
    val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Compact top row: Name and Sun Sign
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = person.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            // Sun Sign with icon
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.WbSunny,
                    contentDescription = null,
                    tint = Color(0xFFFFD700),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = sunSign,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Date and time in one compact row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = date,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f)
            )
            Text(
                text = "•",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.5f)
            )
            Text(
                text = time,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Location only (coordinates hidden for minimalism)
        Text(
            text = person.birthPlace,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Normal,
            color = Color.White.copy(alpha = 0.7f)
        )

        // Dominant Planets (if chart data available)
        chartData?.let { chart ->
            val dominantPlanets = PlanetDominanceService.getTopDominantPlanets(chart, 3)
            if (dominantPlanets.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                com.julesmeister.orbitandchill.ui.components.chartheader.DominantPlanetsRow(
                    dominantPlanets = dominantPlanets,
                    isCompact = true
                )
            }
        }
    }
}