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

@Composable
fun GroupedTransitCard(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onClick: () -> Unit
) {
    val isDarkMode = AppColors.FORCE_LIGHT_MODE

    val toneColor = when (groupedTransit.overallTone) {
        com.julesmeister.orbitandchill.data.AspectTone.HIGHLY_BENEFICIAL ->
            if (isDarkMode) androidx.compose.ui.graphics.Color(0xFF166534) // Dark green
            else androidx.compose.ui.graphics.Color(0xFFBBF7D0) // Light green
        com.julesmeister.orbitandchill.data.AspectTone.BENEFICIAL ->
            if (isDarkMode) androidx.compose.ui.graphics.Color(0xFF047857) // Medium dark green
            else androidx.compose.ui.graphics.Color(0xFFD1FAE5) // Light mint
        com.julesmeister.orbitandchill.data.AspectTone.MIXED ->
            if (isDarkMode) androidx.compose.ui.graphics.Color(0xFF4B5563) // Dark gray
            else androidx.compose.ui.graphics.Color(0xFFE5E7EB) // Light gray
        com.julesmeister.orbitandchill.data.AspectTone.CHALLENGING ->
            if (isDarkMode) androidx.compose.ui.graphics.Color(0xFF92400E) // Dark amber
            else androidx.compose.ui.graphics.Color(0xFFFFE4B5) // Light amber
        com.julesmeister.orbitandchill.data.AspectTone.HIGHLY_CHALLENGING ->
            if (isDarkMode) androidx.compose.ui.graphics.Color(0xFF991B1B) // Dark red
            else androidx.compose.ui.graphics.Color(0xFFFFB3BA) // Light pink
    }

    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = toneColor,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header: Planet info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(groupedTransit.transitingPlanet),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = groupedTransit.transitingPlanet,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${groupedTransit.transit.sign.capitalizedFirst()} ${String.format("%.1f", groupedTransit.transit.degree)}°",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (groupedTransit.transit.retrograde) {
                        Text(
                            text = "℞",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                // Aspect count badge
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${groupedTransit.aspects.size} aspects",
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            // Weighted summary
            Text(
                text = groupedTransit.weightedSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Show top 3 aspects
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                groupedTransit.aspects.take(3).forEach { aspect ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${aspect.aspectType} natal ${aspect.natalPlanet}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${String.format("%.1f", aspect.orb)}°",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                if (groupedTransit.aspects.size > 3) {
                    Text(
                        text = "+ ${groupedTransit.aspects.size - 3} more...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}
