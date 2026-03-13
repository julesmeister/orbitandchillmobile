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
import com.julesmeister.orbitandchill.service.DignityInterpretations
import com.julesmeister.orbitandchill.service.HouseRulershipService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.ZodiacRulerService
import com.julesmeister.orbitandchill.ui.components.dignity.*
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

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
            DialogBlurredBackground(
                color = when (dignity) {
                    DignityType.DOMICILE -> Color(0xFF15803D)
                    DignityType.EXALTATION -> Color(0xFF1E40AF)
                    DignityType.DETRIMENT -> Color(0xFFB45309)
                    DignityType.FALL -> Color(0xFF991B1B)
                    null -> Color(0xFF6B21A8)
                }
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
                                text = "${planet.name.capitalizedFirst()} in ${planet.sign.capitalizedFirst()}",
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

