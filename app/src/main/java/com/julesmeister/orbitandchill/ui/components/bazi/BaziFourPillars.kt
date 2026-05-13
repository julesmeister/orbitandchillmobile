package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Pillar

@Composable
fun BaziFourPillars(baziChart: BaziChart) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Four Pillars",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PillarBox(
                    label = "Year",
                    pillar = baziChart.yearPillar,
                    isDayMaster = false,
                    modifier = Modifier.weight(1f)
                )
                PillarBox(
                    label = "Month",
                    pillar = baziChart.monthPillar,
                    isDayMaster = false,
                    modifier = Modifier.weight(1f)
                )
                PillarBox(
                    label = "Day",
                    pillar = baziChart.dayPillar,
                    isDayMaster = true,
                    modifier = Modifier.weight(1f)
                )
                PillarBox(
                    label = "Hour",
                    pillar = baziChart.hourPillar,
                    isDayMaster = false,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun PillarBox(
    label: String,
    pillar: Pillar,
    isDayMaster: Boolean,
    modifier: Modifier = Modifier
) {
    val elementGradient = when (pillar.branchElement) {
        Element.WOOD -> listOf(Color(0xFF8D6E63).copy(alpha = 0.9f), Color(0xFFA5D6A7).copy(alpha = 0.9f))
        Element.FIRE -> listOf(Color(0xFFEF9A9A).copy(alpha = 0.9f), Color(0xFFFFCC80).copy(alpha = 0.9f))
        Element.EARTH -> listOf(Color(0xFFFFE082).copy(alpha = 0.9f), Color(0xFFBCAAA4).copy(alpha = 0.9f))
        Element.METAL -> listOf(Color(0xFFE0E0E0).copy(alpha = 0.9f), Color(0xFFB0BEC5).copy(alpha = 0.9f))
        Element.WATER -> listOf(Color(0xFFBBDEFB).copy(alpha = 0.9f), Color(0xFFB3E5FC).copy(alpha = 0.9f))
        null -> listOf(Color(0xFFE0E0E0).copy(alpha = 0.9f), Color(0xFFBDBDBD).copy(alpha = 0.9f))
    }
    val bgGradient = if (isDayMaster) listOf(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.tertiaryContainer) else elementGradient

    Column(
        modifier = modifier.clip(RoundedCornerShape(12.dp)).background(Brush.linearGradient(colors = bgGradient)).padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = pillar.branch.chinese, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = pillar.branchElement.color)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = pillar.stem.chinese, style = MaterialTheme.typography.titleMedium, color = pillar.stemElement.color)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = pillar.stemElement.chinese, style = MaterialTheme.typography.labelSmall, color = pillar.stemElement.color.copy(alpha = 0.8f))
    }
}