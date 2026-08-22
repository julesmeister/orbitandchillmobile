package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
        fullInterpretation to ""
    }

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = aspectColors.first,
        headerContent = { onClose, _ ->
            TransitAspectDialogHeader(
                transitAspect = transitAspect,
                aspectColors = aspectColors
            )
            DialogCloseButton(
                onClick = onClose,
                tint = aspectColors.second,
                backgroundColor = aspectColors.second.copy(alpha = 0.2f)
            )
        },
        content = { visible ->
            TransitAspectDialogContent(
                transitAspect = transitAspect,
                interpretation = interpretation,
                score = score,
                traits = traits,
                visible = visible
            )
        }
    )
}

/**
 * Header content for the transit aspect dialog showing aspect title, orb, and status.
 * Used inside BaseAnimatedDialog's headerContent lambda (within a Row).
 */
@Composable
fun RowScope.TransitAspectDialogHeader(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    aspectColors: Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color>
) {
    Column(modifier = Modifier.weight(1f)) {
        // Transit aspect title with "T" prefix for transiting
        Text(
            text = "T ${transitAspect.transitingPlanet.capitalizedFirst()} ${transitAspect.aspectType.capitalizedFirst()} N ${transitAspect.natalPlanet.capitalizedFirst()}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = aspectColors.second
        )
        Spacer(modifier = Modifier.height(OrbitSpace4))
        Row(
            horizontalArrangement = Arrangement.spacedBy(OrbitSpace16)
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
            Spacer(modifier = Modifier.height(OrbitSpace4))
            Text(
                text = "Exact: ${exactDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"))}",
                style = MaterialTheme.typography.bodyMedium,
                color = aspectColors.second.copy(alpha = 0.8f)
            )
        }
    }
}
