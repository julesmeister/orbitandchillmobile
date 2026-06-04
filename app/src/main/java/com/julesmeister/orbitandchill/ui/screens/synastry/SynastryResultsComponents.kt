package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Relationship
import java.time.format.DateTimeFormatter

/**
 * Tab selector component - Compatibility / Aspects / Composite / Bazi
 */
@Composable
fun SynastryTabSelector(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    hasCompositeChart: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Compatibility tab (index 0)
        SynastryTabItem(
            label = "Compatibility",
            isSelected = selectedTabIndex == 0,
            onClick = { onTabSelected(0) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp, topEnd = 4.dp, bottomEnd = 4.dp)
        )

        // Aspects tab (index 1)
        SynastryTabItem(
            label = "Aspects",
            isSelected = selectedTabIndex == 1,
            onClick = { onTabSelected(1) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(4.dp)
        )

        // Composite tab (index 2) - only show if meeting exists
        if (hasCompositeChart) {
            SynastryTabItem(
                label = "Composite",
                isSelected = selectedTabIndex == 2,
                onClick = { onTabSelected(2) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(4.dp)
            )
        }

        // Bazi tab (index 3, or index 2 if no composite)
        val matrixIndex = if (hasCompositeChart) 3 else 2
        SynastryTabItem(
            label = "Bazi",
            isSelected = selectedTabIndex == matrixIndex,
            onClick = { onTabSelected(matrixIndex) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 16.dp, bottomEnd = 16.dp)
        )
    }
}

@Composable
private fun SynastryTabItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = shape,
        color = if (isSelected)
            MaterialTheme.colorScheme.secondaryContainer
        else
            MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = if (isSelected) 2.dp else 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected)
                    MaterialTheme.colorScheme.onSecondaryContainer
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Meeting info button - shows when and where two people met
 */
@Composable
fun MeetingInfoCard(
    currentRelationship: Relationship?,
    onClick: () -> Unit
) {
    OutlinedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (currentRelationship?.meetingDateTime != null)
                    Icons.Default.DateRange
                else
                    Icons.Default.Add,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = if (currentRelationship?.meetingDateTime != null)
                        "Meeting Information"
                    else
                        "Add Meeting Info",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                if (currentRelationship?.meetingDateTime != null) {
                    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy 'at' h:mm a")
                    Text(
                        text = currentRelationship.meetingDateTime.format(formatter),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (!currentRelationship.meetingPlace.isNullOrBlank()) {
                        Text(
                            text = currentRelationship.meetingPlace,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Text(
                        text = "Record when and where you met for electional astrology insights",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)
            )
        }
    }
}
