package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.DefinedChannel
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

// ═════════════════════════════════════════════════════════════════════════════
// HUMAN DESIGN CHANNELS CARD
// Defined channels with descriptions and gate connections
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun HumanDesignChannelsCard(
    channels: List<DefinedChannel>
) {
    if (channels.isEmpty()) return

    val channelsColor = Color(0xFF059669) // Emerald for channels

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = channelsColor.copy(alpha = 0.06f)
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
                        imageVector = Icons.Default.ElectricBolt,
                        contentDescription = null,
                        tint = channelsColor,
                        modifier = Modifier.size(22.dp)
                    )
                },
                title = "Defined Channels",
                subtitle = "${channels.size} built-in traits that are always part of you",
                importance = ImportanceLevel.SUPPORTING,
                accentColor = channelsColor
            )

            // Explanation
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrbitWhite
            ) {
                Text(
                    text = "A channel is a link between two centers. Each one is a trait or talent that's always switched on in you, so people will usually recognize it in you whatever mood you're in.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp)
                )
            }

            // Channel list
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                channels.forEach { channel ->
                    ChannelItem(channel, channelsColor)
                }
            }
        }
    }
}

@Composable
private fun ChannelItem(
    channel: DefinedChannel,
    accentColor: Color
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = OrbitWhite
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Channel name and gates
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "⚡",
                            style = MaterialTheme.typography.labelMedium,
                            color = accentColor
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Channel of ${channel.channel.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = accentColor.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "Gate ${channel.channel.gate1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accentColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "—",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = accentColor.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "Gate ${channel.channel.gate2}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accentColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // Description
            Text(
                text = getChannelDescription(channel.channel),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )
        }
    }
}
