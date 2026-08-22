package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GroupedTransitDialog(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onDismiss: () -> Unit
) {
    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = MaterialTheme.colorScheme.primary,
        headerContent = { onClose, closeButtonTint ->
            GroupedTransitDialogHeaderContent(
                groupedTransit = groupedTransit,
                onClose = onClose,
                closeButtonTint = closeButtonTint
            )
        },
        content = { visible ->
            GroupedTransitDialogContent(
                groupedTransit = groupedTransit,
                visible = visible
            )
        }
    )
}

@Composable
private fun RowScope.GroupedTransitDialogHeaderContent(
    groupedTransit: com.julesmeister.orbitandchill.data.GroupedTransitAspects,
    onClose: () -> Unit,
    closeButtonTint: Color
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(OrbitSpace12),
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
            Spacer(modifier = Modifier.height(OrbitSpace4))
            Text(
                text = com.julesmeister.orbitandchill.data.getTransitDescription(groupedTransit.transit),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
            )

            // Duration information - show if any aspect has duration data
            groupedTransit.aspects.firstOrNull()?.duration?.let { duration ->
                Spacer(modifier = Modifier.height(OrbitSpace8))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = OrbitSpace4),
                    verticalArrangement = Arrangement.spacedBy(OrbitSpace2)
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
                        lineHeight = OrbitText16
                    )
                }
            }
        }
    }
    DialogCloseButton(
        onClick = onClose,
        tint = closeButtonTint,
        backgroundColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
    )
}
