@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// ═════════════════════════════════════════════════════════════════════════════
// SHARED CAREER CARD COMPONENTS
// ImportanceBadge, InfoColumn, HouseRow, utility functions, color helpers
// ═════════════════════════════════════════════════════════════════════════════

// ── Importance Badge Component ──────────────────────────────────────────

@Composable
internal fun ImportanceBadge(
    importance: ImportanceLevel,
    modifier: Modifier = Modifier
) {
    val (text, color) = when (importance) {
        ImportanceLevel.CRITICAL -> "CRITICAL" to Color(0xFFD32F2F)
        ImportanceLevel.MAJOR -> "MAJOR" to Color(0xFF1976D2)
        ImportanceLevel.SUPPORTING -> "SUPPORTING" to Color(0xFF388E3C)
        ImportanceLevel.CONTEXTUAL -> "CONTEXT" to Color(0xFF757575)
    }

    Surface(
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.12f),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

internal enum class ImportanceLevel {
    CRITICAL, MAJOR, SUPPORTING, CONTEXTUAL
}

// ── Info Column Component ──────────────────────────────────────────────

@Composable
internal fun InfoColumn(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

// ── House Row Component (for Earth Triangle) ───────────────────────────

@Composable
internal fun HouseRow(
    houseNumber: Int,
    title: String,
    sign: String,
    element: String,
    planetCount: Int,
    description: String,
    isHighlighted: Boolean = false
) {
    val signColor = getSignColor(sign)
    val bgColor = if (isHighlighted) signColor.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceContainerLow

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = bgColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = signColor.copy(alpha = 0.2f),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "$houseNumber",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = signColor
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (isHighlighted) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = signColor.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "★ Key",
                                style = MaterialTheme.typography.labelSmall,
                                color = signColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = signColor.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = sign,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = signColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (planetCount > 0) {
                        Text(
                            text = "$planetCount planet${if (planetCount > 1) "s" else ""}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// ── Utility Functions ────────────────────────────────────────────────────

internal fun ordinalSuffix(number: Int): String = when (number) {
    1 -> "st"
    2 -> "nd"
    3 -> "rd"
    else -> "th"
}

// ── Color Helpers ───────────────────────────────────────────────────────

internal fun getElementColor(element: String): Color = when (element) {
    "Fire" -> Color(0xFFE53935)
    "Earth" -> Color(0xFF43A047)
    "Air" -> Color(0xFF1E88E5)
    "Water" -> Color(0xFF00897B)
    else -> Color(0xFF757575)
}

internal fun getSignColor(sign: String): Color = when (sign.lowercase()) {
    "aries" -> Color(0xFFE53935)
    "taurus" -> Color(0xFF43A047)
    "gemini" -> Color(0xFFFFB300)
    "cancer" -> Color(0xFF00897B)
    "leo" -> Color(0xFFE53935)
    "virgo" -> Color(0xFF43A047)
    "libra" -> Color(0xFF1E88E5)
    "scorpio" -> Color(0xFF00897B)
    "sagittarius" -> Color(0xFFFFB300)
    "capricorn" -> Color(0xFF43A047)
    "aquarius" -> Color(0xFF1E88E5)
    "pisces" -> Color(0xFF00897B)
    else -> Color(0xFF757575)
}

internal fun getPlanetColor(planet: String): Color = when (planet.lowercase()) {
    "sun" -> Color(0xFFFFA000)
    "moon" -> Color(0xFF78909C)
    "mercury" -> Color(0xFF8D6E63)
    "venus" -> Color(0xFFEC407A)
    "mars" -> Color(0xFFE53935)
    "jupiter" -> Color(0xFF7E57C2)
    "saturn" -> Color(0xFF5D4037)
    "uranus" -> Color(0xFF26C6DA)
    "neptune" -> Color(0xFF5C6BC0)
    "pluto" -> Color(0xFF8E24AA)
    else -> Color(0xFF757575)
}
