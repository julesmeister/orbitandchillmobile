package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// ── Reused Helpers from Profections ───────────────────────────────────

internal fun getSignColor(sign: String): Color = when (sign) {
    "Aries" -> Color(0xFFEF5350)
    "Taurus" -> Color(0xFF66BB6A)
    "Gemini" -> Color(0xFFFDD835)
    "Cancer" -> Color(0xFF90CAF9)
    "Leo" -> Color(0xFFFF9800)
    "Virgo" -> Color(0xFF8D6E63)
    "Libra" -> Color(0xFFEC407A)
    "Scorpio" -> Color(0xFF7E57C2)
    "Sagittarius" -> Color(0xFFAB47BC)
    "Capricorn" -> Color(0xFF546E7A)
    "Aquarius" -> Color(0xFF29B6F6)
    "Pisces" -> Color(0xFF26A69A)
    else -> Color(0xFF90A4AE)
}

internal fun getPlanetColor(planet: String): Color = when (planet) {
    "Sun" -> Color(0xFFFDD835)
    "Moon" -> Color(0xFFBDBDBD)
    "Mercury" -> Color(0xFF4FC3F7)
    "Venus" -> Color(0xFFFF80AB)
    "Mars" -> Color(0xFFEF5350)
    "Jupiter" -> Color(0xFFBA68C8)
    "Saturn" -> Color(0xFF90A4AE)
    "Uranus" -> Color(0xFF4DD0E1)
    "Neptune" -> Color(0xFF7E57C2)
    "Pluto" -> Color(0xFFAB47BC)
    else -> Color(0xFF90A4AE)
}

internal fun getElementColor(element: String): Color = when (element) {
    "Fire" -> Color(0xFFEF5350)
    "Earth" -> Color(0xFF66BB6A)
    "Air" -> Color(0xFF29B6F6)
    "Water" -> Color(0xFF7E57C2)
    else -> Color(0xFF90A4AE)
}

internal fun ordinalSuffix(n: Int): String = when {
    n % 100 in 11..13 -> "th"
    n % 10 == 1 -> "st"
    n % 10 == 2 -> "nd"
    n % 10 == 3 -> "rd"
    else -> "th"
}

@Composable
internal fun InfoColumn(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

// ── Career-Specific Progress Bar ──────────────────────────────────────

@Composable
internal fun CareerProgressBar(
    label: String,
    score: Float,
    color: Color,
    showPercentage: Boolean = true,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = score,
        animationSpec = tween(800),
        label = "progress"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (showPercentage) {
                Text(
                    text = "${(score * 100).toInt()}%",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            }
        }

        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            color = color
        )
    }
}

// ── Career Path Card ───────────────────────────────────────────────────

@Composable
internal fun CareerPathCard(
    rank: Int,
    careerType: String,
    score: Float,
    description: String,
    matchingFactors: List<String>,
    accentColor: Color
) {
    val animatedProgress by animateFloatAsState(
        targetValue = score,
        animationSpec = tween(1000),
        label = "careerScore"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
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
                    modifier = Modifier.size(36.dp)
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
                        style = MaterialTheme.typography.titleSmall,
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

            // Score progress bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    color = accentColor
                )
                Text(
                    text = "${(score * 100).toInt()}%",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            }

            // Matching factors chips
            if (matchingFactors.isNotEmpty()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    matchingFactors.take(2).forEach { factor ->
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = accentColor.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = factor,
                                style = MaterialTheme.typography.labelSmall,
                                color = accentColor.copy(alpha = 0.9f),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

// ── Environment Dimension Card ─────────────────────────────────────────

@Composable
internal fun EnvironmentDimensionCard(
    label: String,
    score: Float,
    lowLabel: String,
    highLabel: String,
    color: Color
) {
    val animatedProgress by animateFloatAsState(
        targetValue = score,
        animationSpec = tween(800),
        label = "envProgress"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${(score * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }

        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            color = color
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = lowLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = highLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ── Element Balance Bar ───────────────────────────────────────────────

@Composable
internal fun ElementBalanceBar(
    element: String,
    percentage: Float,
    isDominant: Boolean
) {
    val color = getElementColor(element)
    val animatedProgress by animateFloatAsState(
        targetValue = percentage,
        animationSpec = tween(800),
        label = "elementProgress"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Element icon
        Surface(
            shape = CircleShape,
            color = if (isDominant) color.copy(alpha = 0.25f) else color.copy(alpha = 0.15f),
            modifier = Modifier.size(32.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = element.first().toString(),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (isDominant) color else color.copy(alpha = 0.7f)
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = element,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = if (isDominant) FontWeight.Bold else FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${(percentage * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (isDominant) FontWeight.Bold else FontWeight.Normal,
                    color = if (isDominant) color else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(2.5.dp)),
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                color = color.copy(alpha = if (isDominant) 1f else 0.6f)
            )
        }

        if (isDominant) {
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = color.copy(alpha = 0.2f)
            ) {
                Text(
                    text = "★",
                    style = MaterialTheme.typography.labelSmall,
                    color = color,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}
