package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.Element

@Composable
fun BaziFourPillars(baziChart: BaziChart) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Four Pillars",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("Year", "Month", "Day", "Hour").forEach { header ->
                Text(
                    text = header,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val pillars = listOf(baziChart.yearPillar, baziChart.monthPillar, baziChart.dayPillar, baziChart.hourPillar)
            pillars.forEach { pillar ->
                BaziPillarCell(
                    pillar = pillar,
                    isDayMaster = pillar == baziChart.dayPillar,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun BaziPillarCell(
    pillar: com.julesmeister.orbitandchill.data.Pillar,
    isDayMaster: Boolean,
    modifier: Modifier = Modifier
) {
    val elementGradient = when (pillar.stemElement) {
        Element.WOOD -> listOf(MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.8f), MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f))
        Element.FIRE -> listOf(Color(0xFFFFCDD2).copy(alpha = 0.9f), Color(0xFFFFE0B2).copy(alpha = 0.9f))
        Element.EARTH -> listOf(Color(0xFFFFF9C4).copy(alpha = 0.9f), Color(0xFFFFE0B2).copy(alpha = 0.9f))
        Element.METAL -> listOf(Color(0xFFE0E0E0).copy(alpha = 0.9f), Color(0xFFF5F5F5).copy(alpha = 0.9f))
        Element.WATER -> listOf(Color(0xFFBBDEFB).copy(alpha = 0.9f), Color(0xFFB3E5FC).copy(alpha = 0.9f))
    }
    val bgGradient = if (isDayMaster) listOf(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.tertiaryContainer) else elementGradient

    Column(
        modifier = modifier.clip(RoundedCornerShape(12.dp)).background(Brush.linearGradient(colors = bgGradient)).padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = pillar.branch.chinese, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = pillar.branchElement.color)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = pillar.stem.chinese, style = MaterialTheme.typography.titleLarge, color = pillar.stemElement.color)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = pillar.stemElement.chinese, style = MaterialTheme.typography.labelMedium, color = pillar.stemElement.color.copy(alpha = 0.8f))
    }
}