package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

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
