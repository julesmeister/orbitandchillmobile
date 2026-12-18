package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart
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
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "$dunName ${qimenChart.juNumber}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "$structureLabel: $dunName, Ju ${qimenChart.juNumber}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "$jieqiLabel: $jieqiText | $sanYuanText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$zhiFuLabel: $zhiFuText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 1
                    )
                    Text(
                        text = "$zhiShiLabel: $zhiShiText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 1
                    )
                    Text(
                        text = "$hourGanzhiLabel: $hourPillarDisplay",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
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
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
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

            QimenNinePalaceBoard(
                qimenChart = qimenChart,
                showChinese = showChinese,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }

