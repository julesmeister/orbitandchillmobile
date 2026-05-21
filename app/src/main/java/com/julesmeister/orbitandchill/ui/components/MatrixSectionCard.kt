package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.FlowRow
import com.julesmeister.orbitandchill.service.ArcanaInfoService
import com.julesmeister.orbitandchill.service.MatrixInterpretationService
import com.julesmeister.orbitandchill.service.matrix.FunMatrixInterpretationService

/**
 * Section card that can display one or more arcana interpretations (for merged sections)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MatrixSectionCard(
    section: InterpretationSection,
    modifier: Modifier = Modifier,
    cardPadding: Boolean = true
) {
    // Cache color calculation to avoid recomputation
    val vibrantColor = remember(section.arcanaNumbers) {
        getVibrantColorForArcana(section.arcanaNumbers.first().first)
    }

    // Cache darker text color
    val darkerTextColor = remember(vibrantColor) {
        getDarkerTextColor(vibrantColor)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(if (cardPadding) Modifier.padding(horizontal = 16.dp) else Modifier),
        colors = CardDefaults.cardColors(
            containerColor = vibrantColor.copy(alpha = 0.18f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header with title and subtitle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = section.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = darkerTextColor
                    )
                    if (section.subtitle != null) {
                        Text(
                            text = section.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }

                // Show all arcana badges in a row for merged sections
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    section.arcanaNumbers.forEach { (arcanaNumber, _) ->
                        ArcanaBadge(arcanaNumber = arcanaNumber)
                    }
                }
            }

            WavyDivider(
                color = vibrantColor.copy(alpha = 0.15f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            // Display all arcana interpretations in this section
            section.arcanaNumbers.forEach { (arcanaNumber, emoji) ->
                ArcanaInterpretationContent(
                    position = section.positions.first(), // Use first position for interpretation lookup
                    arcanaNumber = arcanaNumber,
                    emoji = emoji,
                    vibrantColor = vibrantColor,
                    darkerTextColor = darkerTextColor,
                    isLastItem = arcanaNumber == section.arcanaNumbers.last().first,
                    hasMultipleArcana = section.arcanaNumbers.size > 1
                )
            }
        }
    }
}

/**
 * Reusable arcana badge component - extracted for better performance
 */
@Composable
private fun ArcanaBadge(arcanaNumber: Int) {
    val arcanaInfo = remember(arcanaNumber) {
        ArcanaInfoService.getArcanaInfo(arcanaNumber)
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = arcanaInfo.color,
        modifier = Modifier.size(56.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = arcanaNumber.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = if (isColorDark(arcanaInfo.color)) {
                    androidx.compose.ui.graphics.Color.White
                } else {
                    androidx.compose.ui.graphics.Color.Black
                }
            )
        }
    }
}

/**
 * Arcana interpretation content - extracted for better performance and reusability
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ArcanaInterpretationContent(
    position: String,
    arcanaNumber: Int,
    emoji: String,
    vibrantColor: androidx.compose.ui.graphics.Color,
    darkerTextColor: androidx.compose.ui.graphics.Color,
    isLastItem: Boolean,
    hasMultipleArcana: Boolean
) {
    // Cache arcana info and interpretation lookups
    val arcanaInfo = remember(arcanaNumber) {
        ArcanaInfoService.getArcanaInfo(arcanaNumber)
    }

    // Try to get position-specific "fun" interpretation first, fallback to generic
    val funInterpretation = remember(position, arcanaNumber) {
        FunMatrixInterpretationService.getInterpretation(position, arcanaNumber)
    }

    val interpretation = remember(arcanaNumber, funInterpretation) {
        if (funInterpretation != null) {
            // Convert FunMatrix interpretation to ArcanaInterpretation format
            MatrixInterpretationService.ArcanaInterpretation(
                number = funInterpretation.arcanaNumber,
                name = arcanaInfo.name,
                interpretation = funInterpretation.interpretation,
                keywords = funInterpretation.keywords
            )
        } else {
            // Fallback to generic arcana interpretation
            MatrixInterpretationService.getInterpretation(arcanaNumber)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Arcana name with emoji
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = arcanaInfo.name,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = darkerTextColor
            )
        }

        // Keywords
        if (interpretation != null) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                interpretation.keywords.forEach { keyword ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = vibrantColor.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = keyword,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = darkerTextColor,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        // Interpretation text
        if (interpretation != null) {
            Text(
                text = interpretation.interpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.87f)
            )
        } else {
            Text(
                text = arcanaInfo.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }

        // Add spacing between multiple arcana in the same section
        if (hasMultipleArcana && !isLastItem) {
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
