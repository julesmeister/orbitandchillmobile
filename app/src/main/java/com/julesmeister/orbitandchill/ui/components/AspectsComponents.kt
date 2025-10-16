package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData

@Composable
fun AspectsTable(chartData: NatalChartData) {
    var selectedAspect by remember { mutableStateOf<ChartAspect?>(null) }

    // Filter out celestial points - only show major planet aspects
    val celestialPoints = setOf(
        "vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith"
    )

    val filteredAspects = chartData.aspects.filter { aspect ->
        val planet1Lower = aspect.planet1.lowercase()
        val planet2Lower = aspect.planet2.lowercase()
        !celestialPoints.contains(planet1Lower) && !celestialPoints.contains(planet2Lower)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Planetary Aspects",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Display filtered aspects in adaptive split-button style
        if (filteredAspects.isEmpty()) {
            Text(
                text = "No planetary aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            filteredAspects.forEach { aspect ->
                AspectRow(
                    aspect = aspect,
                    onClick = { selectedAspect = aspect }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        AspectInfoDialog(
            aspect = aspect,
            onDismiss = { selectedAspect = null }
        )
    }
}

@Composable
fun AspectRow(
    aspect: ChartAspect,
    onClick: () -> Unit = {}
) {
    // Get color for aspect type
    val aspectColors = getAspectColors(aspect.aspect)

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
        // Left section: Planet pair (70% width)
        Surface(
            modifier = Modifier
                .weight(0.7f)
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
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Planet 1
                Text(
                    text = aspect.planet1.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Arrow
                Text(
                    text = "→",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Planet 2
                Text(
                    text = aspect.planet2.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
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

        // Right section: Orb and status
        Surface(
            modifier = Modifier
                .weight(0.3f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(
                topStart = 4.dp,      // Slightly sharp on connecting side
                bottomStart = 4.dp,   // Slightly sharp on connecting side
                topEnd = 16.dp,
                bottomEnd = 16.dp
            ),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 1.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${String.format("%.1f", aspect.orb)}°",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (aspect.applying) "Applying" else "Separating",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        }
    }
}

// Get pastel colors for different aspect types with proper contrast
@Composable
fun getAspectColors(aspectType: String): Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> {
    return when (aspectType.lowercase()) {
        "conjunction" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFD4B8), // Pastel Peach
            androidx.compose.ui.graphics.Color(0xFF8B4513) // Brown text
        )
        "opposition" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFB3BA), // Pastel Pink/Red
            androidx.compose.ui.graphics.Color(0xFF991B1B) // Dark red text
        )
        "trine" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFBBF7D0), // Pastel Green
            androidx.compose.ui.graphics.Color(0xFF166534) // Dark green text
        )
        "square" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFC9C9), // Pastel Light Red
            androidx.compose.ui.graphics.Color(0xFFB91C1C) // Dark red text
        )
        "sextile" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFBFDBFE), // Pastel Blue
            androidx.compose.ui.graphics.Color(0xFF1E3A8A) // Dark blue text
        )
        "quincunx" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFE9D5FF), // Pastel Purple
            androidx.compose.ui.graphics.Color(0xFF6B21A8) // Dark purple text
        )
        "semisextile" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFCFFAFE), // Pastel Cyan
            androidx.compose.ui.graphics.Color(0xFF155E75) // Dark cyan text
        )
        "semisquare" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFFE4B5), // Pastel Amber/Moccasin
            androidx.compose.ui.graphics.Color(0xFF92400E) // Dark amber text
        )
        "sesquisquare" -> Pair(
            androidx.compose.ui.graphics.Color(0xFFFEF3C7), // Pastel Yellow
            androidx.compose.ui.graphics.Color(0xFF854D0E) // Dark yellow/brown text
        )
        else -> Pair(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Composable
fun TransitsContent() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Transits Coming Soon",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Transit calculations will be available in a future update",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
