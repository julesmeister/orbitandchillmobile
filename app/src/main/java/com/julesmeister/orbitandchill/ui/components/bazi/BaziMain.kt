package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart

@Composable
fun BaziContent(
    baziChart: BaziChart,
    currentAge: Int = 30,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {},
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit = {},
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Four Pillars",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Medium
        )

        BaziDayMaster(baziChart)
        BaziFourPillars(baziChart, onPillarsInfoClick)
        BaziPillarInterpretations(baziChart)
        BaziWesternMapping(baziChart)
        BaziCharacterTraits(baziChart)
        BaziActionableAdvice(baziChart)
        BaziLifeStage(baziChart, currentAge)
        BaziElementAnalysis(baziChart)
        BaziLuckPillars(baziChart, currentAge) { onLuckPillarInfoClick(baziChart.summary.luckPillars) }
        BaziHiddenStems(baziChart) { onHiddenStemInfoClick(baziChart.summary.hiddenStems) }
        BaziGuidance(baziChart)
    }
}