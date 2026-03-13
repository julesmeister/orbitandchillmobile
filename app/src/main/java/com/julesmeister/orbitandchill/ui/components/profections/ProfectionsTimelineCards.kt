package com.julesmeister.orbitandchill.ui.components.profections

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.ProfectionResult
import com.julesmeister.orbitandchill.service.ProfectionYear

// ── 12-Year Timeline ───────────────────────────────────────────────────

@Composable
internal fun TimelineCard(profection: ProfectionResult) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "12-Year Profection Cycle",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )

            // Grid: 4 columns x 3 rows
            for (rowIdx in 0..2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    for (colIdx in 0..3) {
                        val idx = rowIdx * 4 + colIdx
                        if (idx < profection.timeline.size) {
                            TimelineCell(
                                year = profection.timeline[idx],
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TimelineCell(year: ProfectionYear, modifier: Modifier = Modifier) {
    val signColor = getSignColor(year.sign)
    val bgColor = if (year.isCurrent) signColor.copy(alpha = 0.15f)
    else MaterialTheme.colorScheme.surfaceContainerHigh

    Surface(
        modifier = modifier
            .then(
                if (year.isCurrent) Modifier.border(
                    width = 2.dp,
                    color = signColor,
                    shape = RoundedCornerShape(8.dp)
                ) else Modifier
            ),
        shape = RoundedCornerShape(8.dp),
        color = bgColor
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "${year.age}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = if (year.isCurrent) FontWeight.Bold else FontWeight.Medium,
                color = if (year.isCurrent) signColor else MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = year.sign.take(3),
                style = MaterialTheme.typography.labelSmall,
                color = if (year.isCurrent) signColor else MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Text(
                text = "${year.house}H",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = if (year.isCurrent) signColor.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ── Interpretation Card ────────────────────────────────────────────────

@Composable
internal fun InterpretationCard(profection: ProfectionResult) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "This Year's Theme",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = profection.interpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )
        }
    }
}
