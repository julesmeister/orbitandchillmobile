package com.julesmeister.orbitandchill.ui.components.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenGong
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.service.qimen.QimenInterpretations.Translations
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.readableOnLight

/**
 * The nine palaces drawn as a traditional 奇门 plate: one square board ruled into a 3×3 grid in
 * Luo Shu order (4 9 2 / 3 5 7 / 8 1 6), South at the top with the compass marked around it.
 * Each palace is tinted by its Five-Phase element and carries its trigram as a faint watermark.
 */
@Composable
fun QimenNinePalaceBoard(
    qimenChart: QimenChart,
    showChinese: Boolean,
    modifier: Modifier = Modifier,
) {
    val lineColor = MaterialTheme.colorScheme.outline
    val rows = listOf(listOf(4, 9, 2), listOf(3, 5, 7), listOf(8, 1, 6))
    val (south, north, east, west) =
        if (showChinese) listOf("南", "北", "东", "西") else listOf("S", "N", "E", "W")

    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        CompassLabel(south)
        Row(verticalAlignment = Alignment.CenterVertically) {
            CompassLabel(east)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .border(2.dp, lineColor, RoundedCornerShape(2.dp))
            ) {
                rows.forEachIndexed { r, row ->
                    Row(modifier = Modifier.weight(1f)) {
                        row.forEachIndexed { c, position ->
                            val pan = qimenChart.pan.find { it.position == position }
                            PalaceCell(
                                position = position,
                                pan = pan,
                                // 天禽 has no palace of its own on the turning plate; it rides with 天芮.
                                isChiefStar = pan != null && pan.star.isNotEmpty() && pan.star ==
                                    (if (qimenChart.zhiFuStar == "天禽") "天芮" else qimenChart.zhiFuStar),
                                isChiefDoor = pan != null && pan.door.isNotEmpty() && pan.door == qimenChart.zhiShiDoor,
                                isVoid = position in qimenChart.voidPalaces,
                                isHorse = position == qimenChart.horsePalace,
                                showChinese = showChinese,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .drawBehind {
                                        val w = 1.dp.toPx()
                                        if (c < 2) drawLine(lineColor, Offset(size.width, 0f), Offset(size.width, size.height), w)
                                        if (r < 2) drawLine(lineColor, Offset(0f, size.height), Offset(size.width, size.height), w)
                                    }
                            )
                        }
                    }
                }
            }
            CompassLabel(west)
        }
        CompassLabel(north)
    }
}

