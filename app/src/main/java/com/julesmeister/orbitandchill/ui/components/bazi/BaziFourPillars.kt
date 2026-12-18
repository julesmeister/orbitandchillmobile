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

@Composable
fun BaziFourPillars(
    baziChart: BaziChart,
    showChinese: Boolean,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val headers = if (showChinese) {
                listOf("年 Year", "月 Month", "日 Day", "时 Hour")
            } else {
                listOf("Year", "Month", "Day", "Hour")
            }
            headers.forEach { header ->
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
    // Gradient stops are all >= 4.5:1 against white text (day master = brighter stops, still AA).
    val (bgGradient, textColor) = when (pillar.stemElement) {
        Element.WOOD -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF047857), Color(0xFF15803D))
            } else {
                listOf(Color(0xFF064E3B), Color(0xFF065F46))
            }
            gradient to Color.White
        }
        Element.FIRE -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFFB91C1C), Color(0xFFC2410C))
            } else {
                listOf(Color(0xFF991B1B), Color(0xFF9A3412))
            }
            gradient to Color.White
        }
        Element.EARTH -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFFA16207), Color(0xFFB45309))
            } else {
                listOf(Color(0xFF78350F), Color(0xFF854D0E))
            }
            gradient to Color.White
        }
        Element.METAL -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF475569), Color(0xFF64748B))
            } else {
                listOf(Color(0xFF334155), Color(0xFF475569))
            }
            gradient to Color.White
        }
        Element.WATER -> {
            val gradient = if (isDayMaster) {
                listOf(Color(0xFF0369A1), Color(0xFF0E7490))
            } else {
                listOf(Color(0xFF075985), Color(0xFF0C4A6E))
            }
            gradient to Color.White
        }
    }

    val (branchText, stemText, elementText) = if (showChinese) {
        Triple(pillar.branch.chinese, pillar.stem.chinese, pillar.stemElement.chinese)
    } else {
        Triple(
            pillar.branch.zodiac,
            pillar.stem.englishName,
            pillar.stemElement.englishName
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
            color = textColor.copy(alpha = 0.92f)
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
