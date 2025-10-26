package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.*
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Transit
import com.julesmeister.orbitandchill.service.*
import kotlin.math.PI

/**
 * Transit chart rendering functions for bi-wheel charts
 */

/**
 * Draw outer transit ring circles at r=610 and r=525
 */
internal fun DrawScope.drawTransitRingCircles() {
    val lineColor = Color(0xFF333333)

    // Outer transit circle at r=610
    drawCircle(
        color = lineColor,
        radius = 610f,
        center = Offset(0f, 0f),
        style = Stroke(width = 2f)
    )

    // Transit inner circle at r=525 (shared with natal outer)
    // Already drawn by drawBackgroundCircles, but we can emphasize it
}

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

    val transitHousesData = com.julesmeister.orbitandchill.service.calculatePlacidusHouses(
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
                fontWeight = androidx.compose.ui.text.font.FontWeight.Normal  // Changed from SemiBold to Normal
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
 * Draw transit planet markers in the outer ring (matching natal planet style)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawTransitPlanets(
    ascendant: Double,
    transits: List<Transit>,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 575.0  // Position transit planets at r=575
    val circleRadius = 20f  // Same as natal planets
    val pointerStartRadius = 525.0  // Start from inner edge of transit ring
    val pointerEndRadius = 555.0  // End before planet (20px gap)

    val pointerColor = Color(0xFF475569)
    val retrogradeColor = Color(0xFFDC2626)

    transits.forEach { transit ->
        // Calculate full ecliptic longitude from sign and degree
        val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transit.sign, ignoreCase = true) }
        if (signIndex == -1) return@forEach
        val longitude = (signIndex * 30.0) + transit.degree
        val pos = getCanvasCoordinates(longitude, ascendant, transitRadius)
        val pointerStart = getCanvasCoordinates(longitude, ascendant, pointerStartRadius)
        val pointerEnd = getCanvasCoordinates(longitude, ascendant, pointerEndRadius)

        // Normalize planet name for lookup (handle "North Node" -> "northNode", etc.)
        val normalizedName = transit.planetName.replace(" ", "").replaceFirstChar { it.lowercase() }
        val color = parseHexColor(PLANET_COLORS[normalizedName] ?: "#6B7280")
        val symbol = PLANET_SYMBOLS[normalizedName] ?: transit.planetName.first().toString().uppercase()

        // Pointer line (like natal planets)
        drawLine(
            color = pointerColor.copy(alpha = 0.8f),
            start = Offset(pointerStart.first.toFloat(), pointerStart.second.toFloat()),
            end = Offset(pointerEnd.first.toFloat(), pointerEnd.second.toFloat()),
            strokeWidth = 1.5f
        )

        // Dashed circle around planet (matching natal style)
        drawCircle(
            color = color.copy(alpha = 0.8f),
            radius = circleRadius,
            center = Offset(pos.first.toFloat(), pos.second.toFloat()),
            style = Stroke(
                width = 2f,
                pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
            )
        )

        // Planet symbol (matching natal font size)
        val fontSize = if (transit.planetName.lowercase() == "vertex") 8.sp else 11.sp
        val planetText = textMeasurer.measure(
            text = AnnotatedString(symbol),
            style = TextStyle(fontSize = fontSize, color = color)
        )
        drawText(
            textLayoutResult = planetText,
            topLeft = Offset(
                pos.first.toFloat() - planetText.size.width / 2,
                pos.second.toFloat() - planetText.size.height / 2
            )
        )

        // Retrograde indicator (positioned to the left of planet, matching natal style)
        if (transit.retrograde) {
            val retrogradePos = getCanvasCoordinates(longitude - 3.0, ascendant, transitRadius)
            val retrogradeText = textMeasurer.measure(
                text = AnnotatedString("℞"),
                style = TextStyle(fontSize = 7.sp, color = retrogradeColor, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            )
            drawText(
                textLayoutResult = retrogradeText,
                topLeft = Offset(
                    retrogradePos.first.toFloat() - retrogradeText.size.width / 2,
                    retrogradePos.second.toFloat() - retrogradeText.size.height / 2
                )
            )
        }

        // Add clickable region for transit planet
        clickableRegions.add(
            ClickableRegion.TransitPlanet(
                planetName = transit.planetName,
                center = pos,
                radius = 25.0  // Matching natal clickable radius
            )
        )
    }
}

