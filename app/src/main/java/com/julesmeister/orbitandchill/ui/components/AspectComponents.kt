package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetGlyph
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetColor
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Individual aspect row component with split-button design
 * Displays planet pair, aspect type, orb, and score
 */

@Composable
fun AspectRow(
    aspect: ChartAspect,
    score: Int = 0,
    isTablet: Boolean = false,  // Pass from parent to avoid 23 expensive API calls
    onClick: () -> Unit = {}
) {

    // Get color for aspect type
    val aspectColors = getAspectColors(aspect.aspect)

    // Get aspect shape color from ChartContentView mapping
    val aspectShapeColor = when (aspect.aspect.lowercase()) {
        "conjunction" -> androidx.compose.ui.graphics.Color(0xFFFFD700)  // Gold
        "opposition" -> androidx.compose.ui.graphics.Color(0xFFFF6B6B)   // Red
        "trine" -> androidx.compose.ui.graphics.Color(0xFF4ECDC4)        // Teal
        "square" -> androidx.compose.ui.graphics.Color(0xFFFF8C00)       // Orange
        "sextile" -> androidx.compose.ui.graphics.Color(0xFF9B59B6)      // Purple
        else -> androidx.compose.ui.graphics.Color(0xFF666666)
    }

    // M3 Split Button style with soft outer edges, sharper connecting edges
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
        // Left section: Planet pair (60% width to make room for score)
        Surface(
            modifier = Modifier
                .weight(0.6f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                bottomStart = 16.dp,
                topEnd = 4.dp,      // Slightly sharp on connecting side
                bottomEnd = 4.dp    // Slightly sharp on connecting side
            ),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 1.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = if (isTablet) 16.dp else 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = if (isTablet) {
                    Arrangement.spacedBy(8.dp)
                } else {
                    Arrangement.SpaceEvenly  // Center glyphs on phone
                }
            ) {
                // Planet 1 - use reusable component
                AspectGlyphDisplay(
                    planetName = aspect.planet1,
                    size = if (isTablet) 28.dp else 24.dp,
                    showLabel = false  // Labels shown separately on tablet
                )

                // Planet 1 name - ONLY on tablet
                if (isTablet) {
                    Text(
                        text = aspect.planet1.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Aspect shape icon - centered
                CenteredAspectShapeIcon(
                    aspectType = aspect.aspect,
                    size = if (isTablet) 18.dp else 16.dp
                )

                // Planet 2 name - ONLY on tablet
                if (isTablet) {
                    Text(
                        text = aspect.planet2.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Planet 2 - use reusable component
                AspectGlyphDisplay(
                    planetName = aspect.planet2,
                    size = if (isTablet) 28.dp else 24.dp,
                    showLabel = false  // Labels shown separately on tablet
                )
            }
        }

        // Middle section: Aspect type (color coded with pastel colors)
        Surface(
            modifier = Modifier
                .weight(0.4f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 4.dp,    // Slightly sharp on connecting sides
                bottomStart = 4.dp,
                topEnd = 4.dp,
                bottomEnd = 4.dp
            ),
            color = aspectColors.first
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = aspect.aspect.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = aspectColors.second
                )
            }
        }

        // Third section: Orb
        Surface(
            modifier = Modifier
                .weight(0.2f)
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
                    text = "${String.format("%.1f", aspect.orb)}°",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Fourth section: Score
        Surface(
            modifier = Modifier
                .weight(0.2f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 4.dp,
                bottomStart = 4.dp,
                topEnd = 16.dp,
                bottomEnd = 16.dp
            ),
            color = when {
                score > 0 -> androidx.compose.ui.graphics.Color(0xFF15803D).copy(alpha = 0.15f)
                score < 0 -> androidx.compose.ui.graphics.Color(0xFF991B1B).copy(alpha = 0.15f)
                else -> MaterialTheme.colorScheme.surfaceContainerHigh
            },
            tonalElevation = 1.dp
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
                        score > 0 -> androidx.compose.ui.graphics.Color(0xFF15803D)
                        score < 0 -> androidx.compose.ui.graphics.Color(0xFF991B1B)
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                )
            }
        }
        }
    }
}