@Composable
private fun CompassLabel(text: String) {
    Text(
        text = text,
        modifier = Modifier
            .padding(4.dp)
            .clearAndSetSemantics {},  // the palaces already announce their direction
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** Five-Phase element of each Luo Shu palace: 1 Water, 3/4 Wood, 9 Fire, 2/5/8 Earth, 6/7 Metal. */
private fun palaceElementColor(position: Int): Color = when (position) {
    1 -> Color(0xFF1E5AA8)       // water
    3, 4 -> Color(0xFF2E7D32)    // wood
    9 -> Color(0xFFC62828)       // fire
    6, 7 -> Color(0xFF546E7A)    // metal
    else -> Color(0xFFA16207)    // earth (2, 5, 8)
}

/**
 * ```
 *  神 god       符 使 空 马 (markers)
 *          (卦 watermark)
 *  星 star      天盘干 heaven stem
 *  门 door      地盘干 earth stem
 *  # · direction
 * ```
 */
@Composable
private fun PalaceCell(
    position: Int,
    pan: QimenPosition?,
    isChiefStar: Boolean,
    isChiefDoor: Boolean,
    isVoid: Boolean,
    isHorse: Boolean,
    showChinese: Boolean,
    modifier: Modifier = Modifier,
) {
    val gong = QimenGong.entries.firstOrNull { it.luoshuNumber == position }
    val element = palaceElementColor(position)

    fun orBlank(v: String?, tr: (String) -> String) = v?.takeIf { it.isNotBlank() }?.let(tr) ?: ""
    val god = orBlank(pan?.god) { Translations.getGod(it, showChinese) }
    val star = orBlank(pan?.star) { Translations.getStar(it, showChinese) }
    val door = orBlank(pan?.door) { Translations.getDoor(it, showChinese) }
    val heavenStem = orBlank(pan?.heavenStem) { Translations.getStem(it, showChinese) }
    val earthStem = orBlank(pan?.earthStem) { Translations.getStem(it, showChinese) }
    val direction = gong?.let { Translations.getDirection(it.directionChinese, showChinese) } ?: ""
    val trigramName = gong?.let { Translations.getTrigram(it.trigram, showChinese) } ?: ""

    val doorChinese = pan?.door.orEmpty()
    val doorColor = when {
        doorChinese.any { it in "开休生" } -> OrbitAccent.Positive.readableOnLight()  // auspicious
        doorChinese.any { it in "死惊伤" } -> OrbitAccent.Negative.readableOnLight()  // inauspicious
        else -> MaterialTheme.colorScheme.onSurface                                   // 杜 景: neutral
    }

    Box(
        modifier = modifier
            .background(element.copy(alpha = if (position == 5) 0.12f else 0.06f))
            .semantics(mergeDescendants = true) {
                contentDescription = buildString {
                    append("Palace $position, $trigramName, $direction. ")
                    if (star.isNotEmpty()) append("Star $star, heaven stem $heavenStem. ")
                    if (door.isNotEmpty()) append("Door $door, ")
                    append("earth stem $earthStem.")
                    if (god.isNotEmpty()) append(" God $god.")
                    if (isChiefStar) append(" Chief star.")
                    if (isChiefDoor) append(" Chief door.")
                    if (isVoid) append(" Void.")
                    if (isHorse) append(" Horse star.")
                }
            }
    ) {
        // Trigram watermark — decorative, so it may sit below text contrast.
        Text(
            text = gong?.trigram ?: "",
            modifier = Modifier.align(Alignment.Center),
            fontSize = 44.sp,
            fontWeight = FontWeight.Bold,
            color = element.copy(alpha = 0.10f),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 5.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CellText(god, OrbitAccent.Violet.readableOnLight(), Modifier.weight(1f))
                if (isChiefStar) MarkerBadge(if (showChinese) "符" else "ZF", OrbitAccent.Amber)
                if (isChiefDoor) MarkerBadge(if (showChinese) "使" else "ZS", OrbitAccent.Amber)
                if (isVoid) MarkerBadge(if (showChinese) "空" else "∅", MaterialTheme.colorScheme.onSurfaceVariant)
                if (isHorse) MarkerBadge(if (showChinese) "马" else "H", OrbitAccent.Teal)
            }
            Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                PairRow(star, OrbitAccent.Indigo.readableOnLight(), heavenStem, OrbitAccent.Orange.readableOnLight())
                PairRow(door, doorColor, earthStem, MaterialTheme.colorScheme.onSurface)
            }
            Text(
                text = "$position · $direction",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/** Name on the left, its stem large on the right — star+heaven stem, door+earth stem. */
@Composable
private fun PairRow(name: String, nameColor: Color, stem: String, stemColor: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        CellText(name, nameColor, Modifier.weight(1f), bold = true)
        Text(
            text = stem,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = stemColor,
            maxLines = 1,
        )
    }
}

@Composable
private fun CellText(text: String, color: Color, modifier: Modifier = Modifier, bold: Boolean = false) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

/** Corner marker: 符/使 chief star & door, 空 void, 马 horse star. */
@Composable
private fun MarkerBadge(text: String, color: Color) {
    val accent = color.readableOnLight()
    Text(
        text = text,
        modifier = Modifier
            .padding(start = 2.dp)
            .background(accent.copy(alpha = 0.14f), RoundedCornerShape(4.dp))
            .padding(horizontal = 3.dp),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = accent,
    )
}