/**
 * Draw transit planet ticks on both outer circle (r=610) and inner zodiac edge (r=420)
 */
internal fun DrawScope.drawTransitPlanetTicks(
    ascendant: Double,
    transits: List<Transit>
) {
    transits.forEach { transit ->
        // Calculate full ecliptic longitude from sign and degree (case-insensitive)
        val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transit.sign, ignoreCase = true) }
        if (signIndex == -1) return@forEach
        val longitude = (signIndex * 30.0) + transit.degree
        val color = parseHexColor(PLANET_COLORS[transit.planetName.lowercase()] ?: "#6B7280")

        // Outer tick on transit ring (r=610)
        val outerRadius = 610.0
        val outerInnerRadius = 610.0 - 8.0
        val outerPos = getCanvasCoordinates(longitude, ascendant, outerRadius)
        val outerInnerPos = getCanvasCoordinates(longitude, ascendant, outerInnerRadius)

        drawLine(
            color = color,
            start = Offset(outerPos.first.toFloat(), outerPos.second.toFloat()),
            end = Offset(outerInnerPos.first.toFloat(), outerInnerPos.second.toFloat()),
            strokeWidth = 2.5f
        )

        // Inner tick on innermost house ring edge (r=210) - matching natal planet style
        val houseRingRadius = 210.0
        val tickInnerRadius = 200.0
        val houseRingPos = getCanvasCoordinates(longitude, ascendant, houseRingRadius)
        val tickInnerPos = getCanvasCoordinates(longitude, ascendant, tickInnerRadius)

        drawLine(
            color = color.copy(alpha = 0.9f),
            start = Offset(houseRingPos.first.toFloat(), houseRingPos.second.toFloat()),
            end = Offset(tickInnerPos.first.toFloat(), tickInnerPos.second.toFloat()),
            strokeWidth = 2.5f
        )

        // Add small circle at tick endpoint (matching natal style)
        drawCircle(
            color = color.copy(alpha = 0.9f),
            radius = 2.5f,
            center = Offset(tickInnerPos.first.toFloat(), tickInnerPos.second.toFloat())
        )
    }
}

