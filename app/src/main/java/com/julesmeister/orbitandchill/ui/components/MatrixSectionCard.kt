package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.FlowRow
import com.julesmeister.orbitandchill.service.ArcanaInfoService
import com.julesmeister.orbitandchill.service.MatrixInterpretationService
import com.julesmeister.orbitandchill.service.matrix.FunMatrixInterpretationService

/**
 * Section card that can display one or more arcana interpretations (for merged sections)
 * Uses dashboard-style layout with hanging badge on top-left
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MatrixSectionCard(
    section: InterpretationSection,
    modifier: Modifier = Modifier,
    cardPadding: Boolean = true
) {
    val vibrantColor = remember(section.arcanaNumbers) {
        getVibrantColorForArcana(section.arcanaNumbers.first().first)
    }

    val darkerTextColor = remember(vibrantColor) {
        getDarkerTextColor(vibrantColor)
    }

    val cardTint = remember(section.arcanaNumbers) {
        getCardTintForArcana(section.arcanaNumbers.first().first)
    }

    val label = remember(section) {
        section.title + "  ·  " + section.arcanaNumbers.joinToString(", ") { it.first.toString() }
    }

    OrbitDashboardCard(
        label = label,
        labelColor = vibrantColor,
        containerColor = cardTint,
        modifier = modifier.then(if (cardPadding) Modifier.padding(horizontal = OrbitSpace16) else Modifier),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = OrbitSpace20, vertical = OrbitSpace10),
            verticalArrangement = Arrangement.spacedBy(OrbitSpace8)
        ) {
            section.arcanaNumbers.forEach { (arcanaNumber, emoji) ->
                ArcanaNameRow(
                    arcanaNumber = arcanaNumber,
                    emoji = emoji,
                    darkerTextColor = darkerTextColor
                )
            }

            if (section.subtitle != null) {
                Text(
                    text = section.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = OrbitOnSurfaceVariant
                )
            }

            WavyDivider(
                color = vibrantColor.copy(alpha = OrbitAlphaTint),
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            section.arcanaNumbers.forEach { (arcanaNumber, _) ->
                ArcanaBodyContent(
                    position = section.positions.first(),
                    arcanaNumber = arcanaNumber,
                    vibrantColor = vibrantColor,
                    darkerTextColor = darkerTextColor,
                    isLastItem = arcanaNumber == section.arcanaNumbers.last().first,
                    hasMultipleArcana = section.arcanaNumbers.size > 1
                )
            }
        }
    }
}

@Composable
private fun ArcanaNameRow(
    arcanaNumber: Int,
    emoji: String,
    darkerTextColor: androidx.compose.ui.graphics.Color,
) {
    val arcanaInfo = remember(arcanaNumber) {
        ArcanaInfoService.getArcanaInfo(arcanaNumber)
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(OrbitSpace8),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = emoji, style = MaterialTheme.typography.titleMedium)
        Text(
            text = arcanaInfo.name,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = darkerTextColor
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ArcanaBodyContent(
    position: String,
    arcanaNumber: Int,
    vibrantColor: androidx.compose.ui.graphics.Color,
    darkerTextColor: androidx.compose.ui.graphics.Color,
    isLastItem: Boolean,
    hasMultipleArcana: Boolean
) {
    val arcanaInfo = remember(arcanaNumber) {
        ArcanaInfoService.getArcanaInfo(arcanaNumber)
    }
    val funInterpretation = remember(position, arcanaNumber) {
        FunMatrixInterpretationService.getInterpretation(position, arcanaNumber)
    }
    val interpretation = remember(arcanaNumber, funInterpretation) {
        if (funInterpretation != null) {
            MatrixInterpretationService.ArcanaInterpretation(
                number = funInterpretation.arcanaNumber,
                name = arcanaInfo.name,
                interpretation = funInterpretation.interpretation,
                keywords = funInterpretation.keywords
            )
        } else {
            MatrixInterpretationService.getInterpretation(arcanaNumber)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (interpretation != null) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace8),
                verticalArrangement = Arrangement.spacedBy(OrbitSpace8)
            ) {
                interpretation.keywords.forEach { keyword ->
                    Surface(
                        shape = RoundedCornerShape(OrbitRadius8),
                        color = vibrantColor.copy(alpha = OrbitAlphaTint)
                    ) {
                        Text(
                            text = keyword,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = darkerTextColor,
                            modifier = Modifier.padding(horizontal = OrbitSpace10, vertical = OrbitSpace4)
                        )
                    }
                }
            }
        }

        if (interpretation != null) {
            InterpretationBody(text = interpretation.interpretation)
        } else {
            Text(
                text = arcanaInfo.description,
                style = MaterialTheme.typography.bodySmall,
                color = OrbitOnSurfaceVariant
            )
        }

        if (hasMultipleArcana && !isLastItem) {
            Spacer(modifier = Modifier.height(OrbitSpace8))
        }
    }
}

@Composable
private fun InterpretationBody(text: String) {
    val headerRegex = remember { Regex("^([A-Z][A-Z]+(?: [A-Z]+)*):(.*)") }
    val annotatedText = remember(text) {
        buildAnnotatedString {
            val lines = text.split("\n")
            for (i in lines.indices) {
                if (i > 0) append("\n")
                val line = lines[i]
                val trimmed = line.trimStart()
                val prefix = line.substring(0, line.length - trimmed.length)
                val match = headerRegex.find(trimmed)
                if (match != null) {
                    append(prefix)
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(match.groupValues[1] + ":")
                    }
                    append(match.groupValues[2])
                } else {
                    append(line)
                }
            }
        }
    }
    Text(
        text = annotatedText,
        style = MaterialTheme.typography.bodyMedium,
        color = OrbitOnSurface
    )
}
