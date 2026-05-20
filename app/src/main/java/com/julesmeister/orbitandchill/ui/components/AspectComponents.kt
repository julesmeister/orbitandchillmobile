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
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) if (isSynastry) 12.dp else 16.dp else 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isTablet) Arrangement.spacedBy(6.dp) else Arrangement.SpaceEvenly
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
                                        fontSize = 9.sp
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
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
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
                                        fontSize = 9.sp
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
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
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
                color = Color.White
            ) {
                if (isTransit) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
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
                    else -> Color.White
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

    return when (aspectType.lowercase()) {
        "conjunction" -> if (isDarkMode) Pair(
            Color(0xFF8B4513),
            Color(0xFFFFD4B8)
        ) else Pair(
            Color(0xFFFFAB6B),
            Color(0xFF5C2E0A)
        )
        "opposition" -> if (isDarkMode) Pair(
            Color(0xFF991B1B),
            Color(0xFFFFB3BA)
        ) else Pair(
            Color(0xFFFF8A95),
            Color(0xFF7F1D1D)
        )
        "trine" -> if (isDarkMode) Pair(
            Color(0xFF166534),
            Color(0xFFBBF7D0)
        ) else Pair(
            Color(0xFF86EFAC),
            Color(0xFF14532D)
        )
        "square" -> if (isDarkMode) Pair(
            Color(0xFFB91C1C),
            Color(0xFFFFC9C9)
        ) else Pair(
            Color(0xFFFF9999),
            Color(0xFF991B1B)
        )
        "sextile" -> if (isDarkMode) Pair(
            Color(0xFF1E3A8A),
            Color(0xFFBFDBFE)
        ) else Pair(
            Color(0xFF93C5FD),
            Color(0xFF1E3A8A)
        )
        "quincunx" -> if (isDarkMode) Pair(
            Color(0xFF6B21A8),
            Color(0xFFE9D5FF)
        ) else Pair(
            Color(0xFFD8B4FE),
            Color(0xFF581C87)
        )
        "semisextile" -> if (isDarkMode) Pair(
            Color(0xFF155E75),
            Color(0xFFCFFAFE)
        ) else Pair(
            Color(0xFF67E8F9),
            Color(0xFF164E63)
        )
        "semisquare" -> if (isDarkMode) Pair(
            Color(0xFF92400E),
            Color(0xFFFFE4B5)
        ) else Pair(
            Color(0xFFFFC966),
            Color(0xFF78350F)
        )
        "sesquisquare" -> if (isDarkMode) Pair(
            Color(0xFF854D0E),
            Color(0xFFFEF3C7)
        ) else Pair(
            Color(0xFFFDE68A),
            Color(0xFF713F12)
        )
        else -> Pair(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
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
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) 16.dp else 12.dp),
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
                color = badgeColor.copy(alpha = 0.2f),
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
                color = Color.White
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
                color = Color(0xFF7C3AED).copy(alpha = 0.15f)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${(pattern.strength * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF7C3AED)
                    )
                }
            }
        )
    )
}
