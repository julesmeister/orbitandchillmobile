package com.julesmeister.orbitandchill.ui.components.chartheader

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.qualities.getOrdinalHouse
import com.julesmeister.orbitandchill.service.MoonTransitService
import com.julesmeister.orbitandchill.service.calculateElementalBalance
import com.julesmeister.orbitandchill.service.getElementEmoji
import com.julesmeister.orbitandchill.util.UserPreferences
import java.time.format.DateTimeFormatter

private val standardPlanets = listOf(
    "Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter",
    "Saturn", "Uranus", "Neptune", "Pluto"
)

/**
 * Phone chart header layout with compact information
 */
@Composable
fun PhoneChartHeader(
    person: Person,
    chartData: NatalChartData?,
    chartSystem: ChartSystemType = ChartSystemType.PLACIDUS,
    onSystemChanged: ((ChartSystemType) -> Unit)? = null
) {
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
                        tint = AppColors.SunGold,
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
                text = "\u2022",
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

        // Location with chart system switcher and copy button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = person.birthPlace,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Normal,
                color = Color.White.copy(alpha = 0.7f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Copy button and Chart System Switcher
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Copy button - always visible, works when chartData available
                CopyQualitiesButton(chartData = chartData)

                // Chart System Switcher
                ChartSystemSwitcher(
                    selectedSystem = chartData?.chartSystem ?: chartSystem,
                    onSystemChanged = onSystemChanged ?: {}
                )
            }
        }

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
                            text = "\u2022",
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
                        text = "\uD83D\uDD25${balance.fire}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "\uD83C\uDF0D${balance.earth}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "\uD83D\uDCA8${balance.air}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "\uD83D\uDCA7${balance.water}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
private fun CopyQualitiesButton(chartData: NatalChartData?) {
    val context = LocalContext.current
    val hasData = chartData != null && chartData.planets.isNotEmpty()
    val isPremium = remember { UserPreferences.isSubscriptionActive(context) }
    val showButton = hasData && isPremium

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .clickable {
                when {
                    !isPremium -> Toast.makeText(context, "Premium feature - Subscribe to copy chart", Toast.LENGTH_SHORT).show()
                    !hasData -> Toast.makeText(context, "Select a person to copy chart", Toast.LENGTH_SHORT).show()
                    else -> copyChartQualitiesToClipboard(context, chartData!!)
                }
            }
            .padding(horizontal = 6.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.ContentCopy,
            contentDescription = "Copy chart qualities",
            tint = if (showButton) Color.White.copy(alpha = 0.8f) else Color.White.copy(alpha = 0.4f),
            modifier = Modifier.size(14.dp)
        )
        Text(
            text = "COPY",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = if (showButton) Color.White.copy(alpha = 0.8f) else Color.White.copy(alpha = 0.4f)
        )
    }
}

private fun copyChartQualitiesToClipboard(context: Context, chartData: NatalChartData) {
    val copyString = generateChartCopyString(chartData)
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Chart Qualities", copyString)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, "Chart qualities copied!", Toast.LENGTH_SHORT).show()
}

private fun generateChartCopyString(chartData: NatalChartData): String {
    val sb = StringBuilder()
    sb.appendLine("=== NATAL CHART QUALITIES ===")
    sb.appendLine()

    // Get planets that are in the standard list
    val planetMap = chartData.planets.associateBy { it.name.lowercase() }

    for (planetName in standardPlanets) {
        val planet = planetMap[planetName.lowercase()]
        if (planet != null) {
            val house = getOrdinalHouse(planet.house)
            val retro = if (planet.retrograde && planetName.lowercase() !in listOf("sun", "moon")) " (R)" else ""
            sb.appendLine("${planetName}: ${planet.sign} ${house}$retro")
        }
    }

    // Add angles
    val ascendant = chartData.planets.find { it.name.lowercase() == "ascendant" }
    val mc = chartData.planets.find { it.name.lowercase() == "mc" }

    sb.appendLine()
    sb.appendLine("--- ANGLES ---")
    ascendant?.let {
        sb.appendLine("Ascendant: ${it.sign} ${getOrdinalHouse(it.house)}")
    }
    mc?.let {
        sb.appendLine("Midheaven: ${it.sign} ${getOrdinalHouse(it.house)}")
    }

    // Add houses
    sb.appendLine()
    sb.appendLine("--- HOUSE CUSPS ---")
    chartData.houses.forEach { house ->
        sb.appendLine("House ${house.number}: ${house.sign}")
    }

    return sb.toString()
}
