package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.selection.selectable
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── M3 Status Badge ────────────────────────────────────────────────────────────

@Composable
fun OrbitStatusBadge(
    text: String,
    color: Color,
    containerColor: Color,
    icon: ImageVector? = null,
) {
    val scale = remember { Animatable(0.7f) }
    val alpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        scale.animateTo(
            1f,
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
        )
    }
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(200))
    }

    Box(
        modifier = Modifier
            .graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
                this.alpha = alpha.value
            }
            .clip(RoundedCornerShape(OrbitRadiusPill))
            .background(containerColor)
            .padding(horizontal = OrbitSpace10, vertical = OrbitSpace4),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) {
                Icon(icon, null, tint = color, modifier = Modifier.size(OrbitIcon13))
                Spacer(modifier = Modifier.width(OrbitSpace4))
            }
            Text(
                text,
                fontSize = OrbitText11,
                fontWeight = FontWeight.SemiBold,
                color = color,
            )
        }
    }
}

// ── Tonal Badge ────────────────────────────────────────────────────────────────

@Composable
fun OrbitTonalBadge(text: String, icon: ImageVector, color: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(OrbitRadius6))
            .background(color.copy(alpha = OrbitAlphaSoft))
            .padding(horizontal = OrbitSpace8, vertical = OrbitSpace3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, modifier = Modifier.size(OrbitIcon13), tint = color.readableOnLight())
        Spacer(modifier = Modifier.width(OrbitSpace4))
        Text(
            text,
            fontSize = OrbitText11,
            fontWeight = FontWeight.SemiBold,
            color = color.readableOnLight(),
            maxLines = 1,
        )
    }
}

// ── Badge Row ──────────────────────────────────────────────────────────────────

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OrbitBadgeRow(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(OrbitSpace6),
        verticalArrangement = Arrangement.spacedBy(OrbitSpace4),
    ) {
        content()
    }
}

// ── Segmented Selector ─────────────────────────────────────────────────────────

@Composable
fun OrbitSegmentedSelector(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    accentColor: Color? = null,
) {
    val selectedIndex = options.indexOf(selected).coerceAtLeast(0)
    val spacing = OrbitSpace3

    val density = LocalDensity.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(OrbitRadius12))
            .background(OrbitSelectorBg)
            .padding(spacing),
    ) {
        // Invisible labels row to set height
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(spacing),
        ) {
            options.forEach {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = OrbitSpace10),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(it, fontSize = OrbitText14, color = OrbitTransparent)
                }
            }
        }

        // Animated sliding indicator
        BoxWithConstraints(modifier = Modifier.matchParentSize()) {
            val containerPx = with(density) { maxWidth.toPx() }
            val totalSpacingPx = with(density) { (spacing * (options.size - 1)).toPx() }
            val itemPx = (containerPx - totalSpacingPx) / options.size
            val spacingPx = with(density) { spacing.toPx() }

            val animatedOffset by animateFloatAsState(
                targetValue = selectedIndex * (itemPx + spacingPx),
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                ),
                label = "selector_offset",
            )

            Box(
                modifier = Modifier
                    .offset(x = with(density) { animatedOffset.toDp() })
                    .width(with(density) { itemPx.toDp() })
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(OrbitRadius9))
                    .background(OrbitWhite),
            )
        }

        // Visible labels on top
        Row(
            modifier = Modifier.matchParentSize(),
            horizontalArrangement = Arrangement.spacedBy(spacing),
        ) {
            options.forEach { option ->
                val isSelected = option == selected
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(OrbitRadius9))
                        .selectable(selected = isSelected, role = Role.RadioButton, onClick = { onSelect(option) }),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = option,
                        fontSize = OrbitText14,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (isSelected) (accentColor ?: OrbitOnSurface) else OrbitOnSurfaceVariant,
                    )
                }
            }
        }
    }
}

// ── Section Label ──────────────────────────────────────────────────────────────

@Composable
fun OrbitSectionLabel(
    icon: ImageVector,
    title: String,
    color: Color = OrbitPrimaryLabel,
) {
    val alpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(300))
    }

    Row(
        modifier = Modifier
            .graphicsLayer { this.alpha = alpha.value }
            .padding(horizontal = OrbitSpace20, vertical = OrbitSpace6),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = color, modifier = Modifier.size(OrbitIcon18))
        Spacer(modifier = Modifier.width(OrbitSpace8))
        Text(
            title,
            fontSize = OrbitText14,
            fontWeight = FontWeight.SemiBold,
            color = color.readableOnLight(),
            letterSpacing = 0.5.sp,
        )
    }
}
