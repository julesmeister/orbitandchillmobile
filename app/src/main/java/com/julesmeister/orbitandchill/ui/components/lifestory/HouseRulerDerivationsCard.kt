@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.lifestory.HouseRulerDerivation
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.OrbitWhite

/**
 * House Ruler Derivations Card
 * Displays how house rulers connect different life areas
 * Shows the flow of energy from ruled houses through their rulers to placement houses
 */

@Composable
internal fun HouseRulerDerivationsCard(derivations: List<HouseRulerDerivation>) {
    if (derivations.isEmpty()) return

    val connectionColor = Color(0xFFEC4899)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = connectionColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = connectionColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.AccountTree,
                            contentDescription = null,
                            tint = connectionColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = "House Connections",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "How different life areas connect",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            WavyDivider(
                color = connectionColor.copy(alpha = 0.15f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            // Show top 3 most significant derivations
            derivations.take(3).forEach { derivation ->
                HouseRulerDerivationItem(derivation, connectionColor)
            }

            if (derivations.size > 3) {
                Text(
                    text = "+ ${derivations.size - 3} more connections",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Composable
private fun HouseRulerDerivationItem(
    derivation: HouseRulerDerivation,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = OrbitWhite
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Connection visualization
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Ruled house
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = color.copy(alpha = 0.08f)
                ) {
                    Text(
                        text = derivation.ruledHouseName.split(" ").first(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }

                // Connection arrow
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(18.dp)
                )

                // Ruler planet
                Surface(
                    shape = CircleShape,
                    color = color.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = derivation.rulerPlanet.take(2),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = color,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                // Placement
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = color.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = derivation.rulerPlacementName.split(" ").first(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = color,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            // Meaning
            Text(
                text = derivation.connectionMeaning,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Life manifestation
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = color.copy(alpha = 0.06f)
            ) {
                Text(
                    text = derivation.lifeManifestation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                )
            }
        }
    }
}
