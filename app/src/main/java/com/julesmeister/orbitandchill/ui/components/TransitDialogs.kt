package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData

@Composable
fun TransitAspectInfoDialog(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Transit ${transitAspect.transitingPlanet} ${transitAspect.aspectType.replaceFirstChar { it.uppercase() }} Natal ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Aspect details
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Orb:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${String.format("%.2f", transitAspect.orb)}°",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Status:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (transitAspect.applying) "Applying" else "Separating",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Interpretation
                Text(
                    text = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
                        transitAspect.transitingPlanet,
                        transitAspect.natalPlanet,
                        transitAspect.aspectType
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun GroupedTransitCard(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onClick: () -> Unit
) {
    val isDarkMode = false  // Force light mode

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
                            text = "${groupedTransit.transit.sign.replaceFirstChar { it.uppercase() }} ${String.format("%.1f", groupedTransit.transit.degree)}°",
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

/**
 * Format planet details with sign and house
 */
private fun formatPlanetDetails(
    planetName: String,
    sign: String?,
    house: Int?,
    isNatal: Boolean = false
): String {
    val prefix = if (isNatal) "Natal" else "Transit"
    return buildString {
        append(prefix)
        append(" ")
        append(planetName.replaceFirstChar { it.uppercase() })
        if (sign != null) {
            append(" in ")
            append(sign.replaceFirstChar { it.uppercase() })
        }
        if (house != null) {
            append(" (House ")
            append(house)
            append(")")
        }
    }
}

@Composable
fun GroupedTransitDialog(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onDismiss: () -> Unit
) {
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
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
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
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.95f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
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
                                text = com.julesmeister.orbitandchill.service.TransitService.getPlanetGlyph(groupedTransit.transitingPlanet),
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Column {
                                Text(
                                    text = "${groupedTransit.transitingPlanet} Transits",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = com.julesmeister.orbitandchill.data.getTransitDescription(groupedTransit.transit),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                                )

                                // Duration information - show if any aspect has duration data
                                groupedTransit.aspects.firstOrNull()?.duration?.let { duration ->
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 4.dp),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        // Duration and time remaining
                                        Text(
                                            text = "${com.julesmeister.orbitandchill.service.TransitDurationService.formatDuration(duration)} | ${com.julesmeister.orbitandchill.service.TransitDurationService.formatTimeRemaining(duration)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                                        )

                                        // Energy manifestation text
                                        Text(
                                            text = com.julesmeister.orbitandchill.service.TransitDurationService.getEnergyManifestationText(duration, groupedTransit.transitingPlanet),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.75f),
                                            lineHeight = 16.sp
                                        )
                                    }
                                }
                            }
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = MaterialTheme.colorScheme.onPrimary,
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
                    // Summary bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFF8F9FA),
                        delay = 100,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Text(
                            text = groupedTransit.weightedSummary,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF1a1a1a),
                            lineHeight = 24.sp
                        )
                    }

                    // Aspect bubbles - compact design
                    groupedTransit.aspects.forEachIndexed { index, aspect ->
                        val aspectColors = getAspectColors(aspect.aspectType)
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = aspectColors.first,
                            delay = 200L + (index * 100L),
                            straightEdgeOnLeft = index % 2 == 1,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                // Compact header row
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Aspect type badge
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = aspectColors.second.copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = aspect.aspectType.uppercase(),
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = aspectColors.second,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }

                                    // Orb badge
                                    Text(
                                        text = "${String.format("%.1f", aspect.orb)}° orb",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Medium,
                                        color = aspectColors.second.copy(alpha = 0.7f)
                                    )
                                }

                                // Compact planet details in a single row
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Transiting planet compact
                                    Text(
                                        text = "T ",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = aspectColors.second.copy(alpha = 0.5f)
                                    )
                                    Text(
                                        text = "${aspect.transitingPlanet.replaceFirstChar { it.uppercase() }}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = aspectColors.second
                                    )
                                    aspect.transitingSign?.let {
                                        Text(
                                            text = "in ${it.replaceFirstChar { c -> c.uppercase() }}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = aspectColors.second.copy(alpha = 0.8f)
                                        )
                                    }
                                    aspect.transitingHouse?.let {
                                        Text(
                                            text = "H$it",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Medium,
                                            color = aspectColors.second.copy(alpha = 0.6f)
                                        )
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Natal planet compact
                                    Text(
                                        text = "N ",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = aspectColors.second.copy(alpha = 0.5f)
                                    )
                                    Text(
                                        text = "${aspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = aspectColors.second
                                    )
                                    aspect.natalSign?.let {
                                        Text(
                                            text = "in ${it.replaceFirstChar { c -> c.uppercase() }}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = aspectColors.second.copy(alpha = 0.8f)
                                        )
                                    }
                                    aspect.natalHouse?.let {
                                        Text(
                                            text = "H$it",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Medium,
                                            color = aspectColors.second.copy(alpha = 0.6f)
                                        )
                                    }
                                }

                                // Interpretation in white curved container
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color.White,
                                    shadowElevation = 1.dp
                                ) {
                                    Text(
                                        text = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
                                            aspect.transitingPlanet,
                                            aspect.natalPlanet,
                                            aspect.aspectType
                                        ),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFF1a1a1a),
                                        lineHeight = 20.sp,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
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
