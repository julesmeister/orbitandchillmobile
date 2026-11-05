package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaSubtle
import com.julesmeister.orbitandchill.ui.components.TintedChip
import com.julesmeister.orbitandchill.ui.components.TintedItem

@Composable
fun FortuneAnalysis(qimenChart: QimenChart) {
    val analysis = qimenChart.analysis
    AccentSectionCard(label = "Fortune Analysis", accent = OrbitAccent.Indigo) {
        FortuneRow("Overall", analysis.overallFortune, OrbitAccent.Indigo)
        FortuneRow("Career", analysis.careerFortune, OrbitAccent.Violet)
        FortuneRow("Wealth", analysis.wealthFortune, Color(0xFFD4A017))
        FortuneRow("Relationships", analysis.relationshipFortune, OrbitAccent.Pink)
        FortuneRow("Health", analysis.healthFortune, OrbitAccent.Emerald)
    }
}

@Composable
private fun FortuneRow(category: String, value: String, color: Color) {
    TintedItem(tint = color, spacing = 4.dp) {
        TintedChip(text = category.uppercase(), tint = color)
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun RecommendationsCard(qimenChart: QimenChart) {
    val analysis = qimenChart.analysis
    AccentSectionCard(label = "Recommendations", accent = OrbitAccent.Emerald) {
        Text(
            text = "Best Directions",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        analysis.directionEfficacy.entries
            .sortedByDescending { it.value }
            .take(6)
            .forEach { (direction, efficacy) -> DirectionWithEfficacy(direction, efficacy) }

        Text(
            text = "Best Activities",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        TintedItem(tint = OrbitAccent.Emerald, spacing = 4.dp) {
            analysis.favorableActivities.take(6).forEach { activity ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "•", style = MaterialTheme.typography.bodyMedium, color = OrbitAccent.Emerald)
                    Text(text = activity, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun DirectionWithEfficacy(direction: String, efficacy: Float) {
    val efficacyColor = when {
        efficacy >= 0.7f -> OrbitAccent.Emerald
        efficacy >= 0.4f -> OrbitAccent.Amber
        else -> MaterialTheme.colorScheme.outline
    }
    val efficacyLabel = when {
        efficacy >= 0.7f -> "Excellent"
        efficacy >= 0.4f -> "Good"
        else -> "Low"
    }

    TintedItem(tint = efficacyColor) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = direction, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            TintedChip(text = efficacyLabel, tint = efficacyColor)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(efficacyColor.copy(alpha = OrbitAlphaSubtle)),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            val segments = 10
            val filledSegments = (efficacy * segments).toInt().coerceIn(0, segments)
            repeat(segments) { i ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(1.dp))
                        .background(if (i < filledSegments) efficacyColor else Color.Transparent)
                )
            }
        }
    }
}