@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.career.CareerPathScore
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Full screen display of all career paths with detailed scoring.
 * Navigated to from CareerPathsCard "More" button.
 */
@Composable
fun CareerPathsExpandedScreen(
    careerPaths: List<CareerPathScore>,
    onNavigateBack: () -> Unit
) {
    val accentColor = MaterialTheme.colorScheme.primary

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Work,
                            contentDescription = null,
                            tint = accentColor
                        )
                        Text(
                            text = "Career Paths",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Navigate back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "All career recommendations based on your astrological chart",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            itemsIndexed(careerPaths) { index, path ->
                CareerPathExpandedCard(
                    rank = index + 1,
                    careerType = path.careerType,
                    score = path.score,
                    description = path.description,
                    matchingFactors = path.matchingFactors,
                    accentColor = getPlanetColor(careerPathToPlanet(path.careerType))
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun CareerPathExpandedCard(
    rank: Int,
    careerType: String,
    score: Float,
    description: String,
    matchingFactors: List<String>,
    accentColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Rank badge
                Surface(
                    shape = CircleShape,
                    color = when (rank) {
                        1 -> Color(0xFFFFD700).copy(alpha = 0.2f)
                        2 -> Color(0xFFC0C0C0).copy(alpha = 0.2f)
                        3 -> Color(0xFFCD7F32).copy(alpha = 0.2f)
                        else -> accentColor.copy(alpha = 0.15f)
                    },
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "$rank",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = when (rank) {
                                1 -> Color(0xFFB8860B)
                                2 -> Color(0xFF808080)
                                3 -> Color(0xFF8B4513)
                                else -> accentColor
                            }
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = careerType,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                    )
                }
            }

            // Score bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LinearProgressIndicator(
                    progress = { score },
                    modifier = Modifier
                        .weight(1f)
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    color = accentColor
                )
                Text(
                    text = "${(score * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            }

            // Matching factors - show all with penalties first
            if (matchingFactors.isNotEmpty()) {
                val prioritizedFactors = matchingFactors.sortedBy { factor ->
                    if (factor.startsWith("⚠️")) 0 else 1
                }
                Text(
                    text = "Based on: ${prioritizedFactors.joinToString(", ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.9f),
                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                )
            }
        }
    }
}

private fun careerPathToPlanet(careerType: String): String {
    return when {
        careerType.contains("CEO", ignoreCase = true) ||
        careerType.contains("Executive", ignoreCase = true) ||
        careerType.contains("Director", ignoreCase = true) -> "Sun"
        careerType.contains("Doctor", ignoreCase = true) ||
        careerType.contains("Nurse", ignoreCase = true) ||
        careerType.contains("Healthcare", ignoreCase = true) -> "Moon"
        careerType.contains("Software", ignoreCase = true) ||
        careerType.contains("Data", ignoreCase = true) ||
        careerType.contains("Engineer", ignoreCase = true) ||
        careerType.contains("Technology", ignoreCase = true) -> "Mercury"
        careerType.contains("Designer", ignoreCase = true) ||
        careerType.contains("Artist", ignoreCase = true) ||
        careerType.contains("Fashion", ignoreCase = true) -> "Venus"
        careerType.contains("Founder", ignoreCase = true) ||
        careerType.contains("Entrepreneur", ignoreCase = true) ||
        careerType.contains("Construction", ignoreCase = true) -> "Mars"
        careerType.contains("Lawyer", ignoreCase = true) ||
        careerType.contains("Judge", ignoreCase = true) ||
        careerType.contains("Professor", ignoreCase = true) -> "Jupiter"
        careerType.contains("Manager", ignoreCase = true) ||
        careerType.contains("Analyst", ignoreCase = true) ||
        careerType.contains("Corporate", ignoreCase = true) -> "Saturn"
        careerType.contains("Innovation", ignoreCase = true) ||
        careerType.contains("Scientist", ignoreCase = true) ||
        careerType.contains("Research", ignoreCase = true) -> "Uranus"
        careerType.contains("Film", ignoreCase = true) ||
        careerType.contains("Music", ignoreCase = true) ||
        careerType.contains("Spiritual", ignoreCase = true) -> "Neptune"
        careerType.contains("Psychology", ignoreCase = true) ||
        careerType.contains("Investigation", ignoreCase = true) ||
        careerType.contains("Therapist", ignoreCase = true) -> "Pluto"
        else -> "Jupiter"
    }
}
