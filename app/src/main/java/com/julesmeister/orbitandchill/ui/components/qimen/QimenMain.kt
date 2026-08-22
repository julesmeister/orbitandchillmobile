package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.ui.components.common.CompactLanguageToggle

@Composable
fun QimenContent(
    qimenChart: QimenChart,
    timezone: String,
    onNinePalacesInfoClick: () -> Unit = {},
    onMainPalaceInfoClick: () -> Unit = {}
) {
    var showChinese by remember { mutableStateOf(true) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        val isWideLayout = maxWidth >= 600.dp
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (showChinese) "奇门遁甲 Qi Men Dunjia" else "Qi Men Dunjia",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
                CompactLanguageToggle(showChinese = showChinese, onToggle = { showChinese = it })
            }

            GongCard(qimenChart, showChinese, onMainPalaceInfoClick)
            NinePalacesChart(qimenChart, showChinese, { showChinese = it }, onNinePalacesInfoClick)
            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        FortuneAnalysis(qimenChart)
                        GeJuFormationsCard(qimenChart)
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        RecommendationsCard(qimenChart)
                        TimingAnalysisCard(qimenChart, timezone)
                    }
                }
            } else {
                FortuneAnalysis(qimenChart)
                RecommendationsCard(qimenChart)
                GeJuFormationsCard(qimenChart)
                TimingAnalysisCard(qimenChart, timezone)
            }
        }
    }
}
