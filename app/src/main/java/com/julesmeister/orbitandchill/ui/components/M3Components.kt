package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import kotlin.math.sin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults

// ── Orbit-themed M3 Color Palette ──────────────────────────────────────────────
//
// Shared color constants used across all M3 component files:
//   - M3CardComponents.kt       (OrbitListCard, OrbitDashboardCard)
//   - M3ListRowComponents.kt    (OrbitListRow, OrbitListRowInitial, OrbitListDivider)
//   - M3BadgeSelectorComponents.kt (badges, segmented selector, section label)

val OrbitOnSurface = Color(0xFF1E293B)
val OrbitOnSurfaceVariant = Color(0xFF64748B)
val OrbitOutline = Color(0xFFE2E8F0)
val OrbitSelectorBg = Color(0xFFE8EDF2)
val OrbitSurfaceBg = Color(0xFFF1F5F9)
val OrbitPrimary = Color(0xFF6366F1)
val OrbitPrimaryContainer = Color(0xFFE0E7FF)
val OrbitCardBg = Color(0xFF5C6BC0).copy(alpha = 0.12f)

val OrbitCardGradientColors = listOf(Color(0xFF5C6BC0).copy(alpha = 0.08f), Color(0xFF5C6BC0).copy(alpha = 0.12f))

@Composable
fun OrbitGradientCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.verticalGradient(OrbitCardGradientColors))
            .padding(contentPadding)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            content = content
        )
    }
}

// ── Tight Line Heights ─────────────────────────────────────────────────────────
// Use these for title/subtitle pairs in list rows so lines sit closer together
// than Compose defaults (~fontSize + 8sp) without touching.
// Formula: fontSize + 4sp.

val OrbitLineHeight11 = 15.sp   // for 11.sp text
val OrbitLineHeight12 = 16.sp   // for 12.sp text
val OrbitLineHeight13 = 17.sp   // for 13.sp text
val OrbitLineHeight15 = 19.sp   // for 15.sp text
val OrbitLineHeight16 = 20.sp   // for 16.sp text
val OrbitLineHeight18 = 22.sp   // for 18.sp text

/** Convenience: returns a tight lineHeight for the given fontSize (fontSize + 4 sp). */
fun orbitLineHeight(fontSize: TextUnit): TextUnit = (fontSize.value + 4).sp

// ── M3 Info Button ─────────────────────────────────────────────────────────────

/**
 * Reusable info button for navigating to detailed explanation screens
 * Used in Bazi Four Pillars, Qimen Nine Palaces, and other sections
 */
@Composable
fun OrbitInfoButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
    contentDescription: String = "Learn more"
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = contentDescription,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp)
        )
    }
}

// ── M3 Tonal Action Button ────────────────────────────────────────────────────

@Composable
fun OrbitTonalActionButton(
    icon: ImageVector,
    onClick: () -> Unit,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    iconSize: Dp = 18.dp,
    cornerRadius: Dp = 10.dp,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(tint.copy(alpha = 0.12f))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(iconSize), tint = tint)
    }
}

// ── M3 Icon Box ────────────────────────────────────────────────────────────────

@Composable
fun OrbitIconBox(
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    cornerRadius: Dp = 12.dp,
    bgAlpha: Float = 0.10f,
    backgroundColor: Color? = null,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(backgroundColor ?: tint.copy(alpha = bgAlpha)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(iconSize), tint = tint)
    }
}

// ── Wavy Divider ──────────────────────────────────────────────────────────────

/**
 * Wavy divider composable - draws a sinusoidal wave line
 * Based on LifeStory styling: amplitude=3.dp, wavelength=20.dp
 */
@Composable
fun WavyDivider(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
    amplitude: Dp = 3.dp,
    wavelength: Dp = 20.dp,
    strokeWidth: Dp = 2.dp
) {
    val amplitudePx = with(LocalDensity.current) { amplitude.toPx() }
    val wavelengthPx = with(LocalDensity.current) { wavelength.toPx() }
    val strokeWidthPx = with(LocalDensity.current) { strokeWidth.toPx() }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height((amplitude * 2) + 4.dp)
    ) {
        val width = size.width
        val height = size.height
        val centerY = height / 2

        val path = Path().apply {
            moveTo(0f, centerY)

            var x = 0f
            while (x < width) {
                val y = centerY + sin((x / wavelengthPx) * 2 * kotlin.math.PI).toFloat() * amplitudePx
                lineTo(x, y)
                x += 4f // Step size for smooth curve
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round)
        )
    }
}

// ── Card Section Header ──────────────────────────────────────────────────────

/**
 * Compact section header for use inside cards
 * Small icon box + title with accent color, clearly separates card subsections
 */
@Composable
fun CardSectionHeader(
    icon: ImageVector,
    title: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = color
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = color
        )
    }
}

// ── Gradient Box Variants ──────────────────────────────────────────────────────────────

enum class GradientType {
    PRIMARY,    // Blue/teal - default
    FIRE,       // Red/orange
    EARTH,      // Yellow/amber
    METAL,      // Silver/gray
    WOOD,       // Brown/green
    WATER       // Blue/navy
}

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
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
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
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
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

// ── M3 Switch ─────────────────────────────────────────────────────────────────

/**
 * Standard Orbit-themed Switch component.
 * Uses OrbitPrimary for the checked state and follows the M3 design system.
 *
 * Used primarily in Settings and toggle-based configuration screens.
 *
 * @param checked Whether the switch is on
 * @param onCheckedChange Callback when the switch state changes
 * @param modifier Modifier for the switch
 * @param enabled Whether the switch is interactive
 */
@Composable
fun OrbitSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedThumbColor = Color.White,
            checkedTrackColor = OrbitPrimary,
            checkedBorderColor = OrbitPrimary,
            uncheckedThumbColor = Color.White,
            uncheckedTrackColor = OrbitOutline.copy(alpha = 0.5f),
            uncheckedBorderColor = OrbitOutline,
        )
    )
}
