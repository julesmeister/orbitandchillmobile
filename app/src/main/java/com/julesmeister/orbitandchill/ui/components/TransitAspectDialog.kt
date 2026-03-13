package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.getAspectWeight
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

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

    // Calculate aspect score/weight
    val aspectWeight = getAspectWeight(transitAspect.aspectType, transitAspect.orb)
    val score = calculateTransitAspectScore(transitAspect.aspectType, transitAspect.orb, transitAspect.applying)

    // Get personality traits influenced by this transit
    val traits = getTransitPersonalityTraits(transitAspect.transitingPlanet, transitAspect.natalPlanet, transitAspect.aspectType)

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
            DialogBlurredBackground(color = aspectColors.first)

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble - fully rounded
                TransitAspectDialogHeader(
                    transitAspect = transitAspect,
                    aspectColors = aspectColors,
                    onDismiss = { dismissWithAnimation() }
                )

                // Scrollable content with interpretation bubble(s)
                TransitAspectDialogContent(
                    transitAspect = transitAspect,
                    interpretation = interpretation,
                    score = score,
                    traits = traits,
                    visible = visible
                )
            }
        }
    }
}

/**
 * Header bubble for the transit aspect dialog showing aspect title, orb, and status
 */
@Composable
fun TransitAspectDialogHeader(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    aspectColors: Pair<Color, Color>,
    onDismiss: () -> Unit
) {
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
                    text = "T ${transitAspect.transitingPlanet.capitalizedFirst()} ${transitAspect.aspectType.capitalizedFirst()} N ${transitAspect.natalPlanet.capitalizedFirst()}",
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
                onClick = { onDismiss() },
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
}
