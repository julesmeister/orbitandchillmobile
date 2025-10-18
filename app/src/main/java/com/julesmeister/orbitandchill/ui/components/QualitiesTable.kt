package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.RetrogradeInterpretationService
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily

@Composable
fun QualitiesTable(chartData: NatalChartData) {
    var selectedQuality by remember { mutableStateOf<Pair<PlanetPosition, DignityType?>?>(null) }
    var selectedHouse by remember { mutableStateOf<com.julesmeister.orbitandchill.data.HousePosition?>(null) }

    // Show all planets including celestial points
    val allPlanets = chartData.planets
    val allHouses = chartData.houses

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
                    onClick = { planetPos, dignity ->
                        selectedQuality = Pair(planetPos, dignity)
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // Add divider between planets and houses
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

    // Show dialog when a quality is selected
    selectedQuality?.let { (planet, dignity) ->
        DignityInfoDialog(
            planet = planet,
            dignity = dignity,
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
}

// Helper function to convert house number to ordinal
fun getOrdinalHouse(house: Int): String {
    return when (house) {
        1 -> "1st"
        2 -> "2nd"
        3 -> "3rd"
        else -> "${house}th"
    }
}


// Get planet color from ChartConstants
fun getPlanetColor(planetName: String): Color {
    return when (planetName.lowercase()) {
        "sun" -> Color(0xFFFF8C00)
        "moon" -> Color(0xFFC0C0C0)
        "mercury" -> Color(0xFFFFA500)
        "venus" -> Color(0xFFFF69B4)
        "mars" -> Color(0xFFFF4500)
        "jupiter" -> Color(0xFF9932CC)
        "saturn" -> Color(0xFF8B4513)
        "uranus" -> Color(0xFF4169E1)
        "neptune" -> Color(0xFF4682B4)
        "pluto" -> Color(0xFF8B0000)
        "lilith" -> Color(0xFF800080)
        "chiron" -> Color(0xFF228B22)
        "northnode" -> Color(0xFF4682B4)
        "southnode" -> Color(0xFF708090)
        "partoffortune" -> Color(0xFFDAA520)
        "vertex" -> Color(0xFFDC143C)
        else -> Color(0xFF333333)
    }
}


// Format degree display
fun formatDegree(longitude: Double): String {
    val degreeInSign = (longitude % 30).toInt()
    val minuteInSign = (((longitude % 30) - degreeInSign) * 60).toInt()
    return "${degreeInSign}°${minuteInSign}'"
}

// Get planet glyph (from PLANET_SYMBOLS in ChartConstants)
fun getPlanetGlyph(planetName: String): String {
    return when (planetName.lowercase()) {
        "sun" -> "☉"
        "moon" -> "☽"
        "mercury" -> "☿"
        "venus" -> "♀"
        "mars" -> "♂"
        "jupiter" -> "♃"
        "saturn" -> "♄"
        "uranus" -> "♅"
        "neptune" -> "♆"
        "pluto" -> "♇"
        "lilith" -> "⚸"
        "chiron" -> "⚷"
        "northnode" -> "☊"
        "southnode" -> "☋"
        "partoffortune" -> "⊕"
        "vertex" -> "Vx"
        else -> ""
    }
}

@Composable
fun QualityRow(
    planet: PlanetPosition,
    onClick: (PlanetPosition, DignityType?) -> Unit = { _, _ -> }
) {
    // Get dignity for this planet
    val dignity = DignityInterpretationService.getDignity(
        planet.name.lowercase(),
        planet.sign.lowercase()
    )

    // Check if retrograde
    val isRetrograde = planet.retrograde && planet.name.lowercase() != "sun" && planet.name.lowercase() != "moon"

    // Determine quality text and colors
    val (qualityText, qualityColors) = getQualityInfo(dignity, isRetrograde)

    // Get zodiac glyph and color
    val zodiacGlyph = getZodiacGlyph(planet.sign)
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()
    val zodiacColor = getZodiacPastelColor(planet.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        androidx.compose.ui.graphics.Color(0xFF1a1a1a)

    // Format degree display
    val degreeText = formatDegree(planet.longitude)

    // M3 Split Button style - Always clickable now
    Surface(
        onClick = {
            // Trigger for any planet/sign combination
            onClick(planet, dignity)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: Planet name + glyph in dashed circle (30%)
            Surface(
                modifier = Modifier
                    .weight(0.3f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Planet name
                    Text(
                        text = planet.name.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(end = 4.dp)
                    )

                    // Planet glyph in dashed circle
                    val planetGlyph = getPlanetGlyph(planet.name)
                    val planetColor = getPlanetColor(planet.name)
                    if (planetGlyph.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .padding(2.dp)
                                .drawBehind {
                                    drawCircle(
                                        color = planetColor,
                                        radius = size.minDimension / 2,
                                        style = Stroke(
                                            width = 2.dp.toPx(),
                                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 2.dp.toPx()), 0f)
                                        )
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = planetGlyph,
                                style = MaterialTheme.typography.bodyMedium,
                                color = planetColor,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            // Middle-left section: Sign label + glyph + degree (35%)
            Surface(
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = zodiacColor,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Sign name
                    Text(
                        text = planet.sign.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = zodiacTextColor,
                        modifier = Modifier.padding(end = 6.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Zodiac glyph with custom font
                        Text(
                            text = zodiacGlyph,
                            fontFamily = zodiacFontFamily,
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 20.sp,
                            color = zodiacTextColor
                        )

                        // Degree
                        Text(
                            text = degreeText,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = zodiacTextColor
                        )
                    }
                }
            }

            // Middle-right section: House (10%)
            Surface(
                modifier = Modifier
                    .weight(0.1f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = getOrdinalHouse(planet.house),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Right section: Quality (Dignity or Retrograde) (25%)
            Surface(
                modifier = Modifier
                    .weight(0.25f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = qualityColors.first
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = qualityText,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = qualityColors.second
                    )
                }
            }
        }
    }
}

@Composable
fun getQualityInfo(
    dignity: DignityType?,
    isRetrograde: Boolean
): Pair<String, Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color>> {
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()

    // Priority: Dignity over Retrograde
    return when {
        dignity == DignityType.DOMICILE -> Pair(
            "Domicile",
            if (isDarkMode) Pair(
                androidx.compose.ui.graphics.Color(0xFF15803D), // Dark green
                androidx.compose.ui.graphics.Color(0xFFBBF7D0)  // Light green text
            ) else Pair(
                androidx.compose.ui.graphics.Color(0xFF86EFAC), // Light green
                androidx.compose.ui.graphics.Color(0xFF14532D)  // Dark green text
            )
        )
        dignity == DignityType.EXALTATION -> Pair(
            "Exalted",
            if (isDarkMode) Pair(
                androidx.compose.ui.graphics.Color(0xFF1E40AF), // Dark blue
                androidx.compose.ui.graphics.Color(0xFFBFDBFE)  // Light blue text
            ) else Pair(
                androidx.compose.ui.graphics.Color(0xFF93C5FD), // Light blue
                androidx.compose.ui.graphics.Color(0xFF1E3A8A)  // Dark blue text
            )
        )
        dignity == DignityType.DETRIMENT -> Pair(
            "Detriment",
            if (isDarkMode) Pair(
                androidx.compose.ui.graphics.Color(0xFFB45309), // Dark orange
                androidx.compose.ui.graphics.Color(0xFFFFE4B5)  // Light orange text
            ) else Pair(
                androidx.compose.ui.graphics.Color(0xFFFFC966), // Light orange
                androidx.compose.ui.graphics.Color(0xFF78350F)  // Dark orange text
            )
        )
        dignity == DignityType.FALL -> Pair(
            "Fall",
            if (isDarkMode) Pair(
                androidx.compose.ui.graphics.Color(0xFF991B1B), // Dark red
                androidx.compose.ui.graphics.Color(0xFFFFB3BA)  // Light red text
            ) else Pair(
                androidx.compose.ui.graphics.Color(0xFFFF9999), // Light red
                androidx.compose.ui.graphics.Color(0xFF7F1D1D)  // Dark red text
            )
        )
        isRetrograde -> Pair(
            "Retrograde",
            if (isDarkMode) Pair(
                androidx.compose.ui.graphics.Color(0xFF6B21A8), // Dark purple
                androidx.compose.ui.graphics.Color(0xFFE9D5FF)  // Light purple text
            ) else Pair(
                androidx.compose.ui.graphics.Color(0xFFD8B4FE), // Light purple
                androidx.compose.ui.graphics.Color(0xFF581C87)  // Dark purple text
            )
        )
        else -> Pair(
            "—",
            Pair(
                MaterialTheme.colorScheme.surfaceContainerHigh,
                MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}

@Composable
fun HouseQualityRow(
    house: com.julesmeister.orbitandchill.data.HousePosition,
    onClick: (com.julesmeister.orbitandchill.data.HousePosition) -> Unit = { }
) {
    // Get zodiac glyph and color
    val zodiacGlyph = getZodiacGlyph(house.sign)
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()
    val zodiacColor = getZodiacPastelColor(house.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        androidx.compose.ui.graphics.Color(0xFF1a1a1a)

    // Format degree display
    val degreeText = formatDegree(house.cusp)

    // M3 Split Button style
    Surface(
        onClick = { onClick(house) },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: House number (35%)
            Surface(
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${getOrdinalHouse(house.number)} House",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Right section: Sign label + glyph + degree (65%)
            Surface(
                modifier = Modifier
                    .weight(0.65f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = zodiacColor,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Sign name
                    Text(
                        text = house.sign.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = zodiacTextColor,
                        modifier = Modifier.padding(end = 8.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Zodiac glyph with custom font
                        Text(
                            text = zodiacGlyph,
                            fontFamily = zodiacFontFamily,
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 20.sp,
                            color = zodiacTextColor
                        )

                        // Degree
                        Text(
                            text = degreeText,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = zodiacTextColor
                        )
                    }
                }
            }
        }
    }
}
