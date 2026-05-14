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
import com.julesmeister.orbitandchill.service.qimen.QimenInterpretations
import com.julesmeister.orbitandchill.ui.components.CompactInfoButton
import com.julesmeister.orbitandchill.ui.components.GradientBox
import com.julesmeister.orbitandchill.ui.components.common.CompactLanguageToggle

@Composable
fun GongCard(
    qimenChart: QimenChart,
    showChinese: Boolean,
    onMainPalaceInfoClick: () -> Unit = {}
) {
    val dunName = QimenInterpretations.Translations.getDunName(
        if (qimenChart.isYangDun) "阳遁" else "阴遁",
        showChinese
    )
    val jieqiText = QimenInterpretations.Translations.getJieqi(qimenChart.jieqi, showChinese)
    val sanYuanText = QimenInterpretations.Translations.getSanYuan(qimenChart.sanYuan, showChinese)
    val zhiFuText = QimenInterpretations.Translations.getStar(qimenChart.zhiFuStar, showChinese)
    val zhiShiText = QimenInterpretations.Translations.getDoor(qimenChart.zhiShiDoor, showChinese)

    val structureLabel = if (showChinese) "遁局" else "Structure"
    val jieqiLabel = if (showChinese) "节气" else "Season"
    val zhiFuLabel = if (showChinese) "值符" else "Chief Star"
    val zhiShiLabel = if (showChinese) "值使" else "Chief Door"
    val hourGanzhiLabel = if (showChinese) "时干支" else "Hour Pillar"

    val hourStemTranslation = QimenInterpretations.Translations.getStem(qimenChart.hourGanzhi.getOrNull(0)?.toString() ?: "", showChinese)
    val hourBranchTranslation = QimenInterpretations.Translations.getBranch(qimenChart.hourGanzhi.getOrNull(1)?.toString() ?: "", showChinese)
    val hourPillarDisplay = if (showChinese) qimenChart.hourGanzhi else "$hourStemTranslation $hourBranchTranslation"

    GradientBox {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "宫 Main Palace",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
                CompactInfoButton(
                    text = "Learn More",
                    onClick = onMainPalaceInfoClick
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "$dunName ${qimenChart.juNumber}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "$structureLabel: $dunName, Ju ${qimenChart.juNumber} | $jieqiLabel: $jieqiText | $sanYuanText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$zhiFuLabel: $zhiFuText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "$zhiShiLabel: $zhiShiText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "$hourGanzhiLabel: $hourPillarDisplay",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
fun NinePalacesChart(
    qimenChart: QimenChart,
    showChinese: Boolean,
    onShowChineseChange: (Boolean) -> Unit = {},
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CompactLanguageToggle(
                        showChinese = showChinese,
                        onToggle = onShowChineseChange
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    CompactInfoButton(
                        text = "Learn More",
                        onClick = onNinePalacesInfoClick
                    )
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(4, qimenChart.pan.find { it.position == 4 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(9, qimenChart.pan.find { it.position == 9 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(2, qimenChart.pan.find { it.position == 2 }, showChinese, Modifier.weight(1f))
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(3, qimenChart.pan.find { it.position == 3 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(5, qimenChart.pan.find { it.position == 5 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(7, qimenChart.pan.find { it.position == 7 }, showChinese, Modifier.weight(1f))
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ProfessionalPalaceCell(8, qimenChart.pan.find { it.position == 8 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(1, qimenChart.pan.find { it.position == 1 }, showChinese, Modifier.weight(1f))
                    ProfessionalPalaceCell(6, qimenChart.pan.find { it.position == 6 }, showChinese, Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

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
                GodLegendItem("螣蛇", showChinese)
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

    val starText = pan?.star?.let { QimenInterpretations.Translations.getStar(it, showChinese) } ?: "-"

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
                    text = pan?.god?.let { QimenInterpretations.Translations.getGod(it, showChinese) } ?: "-",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        Text(
            text = pan?.door?.let { QimenInterpretations.Translations.getDoor(it, showChinese) } ?: "-",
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