/**
 * Draw transit planet degree labels outside the chart (at r=650+)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawTransitPlanetLabels(
    ascendant: Double,
    transits: List<Transit>,
    textMeasurer: TextMeasurer
) {
    val labelRadius = 640.0  // Position labels closer to outer ring

    transits.forEach { transit ->
        // Calculate full ecliptic longitude from sign and degree (case-insensitive)
        val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transit.sign, ignoreCase = true) }
        if (signIndex == -1) return@forEach
        val longitude = (signIndex * 30.0) + transit.degree
        val coords = getCanvasCoordinates(longitude, ascendant, labelRadius)

        // Format: Only degrees (e.g., "12°")
        val degree = transit.degree.toInt()
        val labelText = "${degree}°"

        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(labelText),
            style = TextStyle(
                fontSize = 9.sp,
                color = Color(0xFF374151)
            )
        )

        drawText(
            textLayoutResult = textLayoutResult,
            topLeft = Offset(
                coords.first.toFloat() - textLayoutResult.size.width / 2,
                coords.second.toFloat() - textLayoutResult.size.height / 2
            )
        )
    }
}

/**
 * Draw ring labels (Inner Ring / Outer Ring) at bottom left with subtexts
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawRingLabels(textMeasurer: TextMeasurer) {
    val labelColor = Color(0xFF374151)
    val subTextColor = Color(0xFF6B7280)
    val titleFontSize = 8.sp
    val subTextFontSize = 7.sp

    // Position labels at bottom left
    val xPos = -620.0
    val innerRingYPos = 600.0
    val outerRingYPos = 640.0

    // Inner Ring title
    val innerRingText = textMeasurer.measure(
        text = AnnotatedString("Inner Ring"),
        style = TextStyle(fontSize = titleFontSize, color = labelColor, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
    )
    drawText(
        textLayoutResult = innerRingText,
        topLeft = Offset(xPos.toFloat(), innerRingYPos.toFloat())
    )

    // Inner Ring subtext (position below title with proper spacing)
    val innerRingSubText = textMeasurer.measure(
        text = AnnotatedString("Birth chart positions"),
        style = TextStyle(fontSize = subTextFontSize, color = subTextColor)
    )
    drawText(
        textLayoutResult = innerRingSubText,
        topLeft = Offset(xPos.toFloat(), (innerRingYPos + innerRingText.size.height).toFloat())
    )

    // Outer Ring title
    val outerRingText = textMeasurer.measure(
        text = AnnotatedString("Outer Ring"),
        style = TextStyle(fontSize = titleFontSize, color = labelColor, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
    )
    drawText(
        textLayoutResult = outerRingText,
        topLeft = Offset(xPos.toFloat(), outerRingYPos.toFloat() +2)
    )

    // Outer Ring subtext (position below title with proper spacing)
    val outerRingSubText = textMeasurer.measure(
        text = AnnotatedString("Current planetary transits"),
        style = TextStyle(fontSize = subTextFontSize, color = subTextColor)
    )
    drawText(
        textLayoutResult = outerRingSubText,
        topLeft = Offset(xPos.toFloat(), (outerRingYPos + outerRingText.size.height).toFloat())
    )
}

/**
 * Draw synastry planets (person 2) in outer ring - reuses transit planet rendering
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawSynastryPlanets(
    ascendant: Double,
    synastryChartData: com.julesmeister.orbitandchill.data.NatalChartData,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>
) {
    // Convert NatalChartData planets to Transit format for rendering
    val synastryAsTransits = synastryChartData.planets.map { planet ->
        // Calculate degree within sign from full longitude
        val degreeInSign = planet.longitude % 30.0

        Transit(
            planetName = planet.name,
            sign = planet.sign,
            degree = degreeInSign,
            retrograde = planet.retrograde,
            transitDateTime = java.time.LocalDateTime.now()  // Dummy value, not used for rendering
        )
    }
    drawTransitPlanets(ascendant, synastryAsTransits, textMeasurer, clickableRegions)
}

/**
 * Draw synastry planet ticks - reuses transit tick rendering
 */
internal fun DrawScope.drawSynastryPlanetTicks(
    ascendant: Double,
    synastryChartData: com.julesmeister.orbitandchill.data.NatalChartData
) {
    val synastryAsTransits = synastryChartData.planets.map { planet ->
        val degreeInSign = planet.longitude % 30.0

        Transit(
            planetName = planet.name,
            sign = planet.sign,
            degree = degreeInSign,
            retrograde = planet.retrograde,
            transitDateTime = java.time.LocalDateTime.now()
        )
    }
    drawTransitPlanetTicks(ascendant, synastryAsTransits)
}

/**
 * Draw synastry planet labels - reuses transit label rendering
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawSynastryPlanetLabels(
    ascendant: Double,
    synastryChartData: com.julesmeister.orbitandchill.data.NatalChartData,
    textMeasurer: TextMeasurer
) {
    val synastryAsTransits = synastryChartData.planets.map { planet ->
        val degreeInSign = planet.longitude % 30.0

        Transit(
            planetName = planet.name,
            sign = planet.sign,
            degree = degreeInSign,
            retrograde = planet.retrograde,
            transitDateTime = java.time.LocalDateTime.now()
        )
    }
    drawTransitPlanetLabels(ascendant, synastryAsTransits, textMeasurer)
}

/**
 * Draw transit aspect lines connecting transit planets to natal planets (transit-to-natal)
 */
