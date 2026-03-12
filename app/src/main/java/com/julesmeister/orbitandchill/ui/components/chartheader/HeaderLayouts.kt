package com.julesmeister.orbitandchill.ui.components.chartheader

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.MoonTransitService
import com.julesmeister.orbitandchill.service.PlanetDominanceService
import com.julesmeister.orbitandchill.service.calculateElementalBalance
import com.julesmeister.orbitandchill.service.getElementEmoji
import java.time.format.DateTimeFormatter

/**
 * Tablet chart header layout with detailed information
 * @param isCompact true for portrait mode (smaller text/spacing), false for landscape (full size)
 */
@Composable
fun TabletChartHeader(person: Person, chartData: NatalChartData?, isCompact: Boolean = false) {
    val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"
    val birthMoonPhase = remember(person) {
        MoonTransitService.getBirthMoonPhase(person.birthDateTime, person.timezone)
    }
    val dateFormatter = DateTimeFormatter.ofPattern(if (isCompact) "MMM d, yyyy" else "MMMM d, yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("EEEE, h:mm a")
    val date = person.birthDateTime.format(dateFormatter)
    val time = person.birthDateTime.format(timeFormatter)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        // Left column: Name, date, time, location
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(if (isCompact) 8.dp else 12.dp)
        ) {
            Text(
                text = "${person.name}'s Natal Chart",
                style = if (isCompact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.White.copy(alpha = 0.9f)
            )

            Text(
                text = date,
                style = if (isCompact) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = time,
                style = if (isCompact) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.95f)
            )

            Text(
                text = person.birthPlace,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )

            Text(
                text = "${String.format("%.2f", person.latitude)}°, ${String.format("%.2f", person.longitude)}°",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.7f)
            )
        }

        Spacer(modifier = Modifier.width(if (isCompact) 16.dp else 24.dp))

        // Right column: Sun sign + Elemental Balance
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(if (isCompact) 12.dp else 16.dp)
        ) {
            // Sun Sign with icon
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.WbSunny,
                    contentDescription = null,
                    tint = Color(0xFFFFD700),
                    modifier = Modifier.size(if (isCompact) 20.dp else 24.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = sunSign,
                    style = if (isCompact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Birth Moon Phase
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = birthMoonPhase.emoji,
                    style = if (isCompact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = birthMoonPhase.phaseName,
                    style = if (isCompact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Elemental Balance (if chart data available)
            chartData?.let {
                val balance = remember(chartData) { calculateElementalBalance(chartData) }

                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Dominant and Lacking side by side
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Dominant Element
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "Dominant",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = getElementEmoji(balance.dominant),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = balance.dominant,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        // Lacking Element (if any)
                        balance.lacking?.let { lacking ->
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "Lacking",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = getElementEmoji(lacking),
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    Text(
                                        text = lacking,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                    }

                    // Element distribution counts in 2x2 grid
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ElementCount("🔥", balance.fire)
                            ElementCount("🌍", balance.earth)
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ElementCount("💨", balance.air)
                            ElementCount("💧", balance.water)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Small element count display
 */
@Composable
private fun ElementCount(emoji: String, count: Int) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = emoji,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = count.toString(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.9f)
        )
    }
}

/**
 * Phone chart header layout with compact information
 */
@Composable
fun PhoneChartHeader(person: Person, chartData: NatalChartData?) {
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("EEE, h:mm a")
    val date = person.birthDateTime.format(dateFormatter)
    val time = person.birthDateTime.format(timeFormatter)
    val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"
    val birthMoonPhase = remember(person) {
        MoonTransitService.getBirthMoonPhase(person.birthDateTime, person.timezone)
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Compact top row: Name and Sun Sign
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = person.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            // Sun Sign and Moon Phase
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Sun Sign
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = sunSign,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
                // Moon Phase
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = birthMoonPhase.emoji,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = birthMoonPhase.phaseName,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Date and time in one compact row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = date,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f)
            )
            Text(
                text = "•",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.5f)
            )
            Text(
                text = time,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Location only (coordinates hidden for minimalism)
        Text(
            text = person.birthPlace,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Normal,
            color = Color.White.copy(alpha = 0.7f)
        )

        // Elemental Balance (compact) - if chart data available
        chartData?.let {
            val balance = remember(chartData) { calculateElementalBalance(chartData) }
            Spacer(modifier = Modifier.height(8.dp))

            // Single compact row with dominant/lacking and counts
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Dominant and lacking in compact format
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Dominant
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = getElementEmoji(balance.dominant),
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = balance.dominant,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    // Lacking (if any)
                    balance.lacking?.let { lacking ->
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.5f)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = getElementEmoji(lacking),
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                text = "lacks $lacking",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Normal,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }
                }

                // Element counts (compact)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🔥${balance.fire}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "🌍${balance.earth}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "💨${balance.air}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "💧${balance.water}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}