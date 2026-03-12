package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.service.DignityInterpretations
import com.julesmeister.orbitandchill.service.SignInterpretationService
import com.julesmeister.orbitandchill.service.CelestialPointSignInterpretationService
import com.julesmeister.orbitandchill.service.HouseRulershipService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation
import com.julesmeister.orbitandchill.service.ZodiacRulerService
import com.julesmeister.orbitandchill.service.DegreeInterpretationService
import com.julesmeister.orbitandchill.ui.components.dignity.*

/**
 * Dignity Info Dialog - Modular version
 * Shows detailed information about a planet's dignity, sign placement, and house rulerships
 * Now split into smaller components for better maintainability
 */
@Composable
fun DignityInfoDialog(
    planet: PlanetPosition,
    dignity: DignityType?,
    houses: List<HousePosition> = emptyList(),
    sunLongitude: Double? = null,
    onDismiss: () -> Unit
) {
    // Get data
    val rulesHouses = HouseRulershipService.getHousesRuled(planet.name, houses)
    val interpretation = if (dignity != null) {
        DignityInterpretations.getInterpretation(planet.name.lowercase(), dignity)
    } else null

    // Get traits - combine sign traits with house-based celestial point traits
    val signTraits = getQualityTraits(planet.name, planet.sign, dignity)
    val houseTraits = getCelestialPointHouseTraits(planet.name, planet.house)
    val traits = if (houseTraits.isNotEmpty()) {
        // For celestial points, combine both sign and house traits (unique traits only)
        (signTraits + houseTraits).distinct()
    } else {
        // For traditional planets, just use sign traits
        signTraits
    }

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
                                when (dignity) {
                                    DignityType.DOMICILE -> Color(0xFF15803D)
                                    DignityType.EXALTATION -> Color(0xFF1E40AF)
                                    DignityType.DETRIMENT -> Color(0xFFB45309)
                                    DignityType.FALL -> Color(0xFF991B1B)
                                    null -> Color(0xFF6B21A8)
                                }.copy(alpha = 0.4f),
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
                                    when (dignity) {
                                        DignityType.DOMICILE -> Color(0xFF15803D)
                                        DignityType.EXALTATION -> Color(0xFF1E40AF)
                                        DignityType.DETRIMENT -> Color(0xFFB45309)
                                        DignityType.FALL -> Color(0xFF991B1B)
                                        null -> Color(0xFF6B21A8)
                                    }.copy(alpha = 0.95f),
                                    when (dignity) {
                                        DignityType.DOMICILE -> Color(0xFF15803D)
                                        DignityType.EXALTATION -> Color(0xFF1E40AF)
                                        DignityType.DETRIMENT -> Color(0xFFB45309)
                                        DignityType.FALL -> Color(0xFF991B1B)
                                        null -> Color(0xFF6B21A8)
                                    }.copy(alpha = 0.85f)
                                )
                            ),
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            // Calculate degree and minute
                            val degreeInSign = (planet.longitude % 30).toInt()
                            val minuteInSign = (((planet.longitude % 30) - degreeInSign) * 60).toInt()

                            // Get zodiac ruler info
                            val rulerInfo = ZodiacRulerService.getRulerInfo(planet.sign)

                            // Get decan info
                            val decanNumber = when (degreeInSign) {
                                in 0..9 -> "1st"
                                in 10..19 -> "2nd"
                                else -> "3rd"
                            }

                            Text(
                                text = "${planet.name.replaceFirstChar { it.uppercase() }} in ${planet.sign.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(2.dp))

                            // Degree position with decan
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${degreeInSign}° ${minuteInSign}'",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontWeight = FontWeight.Medium
                                )
                                Surface(
                                    shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                                    color = Color.White.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "$decanNumber Decan",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            // Zodiac ruler info (short)
                            if (rulerInfo != null) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${rulerInfo.symbol} • Ruled by ${rulerInfo.modernRuler ?: rulerInfo.traditionalRuler} • ${rulerInfo.element} • ${rulerInfo.modality}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.75f),
                                    fontSize = 11.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))
                            if (dignity != null) {
                                Text(
                                    text = when (dignity) {
                                        DignityType.DOMICILE -> "✨ Domicile (Ruler)"
                                        DignityType.EXALTATION -> "⭐ Exaltation"
                                        DignityType.DETRIMENT -> "⚠️ Detriment"
                                        DignityType.FALL -> "🌙 Fall"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            } else {
                                Text(
                                    text = "Planet Information",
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
                    // Unified content for all placements
                    PlacementContent(
                        planet = planet,
                        dignity = dignity,
                        interpretation = interpretation,
                        traits = traits,
                        rulesHouses = rulesHouses,
                        houses = houses,
                        sunLongitude = sunLongitude,
                        visible = visible
                    )
                }
            }
        }
    }
}

