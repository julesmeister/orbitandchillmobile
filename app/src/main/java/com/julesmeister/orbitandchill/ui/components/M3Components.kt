package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.sin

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
