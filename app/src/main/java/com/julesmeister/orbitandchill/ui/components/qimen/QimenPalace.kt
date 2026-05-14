package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.ui.components.GradientBox
import com.julesmeister.orbitandchill.ui.components.OrbitInfoButton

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
                OrbitInfoButton(
                    onClick = onNinePalacesInfoClick,
                    contentDescription = "Learn about the Nine Palaces"
                )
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
                    ProfessionalPalaceCell(1, qimenChart.pan.find { it.position == 1 }, Modifier.weight(1f))
                    ProfessionalPalaceCell(2, qimenChart.pan.find { it.position == 2 }, Modifier.weight(1f))
                    ProfessionalPalaceCell(3, qimenChart.pan.find { it.position == 3 }, Modifier.weight(1f))
                }
                // Row 2: positions 4, 5, 6
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(4, qimenChart.pan.find { it.position == 4 }, Modifier.weight(1f))
                    ProfessionalPalaceCell(5, qimenChart.pan.find { it.position == 5 }, Modifier.weight(1f))
                    ProfessionalPalaceCell(6, qimenChart.pan.find { it.position == 6 }, Modifier.weight(1f))
                }
                // Row 3: positions 7, 8, 9
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(7, qimenChart.pan.find { it.position == 7 }, Modifier.weight(1f))
                    ProfessionalPalaceCell(8, qimenChart.pan.find { it.position == 8 }, Modifier.weight(1f))
                    ProfessionalPalaceCell(9, qimenChart.pan.find { it.position == 9 }, Modifier.weight(1f))
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GateLegendItem("休", "Rest")
                GateLegendItem("生", "Life")
                GateLegendItem("伤", "Harm")
                GateLegendItem("杜", "Block")
                GateLegendItem("景", "Scene")
                GateLegendItem("死", "Death")
                GateLegendItem("惊", "Shock")
                GateLegendItem("开", "Open")
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GodLegendItem("符", "God")
                GodLegendItem("蛇", "Snake")
                GodLegendItem("阴", "Yin")
                GodLegendItem("六", "Six")
                GodLegendItem("白", "White")
                GodLegendItem("合", "Unity")
                GodLegendItem("龙", "Dragon")
                GodLegendItem("空", "Empty")
            }
        }
    }
}

@Composable
private fun ProfessionalPalaceCell(
    position: Int,
    pan: QimenPosition?,
    modifier: Modifier = Modifier
) {
    val trigram = when (position) {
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
    }
    
    val direction = when (position) {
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
    }
    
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
                    text = pan?.tian ?: "-",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = pan?.fuShen ?: "-",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
        
        Text(
            text = pan?.ke ?: "-",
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
private fun GateLegendItem(symbol: String, name: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = symbol,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = name,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun GodLegendItem(symbol: String, name: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = symbol,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = name,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}