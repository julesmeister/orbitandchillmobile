package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.julesmeister.orbitandchill.ui.components.GradientBox
import com.julesmeister.orbitandchill.ui.components.common.CompactLanguageToggle

@Composable
fun BaziDayMaster(baziChart: BaziChart) {
    var showChinese by remember { mutableStateOf(true) }

    val dayMasterStem = baziChart.dayPillar.stem
    val dayMasterDisplay = if (showChinese) baziChart.dayMaster else dayMasterStem.englishName
    val dayMasterElementDisplay = if (showChinese) baziChart.dayMasterElement.chinese else baziChart.dayMasterElement.englishName
    val polarityText = if (showChinese) {
        if (dayMasterStem.name.endsWith("_YANG")) "阳" else "阴"
    } else {
        if (dayMasterStem.name.endsWith("_YANG")) "Yang" else "Yin"
    }

    GradientBox {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (showChinese) "日主 Day Master" else "Day Master",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                )
                CompactLanguageToggle(
                    showChinese = showChinese,
                    onToggle = { showChinese = it }
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = dayMasterDisplay,
                    style = if (showChinese) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = dayMasterElementDisplay,
                        style = MaterialTheme.typography.titleLarge,
                        color = baziChart.dayMasterElement.color
                    )
                    Text(
                        text = polarityText,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}