internal fun DrawScope.drawTransitAspectLines(
    ascendant: Double,
    transits: List<Transit>,
    natalPlanets: List<com.julesmeister.orbitandchill.data.PlanetPosition>,
    natalHouses: List<com.julesmeister.orbitandchill.data.HousePosition>,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 200.0  // Draw aspect lines in inner circle (matching natal aspects)
    val natalRadius = 200.0    // Both at r=200 for inner circle only

    // Calculate transit-to-natal aspects - pass natal houses to avoid empty list crash
    val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
        transits = transits,
        natalPlanets = natalPlanets,
        houses = natalHouses  // Pass natal houses for house determination
    )

    // Filter based on selected aspects and celestial visibility
    val celestialPlanets = setOf("lilith", "chiron", "north node", "south node", "part of fortune", "vertex")
    val filteredAspects = transitAspects.filter { aspect ->
        val aspectType = aspect.aspectType.lowercase()
        val isSelected = selectedAspects.contains(aspectType)
        val isCelestial = celestialPlanets.contains(aspect.natalPlanet.lowercase())

        isSelected && (showCelestialAspects || !isCelestial)
    }

    // Draw aspect lines
    filteredAspects.forEach { aspect ->
        // Find transit planet position
        val transitPlanet = transits.find { it.planetName.equals(aspect.transitingPlanet, ignoreCase = true) }
        val natalPlanet = natalPlanets.find { it.name.equals(aspect.natalPlanet, ignoreCase = true) }

        if (transitPlanet != null && natalPlanet != null) {
            // Calculate full ecliptic longitude from sign and degree (case-insensitive!)
            val signIndex = SIGN_NAMES.indexOfFirst { it.equals(transitPlanet.sign, ignoreCase = true) }
            if (signIndex == -1) return@forEach
            val transitLongitude = (signIndex * 30.0) + transitPlanet.degree
            val transitCoords = getCanvasCoordinates(transitLongitude, ascendant, transitRadius)
            val natalCoords = getCanvasCoordinates(natalPlanet.longitude, ascendant, natalRadius)

            // Get aspect color and style (matching natal aspects)
            val aspectColor = when (aspect.aspectType.lowercase()) {
                "conjunction" -> Color(0xFFEF4444)  // Red
                "opposition" -> Color(0xFF3B82F6)   // Blue
                "trine" -> Color(0xFF10B981)        // Green
                "square" -> Color(0xFFF59E0B)       // Orange
                "sextile" -> Color(0xFF8B5CF6)      // Purple
                else -> Color(0xFF6B7280)           // Gray
            }

            // Get dash pattern based on aspect type (matching natal aspects)
            val pathEffect = when (aspect.aspectType.lowercase()) {
                "conjunction", "opposition" -> null  // Solid lines
                "trine", "sextile" -> androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(2f, 2f), 0f)
            }

            // Draw line with reduced opacity for transit aspects
            val opacity = 0.5f
            drawLine(
                color = aspectColor.copy(alpha = opacity),
                start = Offset(transitCoords.first.toFloat(), transitCoords.second.toFloat()),
                end = Offset(natalCoords.first.toFloat(), natalCoords.second.toFloat()),
                strokeWidth = 1.5f,
                pathEffect = pathEffect
            )

            // Draw aspect shape at midpoint (matching natal aspects)
            val midX = (transitCoords.first + natalCoords.first) / 2f
            val midY = (transitCoords.second + natalCoords.second) / 2f
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = aspect.aspectType,
                color = aspectColor.copy(alpha = opacity),
                size = 12f
            )

            // Add clickable region
            clickableRegions.add(
                ClickableRegion.TransitAspect(
                    transitPlanet = aspect.transitingPlanet,
                    natalPlanet = aspect.natalPlanet,
                    aspectType = aspect.aspectType,
                    start = transitCoords,
                    end = natalCoords,
                    hitRadius = 10.0
                )
            )
        }
    }
}

