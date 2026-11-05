package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.Authority
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN AUTHORITY CARD
// Decision-making authority guidance
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignAuthorityCard(
    authority: Authority,
    interpretation: String,
    timing: String,
    isEmotional: Boolean
) {
    val authorityColor = Color(0xFFEC4899) // Pink for authority

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = authorityColor.copy(alpha = 0.06f)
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
                        imageVector = Icons.Default.Gavel,
                        contentDescription = null,
                        tint = authorityColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = "Your Authority",
                subtitle = authority.displayName,
                importance = ImportanceLevel.CRITICAL,
                accentColor = authorityColor
            )

            // Main interpretation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = authorityColor.copy(alpha = 0.12f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "How You Make Decisions",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = authorityColor
                    )
                    Text(
                        text = interpretation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                    )
                }
            }

            // Timing guidance
            TimingSection(authorityColor, timing, isEmotional)

            // Key tip based on authority type
            KeyTip(authority, authorityColor)
        }
    }
}

@Composable
private fun TimingSection(
    accentColor: Color,
    timing: String,
    isEmotional: Boolean
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isEmotional) {
            Color(0xFFFF9800).copy(alpha = 0.08f)
        } else {
            OrbitWhite
        }
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (isEmotional) {
                    Color(0xFFFF9800).copy(alpha = 0.2f)
                } else {
                    accentColor.copy(alpha = 0.15f)
                },
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (isEmotional) "⏳" else "⚡",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Column {
                Text(
                    text = if (isEmotional) "Decision Timing: Wait for Clarity" else "Decision Timing: In the Moment",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isEmotional) Color(0xFFF57C00) else accentColor
                )
                Text(
                    text = timing,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                )
            }
        }
    }
}

@Composable
private fun KeyTip(authority: Authority, accentColor: Color) {
    val tip = when (authority) {
        Authority.EMOTIONAL -> "Never decide in the highs or lows. Sleep on big decisions."
        Authority.SACRAL -> "Listen for the gut response — uh-huh (yes) or uh-uh (no)."
        Authority.SPLENIC -> "Trust that first instinctive hit — it speaks once."
        Authority.EGO_MANIFESTED -> "Listen to what you spontaneously say you'll do."
        Authority.EGO_PROJECTED -> "Let others recognize your value before committing."
        Authority.SELF_PROJECTED -> "Talk through decisions to hear your own truth."
        Authority.MENTAL -> "Discuss with others — your clarity comes from environment."
        Authority.LUNAR -> "Wait 28 days — one full lunar cycle — for major decisions."
    }

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFF4CAF50).copy(alpha = 0.08f)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = Color(0xFF4CAF50).copy(alpha = 0.2f),
                modifier = Modifier.size(28.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "★",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF2E7D32)
                    )
                }
            }
            Text(
                text = tip,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )
        }
    }
}
