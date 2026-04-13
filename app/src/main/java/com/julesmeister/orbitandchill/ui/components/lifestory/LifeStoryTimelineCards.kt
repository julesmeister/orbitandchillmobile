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
internal fun LifeChaptersTimeline(
    chapters: List<LifeChapter>,
    rulerEvents: List<RulerTimelineEvent> = emptyList()
) {
    // Merge chapters and ruler events, prioritizing chapters at same age
    val mergedItems = mergeTimelineItems(chapters, rulerEvents)
    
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

            // Timeline with merged chapters and ruler events
            ConnectedTimelineWithRulers(items = mergedItems)
        }
    }
}

/**
 * Merge LifeChapters and RulerTimelineEvents, keeping chapters as primary
 * and adding ruler events where they don't conflict
 */
private fun mergeTimelineItems(
    chapters: List<LifeChapter>,
    rulerEvents: List<RulerTimelineEvent>
): List<TimelineItem> {
    val items = mutableListOf<TimelineItem>()
    
    // Add all chapters as primary items
    chapters.forEach { chapter ->
        items.add(TimelineItem.ChapterItem(chapter))
    }
    
    // Add ruler events that don't conflict with chapter ages
    val chapterAges = chapters.map { it.age }.toSet()
    rulerEvents
        .filter { it.significance >= 4 } // Only high significance events
        .filter { it.age !in chapterAges } // Don't conflict with chapter ages
        .distinctBy { it.age } // One event per age
        .forEach { event ->
            items.add(TimelineItem.RulerEventItem(event))
        }
    
    return items.sortedBy { it.age }
}

/**
 * Sealed class for merged timeline items
 */
private sealed class TimelineItem {
    abstract val age: Int
    abstract val isPast: Boolean
    abstract val isCurrent: Boolean
    abstract val isUpcoming: Boolean
    
    data class ChapterItem(val chapter: LifeChapter) : TimelineItem() {
        override val age = chapter.age
        override val isPast = chapter.isPast
        override val isCurrent = chapter.isCurrent
        override val isUpcoming = chapter.isUpcoming
    }
    
    data class RulerEventItem(val event: RulerTimelineEvent) : TimelineItem() {
        override val age = event.age
        override val isPast = event.isPast
        override val isCurrent = event.isCurrent
        override val isUpcoming = event.isUpcoming
    }
}

@Composable
private fun ConnectedTimelineWithRulers(items: List<TimelineItem>) {
    val itemSpacing = 16.dp
    val dotSize = 12.dp
    val timelineWidth = 12.dp
    val contentSpacing = 12.dp

    // Pre-calculate colors for each item type
    val itemColors = items.map { item ->
        when (item) {
            is TimelineItem.ChapterItem -> getPlanetColor(item.chapter.planet)
            is TimelineItem.RulerEventItem -> getRulerEventColor(item.event.condition)
        }
    }

    // Pre-calculate dot colors
    val dotColors = items.mapIndexed { index, item ->
        val baseColor = itemColors[index]
        when {
            item.isCurrent -> baseColor
            item.isPast -> baseColor
            else -> MaterialTheme.colorScheme.outline
        }
    }

    SubcomposeLayout(modifier = Modifier.fillMaxWidth()) { constraints ->
        // Measure all content items
        val contentMeasurables = items.mapIndexed { index, item ->
            subcompose("content_$index") {
                when (item) {
                    is TimelineItem.ChapterItem -> TimelineChapterContent(
                        chapter = item.chapter,
                        planetColor = itemColors[index] as Color,
                        addBottomSpacing = index < items.lastIndex
                    )
                    is TimelineItem.RulerEventItem -> TimelineRulerContent(
                        event = item.event,
                        conditionColor = itemColors[index] as Color,
                        addBottomSpacing = index < items.lastIndex
                    )
                }
            }.first().measure(constraints.copy(minWidth = 0, maxWidth = constraints.maxWidth - timelineWidth.roundToPx() - contentSpacing.roundToPx()))
        }

        // Calculate total height
        val itemSpacingPx = itemSpacing.roundToPx()
        val totalContentHeight = contentMeasurables.sumOf { it.height }
        val totalSpacingHeight = itemSpacingPx * (items.size - 1).coerceAtLeast(0)
        val totalHeight = totalContentHeight + totalSpacingHeight

        // Calculate dot positions
        val dotPositions = mutableListOf<Int>()
        var currentY = 0
        contentMeasurables.forEachIndexed { index, measurable ->
            val contentCenter = currentY + (measurable.height / 2)
            dotPositions.add(contentCenter - (dotSize.roundToPx() / 2))
            currentY += measurable.height + itemSpacingPx
        }

        layout(constraints.maxWidth, totalHeight) {
            // Draw continuous background line
            if (items.size > 1) {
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

            // Draw each item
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
                    val dotCenter = dotY + (dotSize.roundToPx() / 2)
                    dotCenter - (contentMeasurable.height / 2)
                }
                contentMeasurable.place(timelineWidth.roundToPx() + contentSpacing.roundToPx(), contentY)
            }
        }
    }
}

private fun getRulerEventColor(condition: RulerCondition): Color {
    return when (condition) {
        RulerCondition.VERY_STRONG -> Color(0xFF10B981) // Green
        RulerCondition.STRONG -> Color(0xFF22C55E) // Light green
        RulerCondition.MODERATE -> Color(0xFF6B7280) // Gray
        RulerCondition.WEAK -> Color(0xFFF59E0B) // Orange
        RulerCondition.AFFLICTED -> Color(0xFFEF4444) // Red
    }
}

@Composable
private fun TimelineChapterContent(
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

@Composable
private fun TimelineRulerContent(
    event: RulerTimelineEvent,
    conditionColor: Color,
    addBottomSpacing: Boolean
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Age ${event.age}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = conditionColor
            )

            // Condition badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = conditionColor.copy(alpha = 0.15f)
            ) {
                val conditionText = when (event.condition) {
                    RulerCondition.VERY_STRONG -> "Strong"
                    RulerCondition.STRONG -> "Good"
                    RulerCondition.MODERATE -> "Neutral"
                    RulerCondition.WEAK -> "Weak"
                    RulerCondition.AFFLICTED -> "Challenging"
                }
                Text(
                    text = conditionText,
                    style = MaterialTheme.typography.labelSmall,
                    color = conditionColor,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            if (event.isCurrent) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = "Active",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            } else if (event.isUpcoming) {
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
            text = event.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = event.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Show the prediction text
        Surface(
            modifier = Modifier.padding(top = 8.dp),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = event.prediction,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (addBottomSpacing) {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
