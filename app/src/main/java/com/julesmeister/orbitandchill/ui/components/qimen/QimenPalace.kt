package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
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
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.service.qimen.QimenInterpretations
import com.julesmeister.orbitandchill.ui.components.GradientBox
import com.julesmeister.orbitandchill.ui.components.OrbitInfoButton
import com.julesmeister.orbitandchill.ui.components.common.CompactLanguageToggle

@Composable
fun GongCard(qimenChart: QimenChart) {
    GradientBox {
        Column {
            Text(
                text = "宫 Main Palace",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = qimenChart.gong,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "天盘: ${qimenChart.tianPan}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "地盘: ${qimenChart.diPan}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun NinePalacesChart(
    qimenChart: QimenChart,
    onNinePalacesInfoClick: () -> Unit = {}
) {
    var showChinese by remember { mutableStateOf(true) }
    
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "九宫盘 Nine Palaces",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CompactLanguageToggle(
                        showChinese = showChinese,
                        onToggle = { showChinese = it }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    OrbitInfoButton(
                        onClick = onNinePalacesInfoClick,
                        contentDescription = "Learn about the Nine Palaces"
                    )
                }
            }
            
            // 3x3 Grid
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Row 1: positions 1, 2, 3
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(1, qimenChart.pan.find { it.position == 1 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(2, qimenChart.pan.find { it.position == 2 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(3, qimenChart.pan.find { it.position == 3 }, showChinese, Modifier.weight(1f))
                }
                // Row 2: positions 4, 5, 6
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(4, qimenChart.pan.find { it.position == 4 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(5, qimenChart.pan.find { it.position == 5 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(6, qimenChart.pan.find { it.position == 6 }, showChinese, Modifier.weight(1f))
                }
                // Row 3: positions 7, 8, 9
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(7, qimenChart.pan.find { it.position == 7 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(8, qimenChart.pan.find { it.position == 8 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(9, qimenChart.pan.find { it.position == 9 }, showChinese, Modifier.weight(1f))
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GateLegendItem("休", showChinese)
                GateLegendItem("生", showChinese)
                GateLegendItem("伤", showChinese)
                GateLegendItem("杜", showChinese)
                GateLegendItem("景", showChinese)
                GateLegendItem("死", showChinese)
                GateLegendItem("惊", showChinese)
                GateLegendItem("开", showChinese)
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GodLegendItem("值符", showChinese)
                GodLegendItem("腾蛇", showChinese)
                GodLegendItem("太阴", showChinese)
                GodLegendItem("六合", showChinese)
                GodLegendItem("白虎", showChinese)
                GodLegendItem("玄武", showChinese)
                GodLegendItem("九地", showChinese)
                GodLegendItem("九天", showChinese)
            }
        }
    }
}

@Composable
private fun ProfessionalPalaceCell(
    position: Int,
    pan: QimenPosition?,
    showChinese: Boolean,
    modifier: Modifier = Modifier
) {
    val trigram = QimenInterpretations.Translations.getTrigram(
        when (position) {
            1 -> "坎"
            2 -> "坤"
            3 -> "震"
            4 -> "巽"
            5 -> "中"
            6 -> "乾"
            7 -> "兑"
            8 -> "艮"
            9 -> "离"
            else -> "-"
        },
        showChinese
    )
    
    val direction = QimenInterpretations.Translations.getDirection(
        when (position) {
            1 -> "北"
            2 -> "西南"
            3 -> "东"
            4 -> "东南"
            5 -> "中"
            6 -> "西北"
            7 -> "西"
            8 -> "东北"
            9 -> "南"
            else -> ""
        },
        showChinese
    )
    
    val starText = pan?.fuShen?.let { QimenInterpretations.Translations.getStar(it, showChinese) } ?: "-"
    
    Column(
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp))
            .padding(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "$position",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = trigram,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerHighest, RoundedCornerShape(2.dp))
                .padding(2.dp)
        ) {
            Column {
                Text(
                    text = starText,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = pan?.tianYi?.let { QimenInterpretations.Translations.getStar(it, showChinese) } ?: "-",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
        
        Text(
            text = pan?.ke?.let { QimenInterpretations.Translations.getDoor(it, showChinese) } ?: "-",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.tertiary
        )

        Spacer(modifier = Modifier.height(2.dp))
        
        Text(
            text = direction,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.align(Alignment.End)
        )
    }
}

@Composable
private fun GateLegendItem(symbol: String, showChinese: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = QimenInterpretations.Translations.getDoor(symbol, showChinese),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun GodLegendItem(symbol: String, showChinese: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = QimenInterpretations.Translations.getGod(symbol, showChinese),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}