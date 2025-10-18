package com.julesmeister.orbitandchill.ui.components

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

/**
 * Dialog showing details for a single transit aspect in bubble format
 */
@Composable
fun TransitAspectDialog(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onDismiss: () -> Unit
) {
    // Get interpretation and aspect colors
    val fullInterpretation = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
        transitAspect.transitingPlanet,
        transitAspect.natalPlanet,
        transitAspect.aspectType
    )
    val aspectColors = getAspectColors(transitAspect.aspectType)

    // Parse interpretation to separate main text from timing/phases
    val (interpretation, timing) = remember(fullInterpretation) {
        // For now, use the full interpretation as main text
        // In the future, we can split by sections if transit interpretations have them
        fullInterpretation to ""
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
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                aspectColors.first.copy(alpha = 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble - fully rounded
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    aspectColors.first.copy(alpha = 0.95f),
                                    aspectColors.first.copy(alpha = 0.85f)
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
                        Column(modifier = Modifier.weight(1f)) {
                            // Transit aspect title with "T" prefix for transiting
                            Text(
                                text = "T ${transitAspect.transitingPlanet.replaceFirstChar { it.uppercase() }} ${transitAspect.aspectType.replaceFirstChar { it.uppercase() }} N ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = aspectColors.second
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Orb: ${String.format("%.1f", transitAspect.orb)}°",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = if (transitAspect.applying) "Applying" else "Separating",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                            }
                            // Add exact date if available
                            transitAspect.exactDate?.let { exactDate ->
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Exact: ${exactDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"))}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = aspectColors.second.copy(alpha = 0.8f)
                                )
                            }
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = aspectColors.second.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = aspectColors.second,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with interpretation bubble(s)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Main interpretation bubble
                    if (interpretation.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "🌟 Transit Meaning",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1a1a1a)
                                )
                                Text(
                                    text = interpretation,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF1a1a1a),
                                    lineHeight = 24.sp
                                )
                            }
                        }
                    }

                    // Transit characteristics bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE0F2FE),
                        delay = 200,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "⏱️ Transit Characteristics",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0C4A6E)
                            )
                            Text(
                                text = "• Transiting Planet: ${transitAspect.transitingPlanet.replaceFirstChar { it.uppercase() }} (currently in the sky)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "• Natal Planet: ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }} (your birth chart)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "• Aspect Type: ${transitAspect.aspectType.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "• Status: ${if (transitAspect.applying) "Building toward exact" else "Moving away from exact"}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
