@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.lifestory.*

// ═════════════════════════════════════════════════════════════════════════════
// TIMELINE CARDS
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun LifeChaptersTimeline(chapters: List<LifeChapter>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Timeline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Life Chapters",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Major planetary cycles and turning points",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Timeline with mathematically calculated continuous line
            ConnectedTimeline(chapters = chapters)
        }
    }
}

@Composable
private fun ConnectedTimeline(chapters: List<LifeChapter>) {
    val itemSpacing = 16.dp
    val dotSize = 12.dp
    val timelineWidth = 12.dp
    val contentSpacing = 12.dp

    // Pre-calculate all planet colors outside subcompose
    val planetColors = chapters.map { getPlanetColor(it.planet) }

    // Pre-calculate dot colors (MaterialTheme only accessible in @Composable context)
    // Use solid colors so dots hide the line behind them
    val dotColors = chapters.mapIndexed { index, chapter ->
        when {
            chapter.isCurrent -> planetColors[index]
            chapter.isPast -> planetColors[index]
            else -> MaterialTheme.colorScheme.outline
        }
    }

    SubcomposeLayout(modifier = Modifier.fillMaxWidth()) { constraints ->
        // Measure all content items first (without dots/lines)
        val contentMeasurables = chapters.mapIndexed { index, chapter ->
            subcompose("content_$index") {
                TimelineContent(
                    chapter = chapter,
                    planetColor = planetColors[index],
                    addBottomSpacing = index < chapters.lastIndex
                )
            }.first().measure(constraints.copy(minWidth = 0, maxWidth = constraints.maxWidth - timelineWidth.roundToPx() - contentSpacing.roundToPx()))
        }

        // Calculate total height: sum of all content heights + spacing between items
        val itemSpacingPx = itemSpacing.roundToPx()
        val totalContentHeight = contentMeasurables.sumOf { it.height }
        val totalSpacingHeight = itemSpacingPx * (chapters.size - 1).coerceAtLeast(0)
        val totalHeight = totalContentHeight + totalSpacingHeight

        // Calculate dot positions (centered on each content item vertically)
        val dotPositions = mutableListOf<Int>()
        var currentY = 0
        contentMeasurables.forEachIndexed { index, measurable ->
            val contentCenter = currentY + (measurable.height / 2)
            dotPositions.add(contentCenter - (dotSize.roundToPx() / 2))
            currentY += measurable.height + itemSpacingPx
        }

        layout(constraints.maxWidth, totalHeight) {
            // Draw continuous background line
            if (chapters.size > 1) {
                val lineStartY = dotPositions.first() + (dotSize.roundToPx() / 2)
                val lineEndY = dotPositions.last() + (dotSize.roundToPx() / 2)
                val lineHeight = lineEndY - lineStartY

                subcompose("timeline_line") {
                    Box(
                        modifier = Modifier
                            .width(2.dp)
                            .height(lineHeight.dp)
                            .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    )
                }.first().measure(
                    Constraints.fixed(width = 2.dp.roundToPx(), height = lineHeight)
                ).place(timelineWidth.roundToPx() / 2 - 1, lineStartY)
            }

            // Draw each item: dot + content
            contentMeasurables.forEachIndexed { index, contentMeasurable ->
                val dotY = dotPositions[index]
                val dotColor = dotColors[index]

                subcompose("dot_$index") {
                    Surface(
                        shape = CircleShape,
                        color = dotColor,
                        modifier = Modifier.size(dotSize)
                    ) { }
                }.first().measure(Constraints.fixed(dotSize.roundToPx(), dotSize.roundToPx()))
                    .place((timelineWidth.roundToPx() - dotSize.roundToPx()) / 2, dotY)

                // Draw content
                val contentY = if (index == 0) 0 else {
                    // Calculate content position based on centering with dot
                    val dotCenter = dotY + (dotSize.roundToPx() / 2)
                    dotCenter - (contentMeasurable.height / 2)
                }
                contentMeasurable.place(timelineWidth.roundToPx() + contentSpacing.roundToPx(), contentY)
            }
        }
    }
}

@Composable
private fun TimelineContent(
    chapter: LifeChapter,
    planetColor: Color,
    addBottomSpacing: Boolean
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Age ${chapter.age}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = planetColor
            )

            if (chapter.isCurrent) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = planetColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "Now",
                        style = MaterialTheme.typography.labelSmall,
                        color = planetColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            } else if (chapter.isUpcoming) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = "Soon",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Text(
            text = chapter.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = chapter.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Column(
            modifier = Modifier.padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = chapter.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Theme: ${chapter.theme}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = planetColor
                    )
                }
            }
        }

        if (addBottomSpacing) {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
