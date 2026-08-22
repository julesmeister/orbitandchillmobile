package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.ui.components.qualities.SplitButtonRow
import com.julesmeister.orbitandchill.ui.components.qualities.SplitSection
import com.julesmeister.orbitandchill.ui.components.qualities.getRowDimensions
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Individual aspect row component with split-button design
 * Displays planet pair, aspect type, orb, and score.
 * - Synastry mode: provide [person1Name]/[person2Name]
 * - Transit mode: provide [orbStatus] (e.g. "Applying"/"Separating")
 */
@Composable
fun AspectRow(
    planet1: String,
    planet2: String,
    aspectType: String,
    orb: Double,
    score: Int = 0,
    isTablet: Boolean = false,
    planetSigns: Map<String, String> = emptyMap(),
    person1Name: String = "",
    person2Name: String = "",
    orbStatus: String = "",
    onClick: () -> Unit = {}
) {
    val isSynastry = person1Name.isNotBlank() || person2Name.isNotBlank()
    val isTransit = orbStatus.isNotBlank()
    val aspectColors = getAspectColors(aspectType)
    val dims = getRowDimensions(isTablet)
    val sign1 = planetSigns[planet1.lowercase()]?.substring(0, 3)?.capitalizedFirst() ?: ""
    val sign2 = planetSigns[planet2.lowercase()]?.substring(0, 3)?.capitalizedFirst() ?: ""

    val planetWeight = when {
        isSynastry -> 0.55f
        else -> 0.6f
    }
    val aspectWeight = if (isTransit) 0.3f else 0.4f
    val orbWeight = if (isTransit) 0.25f else 0.2f
    val scoreWeight = if (isTransit) 0.15f else 0.2f

    SplitButtonRow(
        dims = dims,
        onClick = onClick,
        sections = listOf(
            SplitSection(
                weight = planetWeight,
                color = OrbitWhite
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) if (isSynastry) OrbitSpace12 else OrbitSpace16 else OrbitSpace4),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isTablet) Arrangement.spacedBy(OrbitSpace6) else Arrangement.SpaceEvenly
                ) {
                    AspectGlyphDisplay(
                        planetName = planet1,
                        size = if (isTablet) 24.dp else 20.dp,
                        showLabel = false
                    )
                    if (isTablet) {
                        when {
                            isSynastry -> {
                                Column(horizontalAlignment = Alignment.Start) {
                                    Text(
                                        text = planet1.capitalizedFirst(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = person1Name.take(10),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = OrbitText9
                                    )
                                }
                            }
                            isTransit -> {
                                Text(
                                    text = planet1.capitalizedFirst(),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            else -> {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(OrbitSpace4)) {
                                    Text(
                                        text = planet1.capitalizedFirst(),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (sign1.isNotEmpty()) {
                                        Text(
                                            text = sign1,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Normal,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                    CenteredAspectShapeIcon(
                        aspectType = aspectType,
                        size = if (isTablet) 16.dp else 14.dp
                    )
                    if (isTablet) {
                        when {
                            isSynastry -> {
                                Column(horizontalAlignment = Alignment.Start) {
                                    Text(
                                        text = planet2.capitalizedFirst(),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = person2Name.take(10),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = OrbitText9
                                    )
                                }
                            }
                            isTransit -> {
                                Text(
                                    text = planet2.capitalizedFirst(),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            else -> {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(OrbitSpace4)) {
                                    Text(
                                        text = planet2.capitalizedFirst(),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (sign2.isNotEmpty()) {
                                        Text(
                                            text = sign2,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Normal,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                    AspectGlyphDisplay(
                        planetName = planet2,
                        size = if (isTablet) 24.dp else 20.dp,
                        showLabel = false
                    )
                }
            },

            // Middle section: Aspect type (color coded)
            SplitSection(
                weight = aspectWeight,
                color = aspectColors.first,
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = aspectType.capitalizedFirst(),
                        style = if (isTablet) MaterialTheme.typography.labelMedium else MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            },

            // Third section: Orb (with optional status subtitle for transits)
            SplitSection(
                weight = orbWeight,
                color = OrbitWhite
            ) {
                if (isTransit) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = OrbitSpace8),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${String.format("%.1f", orb)}°",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = orbStatus,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${String.format("%.1f", orb)}°",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            },

            // Fourth section: Score
            SplitSection(
                weight = scoreWeight,
                color = when {
                    score > 0 -> AppColors.PositiveScore.copy(alpha = 0.15f)
                    score < 0 -> AppColors.NegativeScore.copy(alpha = 0.15f)
                    else -> OrbitWhite
                }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (score >= 0) "+$score" else "$score",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            score > 0 -> AppColors.PositiveScore
                            score < 0 -> AppColors.NegativeScore
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }
        )
    )
}

/**
 * Convenience overload accepting [ChartAspect]
 */
@Composable
fun AspectRow(
    aspect: ChartAspect,
    score: Int = 0,
    isTablet: Boolean = false,
    planetSigns: Map<String, String> = emptyMap(),
    onClick: () -> Unit = {}
) {
    AspectRow(
        planet1 = aspect.planet1,
        planet2 = aspect.planet2,
        aspectType = aspect.aspect,
        orb = aspect.orb,
        score = score,
        isTablet = isTablet,
        planetSigns = planetSigns,
        onClick = onClick
    )
}

// Get colors for different aspect types with improved contrast in both modes
@Composable
fun getAspectColors(aspectType: String): Pair<Color, Color> {
    val isDarkMode = AppColors.FORCE_LIGHT_MODE
    // Generated by GitHub Copilot - Aug-22-2026
    return AppColors.Aspects.fromType(aspectType, isDarkMode) ?: Pair(
        MaterialTheme.colorScheme.secondaryContainer,
        MaterialTheme.colorScheme.onSecondaryContainer
    )
}

/**
 * Aspect pattern row component with split-button design
 * Displays pattern name, planets, element/quality badge, and strength
 */
@Composable
fun AspectPatternRow(
    pattern: AspectPattern,
    isTablet: Boolean = false,
    onClick: () -> Unit = {}
) {
    val badgeColor = AppColors.getElementOrQualityColor(pattern.element ?: pattern.quality)
        ?: MaterialTheme.colorScheme.primary

    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = onClick,
        sections = listOf(
            // Left section: Pattern name (60%)
            SplitSection(
                weight = 0.6f,
                color = OrbitWhite
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) OrbitSpace16 else OrbitSpace12),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        text = pattern.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },

            // Middle section: Element/Quality badge
            SplitSection(
                weight = 0.25f,
                color = badgeColor.copy(alpha = OrbitAlphaSoft),
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = pattern.element ?: pattern.quality ?: "",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = badgeColor
                    )
                }
            },

            // Third section: Planets count
            SplitSection(
                weight = 0.15f,
                color = OrbitWhite
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${pattern.planets.size}★",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },

            // Fourth section: Strength percentage
            SplitSection(
                weight = 0.2f,
                color = OrbitInsightLifeTheme.copy(alpha = OrbitAlphaTint)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${(pattern.strength * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = OrbitInsightLifeTheme
                    )
                }
            }
        )
    )
}
