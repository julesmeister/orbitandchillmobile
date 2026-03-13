package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.ui.components.qualities.SplitButtonRow
import com.julesmeister.orbitandchill.ui.components.qualities.SplitSection
import com.julesmeister.orbitandchill.ui.components.qualities.getRowDimensions
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Individual aspect row component with split-button design
 * Displays planet pair, aspect type, orb, and score
 */
@Composable
fun AspectRow(
    aspect: ChartAspect,
    score: Int = 0,
    isTablet: Boolean = false,
    onClick: () -> Unit = {}
) {
    val aspectColors = getAspectColors(aspect.aspect)
    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = onClick,
        sections = listOf(
            // Left section: Planet pair (60%)
            SplitSection(
                weight = 0.6f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) 16.dp else 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isTablet) Arrangement.spacedBy(8.dp) else Arrangement.SpaceEvenly
                ) {
                    AspectGlyphDisplay(
                        planetName = aspect.planet1,
                        size = if (isTablet) 28.dp else 24.dp,
                        showLabel = false
                    )
                    if (isTablet) {
                        Text(
                            text = aspect.planet1.capitalizedFirst(),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    CenteredAspectShapeIcon(
                        aspectType = aspect.aspect,
                        size = if (isTablet) 18.dp else 16.dp
                    )
                    if (isTablet) {
                        Text(
                            text = aspect.planet2.capitalizedFirst(),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    AspectGlyphDisplay(
                        planetName = aspect.planet2,
                        size = if (isTablet) 28.dp else 24.dp,
                        showLabel = false
                    )
                }
            },

            // Middle section: Aspect type (color coded)
            SplitSection(
                weight = 0.4f,
                color = aspectColors.first,
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = aspect.aspect.capitalizedFirst(),
                        style = if (isTablet) MaterialTheme.typography.labelMedium else MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            },

            // Third section: Orb
            SplitSection(
                weight = 0.2f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${String.format("%.1f", aspect.orb)}°",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },

            // Fourth section: Score
            SplitSection(
                weight = 0.2f,
                color = when {
                    score > 0 -> AppColors.PositiveScore.copy(alpha = 0.15f)
                    score < 0 -> AppColors.NegativeScore.copy(alpha = 0.15f)
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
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

// Get colors for different aspect types with improved contrast in both modes
@Composable
fun getAspectColors(aspectType: String): Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> {
    val isDarkMode = AppColors.FORCE_LIGHT_MODE

    return when (aspectType.lowercase()) {
        "conjunction" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF8B4513),
            androidx.compose.ui.graphics.Color(0xFFFFD4B8)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFFAB6B),
            androidx.compose.ui.graphics.Color(0xFF5C2E0A)
        )
        "opposition" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF991B1B),
            androidx.compose.ui.graphics.Color(0xFFFFB3BA)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFF8A95),
            androidx.compose.ui.graphics.Color(0xFF7F1D1D)
        )
        "trine" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF166534),
            androidx.compose.ui.graphics.Color(0xFFBBF7D0)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF86EFAC),
            androidx.compose.ui.graphics.Color(0xFF14532D)
        )
        "square" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFFB91C1C),
            androidx.compose.ui.graphics.Color(0xFFFFC9C9)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFF9999),
            androidx.compose.ui.graphics.Color(0xFF991B1B)
        )
        "sextile" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF1E3A8A),
            androidx.compose.ui.graphics.Color(0xFFBFDBFE)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF93C5FD),
            androidx.compose.ui.graphics.Color(0xFF1E3A8A)
        )
        "quincunx" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF6B21A8),
            androidx.compose.ui.graphics.Color(0xFFE9D5FF)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFD8B4FE),
            androidx.compose.ui.graphics.Color(0xFF581C87)
        )
        "semisextile" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF155E75),
            androidx.compose.ui.graphics.Color(0xFFCFFAFE)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF67E8F9),
            androidx.compose.ui.graphics.Color(0xFF164E63)
        )
        "semisquare" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF92400E),
            androidx.compose.ui.graphics.Color(0xFFFFE4B5)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFFC966),
            androidx.compose.ui.graphics.Color(0xFF78350F)
        )
        "sesquisquare" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF854D0E),
            androidx.compose.ui.graphics.Color(0xFFFEF3C7)
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFDE68A),
            androidx.compose.ui.graphics.Color(0xFF713F12)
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
    val badgeColor = when (pattern.element ?: pattern.quality) {
        "Fire" -> androidx.compose.ui.graphics.Color(0xFFE74C3C)
        "Earth" -> androidx.compose.ui.graphics.Color(0xFF27AE60)
        "Air" -> androidx.compose.ui.graphics.Color(0xFF3498DB)
        "Water" -> androidx.compose.ui.graphics.Color(0xFF9B59B6)
        "Cardinal" -> androidx.compose.ui.graphics.Color(0xFFE67E22)
        "Fixed" -> androidx.compose.ui.graphics.Color(0xFF16A085)
        "Mutable" -> androidx.compose.ui.graphics.Color(0xFFF39C12)
        else -> MaterialTheme.colorScheme.primary
    }

    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = onClick,
        sections = listOf(
            // Left section: Pattern name (60%)
            SplitSection(
                weight = 0.6f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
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
                color = MaterialTheme.colorScheme.surfaceContainerHigh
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
                color = androidx.compose.ui.graphics.Color(0xFF7C3AED).copy(alpha = 0.15f)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${(pattern.strength * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = androidx.compose.ui.graphics.Color(0xFF7C3AED)
                    )
                }
            }
        )
    )
}
