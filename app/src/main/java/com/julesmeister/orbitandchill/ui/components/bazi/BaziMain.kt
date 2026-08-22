package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.ui.components.CompactInfoButton
import com.julesmeister.orbitandchill.ui.components.common.CompactLanguageToggle

@Composable
fun BaziContent(
    baziChart: BaziChart,
    currentAge: Int = 30,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {},
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit = {},
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit = {}
) {
    var showChinese by remember { mutableStateOf(true) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        val isWideLayout = maxWidth >= 600.dp
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            BaziDayMaster(baziChart, showChinese)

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

            BaziFourPillars(baziChart, showChinese, onPillarsInfoClick)

            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        BaziPillarInterpretations(baziChart)
                        BaziWesternMapping(baziChart)
                        BaziCharacterTraits(baziChart)
                        BaziElementAnalysis(baziChart)
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        BaziLifeStage(baziChart, currentAge)
                        BaziLuckPillars(baziChart, currentAge) { onLuckPillarInfoClick(baziChart.summary.luckPillars) }
                        BaziHiddenStems(baziChart) { onHiddenStemInfoClick(baziChart.summary.hiddenStems) }
                        BaziGuidance(baziChart)
                    }
                }
            } else {
                BaziPillarInterpretations(baziChart)
                BaziWesternMapping(baziChart)
                BaziCharacterTraits(baziChart)
                BaziLifeStage(baziChart, currentAge)
                BaziElementAnalysis(baziChart)
                BaziLuckPillars(baziChart, currentAge) { onLuckPillarInfoClick(baziChart.summary.luckPillars) }
                BaziHiddenStems(baziChart) { onHiddenStemInfoClick(baziChart.summary.hiddenStems) }
                BaziGuidance(baziChart)
            }
        }
    }
}