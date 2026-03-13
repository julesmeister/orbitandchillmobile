package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.MoonTransit
import com.julesmeister.orbitandchill.data.getMoonSignCorrespondences
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst
import java.time.format.DateTimeFormatter

/**
 * Modal with full transit details - matches aspect dialog style
 */
@Composable
fun MoonTransitDetailModal(
    transit: MoonTransit,
    onDismiss: () -> Unit
) {
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, h:mm a")
    val correspondences = getMoonSignCorrespondences(transit.sign)

    val headerColor = Color(0xFF9333EA)  // Purple
    val textColor = Color.White

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = headerColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Moon in ${transit.sign.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Enters: ${transit.startTime.format(dateFormatter)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = textColor.copy(alpha = 0.9f)
                    )
                }
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        }
    ) { visible ->
        // Timing bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF8F9FA),
            delay = 100,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "⏰ Transit Duration",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.ZodiacText
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Enters",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF666666)
                        )
                        Text(
                            text = transit.startTime.format(dateFormatter),
                            style = MaterialTheme.typography.bodyMedium,
                            color = AppColors.ZodiacText,
                            lineHeight = 22.sp
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "Exits",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF666666)
                        )
                        Text(
                            text = transit.endTime.format(dateFormatter),
                            style = MaterialTheme.typography.bodyMedium,
                            color = AppColors.ZodiacText,
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }

        // Magical correspondences bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFEF3C7),
            delay = 200,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "✨ Best for:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF78350F)
                )
                correspondences.forEach { correspondence ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF78350F)
                        )
                        Text(
                            text = correspondence,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF92400E),
                            lineHeight = 22.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Modal with full moon day details - matches aspect dialog style
 */
@Composable
fun MoonDayDetailModal(
    moonDay: MoonDay,
    onDismiss: () -> Unit
) {
    val dateFormatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy")

    // Color scheme based on VOC status
    val headerColor = if (moonDay.isVoidOfCourse)
        Color(0xFFDC2626)  // Red for VOC
    else
        Color(0xFF3B82F6)  // Blue for normal
    val textColor = Color.White

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = headerColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = moonDay.date.format(dateFormatter),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${moonDay.phase} in ${moonDay.sign.capitalizedFirst()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor.copy(alpha = 0.9f)
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        }
    ) { visible ->
        // Moon details bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF8F9FA),
            delay = 100,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "🌙 Moon Details",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.ZodiacText
                )
                DetailRow(label = "Phase", value = moonDay.phase)
                DetailRow(label = "Sign", value = moonDay.sign.capitalizedFirst())
                DetailRow(label = "Illumination", value = "${(moonDay.illumination * 100).toInt()}%")
            }
        }

        // VOC warning bubble (if applicable)
        if (moonDay.isVoidOfCourse) {
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFFEE2E2),
                delay = 200,
                straightEdgeOnLeft = true,
                dialogVisible = visible
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "⚠️",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Column {
                        Text(
                            text = "Void of Course",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF991B1B)
                        )
                        Text(
                            text = "Avoid starting new projects during this time. Focus on completing existing work and routine tasks.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFB91C1C),
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }

        // Magical correspondences bubble
        if (moonDay.magicalCorrespondences.isNotEmpty()) {
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFFEF3C7),
                delay = if (moonDay.isVoidOfCourse) 300 else 200,
                straightEdgeOnLeft = if (moonDay.isVoidOfCourse) false else true,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "✨ Magical Correspondences",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF78350F)
                    )
                    moonDay.magicalCorrespondences.forEach { correspondence ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF78350F)
                            )
                            Text(
                                text = correspondence,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF92400E),
                                lineHeight = 22.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Helper composable for detail rows
 */
@Composable
private fun DetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF666666)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = AppColors.ZodiacText,
            lineHeight = 22.sp
        )
    }
}
