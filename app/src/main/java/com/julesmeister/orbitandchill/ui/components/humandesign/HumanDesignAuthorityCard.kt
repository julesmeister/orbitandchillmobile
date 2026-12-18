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
        Authority.EMOTIONAL -> "Your clearest answers come once your feelings settle, often after a night's sleep."
        Authority.SACRAL -> "Your gut reacts first: a pull toward something, or a sinking \"nope.\""
        Authority.SPLENIC -> "Quick, quiet hunches in the moment that don't repeat themselves."
        Authority.EGO_MANIFESTED -> "What you really want slips out in what you spontaneously say you'll do."
        Authority.EGO_PROJECTED -> "Your heart keeps returning to what's truly worth your effort."
        Authority.SELF_PROJECTED -> "You hear your own answer when you talk a decision through out loud."
        Authority.MENTAL -> "Clarity comes from conversations and from being in the right place."
        Authority.LUNAR -> "Big decisions become clear over about a month, as your view shifts day by day."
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
