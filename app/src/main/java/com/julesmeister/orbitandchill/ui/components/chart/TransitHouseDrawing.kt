package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.calculatePlacidusHouses

/**
 * Transit House Drawing - House cusp lines and numbers for transit/outer ring
 * Handles transit house calculations and rendering in the outer ring (r=525 to r=610)
 */

/**
 * Draw transit house wedges and cusp lines in the outer ring
 * Calculates houses using CURRENT time (not natal time) so they rotate independently
 * Houses extend from r=525 to r=610
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawTransitHouseCuspLines(
    transitDateTime: java.time.LocalDateTime,
    person: com.julesmeister.orbitandchill.data.Person,
    textMeasurer: TextMeasurer
) {
    // Calculate transit houses using birth location but CURRENT transit time
    val zonedTime = transitDateTime.atZone(java.time.ZoneId.of(person.timezone))
    val utcTime = zonedTime.withZoneSameInstant(java.time.ZoneId.of("UTC"))
    val astroTime = io.github.cosinekitty.astronomy.Time(
        utcTime.year,
        utcTime.monthValue,
        utcTime.dayOfMonth,
        utcTime.hour,
        utcTime.minute,
        utcTime.second.toDouble()
    )

    val transitHousesData = calculatePlacidusHouses(
        astroTime,
        person.latitude,
        person.longitude
    )
    // IMPORTANT: Use 0.0 (fixed zodiac) for positioning, NOT transitAscendant
    // This matches web version - transit houses are positioned at their true ecliptic longitude

    val innerRadius = 525.0  // Inner edge of transit ring
    val outerRadius = 610.0  // Outer edge of transit ring

    val cuspStrokeAngular = Color(0xFF000000) // Pure black for angular houses
    val cuspStrokeNormal = Color(0xFF374151)  // Darker gray for normal houses
    val houseTextColor = Color(0xFF1F2937)

    for (i in 0 until 12) {
        val currentHouse = transitHousesData.houses[i]
        val nextHouse = transitHousesData.houses[(i + 1) % 12]

        val currentHouseCusp = currentHouse.cusp
        var nextHouseCusp = nextHouse.cusp

        // Handle wraparound at 0 degrees
        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360.0
        }

        // Draw house cusp line through transit ring
        // Use 0.0 for fixed zodiac reference (matching web version)
        val lineInner = getCanvasCoordinates(currentHouseCusp, 0.0, innerRadius)
        val lineOuter = getCanvasCoordinates(currentHouseCusp, 0.0, outerRadius)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(currentHouse.number)
        val strokeWidth = if (isAngularHouse) 2.5f else 1f
        val opacity = if (isAngularHouse) 0.8f else 0.5f
        val strokeColor = if (isAngularHouse) cuspStrokeAngular else cuspStrokeNormal

        drawLine(
            color = strokeColor.copy(alpha = opacity),
            start = Offset(lineInner.first.toFloat(), lineInner.second.toFloat()),
            end = Offset(lineOuter.first.toFloat(), lineOuter.second.toFloat()),
            strokeWidth = strokeWidth
        )

        // Draw house number in middle of transit ring
        val midAngle = (currentHouseCusp + nextHouseCusp) / 2.0
        val textRadius = 567.5  // Middle of transit ring (525 + 610) / 2
        // Use 0.0 for fixed zodiac reference (matching web version)
        val textPos = getCanvasCoordinates(midAngle, 0.0, textRadius)

        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(currentHouse.number.toString()),
            style = TextStyle(
                fontSize = 12.sp,  // Reduced from 16.sp to match natal house numbers
                color = houseTextColor,
                fontWeight = FontWeight.Normal  // Changed from SemiBold to Normal
            )
        )

        drawText(
            textLayoutResult = textLayoutResult,
            topLeft = Offset(
                textPos.first.toFloat() - textLayoutResult.size.width / 2,
                textPos.second.toFloat() - textLayoutResult.size.height / 2
            )
        )
    }
}

/**
 * Draw synastry house cusp lines in the outer ring
 * Shows Person 2's natal house cusps in the outer ring (r=525 to r=610)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawSynastryHouseCuspLines(
    synastryChartData: com.julesmeister.orbitandchill.data.NatalChartData,
    textMeasurer: TextMeasurer
) {
    // Use Person 2's natal houses
    val innerRadius = 525.0  // Inner edge of synastry outer ring
    val outerRadius = 610.0  // Outer edge of synastry outer ring

    val cuspStrokeAngular = Color(0xFF000000) // Pure black for angular houses
    val cuspStrokeNormal = Color(0xFF374151)  // Darker gray for normal houses
    val houseTextColor = Color(0xFF1F2937)

    for (i in 0 until 12) {
        val currentHouse = synastryChartData.houses[i]
        val nextHouse = synastryChartData.houses[(i + 1) % 12]

        val currentHouseCusp = currentHouse.cusp
        var nextHouseCusp = nextHouse.cusp

        // Handle wraparound at 0 degrees
        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360.0
        }

        // Draw house cusp line through synastry outer ring
        // Use 0.0 for fixed zodiac reference (matching transit view)
        val lineInner = getCanvasCoordinates(currentHouseCusp, 0.0, innerRadius)
        val lineOuter = getCanvasCoordinates(currentHouseCusp, 0.0, outerRadius)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(currentHouse.number)
        val strokeWidth = if (isAngularHouse) 2.5f else 1f
        val opacity = if (isAngularHouse) 0.8f else 0.5f
        val strokeColor = if (isAngularHouse) cuspStrokeAngular else cuspStrokeNormal

        drawLine(
            color = strokeColor.copy(alpha = opacity),
            start = Offset(lineInner.first.toFloat(), lineInner.second.toFloat()),
            end = Offset(lineOuter.first.toFloat(), lineOuter.second.toFloat()),
            strokeWidth = strokeWidth
        )

        // Draw house number in middle of synastry outer ring
        val midAngle = (currentHouseCusp + nextHouseCusp) / 2.0
        val textRadius = 567.5  // Middle of outer ring (525 + 610) / 2
        // Use 0.0 for fixed zodiac reference (matching transit view)
        val textPos = getCanvasCoordinates(midAngle, 0.0, textRadius)

        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(currentHouse.number.toString()),
            style = TextStyle(
                fontSize = 12.sp,  // Match natal house numbers
                color = houseTextColor,
                fontWeight = FontWeight.Normal
            )
        )

        drawText(
            textLayoutResult = textLayoutResult,
            topLeft = Offset(
                textPos.first.toFloat() - textLayoutResult.size.width / 2,
                textPos.second.toFloat() - textLayoutResult.size.height / 2
            )
        )
    }
}
