package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart
import java.time.LocalDateTime

@Composable
fun QimenContent(
    qimenChart: QimenChart,
    birthDateTime: LocalDateTime,
    timezone: String,
    onNinePalacesInfoClick: () -> Unit = {},
    onMainPalaceInfoClick: () -> Unit = {}
) {
    var showChinese by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Qimen Dunjia",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Medium
        )

        GongCard(qimenChart, showChinese, onMainPalaceInfoClick)
        NinePalacesChart(qimenChart, showChinese, { showChinese = it }, onNinePalacesInfoClick)
        FortuneAnalysis(qimenChart)
        RecommendationsCard(qimenChart)
        GeJuFormationsCard(qimenChart)
        TimingAnalysisCard(qimenChart, birthDateTime, timezone)
    }
}
