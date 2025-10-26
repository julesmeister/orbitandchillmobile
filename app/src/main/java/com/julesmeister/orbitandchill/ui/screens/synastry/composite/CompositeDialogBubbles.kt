package com.julesmeister.orbitandchill.ui.screens.synastry.composite

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ChartAspect

/**
 * Animated bubble component for composite planet dialog
 */
@Composable
fun AnimatedBubble(
    delay: Int,
    alignRight: Boolean,
    visible: Boolean,
    content: @Composable () -> Unit
) {
    val animatedAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 300,
            delayMillis = delay
        ), label = ""
    )

    val animatedOffset by animateDpAsState(
        targetValue = if (visible) 0.dp else 20.dp,
        animationSpec = tween(
            durationMillis = 300,
            delayMillis = delay
        ), label = ""
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .offset(y = animatedOffset)
            .graphicsLayer(alpha = animatedAlpha),
        contentAlignment = if (alignRight) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(0.92f),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            shape = RoundedCornerShape(
                topStart = if (alignRight) 20.dp else 4.dp,
                topEnd = if (alignRight) 4.dp else 20.dp,
                bottomStart = 20.dp,
                bottomEnd = 20.dp
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            content()
        }
    }
}

/**
 * Bubble showing composite planet placement interpretation
 */
@Composable
fun CompositePlacementBubble(
    planetName: String,
    sign: String,
    houseNumber: Int,
    visible: Boolean
) {
    val interpretation = com.julesmeister.orbitandchill.service.CompositeInterpretationService
        .getFullCompositeInterpretation(planetName, sign, houseNumber)

    AnimatedBubble(
        delay = 0,
        alignRight = false,
        visible = visible
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "In the Relationship",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6B21A8)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = interpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF374151),
                lineHeight = 20.sp
            )
        }
    }
}

/**
 * Bubble showing aspects for a composite planet
 */
@Composable
fun CompositeAspectsBubble(
    planetAspects: List<ChartAspect>,
    onAspectClick: (ChartAspect) -> Unit,
    delay: Int,
    visible: Boolean
) {
    AnimatedBubble(
        delay = delay,
        alignRight = true,
        visible = visible
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Aspects (${planetAspects.size})",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6B21A8)
            )
            Spacer(modifier = Modifier.height(12.dp))
            planetAspects.forEach { aspect ->
                // Calculate score for each aspect
                val score = com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(aspect).score
                com.julesmeister.orbitandchill.ui.components.AspectRow(
                    aspect = aspect,
                    score = score,
                    isTablet = false,
                    onClick = { onAspectClick(aspect) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
