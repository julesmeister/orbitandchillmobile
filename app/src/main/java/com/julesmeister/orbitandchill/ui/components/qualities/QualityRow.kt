package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.layout.*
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
import com.julesmeister.orbitandchill.ui.components.ZodiacGlyphWithDegree
import com.julesmeister.orbitandchill.ui.components.getZodiacGlyph
import com.julesmeister.orbitandchill.ui.components.getZodiacPastelColor
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

@Composable
fun QualityRow(
    planet: PlanetPosition,
    houses: List<HousePosition> = emptyList(),
    isTablet: Boolean = false,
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
    val isDarkMode = AppColors.FORCE_LIGHT_MODE
    val (qualityText, qualityColors) = getQualityInfo(dignity, isRetrograde, isDarkMode)

    // Get zodiac glyph and color
    val zodiacGlyph = getZodiacGlyph(planet.sign)
    val zodiacColor = getZodiacPastelColor(planet.sign, isDarkMode)
    val zodiacTextColor = if (isDarkMode)
        MaterialTheme.colorScheme.onSurface
    else
        AppColors.ZodiacText

    // Format degree display
    val degreeText = formatDegree(planet.longitude)

    // Responsive sizing
    val dims = getRowDimensions(isTablet)
    val glyphCircleSize = if (isTablet) 32.dp else 26.dp
    val glyphFontSize = if (planet.name.lowercase() == "ascendant") {
        if (isTablet) 11.sp else 9.sp
    } else {
        if (isTablet) 16.sp else 13.sp
    }

    SplitButtonRow(
        dims = dims,
        onClick = { onClick(planet, dignity) },
        sections = listOf(
            // Left section: Planet name + glyph in dashed circle (30%)
            SplitSection(
                weight = 0.3f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = dims.horizontalPadding, vertical = dims.verticalPadding),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isTablet) {
                            planet.name.capitalizedFirst()
                        } else {
                            getShortPlanetName(planet.name)
                        },
                        style = if (isTablet) MaterialTheme.typography.labelLarge else MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(end = 4.dp)
                    )

                    val planetGlyph = getPlanetGlyph(planet.name)
                    val planetColor = getPlanetColor(planet.name)

                    val dashedCircleModifier = androidx.compose.runtime.remember(planetColor) {
                        Modifier
                            .size(glyphCircleSize)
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
                                fontSize = glyphFontSize
                            )
                        }
                    }
                }
            },

            // Middle-left section: Sign glyph + degree (35%)
            SplitSection(
                weight = 0.35f,
                color = zodiacColor
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            horizontal = if (isTablet) 10.dp else dims.horizontalPadding,
                            vertical = if (isTablet) 8.dp else 2.dp
                        )
                ) {
                    ZodiacGlyphWithDegree(
                        zodiacGlyph = zodiacGlyph,
                        degreeText = degreeText,
                        isTablet = isTablet,
                        zodiacTextColor = zodiacTextColor,
                        showSignName = isTablet,
                        signName = planet.sign.capitalizedFirst()
                    )
                }
            },

            // Middle-right section: House (10%)
            SplitSection(
                weight = 0.1f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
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
            },

            // Right section: Quality (25%)
            SplitSection(
                weight = 0.25f,
                color = qualityColors.first,
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = qualityText,
                        style = if (isTablet) MaterialTheme.typography.labelMedium else MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = qualityColors.second
                    )
                }
            }
        )
    )
}
