package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── M3 List Row with Icon ─────────────────────────────────────────────────────

@Composable
fun OrbitListRow(
    icon: @Composable () -> Unit,
    label: String,
    description: String = "",
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    trailing: @Composable () -> Unit = {},
) {
    val alpha = remember { Animatable(0f) }
    val translationX = remember { Animatable(-12f) }
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(250))
    }
    LaunchedEffect(Unit) {
        translationX.animateTo(
            0f,
            spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium)
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationX = translationX.value
            }
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = OrbitSpace16, vertical = OrbitSpace12),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon()
            Spacer(modifier = Modifier.width(OrbitSpace14))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    label,
                    fontSize = OrbitText16,
                    lineHeight = OrbitLineHeight16,
                    fontWeight = FontWeight.Medium,
                    color = OrbitOnSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (description.isNotBlank()) {
                    Text(
                        description,
                        fontSize = OrbitText13,
                        lineHeight = OrbitLineHeight13,
                        color = OrbitOnSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        Spacer(modifier = Modifier.width(OrbitSpace8))
        trailing()
    }
}

// ── M3 List Row with Initial ───────────────────────────────────────────────────

@Composable
fun OrbitListRowInitial(
    initial: String,
    initialColor: Color,
    initialBg: Color,
    label: String,
    description: String = "",
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    trailing: @Composable () -> Unit = {},
) {
    val alpha = remember { Animatable(0f) }
    val translationX = remember { Animatable(-12f) }
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(250))
    }
    LaunchedEffect(Unit) {
        translationX.animateTo(
            0f,
            spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium)
        )
    }

    val initialScale = remember { Animatable(0.6f) }
    LaunchedEffect(Unit) {
        initialScale.animateTo(
            1f,
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationX = translationX.value
            }
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = OrbitSpace16, vertical = OrbitSpace12),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(OrbitIcon44)
                    .graphicsLayer {
                        scaleX = initialScale.value
                        scaleY = initialScale.value
                    }
                    .clip(RoundedCornerShape(OrbitRadius14))
                    .background(initialBg)
                    // The initial duplicates the label, so keep it out of the screen-reader announcement.
                    .clearAndSetSemantics {},
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    initial.take(1).uppercase(),
                    fontSize = OrbitText20,
                    fontWeight = FontWeight.Bold,
                    color = initialColor,
                )
            }
            Spacer(modifier = Modifier.width(OrbitSpace14))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    label,
                    fontSize = OrbitText16,
                    lineHeight = OrbitLineHeight16,
                    fontWeight = FontWeight.Medium,
                    color = OrbitOnSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (description.isNotBlank()) {
                    Text(
                        description,
                        fontSize = OrbitText13,
                        lineHeight = OrbitLineHeight13,
                        color = OrbitOnSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        Spacer(modifier = Modifier.width(OrbitSpace8))
        trailing()
    }
}

// ── M3 List Divider ────────────────────────────────────────────────────────────

@Composable
fun OrbitListDivider() {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = expandHorizontally(
            expandFrom = Alignment.CenterHorizontally,
            animationSpec = tween(300),
        ) + fadeIn(tween(300)),
    ) {
        HorizontalDivider(
            color = OrbitOutlineSoft,
            thickness = 0.5.dp,
            modifier = Modifier.padding(horizontal = OrbitSpace16),
        )
    }
}
