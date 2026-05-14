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
import com.julesmeister.orbitandchill.ui.components.OrbitInfoButton

@Composable
fun BaziFourPillars(
    baziChart: BaziChart,
    onPillarsInfoClick: () -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Four Pillars",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            OrbitInfoButton(
                onClick = onPillarsInfoClick,
                contentDescription = "Learn about the Four Pillars"
            )
        }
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
    // Enhanced color combinations with better contrast for Chinese text
    // Using darker backgrounds with lighter text for better readability
    val (bgGradient, textColor) = when (pillar.stemElement) {
        Element.WOOD -> {
            // Wood: Green gradient with dark text
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF059669), Color(0xFF10B981))
            } else {
                listOf(Color(0xFF065F46), Color(0xFF047857))
            }
            val textCol = Color.White
            gradient to textCol
        }
        Element.FIRE -> {
            // Fire: Red/Orange gradient with white text
            val gradient = if (isDayMaster) {
                listOf(Color(0xFFDC2626), Color(0xFFF97316))
            } else {
                listOf(Color(0xFFB91C1C), Color(0xFFEA580C))
            }
            val textCol = Color.White
            gradient to textCol
        }
        Element.EARTH -> {
            // Earth: Brown/Tan gradient with dark brown text
            val gradient = if (isDayMaster) {
                listOf(Color(0xFFD97706), Color(0xFFCA8A04))
            } else {
                listOf(Color(0xFF92400E), Color(0xFFA16207))
            }
            val textCol = Color.White
            gradient to textCol
        }
        Element.METAL -> {
            // Metal: Silver/Gold gradient with dark text
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF64748B), Color(0xFF94A3B8))
            } else {
                listOf(Color(0xFF475569), Color(0xFF64748B))
            }
            val textCol = Color.White
            gradient to textCol
        }
        Element.WATER -> {
            // Water: Blue gradient with white text
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF0284C7), Color(0xFF0EA5E9))
            } else {
                listOf(Color(0xFF0369A1), Color(0xFF0284C7))
            }
            val textCol = Color.White
            gradient to textCol
        }
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.linearGradient(colors = bgGradient))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = pillar.branch.chinese,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = pillar.stem.chinese,
            style = MaterialTheme.typography.titleLarge,
            color = textColor.copy(alpha = 0.9f)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = pillar.stemElement.chinese,
            style = MaterialTheme.typography.labelMedium,
            color = textColor.copy(alpha = 0.75f)
        )
    }
}