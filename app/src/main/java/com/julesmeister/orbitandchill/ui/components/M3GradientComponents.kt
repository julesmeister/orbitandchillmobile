package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// ── Gradient Type Enum ─────────────────────────────────────────────────────────

enum class GradientType {
    PRIMARY,    // Blue/teal - default
    FIRE,       // Red/orange
    EARTH,      // Yellow/amber
    METAL,      // Silver/gray
    WOOD,       // Brown/green
    WATER       // Blue/navy
}

// ── Gradient Box Variants ──────────────────────────────────────────────────────

/**
 * Subtle gradient background box - for cards like Day Master, Main Palace
 */
@Composable
fun GradientBox(
    modifier: Modifier = Modifier,
    gradientType: GradientType = GradientType.PRIMARY,
    content: @Composable () -> Unit
) {
    val colors = when (gradientType) {
        GradientType.PRIMARY -> listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)
        )
        GradientType.FIRE -> listOf(
            Color(0xFFFF6B6B).copy(alpha = 0.15f),
            Color(0xFFFFAA00).copy(alpha = 0.15f)
        )
        GradientType.EARTH -> listOf(
            Color(0xFFB8860B).copy(alpha = 0.15f),
            Color(0xFFDAA520).copy(alpha = 0.15f)
        )
        GradientType.METAL -> listOf(
            Color(0xFFB0B0B0).copy(alpha = 0.15f),
            Color(0xFFE0E0E0).copy(alpha = 0.15f)
        )
        GradientType.WOOD -> listOf(
            Color(0xFF8B4513).copy(alpha = 0.15f),
            Color(0xFF228B22).copy(alpha = 0.15f)
        )
        GradientType.WATER -> listOf(
            Color(0xFF4169E1).copy(alpha = 0.15f),
            Color(0xFF1E90FF).copy(alpha = 0.15f)
        )
    }
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.linearGradient(colors = colors))
            .padding(20.dp),
        content = { content() }
    )
}

/**
 * Smaller gradient box for pillar cells
 */
@Composable
fun GradientBoxSmall(
    modifier: Modifier = Modifier,
    gradientType: GradientType = GradientType.PRIMARY,
    content: @Composable () -> Unit
) {
    val colors = when (gradientType) {
        GradientType.PRIMARY -> listOf(
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f),
            MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f)
        )
        GradientType.FIRE -> listOf(
            Color(0xFFFFE4E1).copy(alpha = 0.8f),
            Color(0xFFFFF0DB).copy(alpha = 0.6f)
        )
        GradientType.EARTH -> listOf(
            Color(0xFFFFF8DC).copy(alpha = 0.8f),
            Color(0xFFFAF0E6).copy(alpha = 0.6f)
        )
        GradientType.METAL -> listOf(
            Color(0xFFF5F5F5).copy(alpha = 0.8f),
            Color(0xFFE8E8E8).copy(alpha = 0.6f)
        )
        GradientType.WOOD -> listOf(
            Color(0xFFF5F5DC).copy(alpha = 0.8f),
            Color(0xFFEFEFE0).copy(alpha = 0.6f)
        )
        GradientType.WATER -> listOf(
            Color(0xFFE6F2FF).copy(alpha = 0.8f),
            Color(0xFFCCE5FF).copy(alpha = 0.6f)
        )
    }
    
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.linearGradient(colors = colors))
            .padding(12.dp),
        content = { content() }
    )
}

/**
 * Gradient card variant for data displays like Four Pillars
 */
@Composable
fun GradientCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = OrbitTransparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = OrbitAlphaMuted),
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                content = content
            )
        }
    }
}

/**
 * Gradient header card - used for prominent section headers
 */
@Composable
fun GradientHeaderCard(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.tertiaryContainer
                    )
                )
            )
            .padding(20.dp)
    ) {
        Column {
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = OrbitAlphaHelper)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Bold
                )
            } else {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
