package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Dialog showing Person 2's planet and its aspects to Person 1's chart in synastry
 */
@Composable
fun SynastryPlanetDialog(
    person1Name: String,
    person2Name: String,
    person2PlanetName: String,
    chart1: NatalChartData,
    chart2: NatalChartData,
    onDismiss: () -> Unit,
    onAspectClick: (SynastryAspect) -> Unit
) {
    // Find Person 2's planet
    val person2Planet = chart2.planets.find { it.name.equals(person2PlanetName, ignoreCase = true) }

    if (person2Planet == null) {
        onDismiss()
        return
    }

    // Calculate all synastry aspects for this planet
    val allSynastryAspects = calculateSynastryAspects(chart1, chart2)

    // Filter to only aspects involving this Person 2 planet
    val relevantAspects = allSynastryAspects.filter { aspect ->
        aspect.person2Planet.equals(person2PlanetName, ignoreCase = true)
    }.sortedByDescending { kotlin.math.abs(it.orb) } // Sort by tightest orb first

    // Use a consistent header color (purple/violet for synastry)
    val headerColor = Color(0xFF7C3AED) // Purple for synastry connections
    val textColor = Color.White

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = headerColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "$person2Name's ${person2PlanetName.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(4.dp))

                val signNames = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
                    "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")
                val signIndex = (person2Planet.longitude / 30).toInt() % 12
                val signName = signNames.getOrNull(signIndex) ?: "Unknown"
                val degreeInSign = (person2Planet.longitude % 30).toInt()
                val minuteInSign = (((person2Planet.longitude % 30) - degreeInSign) * 60).toInt()

                Text(
                    text = "$degreeInSign° $signName $minuteInSign'${if (person2Planet.retrograde) " ℞" else ""}",
                    style = MaterialTheme.typography.titleMedium,
                    color = textColor.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Aspects to $person1Name's chart",
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor.copy(alpha = 0.8f)
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            if (relevantAspects.isEmpty()) {
                // No aspects found
                AnimatedBubble(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFF8F9FA),
                    delay = 100,
                    straightEdgeOnLeft = false,
                    dialogVisible = visible
                ) {
                    Text(
                        text = "No major aspects found between ${person2Name}'s ${person2PlanetName.capitalizedFirst()} and ${person1Name}'s chart.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF666666),
                        lineHeight = 24.sp
                    )
                }
            } else {
                // Show aspect count
                AnimatedBubble(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFE3F2FD),
                    delay = 100,
                    straightEdgeOnLeft = false,
                    dialogVisible = visible
                ) {
                    Text(
                        text = "🔗 ${relevantAspects.size} aspect${if (relevantAspects.size != 1) "s" else ""} found",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1565C0)
                    )
                }

                // List each aspect as a clickable bubble
                relevantAspects.forEachIndexed { index, aspect ->
                    AnimatedBubble(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onAspectClick(aspect) },
                        color = Color(0xFFF8F9FA),
                        delay = 200L + (index * 50L),
                        straightEdgeOnLeft = index % 2 == 1,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${person2PlanetName.capitalizedFirst()} ${aspect.aspect.capitalizedFirst()} ${person1Name}'s ${aspect.person1Planet.capitalizedFirst()}",
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.ZodiacText
                                )
                                Text(
                                    text = "${String.format("%.1f", aspect.orb)}°",
                                    modifier = Modifier.padding(start = 12.dp),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF666666)
                                )
                            }
                            Text(
                                text = "Tap for detailed interpretation",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }
        }
    )
}
