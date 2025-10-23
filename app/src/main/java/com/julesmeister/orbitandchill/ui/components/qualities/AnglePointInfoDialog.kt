package com.julesmeister.orbitandchill.ui.components.qualities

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
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnglePointInfoDialog(
    point: PlanetPosition,
    onDismiss: () -> Unit
) {
    // Get interpretation from service, or use RisingSignInterpretationService for Ascendant
    val interpretation = if (point.name.uppercase() == "ASCENDANT" || point.name.uppercase() == "AC") {
        // Use RisingSignInterpretationService for Ascendant
        val risingInterp = com.julesmeister.orbitandchill.service.RisingSignInterpretationService.getRisingSignInterpretation(point.sign)
        com.julesmeister.orbitandchill.service.AngularPointInterpretationService.AngularPointInterpretation(
            point = "Ascendant",
            sign = point.sign,
            title = "${point.sign.replaceFirstChar { it.uppercase() }} Rising",
            interpretation = risingInterp,
            keywords = emptyList()
        )
    } else {
        com.julesmeister.orbitandchill.service.AngularPointInterpretationService.getInterpretation(
            point.name.uppercase(),
            point.sign
        )
    }

    // Get house interpretation for the angular point
    val houseInterpretation = com.julesmeister.orbitandchill.service.CelestialPointHouseInterpretationService
        .getCelestialPointInHouseInterpretation(point.name.lowercase(), point.house)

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

    // Determine color based on angular point
    val angleColor = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> Color(0xFF1565C0) // Blue
        "IC" -> Color(0xFFE65100) // Orange
        "MC" -> Color(0xFF2E7D32) // Green
        "DC" -> Color(0xFFC2185B) // Pink
        else -> Color(0xFF6B21A8) // Purple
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
                                angleColor.copy(alpha = 0.4f),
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
                                    angleColor.copy(alpha = 0.95f),
                                    angleColor.copy(alpha = 0.85f)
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
                            Text(
                                text = interpretation?.title ?: "${point.name.uppercase()} in ${point.sign.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${formatDegree(point.longitude)} • House ${point.house}",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Main interpretation bubble (Sign interpretation)
                    if (interpretation != null) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "Sign Interpretation",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = angleColor.copy(alpha = 0.7f)
                                )
                                Text(
                                    text = interpretation.interpretation,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF1a1a1a),
                                    lineHeight = 24.sp
                                )
                            }
                        }

                        // House interpretation bubble
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFFFF9E6),
                            delay = 150,
                            straightEdgeOnLeft = true,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "House ${point.house} Interpretation",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = angleColor.copy(alpha = 0.7f)
                                )
                                Text(
                                    text = houseInterpretation,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF1a1a1a),
                                    lineHeight = 24.sp
                                )
                            }
                        }

                        // Keywords bubble if available
                        if (interpretation.keywords.isNotEmpty()) {
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFFE8F5E9),
                                delay = 250,
                                straightEdgeOnLeft = false,
                                dialogVisible = visible
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text(
                                        text = "✨ Keywords",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1B5E20)
                                    )
                                    FlowRow(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        interpretation.keywords.forEach { keyword ->
                                            Surface(
                                                shape = RoundedCornerShape(16.dp),
                                                color = angleColor.copy(alpha = 0.2f),
                                                tonalElevation = 2.dp
                                            ) {
                                                Text(
                                                    text = keyword,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Medium,
                                                    color = Color(0xFF1B5E20),
                                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        // Fallback if no interpretation
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFFEF3C7),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Text(
                                text = when (point.name.uppercase()) {
                                    "AC", "ASCENDANT" -> "The Ascendant represents your outward personality, how you appear to others, and your approach to life."
                                    "IC" -> "The IC (Imum Coeli) represents your roots, home, family, and private self."
                                    "MC" -> "The MC (Midheaven) represents your public image, career, and life direction."
                                    "DC" -> "The DC (Descendant) represents relationships, partnerships, and how you relate to others."
                                    else -> "An important angular point in your chart."
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF78350F),
                                lineHeight = 24.sp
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