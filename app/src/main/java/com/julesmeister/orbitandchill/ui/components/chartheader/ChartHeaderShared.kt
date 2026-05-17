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
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.ui.components.qualities.getOrdinalHouse
import com.julesmeister.orbitandchill.util.UserPreferences

private val standardPlanets = listOf(
    "Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter",
    "Saturn", "Uranus", "Neptune", "Pluto"
)

@Composable
fun CopyQualitiesButton(chartData: NatalChartData?) {
    val context = LocalContext.current
    val hasData = chartData != null && chartData.planets.isNotEmpty()
    val copyEnabled = remember { UserPreferences.getCopyEnabled(context) }
    val showButton = hasData && copyEnabled

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .clickable {
                when {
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

fun copyChartQualitiesToClipboard(context: Context, chartData: NatalChartData) {
    val copyString = generateChartCopyString(chartData)
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Chart Qualities", copyString)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, "Chart qualities copied!", Toast.LENGTH_SHORT).show()
}

fun generateChartCopyString(chartData: NatalChartData): String {
    val sb = StringBuilder()
    sb.appendLine("=== NATAL CHART QUALITIES ===")
    sb.appendLine()

    val planetMap = chartData.planets.associateBy { it.name.lowercase() }

    for (planetName in standardPlanets) {
        val planet = planetMap[planetName.lowercase()]
        if (planet != null) {
            val degree = (planet.longitude % 30).toInt()
            val minutes = ((planet.longitude % 1) * 60).toInt()
            val house = getOrdinalHouse(planet.house)
            val retro = if (planet.retrograde && planetName.lowercase() !in listOf("sun", "moon")) " (R)" else ""
            sb.appendLine("${planetName}: ${planet.sign} ${degree}\u00B0${minutes}' ${house}$retro")
        }
    }

    val ascendant = chartData.planets.find { it.name.lowercase() == "ascendant" }
    val mc = chartData.planets.find { it.name.lowercase() == "mc" }

    sb.appendLine()
    sb.appendLine("--- ANGLES ---")
    ascendant?.let {
        val degree = (it.longitude % 30).toInt()
        val minutes = ((it.longitude % 1) * 60).toInt()
        sb.appendLine("Ascendant: ${it.sign} ${degree}\u00B0${minutes}' ${getOrdinalHouse(it.house)}")
    }
    mc?.let {
        val degree = (it.longitude % 30).toInt()
        val minutes = ((it.longitude % 1) * 60).toInt()
        sb.appendLine("Midheaven: ${it.sign} ${degree}\u00B0${minutes}' ${getOrdinalHouse(it.house)}")
    }

    sb.appendLine()
    sb.appendLine("--- HOUSE CUSPS ---")
    chartData.houses.forEach { house ->
        val degree = (house.cusp % 30).toInt()
        val minutes = ((house.cusp % 1) * 60).toInt()
        sb.appendLine("House ${house.number}: ${house.sign} ${degree}\u00B0${minutes}'")
    }

    return sb.toString()
}