// Get colors for different aspect types with improved contrast in both modes
@Composable
fun getAspectColors(aspectType: String): Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> {
    val isDarkMode = false  // Force light mode

    return when (aspectType.lowercase()) {
        "conjunction" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF8B4513), // Dark brown
            androidx.compose.ui.graphics.Color(0xFFFFD4B8)  // Light peach text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFFAB6B), // Stronger peach/orange
            androidx.compose.ui.graphics.Color(0xFF5C2E0A)  // Very dark brown text
        )
        "opposition" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF991B1B), // Dark red
            androidx.compose.ui.graphics.Color(0xFFFFB3BA)  // Light pink text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFF8A95), // Stronger pink/red
            androidx.compose.ui.graphics.Color(0xFF7F1D1D)  // Very dark red text
        )
        "trine" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF166534), // Dark green
            androidx.compose.ui.graphics.Color(0xFFBBF7D0)  // Light green text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF86EFAC), // Stronger green
            androidx.compose.ui.graphics.Color(0xFF14532D)  // Very dark green text
        )
        "square" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFFB91C1C), // Dark red
            androidx.compose.ui.graphics.Color(0xFFFFC9C9)  // Light red text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFF9999), // Stronger light red
            androidx.compose.ui.graphics.Color(0xFF991B1B)  // Dark red text
        )
        "sextile" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF1E3A8A), // Dark blue
            androidx.compose.ui.graphics.Color(0xFFBFDBFE)  // Light blue text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF93C5FD), // Stronger blue
            androidx.compose.ui.graphics.Color(0xFF1E3A8A)  // Dark blue text
        )
        "quincunx" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF6B21A8), // Dark purple
            androidx.compose.ui.graphics.Color(0xFFE9D5FF)  // Light purple text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFD8B4FE), // Stronger purple
            androidx.compose.ui.graphics.Color(0xFF581C87)  // Very dark purple text
        )
        "semisextile" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF155E75), // Dark cyan
            androidx.compose.ui.graphics.Color(0xFFCFFAFE)  // Light cyan text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF67E8F9), // Stronger cyan
            androidx.compose.ui.graphics.Color(0xFF164E63)  // Very dark cyan text
        )
        "semisquare" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF92400E), // Dark amber
            androidx.compose.ui.graphics.Color(0xFFFFE4B5)  // Light amber text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFFC966), // Stronger amber
            androidx.compose.ui.graphics.Color(0xFF78350F)  // Very dark amber text
        )
        "sesquisquare" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF854D0E), // Dark yellow/brown
            androidx.compose.ui.graphics.Color(0xFFFEF3C7)  // Light yellow text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFDE68A), // Stronger yellow
            androidx.compose.ui.graphics.Color(0xFF713F12)  // Very dark yellow/brown text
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
    // Get color for pattern badge
    val badgeColor = when (pattern.element ?: pattern.quality) {
        "Fire" -> androidx.compose.ui.graphics.Color(0xFFE74C3C) // Red
        "Earth" -> androidx.compose.ui.graphics.Color(0xFF27AE60) // Green
        "Air" -> androidx.compose.ui.graphics.Color(0xFF3498DB) // Blue
        "Water" -> androidx.compose.ui.graphics.Color(0xFF9B59B6) // Purple
        "Cardinal" -> androidx.compose.ui.graphics.Color(0xFFE67E22) // Orange
        "Fixed" -> androidx.compose.ui.graphics.Color(0xFF16A085) // Teal
        "Mutable" -> androidx.compose.ui.graphics.Color(0xFFF39C12) // Yellow-Orange
        else -> MaterialTheme.colorScheme.primary
    }

    // M3 Split Button style with soft outer edges, sharper connecting edges
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: Pattern name (60% width)
            Surface(
                modifier = Modifier
                    .weight(0.6f)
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
            }

            // Middle section: Element/Quality badge
            Surface(
                modifier = Modifier
                    .weight(0.25f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = badgeColor.copy(alpha = 0.2f)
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
            }

            // Third section: Planets count
            Surface(
                modifier = Modifier
                    .weight(0.15f)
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
                        text = "${pattern.planets.size}★",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Fourth section: Strength percentage
            Surface(
                modifier = Modifier
                    .weight(0.2f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = androidx.compose.ui.graphics.Color(0xFF7C3AED).copy(alpha = 0.15f),
                tonalElevation = 1.dp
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
        }
    }
}
