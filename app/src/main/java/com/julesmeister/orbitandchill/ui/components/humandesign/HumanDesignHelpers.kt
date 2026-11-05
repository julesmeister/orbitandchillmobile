package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignType
import com.julesmeister.orbitandchill.ui.components.OrbitAccent

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN UI HELPERS
// Shared helper functions for Human Design card components
// ═════════════════════════════════════════════════════════════════════════════

/**
 * Importance levels for Human Design factors
 */
internal enum class ImportanceLevel {
    CRITICAL, MAJOR, SUPPORTING
}

/**
 * Badge showing importance level - same pattern as Career tab
 */
@Composable
internal fun ImportanceBadge(importance: ImportanceLevel) {
    val (text, color) = when (importance) {
        ImportanceLevel.CRITICAL -> "Critical" to MaterialTheme.colorScheme.error
        ImportanceLevel.MAJOR -> "Major" to MaterialTheme.colorScheme.primary
        ImportanceLevel.SUPPORTING -> "Supporting" to OrbitAccent.Teal
    }

    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

/**
 * Info column for displaying key-value pairs
 */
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

/**
 * Header with circular icon - used across all HD cards
 */
@Composable
internal fun CardHeader(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String? = null,
    importance: ImportanceLevel? = null,
    accentColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = accentColor.copy(alpha = 0.18f),
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                icon()
            }
        }

        Column(modifier = Modifier.weight(1f, fill = false)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        importance?.let { ImportanceBadge(it) }
    }
}

/**
 * Section header with divider lines - same pattern as Career tab
 */
@Composable
internal fun CategoryHeader(title: String, color: Color = MaterialTheme.colorScheme.primary) {
    Column {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = color.copy(alpha = 0.5f),
                thickness = 1.dp
            )
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = color.copy(alpha = 0.5f),
                thickness = 1.dp
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}

/**
 * Subsection with tinted background
 */
@Composable
internal fun Subsection(
    title: String? = null,
    icon: @Composable (() -> Unit)? = null,
    accentColor: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = accentColor.copy(alpha = 0.1f)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (title != null || icon != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    icon?.invoke()
                    title?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = accentColor
                        )
                    }
                }
            }
            content()
        }
    }
}

/**
 * Get color for Human Design Type
 */
internal fun getTypeColor(type: HumanDesignType): Color = when (type) {
    HumanDesignType.MANIFESTOR -> Color(0xFF7C3AED)
    HumanDesignType.GENERATOR -> Color(0xFF059669)
    HumanDesignType.MANIFESTING_GENERATOR -> Color(0xFFD97706)
    HumanDesignType.PROJECTOR -> Color(0xFFDB2777)
    HumanDesignType.REFLECTOR -> Color(0xFF0284C7)
}

/**
 * Get emoji/icon symbol for Type
 */
internal fun getTypeSymbol(type: HumanDesignType): String = when (type) {
    HumanDesignType.MANIFESTOR -> "☉"
    HumanDesignType.GENERATOR -> "⚡"
    HumanDesignType.MANIFESTING_GENERATOR -> "✦"
    HumanDesignType.PROJECTOR -> "◉"
    HumanDesignType.REFLECTOR -> "◎"
}

/**
 * Get color for Center
 */
internal fun getCenterColor(centerName: String): Color = when (centerName) {
    "Head" -> Color(0xFF7E57C2)
    "Ajna" -> Color(0xFF1E88E5)
    "Throat" -> Color(0xFF0097A7)
    "G Center" -> Color(0xFFB45309)
    "Heart" -> Color(0xFFE64A19)
    "Sacral" -> Color(0xFFEF6C00)
    "Spleen" -> Color(0xFF388E3C)
    "Solar Plexus" -> Color(0xFFC2185B)
    "Root" -> Color(0xFFD84315)
    else -> Color(0xFF607D8B)
}
