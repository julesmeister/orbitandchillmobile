package com.julesmeister.orbitandchill.ui.screens.synastry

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
import com.julesmeister.orbitandchill.service.SynastryInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SynastryAspectInfoDialog(
    person1Name: String,
    person2Name: String,
    aspect: SynastryAspect,
    onDismiss: () -> Unit
) {
    val synastryInterpretation = SynastryInterpretationService.getSynastryInterpretation(
        aspect.person1Planet,
        aspect.person2Planet,
        aspect.aspect
    )

    val aspectColors = com.julesmeister.orbitandchill.ui.components.getAspectColors(aspect.aspect)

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
                // Floating header bubble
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
                            // Person names
                            Text(
                                text = "$person1Name ↔ $person2Name",
                                style = MaterialTheme.typography.titleMedium,
                                color = aspectColors.second.copy(alpha = 0.8f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            // Aspect description
                            Text(
                                text = "${aspect.person1Planet} ${aspect.aspect} ${aspect.person2Planet}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = aspectColors.second
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Orb: ${String.format("%.1f", aspect.orb)}°",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                                if (synastryInterpretation != null) {
                                    Text(
                                        text = synastryInterpretation.relationshipTheme,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = aspectColors.second.copy(alpha = 0.9f)
                                    )
                                }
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

                // Scrollable content with interpretation bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (synastryInterpretation != null) {
                        // Main interpretation bubble
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "💫 Relationship Dynamic",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1a1a1a)
                                )
                                Text(
                                    text = parseMarkdownBold(synastryInterpretation.interpretation),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF1a1a1a),
                                    lineHeight = 24.sp
                                )
                            }
                        }

                        // Strengths bubble
                        if (synastryInterpretation.strengths.isNotEmpty()) {
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFFE8F5E9),
                                delay = 200,
                                straightEdgeOnLeft = true,
                                dialogVisible = visible
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text(
                                        text = "💚 Strengths",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1B5E20)
                                    )
                                    synastryInterpretation.strengths.forEach { strength ->
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Text(
                                                text = "•",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color(0xFF2E7D32)
                                            )
                                            Text(
                                                text = parseMarkdownBold(strength),
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color(0xFF2E7D32),
                                                lineHeight = 22.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Challenges bubble
                        if (synastryInterpretation.challenges.isNotEmpty()) {
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFFFFEDCC),
                                delay = 300,
                                straightEdgeOnLeft = false,
                                dialogVisible = visible
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text(
                                        text = "⚠️ Challenges to Navigate",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFBF360C)
                                    )
                                    synastryInterpretation.challenges.forEach { challenge ->
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Text(
                                                text = "•",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color(0xFFD84315)
                                            )
                                            Text(
                                                text = parseMarkdownBold(challenge),
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color(0xFFD84315),
                                                lineHeight = 22.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        // No interpretation available
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "🔮 Aspect Information",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1a1a1a)
                                )
                                Text(
                                    text = "This is a ${aspect.aspect} aspect between ${aspect.person1Planet} and ${aspect.person2Planet}. The interpretation for this specific synastry aspect will be added soon.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF666666),
                                    lineHeight = 24.sp
                                )
                            }
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
