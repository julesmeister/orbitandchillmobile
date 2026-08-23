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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.MoonTransitService
import com.julesmeister.orbitandchill.service.calculateElementalBalance
import com.julesmeister.orbitandchill.service.getElementEmoji
import java.time.format.DateTimeFormatter

/**
 * Tablet chart header layout with detailed information
 * @param isCompact true for portrait mode (smaller text/spacing), false for landscape (full size)
 */
@Composable
fun TabletChartHeader(
    person: Person,
    chartData: NatalChartData?,
    isCompact: Boolean = false,
    chartSystem: ChartSystemType = ChartSystemType.PLACIDUS,
    onSystemChanged: ((ChartSystemType) -> Unit)? = null
) {
    val sunSign = chartData?.planets?.find { it.name == "sun" }?.sign ?: "Unknown"
    val birthMoonPhase = remember(person) {
        MoonTransitService.getBirthMoonPhase(person.birthDateTime, person.timezone)
    }
    val dateFormatter = DateTimeFormatter.ofPattern(if (isCompact) "MMM d, yyyy" else "MMMM d, yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("EEEE, h:mm a")
    val date = person.birthDateTime.format(dateFormatter)
    val time = person.birthDateTime.format(timeFormatter)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .chartHeaderSurface(
                shape = TabletHeaderShape,
                patternStyle = DefaultChartHeaderHexagonStyle,
            )
            .padding(if (isCompact) 16.dp else 20.dp),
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
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
            )

            Text(
                text = date,
                style = if (isCompact) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Text(
                text = time,
                style = if (isCompact) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.95f)
            )

            Text(
                text = person.birthPlace,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${String.format("%.2f", person.latitude)}\u00B0, ${String.format("%.2f", person.longitude)}\u00B0",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                )

                // Copy button
                CopyQualitiesButton(chartData = chartData)

                // Chart System Switcher
                ChartSystemSwitcher(
                    selectedSystem = chartData?.chartSystem ?: chartSystem,
                    onSystemChanged = onSystemChanged ?: {}
                )
            }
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
                    tint = AppColors.SunGold,
                    modifier = Modifier.size(if (isCompact) 20.dp else 24.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = sunSign,
                    style = if (isCompact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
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
                    color = MaterialTheme.colorScheme.onPrimaryContainer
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
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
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
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }

                        // Lacking Element (if any)
                        balance.lacking?.let { lacking ->
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "Lacking",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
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
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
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
                            ElementCount("\uD83D\uDD25", balance.fire)
                            ElementCount("\uD83C\uDF0D", balance.earth)
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ElementCount("\uD83D\uDCA8", balance.air)
                            ElementCount("\uD83D\uDCA7", balance.water)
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
internal fun ElementCount(emoji: String, count: Int) {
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
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
        )
    }
}


