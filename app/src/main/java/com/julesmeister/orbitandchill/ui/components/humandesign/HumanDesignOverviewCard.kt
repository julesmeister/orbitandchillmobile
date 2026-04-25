package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.Authority
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignType

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN OVERVIEW CARD
// Main profile card showing Type, Authority, Profile, and Definition
// Similar to CareerOverviewCard
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignOverviewCard(
    type: HumanDesignType,
    authority: Authority,
    profile: String,
    definition: String,
    strategy: String,
    signature: String,
    notSelfTheme: String
) {
    val typeColor = getTypeColor(type)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = typeColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header row with large type symbol
            HeaderRow(type, typeColor, authority, profile, definition)

            HorizontalDivider(color = typeColor.copy(alpha = 0.15f))

            // Key stats row
            StatsRow(type, authority, profile, definition)

            // Strategy summary
            StrategySection(typeColor, strategy, signature, notSelfTheme)
        }
    }
}

@Composable
private fun HeaderRow(
    type: HumanDesignType,
    typeColor: Color,
    authority: Authority,
    profile: String,
    definition: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Your Human Design",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${type.displayName} • ${authority.displayName}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Large Type Symbol
        Surface(
            shape = CircleShape,
            color = typeColor.copy(alpha = 0.2f),
            modifier = Modifier.size(56.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = getTypeSymbol(type),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = typeColor
                )
            }
        }
    }
}

@Composable
private fun StatsRow(
    type: HumanDesignType,
    authority: Authority,
    profile: String,
    definition: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        InfoColumn(
            label = "Type",
            value = type.displayName,
            modifier = Modifier.weight(1f)
        )
        InfoColumn(
            label = "Authority",
            value = authority.displayName.substringBefore(" "),
            modifier = Modifier.weight(1f)
        )
        InfoColumn(
            label = "Profile",
            value = profile,
            modifier = Modifier.weight(1f)
        )
        InfoColumn(
            label = "Definition",
            value = definition.substringBefore(" "),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun StrategySection(
    accentColor: Color,
    strategy: String,
    signature: String,
    notSelfTheme: String
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Strategy
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "✦",
                            style = MaterialTheme.typography.titleMedium,
                            color = accentColor
                        )
                    }
                }
                Column {
                    Text(
                        text = "Your Strategy",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = strategy,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            HorizontalDivider(color = accentColor.copy(alpha = 0.1f))

            // Signature & Not-Self
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoColumn(
                    label = "When Aligned",
                    value = signature,
                    modifier = Modifier.weight(1f)
                )
                InfoColumn(
                    label = "When Misaligned",
                    value = notSelfTheme,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
