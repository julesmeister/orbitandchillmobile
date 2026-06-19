package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

@Composable
fun TransitAspectInfoDialog(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onDismiss: () -> Unit
) {
    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = MaterialTheme.colorScheme.primary,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Transit ${transitAspect.transitingPlanet} ${transitAspect.aspectType.capitalizedFirst()} Natal ${transitAspect.natalPlanet.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${transitAspect.transitingPlanet} transiting natal ${transitAspect.natalPlanet.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            // Aspect details bubble
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFF8F9FA),
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Orb:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = AppColors.ZodiacText
                        )
                        Text(
                            text = "${String.format("%.2f", transitAspect.orb)}°",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = AppColors.ZodiacText
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Status:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = AppColors.ZodiacText
                        )
                        Text(
                            text = if (transitAspect.applying) "Applying" else "Separating",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = AppColors.ZodiacText
                        )
                    }
                }
            }

            // Interpretation bubble
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFE8F5E9),
                delay = 200,
                straightEdgeOnLeft = true,
                dialogVisible = visible
            ) {
                Text(
                    text = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
                        transitAspect.transitingPlanet,
                        transitAspect.natalPlanet,
                        transitAspect.aspectType
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppColors.ZodiacText,
                    lineHeight = 24.sp
                )
            }
        }
    )
}


