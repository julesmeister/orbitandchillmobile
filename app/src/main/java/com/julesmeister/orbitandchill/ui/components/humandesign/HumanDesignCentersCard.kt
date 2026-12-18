package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN CENTERS CARD
// Defined and undefined centers with interpretations
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignCentersCard(
    definedCenters: Set<HumanDesignConstants.Center>,
    undefinedCenters: Set<HumanDesignConstants.Center>,
    getCenterInterpretation: (HumanDesignConstants.Center) -> Pair<String, String>
) {
    val centersColor = Color(0xFF4F46E5) // Indigo for centers

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = centersColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            CardHeader(
                icon = {
                    Icon(
                        imageVector = Icons.Default.Adjust,
                        contentDescription = null,
                        tint = centersColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = "Energy Centers",
                subtitle = "The 9 areas of your energy, and which ones stay steady",
                importance = ImportanceLevel.SUPPORTING,
                accentColor = centersColor
            )

            // Defined Centers section
            if (definedCenters.isNotEmpty()) {
                CenterSection(
                    title = "Defined Centers — Consistent Energy",
                    subtitle = "Steady parts of you that stay the same no matter who you're with",
                    centers = definedCenters,
                    isDefined = true,
                    getCenterInterpretation = getCenterInterpretation,
                    accentColor = centersColor
                )
            }

            // Undefined Centers section
            if (undefinedCenters.isNotEmpty()) {
                CenterSection(
                    title = "Open Centers — Where You Pick Up Others' Energy",
                    subtitle = "Open parts of you that pick up and magnify other people's energy",
                    centers = undefinedCenters,
                    isDefined = false,
                    getCenterInterpretation = getCenterInterpretation,
                    accentColor = Color(0xFF64748B)
                )
            }
        }
    }
}

@Composable
private fun CenterSection(
    title: String,
    subtitle: String,
    centers: Set<HumanDesignConstants.Center>,
    isDefined: Boolean,
    getCenterInterpretation: (HumanDesignConstants.Center) -> Pair<String, String>,
    accentColor: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = accentColor
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(4.dp))

        centers.forEach { center ->
            val (definedInterp, undefinedInterp) = getCenterInterpretation(center)
            CenterItem(
                center = center,
                interpretation = if (isDefined) definedInterp else undefinedInterp,
                isDefined = isDefined,
                centerColor = getCenterColor(center.displayName)
            )
        }
    }
}

@Composable
private fun CenterItem(
    center: HumanDesignConstants.Center,
    interpretation: String,
    isDefined: Boolean,
    centerColor: Color
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isDefined) {
            centerColor.copy(alpha = 0.15f)
        } else {
            OrbitWhite
        }
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Center color indicator
            Surface(
                shape = CircleShape,
                color = centerColor,
                modifier = Modifier.size(16.dp)
            ) {}

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = center.displayName,
                        modifier = Modifier.weight(1f, fill = false),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = if (isDefined) {
                            centerColor.copy(alpha = 0.3f)
                        } else {
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        }
                    ) {
                        Text(
                            text = if (isDefined) "Defined" else "Open",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isDefined) centerColor else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = interpretation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                )
            }
        }
    }
}