@Composable
private fun DialogHeader(
    planet: PlanetPosition,
    dignity: DignityType?,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = when (dignity) {
                        DignityType.DOMICILE -> listOf(Color(0xFF10B981), Color(0xFF059669))
                        DignityType.EXALTATION -> listOf(Color(0xFF3B82F6), Color(0xFF2563EB))
                        DignityType.DETRIMENT -> listOf(Color(0xFFF59E0B), Color(0xFFD97706))
                        DignityType.FALL -> listOf(Color(0xFFEF4444), Color(0xFFDC2626))
                        null -> listOf(Color(0xFF8B5CF6), Color(0xFF7C3AED))
                    }
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "${planet.name.replaceFirstChar { it.uppercase() }} in ${planet.sign.replaceFirstChar { it.uppercase() }}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                if (dignity != null) {
                    Text(
                        text = dignity.name.lowercase().replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = Color.White
                )
            }
        }
    }
}

/**
 * Unified content function for all planet placements
 * Handles both dignified (with dignity interpretations) and neutral placements
 */
@Composable
private fun PlacementContent(
    planet: PlanetPosition,
    dignity: DignityType?,
    interpretation: DignityInterpretation?,
    traits: List<String>,
    rulesHouses: List<Int>,
    houses: List<HousePosition>,
    sunLongitude: Double? = null,
    visible: Boolean
) {
    var currentDelay = 0

    // SECTION 1: Main Interpretation (Dignity or Sign)
    if (interpretation != null) {
        // Has dignity interpretation (Domicile, Exaltation, Detriment, Fall)
        val isStrongDignity = dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION

        OverviewBubble(interpretation.overview, visible)
        currentDelay = 100

        if (isStrongDignity) {
            StrengthsBubble(interpretation.strengths, visible)
            currentDelay = 200
            interpretation.howToUse?.let {
                HowToUseBubble(it, visible)
                currentDelay = 300
            }
        } else {
            ChallengesBubble(interpretation.challenges ?: emptyList(), visible)
            currentDelay = 200
            interpretation.howToWorkAround?.let {
                HowToWorkAroundBubble(it, visible)
                currentDelay = 300
            }
            PotentialStrengthsBubble(interpretation.strengths, visible)
            currentDelay = 400
        }

        ExamplesBubble(interpretation.examples ?: emptyList(), delay = currentDelay, visible)
        currentDelay += 100
    } else {
        // No dignity - show sign interpretation
        val isAscendant = planet.name.uppercase() == "ASCENDANT" || planet.name.uppercase() == "AC"
        val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(planet.name)

        val signInterpretation = when {
            isAscendant -> {
                com.julesmeister.orbitandchill.service.RisingSignInterpretationService.getRisingSignInterpretation(planet.sign.lowercase())
            }
            isCelestialPoint -> {
                CelestialPointSignInterpretationService.getInterpretation(
                    planet.name.lowercase(),
                    planet.sign.lowercase()
                )
            }
            else -> {
                SignInterpretationService.getInterpretation(
                    planet.name.lowercase(),
                    planet.sign.lowercase()
                )
            }
        }
        val hasInterpretation = !signInterpretation.startsWith("Interpretation not available") &&
                               !signInterpretation.contains("coming soon")

        SignInterpretationBubble(
            planet.name.replaceFirstChar { it.uppercase() },
            planet.sign.replaceFirstChar { it.uppercase() },
            planet.longitude,
            planet.house,
            signInterpretation,
            hasInterpretation,
            visible
        )
        currentDelay = 100
    }

    // SECTION 2: Degree Position (universal)
    DegreePositionBubble(
        degreeInSign = (planet.longitude % 30).toInt(),
        sign = planet.sign,
        delay = currentDelay,
        straightEdgeOnLeft = true,
        visible
    )
    currentDelay += 100

    // SECTION 3: House Placement (universal)
    HousePlacementBubble(
        planet.name,
        planet.house,
        delay = currentDelay,
        straightEdgeOnLeft = false,
        visible
    )
    currentDelay += 100

    // SECTION 4: Personality Traits (universal)
    PersonalityTraitsBubble(
        traits,
        delay = currentDelay,
        straightEdgeOnLeft = true,
        visible,
        isDignified = interpretation != null
    )
    currentDelay += 100

    // SECTION 4.5: Vedic Moon Health (Moon only)
    if (planet.name.lowercase() == "moon" && planet.house in 1..12) {
        VedicMoonHealthBubble(
            house = planet.house,
            delay = currentDelay,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        )
        currentDelay += 100
    }

    // SECTION 4.6: Birth Moon Phase (Moon only)
    if (planet.name.lowercase() == "moon" && sunLongitude != null) {
        BirthMoonPhaseBubble(
            sunLongitude = sunLongitude,
            moonLongitude = planet.longitude,
            delay = currentDelay,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        )
        currentDelay += 100
    }

    // SECTION 5: House Rulership (universal)
    HouseRulershipBubble(
        planet.name,
        rulesHouses,
        houses,
        delay = currentDelay,
        straightEdgeOnLeft = false,
        visible
    )

    Spacer(modifier = Modifier.height(16.dp))
}
