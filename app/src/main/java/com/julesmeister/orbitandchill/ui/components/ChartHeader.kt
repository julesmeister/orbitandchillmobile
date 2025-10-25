package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.PlanetDominanceService
import java.time.format.DateTimeFormatter

@Composable
fun ChartHeader(person: Person, chartData: NatalChartData?) {
    // Detect tablet vs phone layout
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isTablet) 16.dp else 12.dp)
    ) {
        // Gradient card with rounded corners
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(if (isTablet) 16.dp else 12.dp))
                .background(
                    brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF5936B4),
                            Color(0xFF362A84)
                        )
                    )
                )
                .padding(if (isTablet) 20.dp else 16.dp)
        ) {
            if (isTablet) {
                // Tablet: Full detailed layout
                TabletChartHeader(person, chartData)
            } else {
                // Phone: Minimalist compact layout
                PhoneChartHeader(person, chartData)
            }
        }

        // Animated sun icon (top right, inside frame) - only on tablets
        if (isTablet) {
            val infiniteTransition = rememberInfiniteTransition(label = "sun rotation")
            val rotation by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(
                    animation = tween(20000, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                ),
                label = "rotation"
            )

            Icon(
                imageVector = Icons.Default.WbSunny,
                contentDescription = null,
                tint = Color(0xFFFFD700).copy(alpha = 0.3f),
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.TopEnd)
                    .padding(top = 8.dp, end = 8.dp)
                    .rotate(rotation)
            )
        }
    }
}

@Composable
private fun TabletChartHeader(person: Person, chartData: NatalChartData?) {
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
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.9f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Birth date/time (large main text)
        val dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy")
        val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")
        val date = person.birthDateTime.format(dateFormatter)
        val time = person.birthDateTime.format(timeFormatter)

        Text(
            text = date,
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            text = time,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Medium,
            color = Color.White.copy(alpha = 0.95f)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Bottom info row
        val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            // Left: Location and coordinates
            Column(
                modifier = Modifier
                    .weight(1f, fill = false)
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
                        DominantPlanetChip(
                            planet = planet,
                            rank = index + 1,
                            isCompact = false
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

@Composable
private fun PhoneChartHeader(person: Person, chartData: NatalChartData?) {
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
                DominantPlanetsRow(dominantPlanets, isCompact = true)
            }
        }
    }
}

/**
 * Display column of dominant planets (for tablet right side)
 */
@Composable
private fun DominantPlanetsColumn(
    dominantPlanets: List<PlanetDominanceService.DominantPlanet>,
    isCompact: Boolean
) {
    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Label
        Text(
            text = "Dominant Planets",
            style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.7f)
        )

        // Planet chips stacked vertically
        dominantPlanets.forEachIndexed { index, planet ->
            DominantPlanetChip(
                planet = planet,
                rank = index + 1,
                isCompact = isCompact
            )
        }
    }
}

/**
 * Display row of dominant planets with icons (for phone)
 */
@Composable
private fun DominantPlanetsRow(
    dominantPlanets: List<PlanetDominanceService.DominantPlanet>,
    isCompact: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Label
        Text(
            text = "Dominant Planets",
            style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(if (isCompact) 4.dp else 6.dp))

        // Planet chips in a row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isCompact) 6.dp else 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            dominantPlanets.forEachIndexed { index, planet ->
                DominantPlanetChip(
                    planet = planet,
                    rank = index + 1,
                    isCompact = isCompact
                )
            }
        }
    }
}

/**
 * Individual planet chip with glyph and name
 */
@Composable
private fun DominantPlanetChip(
    planet: PlanetDominanceService.DominantPlanet,
    rank: Int,
    isCompact: Boolean
) {
    // Planet colors (use astrology colors)
    val planetColor = when (planet.planetName) {
        "sun" -> Color(0xFFFFD700)      // Gold
        "moon" -> Color(0xFFC0C0C0)     // Silver
        "mercury" -> Color(0xFF87CEEB)  // Sky Blue
        "venus" -> Color(0xFFFF69B4)    // Hot Pink
        "mars" -> Color(0xFFFF4500)     // Red-Orange
        "jupiter" -> Color(0xFF9370DB)  // Purple
        "saturn" -> Color(0xFF4B0082)   // Indigo
        "uranus" -> Color(0xFF00CED1)   // Turquoise
        "neptune" -> Color(0xFF1E90FF)  // Dodger Blue
        "pluto" -> Color(0xFF8B0000)    // Dark Red
        else -> Color(0xFFFFFFFF)       // White fallback
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(if (isCompact) 12.dp else 16.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .padding(
                horizontal = if (isCompact) 8.dp else 12.dp,
                vertical = if (isCompact) 4.dp else 6.dp
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(if (isCompact) 4.dp else 6.dp)
        ) {
            // Rank badge (1, 2, 3)
            Text(
                text = "$rank.",
                style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.6f)
            )

            // Planet glyph
            Text(
                text = getPlanetGlyph(planet.planetName),
                style = if (isCompact) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                fontFamily = zodiacFontFamily,
                color = planetColor
            )

            // Planet name
            Text(
                text = planet.displayName,
                style = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }
    }
}

/**
 * Get planet glyph character from zodiac font
 */
private fun getPlanetGlyph(planetName: String): String {
    return when (planetName.lowercase()) {
        "sun" -> "Q"        // Sun glyph
        "moon" -> "R"       // Moon glyph
        "mercury" -> "S"    // Mercury glyph
        "venus" -> "T"      // Venus glyph
        "mars" -> "U"       // Mars glyph
        "jupiter" -> "V"    // Jupiter glyph
        "saturn" -> "W"     // Saturn glyph
        "uranus" -> "X"     // Uranus glyph
        "neptune" -> "Y"    // Neptune glyph
        "pluto" -> "Z"      // Pluto glyph
        else -> "?"
    }
}
