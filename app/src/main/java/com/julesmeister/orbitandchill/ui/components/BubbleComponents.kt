package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/**
 * Shared animated bubble component for dialogs
 *
 * Features:
 * - Spring animation entrance (scale + fade)
 * - Alternating top corner design (5dp vs 32dp)
 * - Responds to dialog visibility for closing animation
 * - Radial gradient background
 */
@Composable
fun AnimatedBubble(
    modifier: Modifier = Modifier,
    color: Color,
    delay: Long = 50,
    straightEdgeOnLeft: Boolean = false,
    dialogVisible: Boolean = true,
    content: @Composable () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (visible && dialogVisible) 1f else 0.8f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ), label = "bubble scale"
    )
    val alpha by animateFloatAsState(
        targetValue = if (visible && dialogVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 400), label = "bubble alpha"
    )

    LaunchedEffect(Unit) {
        delay(delay)
        visible = true
    }

    Box(
        modifier = modifier
            .scale(scale)
            .alpha(alpha)
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        color.copy(alpha = 0.95f),
                        color.copy(alpha = 0.85f)
                    )
                ),
                shape = if (straightEdgeOnLeft) {
                    RoundedCornerShape(
                        topStart = 5.dp,
                        bottomStart = 32.dp,
                        topEnd = 32.dp,
                        bottomEnd = 32.dp
                    )
                } else {
                    RoundedCornerShape(
                        topStart = 32.dp,
                        bottomStart = 32.dp,
                        topEnd = 5.dp,
                        bottomEnd = 32.dp
                    )
                }
            )
            .padding(24.dp)
    ) {
        content()
    }
}
