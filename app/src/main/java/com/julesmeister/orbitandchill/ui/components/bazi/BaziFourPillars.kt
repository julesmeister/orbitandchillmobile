package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.ui.components.CompactInfoButton
import com.julesmeister.orbitandchill.ui.components.common.CompactLanguageToggle

@Composable
fun BaziFourPillars(
    baziChart: BaziChart,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {}
) {
    var showChinese by remember { mutableStateOf(true) }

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
            Row(verticalAlignment = Alignment.CenterVertically) {
                CompactLanguageToggle(
                    showChinese = showChinese,
                    onToggle = { showChinese = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                CompactInfoButton(
                    text = "Learn More",
                    onClick = { onPillarsInfoClick(baziChart) }
                )
            }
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
                    showChinese = showChinese,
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
    showChinese: Boolean,
    modifier: Modifier = Modifier
) {
    val (bgGradient, textColor) = when (pillar.stemElement) {
        Element.WOOD -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF059669), Color(0xFF10B981))
            } else {
                listOf(Color(0xFF065F46), Color(0xFF047857))
            }
            gradient to Color.White
        }
        Element.FIRE -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFFDC2626), Color(0xFFF97316))
            } else {
                listOf(Color(0xFFB91C1C), Color(0xFFEA580C))
            }
            gradient to Color.White
        }
        Element.EARTH -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFFD97706), Color(0xFFCA8A04))
            } else {
                listOf(Color(0xFF92400E), Color(0xFFA16207))
            }
            gradient to Color.White
        }
        Element.METAL -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF64748B), Color(0xFF94A3B8))
            } else {
                listOf(Color(0xFF475569), Color(0xFF64748B))
            }
            gradient to Color.White
        }
        Element.WATER -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF0284C7), Color(0xFF0EA5E9))
            } else {
                listOf(Color(0xFF0369A1), Color(0xFF0284C7))
            }
            gradient to Color.White
        }
    }

    val (branchText, stemText, elementText) = if (showChinese) {
        Triple(pillar.branch.chinese, pillar.stem.chinese, pillar.stemElement.chinese)
    } else {
        Triple(
            pillar.branch.zodiac,
            pillar.stem.name.replace("_YANG", "").replace("_YIN", ""),
            pillar.stemElement.name
        )
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.linearGradient(colors = bgGradient))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = branchText,
            style = if (showChinese) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stemText,
            style = if (showChinese) MaterialTheme.typography.titleLarge else MaterialTheme.typography.bodyMedium,
            color = textColor.copy(alpha = 0.9f)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = elementText,
            style = MaterialTheme.typography.labelMedium,
            color = textColor.copy(alpha = 0.75f)
        )
        if (isDayMaster) {
            Spacer(modifier = Modifier.height(4.dp))
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(12.dp)
            )
        }
    }
}

private fun getElementColor(element: Element): Color = when (element) {
    Element.WOOD -> Color(0xFF22C55E)
    Element.FIRE -> Color(0xFFEF4444)
    Element.EARTH -> Color(0xFFEAB308)
    Element.METAL -> Color(0xFF9CA3AF)
    Element.WATER -> Color(0xFF3B82F6)
}

private fun getElementIcon(element: Element): ImageVector = when (element) {
    Element.WOOD -> Icons.Default.Grass
    Element.FIRE -> Icons.Default.LocalFireDepartment
    Element.EARTH -> Icons.Default.Landscape
    Element.METAL -> Icons.Default.Memory
    Element.WATER -> Icons.Default.AcUnit
}
