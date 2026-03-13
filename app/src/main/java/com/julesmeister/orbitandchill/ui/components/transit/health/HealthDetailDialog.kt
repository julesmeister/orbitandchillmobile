package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import com.julesmeister.orbitandchill.ui.components.DialogBlurredBackground

/**
 * Health Detail Dialog - Bubble Format
 * Shows comprehensive health information with animated bubbles
 */
@Composable
fun HealthDetailDialog(
    insight: HealthAstrologyService.HealthInsight,
    onDismiss: () -> Unit
) {
    val isSupported = insight.score > 0
    val needsAttention = insight.score < 0

    // Health-specific pastel colors with good contrast
    val (backgroundColor, textColor) = when {
        isSupported -> Color(0xFF86EFAC) to Color(0xFF052E16)
        needsAttention -> Color(0xFFFDE68A) to Color(0xFF78350F)
        else -> Color(0xFFC7D2FE) to Color(0xFF1E1B4B)
    }

    // Animation state for dialog
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    // Handle dismissal with animation
    fun dismissWithAnimation() {
        visible = false
    }

    // Wait for animation to complete before actually dismissing
    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(300)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            // Blurred animated background
            DialogBlurredBackground(color = backgroundColor)

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble
                HealthDetailHeader(
                    insight = insight,
                    backgroundColor = backgroundColor,
                    textColor = textColor,
                    onClose = { dismissWithAnimation() }
                )

                // Scrollable content with interpretation bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnatomyBubble(insight = insight, visible = visible)

                    CorrelationsBubble(insight = insight, visible = visible)

                    if (insight.totalAspects > 0) {
                        TransitInfluencesBubble(insight = insight, visible = visible)
                    }

                    if (insight.recommendations.isNotEmpty()) {
                        RecommendationsBubble(
                            recommendations = insight.recommendations,
                            visible = visible
                        )
                    }

                    DisclaimerBubble(visible = visible)

                    // Bottom padding for scrolling
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

/**
 * Header for the Health Detail Dialog
 * Shows body system icon, name, and close button
 */
@Composable
private fun HealthDetailHeader(
    insight: HealthAstrologyService.HealthInsight,
    backgroundColor: Color,
    textColor: Color,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        backgroundColor.copy(alpha = 0.95f),
                        backgroundColor.copy(alpha = 0.85f)
                    )
                ),
                shape = RoundedCornerShape(32.dp)
            )
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = insight.bodySystem.icon,
                    fontSize = 32.sp
                )
                Column {
                    Text(
                        text = insight.bodySystem.name.uppercase(),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                    Text(
                        text = "Health Astrology",
                        style = MaterialTheme.typography.titleMedium,
                        color = textColor.copy(alpha = 0.9f)
                    )
                }
            }
            Surface(
                onClick = onClose,
                shape = CircleShape,
                color = textColor.copy(alpha = 0.2f)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = textColor,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
