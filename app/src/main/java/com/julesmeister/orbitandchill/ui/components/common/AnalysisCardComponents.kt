@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.common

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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.components.OrbitPrimary

// ═════════════════════════════════════════════════════════════════════════════
// SHARED ANALYSIS CARD COMPONENTS
// Common UI patterns used by Career, Love, and other analysis tabs
// ═════════════════════════════════════════════════════════════════════════════

/**
 * Tab-section header with bold title, subtitle, and optional trailing content.
 * Used by Matrix, Astrocartography, and similar analysis tabs.
 */
@Composable
fun AnalysisSectionHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailingContent: @Composable (() -> Unit)? = null
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = OrbitPrimary
            )
            trailingContent?.invoke()
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = OrbitOnSurfaceVariant
        )
    }
}

/**
 * Standard card header with icon, title, and subtitle
 */
@Composable
fun AnalysisCardHeader(
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = color.copy(alpha = 0.18f),
            modifier = Modifier.size(34.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Large overview card header with circular indicator
 */
@Composable
fun OverviewCardHeader(
    title: String,
    subtitle: String,
    indicatorText: String,
    indicatorColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Surface(
            shape = CircleShape,
            color = indicatorColor.copy(alpha = 0.2f),
            modifier = Modifier.size(52.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = indicatorText,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = indicatorColor
                )
            }
        }
    }
}

/**
 * Detail section with label and content
 */
@Composable
fun DetailSection(
    label: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = content.takeIf { it.isNotBlank() } ?: "Not specified for this chart",
            style = MaterialTheme.typography.bodyMedium,
            color = if (content.isNotBlank()) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
        )
    }
}

/**
 * Info column for overview cards (icon + value + label)
 */
@Composable
fun InfoColumn(
    label: String,
    value: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = color.copy(alpha = 0.15f),
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/**
 * Simple text info column without icon
 */
@Composable
fun InfoColumnText(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/**
 * Clickable chip/badge for tags
 */
@Composable
fun AnalysisChip(
    text: String,
    color: Color,
    textColor: Color = color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = if (textColor == color) color.copy(alpha = 0.20f) else color
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = textColor,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

/**
 * Bullet point item with colored dot
 */
@Composable
fun BulletItem(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = color.copy(alpha = 0.3f),
            modifier = Modifier.size(6.dp)
        ) {}
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/**
 * Numbered action step item
 */
@Composable
fun ActionStepItem(
    number: Int,
    text: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = CircleShape,
            color = accentColor.copy(alpha = 0.15f),
            modifier = Modifier.size(24.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = number.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = accentColor,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
    }
}

/**
 * Category header with accent color
 */
@Composable
fun CategoryHeader(
    title: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = color,
        modifier = modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}

/**
 * Importance badge indicator
 */
@Composable
fun ImportanceBadge(
    importance: ImportanceLevel,
    modifier: Modifier = Modifier
) {
    val (text, color) = when (importance) {
        ImportanceLevel.CRITICAL -> "Critical" to Color(0xFFE53935)
        ImportanceLevel.MAJOR -> "Major" to Color(0xFFFB8C00)
        ImportanceLevel.SUPPORTING -> "Supporting" to Color(0xFF43A047)
        ImportanceLevel.CONTEXTUAL -> "Context" to Color(0xFF757575)
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

/**
 * Highlighted text in a surface
 */
@Composable
fun HighlightedText(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = OrbitCardBg
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = MaterialTheme.typography.bodyMedium.lineHeight,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        )
    }
}

/**
 * House row display with number, title, sign, and planet count
 */
@Composable
fun HouseRow(
    houseNumber: Int,
    title: String,
    sign: String,
    element: String,
    planetCount: Int,
    description: String,
    isHighlighted: Boolean = false
) {
    val elementColor = getElementColor(element)

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isHighlighted)
            elementColor.copy(alpha = 0.12f)
        else
            MaterialTheme.colorScheme.surfaceContainerLowest,
        border = if (isHighlighted)
            androidx.compose.foundation.BorderStroke(1.dp, elementColor.copy(alpha = 0.3f))
        else
            null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // House number
            Surface(
                shape = CircleShape,
                color = elementColor.copy(alpha = 0.2f),
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = houseNumber.toString(),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = elementColor
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = sign,
                        style = MaterialTheme.typography.bodySmall,
                        color = elementColor,
                        fontWeight = FontWeight.Medium
                    )
                }
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (planetCount > 0) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = elementColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "$planetCount planet${if (planetCount > 1) "s" else ""}",
                        style = MaterialTheme.typography.labelSmall,
                        color = elementColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// ENUMS AND HELPERS
// ═════════════════════════════════════════════════════════════════════════════

enum class ImportanceLevel {
    CRITICAL, MAJOR, SUPPORTING, CONTEXTUAL
}

fun getElementColor(element: String): Color {
    return when (element) {
        "Fire" -> Color(0xFFFF6B6B)
        "Earth" -> Color(0xFF66BB6A)
        "Air" -> Color(0xFF42A5F5)
        "Water" -> Color(0xFF29B6F6)
        else -> Color(0xFF9E9E9E)
    }
}

fun getPlanetColor(planet: String): Color {
    return when (planet) {
        "Sun" -> Color(0xFFFFB74D)
        "Moon" -> Color(0xFFFFF59D)
        "Mercury" -> Color(0xFF80CBC4)
        "Venus" -> Color(0xFFFF80AB)
        "Mars" -> Color(0xFFFF5252)
        "Jupiter" -> Color(0xFF9575CD)
        "Saturn" -> Color(0xFF90A4AE)
        "Uranus" -> Color(0xFF4DD0E1)
        "Neptune" -> Color(0xFF7986CB)
        "Pluto" -> Color(0xFF7B1FA2)
        else -> Color(0xFFB0BEC5)
    }
}

fun getSignColor(sign: String): Color {
    return when (sign) {
        "Aries" -> Color(0xFFFF5252)
        "Taurus" -> Color(0xFF66BB6A)
        "Gemini" -> Color(0xFFFFEB3B)
        "Cancer" -> Color(0xFF42A5F5)
        "Leo" -> Color(0xFFFFB74D)
        "Virgo" -> Color(0xFF8BC34A)
        "Libra" -> Color(0xFFF48FB1)
        "Scorpio" -> Color(0xFF7B1FA2)
        "Sagittarius" -> Color(0xFFFF9800)
        "Capricorn" -> Color(0xFF5D4037)
        "Aquarius" -> Color(0xFF00BCD4)
        "Pisces" -> Color(0xFF7986CB)
        else -> Color(0xFF9E9E9E)
    }
}

fun getModeColor(mode: String): Color {
    return when (mode) {
        "Cardinal" -> Color(0xFFEF5350)
        "Fixed" -> Color(0xFF66BB6A)
        "Mutable" -> Color(0xFF42A5F5)
        else -> Color(0xFF9E9E9E)
    }
}