/**
 * Draw transit-to-transit aspect lines (aspects between current transit planets in the sky)
 * These are different from transit-to-natal aspects - they show current celestial aspects
 */
internal fun DrawScope.drawTransitToTransitAspectLines(
    ascendant: Double,
    transits: List<Transit>,
    selectedAspects: Set<String>,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 200.0  // Draw aspect lines in inner circle (matching other aspects)

    // Calculate transit-to-transit aspects
    val transitToTransitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitToTransitAspects(transits)

    // Filter based on selected aspects
    val filteredAspects = transitToTransitAspects.filter { aspect ->
        val aspectType = aspect.aspectType.lowercase()
        selectedAspects.contains(aspectType)
    }

    // Draw aspect lines
    filteredAspects.forEach { aspect ->
        // Find both transit planets
        val transit1 = transits.find { it.planetName.equals(aspect.transitingPlanet, ignoreCase = true) }
        val transit2 = transits.find { it.planetName.equals(aspect.natalPlanet, ignoreCase = true) }  // Using natalPlanet field for second transit

        if (transit1 != null && transit2 != null) {
            // Calculate full ecliptic longitude from sign and degree (case-insensitive!)
            val signIndex1 = SIGN_NAMES.indexOfFirst { it.equals(transit1.sign, ignoreCase = true) }
            val signIndex2 = SIGN_NAMES.indexOfFirst { it.equals(transit2.sign, ignoreCase = true) }
            if (signIndex1 == -1 || signIndex2 == -1) return@forEach

            val transit1Longitude = (signIndex1 * 30.0) + transit1.degree
            val transit2Longitude = (signIndex2 * 30.0) + transit2.degree
            val transit1Coords = getCanvasCoordinates(transit1Longitude, ascendant, transitRadius)
            val transit2Coords = getCanvasCoordinates(transit2Longitude, ascendant, transitRadius)

            // Get aspect color and style (same as transit-to-natal)
            val aspectColor = when (aspect.aspectType.lowercase()) {
                "conjunction" -> Color(0xFFEF4444)  // Red
                "opposition" -> Color(0xFF3B82F6)   // Blue
                "trine" -> Color(0xFF10B981)        // Green
                "square" -> Color(0xFFF59E0B)       // Orange
                "sextile" -> Color(0xFF8B5CF6)      // Purple
                else -> Color(0xFF6B7280)           // Gray
            }

            // Get dash pattern based on aspect type (same as other aspects)
            val pathEffect = when (aspect.aspectType.lowercase()) {
                "conjunction", "opposition" -> null  // Solid lines
                "trine", "sextile" -> androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(2f, 2f), 0f)
            }

            // Draw line with slightly higher opacity than transit-to-natal (0.6 vs 0.5)
            val opacity = 0.6f
            drawLine(
                color = aspectColor.copy(alpha = opacity),
                start = Offset(transit1Coords.first.toFloat(), transit1Coords.second.toFloat()),
                end = Offset(transit2Coords.first.toFloat(), transit2Coords.second.toFloat()),
                strokeWidth = 1.5f,
                pathEffect = pathEffect
            )

            // Draw aspect shape at midpoint
            val midX = (transit1Coords.first + transit2Coords.first) / 2f
            val midY = (transit1Coords.second + transit2Coords.second) / 2f
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = aspect.aspectType,
                color = aspectColor.copy(alpha = opacity),
                size = 12f
            )

            // Add clickable region
            clickableRegions.add(
                ClickableRegion.TransitAspect(
                    transitPlanet = aspect.transitingPlanet,
                    natalPlanet = aspect.natalPlanet,  // This is actually the second transit planet
                    aspectType = aspect.aspectType,
                    start = transit1Coords,
                    end = transit2Coords,
                    hitRadius = 10.0
                )
            )
        }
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
                fontWeight = androidx.compose.ui.text.font.FontWeight.Normal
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