package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.HouseRulershipService
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

@Composable
fun QualityRow(
    planet: PlanetPosition,
    houses: List<HousePosition> = emptyList(),  // New parameter for house data
    isTablet: Boolean = false,  // Passed from parent to avoid recalculation
    onClick: (PlanetPosition, DignityType?) -> Unit = { _, _ -> }
) {

    // Get dignity for this planet
    val dignity = DignityInterpretationService.getDignity(
        planet.name.lowercase(),
        planet.sign.lowercase()
    )

    // Check if retrograde
    val isRetrograde = planet.retrograde && planet.name.lowercase() != "sun" && planet.name.lowercase() != "moon"

    // Determine quality text and colors (no longer passing rulerships)
    val isDarkMode = false  // Force light mode
    val (qualityText, qualityColors) = getQualityInfo(dignity, isRetrograde, isDarkMode)

    // Get zodiac glyph and color
    val zodiacGlyph = getZodiacGlyph(planet.sign)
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
                    // Planet name - use shortened version for mobile
                    Text(
                        text = if (isTablet) {
                            planet.name.replaceFirstChar { it.uppercase() }
                        } else {
                            getShortPlanetName(planet.name)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(end = 4.dp)
                    )

                    // Planet glyph in dashed circle
                    val planetGlyph = getPlanetGlyph(planet.name)
                    val planetColor = getPlanetColor(planet.name)

                    // Cache the drawBehind modifier to avoid recalculation on every scroll frame
                    val dashedCircleModifier = androidx.compose.runtime.remember(planetColor) {
                        Modifier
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
                            }
                    }

                    if (planetGlyph.isNotEmpty()) {
                        Box(
                            modifier = dashedCircleModifier,
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = planetGlyph,
                                style = MaterialTheme.typography.bodyMedium,
                                color = planetColor,
                                fontSize = if (planet.name.lowercase() == "ascendant") 11.sp else 16.sp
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
                if (isTablet) {
                    // Tablet: Horizontal layout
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
                } else {
                    // Phone: Compact layout - just glyph and degree (no sign name)
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = zodiacGlyph,
                                fontFamily = zodiacFontFamily,
                                style = MaterialTheme.typography.titleMedium,
                                fontSize = 18.sp,
                                color = zodiacTextColor
                            )

                            Text(
                                text = degreeText,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Medium,
                                color = zodiacTextColor,
                                fontSize = 11.sp
                            )
                        }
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