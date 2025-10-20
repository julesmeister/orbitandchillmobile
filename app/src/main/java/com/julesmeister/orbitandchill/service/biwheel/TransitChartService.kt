package com.julesmeister.orbitandchill.service.biwheel

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.*
import io.github.cosinekitty.astronomy.Time
import java.time.LocalDateTime

/**
 * Generate bi-wheel natal chart with transit overlay
 */
fun generateBiWheelChartSVG(
    chartData: NatalChartData,
    person: Person,
    transits: List<com.julesmeister.orbitandchill.data.Transit>,
    transitDateTime: LocalDateTime = LocalDateTime.now(),
    width: Int = 1200,
    height: Int = 1200,
    isDarkMode: Boolean = false,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile"),
    showNatalAspects: Boolean = true,
    showCelestialAspects: Boolean = false
): String {
    val natalAscendant = chartData.ascendant

    // Calculate transit houses using birth location but transit time
    // Convert local time to UTC for astronomy calculations
    val zonedTime = transitDateTime.atZone(java.time.ZoneId.systemDefault())
    val utcTime = zonedTime.withZoneSameInstant(java.time.ZoneId.of("UTC"))
    val astroTime = Time(
        utcTime.year,
        utcTime.monthValue,
        utcTime.dayOfMonth,
        utcTime.hour,
        utcTime.minute,
        utcTime.second.toDouble()
    )
    val transitHousesData = calculatePlacidusHouses(astroTime, person.latitude, person.longitude)
    val transitAscendant = transitHousesData.ascendant

    // Debug logging
    println("=== BI-WHEEL CHART DEBUG ===")
    println("Natal Ascendant: $natalAscendant degrees")
    println("Transit Ascendant: $transitAscendant degrees")
    println("Difference: ${transitAscendant - natalAscendant} degrees")

    // Dark mode colors
    val textColor = if (isDarkMode) "#e5e7eb" else "#374151"
    val lineColor = if (isDarkMode) "#ffffff" else "#94a3b8"
    val lightLineColor = if (isDarkMode) "#9ca3af" else "#e5e7eb"

    val svg = StringBuilder()
    // Expanded viewBox to accommodate outer transit wheel
    svg.append("""<svg xmlns="http://www.w3.org/2000/svg" viewBox="-650 -650 1300 1300" preserveAspectRatio="xMidYMid meet">""")

    // No background rectangle - transparent background inherits from Compose UI theme

    // Background circles - transit ring touches natal zodiac ring (no gap)
    svg.append("""<circle cx="0" cy="0" r="610" fill="none" stroke="$lineColor" stroke-width="2"/>""")  // Transit outer
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="$lineColor" stroke-width="2"/>""")  // Transit inner (same as natal outer)
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="$lightLineColor" stroke-width="1.5"/>""") // Natal outer
    svg.append("""<circle cx="0" cy="0" r="420" fill="none" stroke="$lightLineColor" stroke-width="1.5"/>""") // Natal inner

    // Angle labels
    val natalAscSign = (natalAscendant / 30).toInt()
    val natalAscDegree = (natalAscendant % 30).toInt()
    val natalAscSignName = if (natalAscSign < 12) SIGN_NAMES[natalAscSign] else "?"
    svg.append("""<text x="-640" y="0" text-anchor="middle" font-size="12" fill="$textColor" font-weight="bold" transform="rotate(-90, -640, 0)">Natal ASC: ${natalAscDegree}° ${natalAscSignName}</text>""")

    val transitAscSign = (transitAscendant / 30).toInt()
    val transitAscDegree = (transitAscendant % 30).toInt()
    val transitAscSignName = if (transitAscSign < 12) SIGN_NAMES[transitAscSign] else "?"
    svg.append("""<text x="640" y="0" text-anchor="middle" font-size="12" fill="$textColor" font-weight="bold" transform="rotate(90, 640, 0)">Transit ASC: ${transitAscDegree}° ${transitAscSignName}</text>""")

    // ZODIAC RING - Fixed reference (not rotated by ascendant)
    // In a bi-wheel, the zodiac stays fixed and both natal/transit houses rotate independently
    // Use 0.0 so Aries 0° points to the left (9 o'clock position)
    svg.append(generateZodiacWedges(0.0, isDarkMode))

    // Degree markers on natal zodiac ring (fixed reference)
    svg.append(generateNatalZodiacDegreeMarkers(0.0, isDarkMode))
    svg.append(generateInnerDegreeMarkers(0.0, isDarkMode))

    // NATAL house cusp lines and wedges (inner only, 210-255)
    // Use 0.0 so houses are positioned at their true ecliptic longitude
    svg.append(generateNatalHouseCusps(0.0, chartData, isDarkMode))

    // TRANSIT house cusp lines in outer ring (525-610)
    // Use 0.0 so transit houses are positioned at their true ecliptic longitude
    svg.append(generateTransitHouseCusps(0.0, transitHousesData, isDarkMode))

    // Natal planet info stack
    svg.append(generatePlanetInfoStack(0.0, chartData, isDarkMode))

    // Natal planet markers
    svg.append(generatePlanetMarkers(0.0, chartData, isDarkMode))

    // TRANSIT PLANETS on outer wheel
    // Use 0.0 so transit planets are positioned at their true ecliptic longitude
    svg.append(generateTransitPlanets(0.0, transits, isDarkMode))

    // Planet ticks on inner circle for natal planets
    svg.append(generatePlanetTicks(0.0, chartData, isDarkMode))

    // Planet ticks for transit planets (outer wheel)
    svg.append(generateTransitPlanetTicks(0.0, transits, isDarkMode))

    // Aspect lines (natal only) - only render if showNatalAspects is true
    // Use 0.0 for fixed zodiac reference
    if (showNatalAspects) {
        svg.append(generateAspectLines(0.0, chartData, selectedAspects, showCelestialAspects))
    }

    // Transit aspect lines (between transit planets and natal planets)
    svg.append(generateTransitAspectLines(0.0, transits, chartData, selectedAspects, showCelestialAspects))

    // Add legend to distinguish natal vs transit
    val legendSubtextColor = if (isDarkMode) "#9ca3af" else "#6b7280"
    svg.append("""
        <g transform="translate(-630, 560)">
            <text x="0" y="0" font-size="13" fill="$textColor" font-weight="bold">Inner Ring: Natal Chart</text>
            <text x="0" y="20" font-size="12" fill="$legendSubtextColor">Natal planets & houses (birth time)</text>
            <text x="0" y="45" font-size="13" fill="$textColor" font-weight="bold">Outer Ring: Transit Chart</text>
            <text x="0" y="65" font-size="12" fill="$legendSubtextColor">Transit planets & houses (current time)</text>
        </g>
    """.trimIndent())

    svg.append("</svg>")
    return svg.toString()
}

/**
 * Generate transit house cusps in outer ring (525-610)
 * Uses current time + birth location to calculate transit houses
 */
fun generateTransitHouseCusps(transitAscendant: Double, transitHousesData: HousesData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="transit-house-cusps">""")

    val houseLineColor = if (isDarkMode) "#d1d5db" else "#374151"
    val houseTextColor = if (isDarkMode) "#e5e7eb" else "#374151"

    val lineInnerR = 525.0  // Start from transit inner edge
    val lineOuterR = 610.0  // Extend to transit outer ring

    for (i in 0 until 12) {
        val currentHouse = transitHousesData.houses[i]
        val nextHouse = transitHousesData.houses[(i + 1) % 12]

        val currentHouseCusp = currentHouse.cusp
        var nextHouseCusp = nextHouse.cusp

        // Handle wraparound at 0 degrees
        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360.0
        }

        // Transit house cusp lines
        val lineInner = getChartCoordinates(currentHouseCusp, transitAscendant, lineInnerR)
        val lineOuter = getChartCoordinates(currentHouseCusp, transitAscendant, lineOuterR)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(currentHouse.number)
        val strokeWidth = if (isAngularHouse) "2.5" else "1"
        val opacity = if (isAngularHouse) "0.8" else "0.5"

        svg.append("""<line x1="${lineInner.first}" y1="${lineInner.second}" x2="${lineOuter.first}" y2="${lineOuter.second}" stroke="$houseLineColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")

        // House numbers in outer ring
        val midAngle = (currentHouseCusp + nextHouseCusp) / 2.0
        val textRadius = 567.5  // Middle of transit ring
        val textPos = getChartCoordinates(midAngle, transitAscendant, textRadius)

        svg.append("""
            <text x="${textPos.first}" y="${textPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="16" fill="$houseTextColor" font-weight="600" font-family="Arial">
                ${currentHouse.number}
            </text>
        """.trimIndent())
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate transit planet markers on outer wheel (for bi-wheel chart)
 * Use transitAscendant for positioning so outer ring rotates independently
 */
fun generateTransitPlanets(transitAscendant: Double, transits: List<com.julesmeister.orbitandchill.data.Transit>, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="transit-planets-ring">""")

    val transitRadius = 567.5  // In the middle of the outer transit wheel (525-610)
    val circleRadius = 20.0  // Same as natal planets
    val pointerStartRadius = 525.0  // Start FROM the outer edge of zodiac ring
    val pointerEndRadius = 540.0    // End with gap before planet circle (7.5px distance from outer edge)

    // Pointer color
    val pointerColor = if (isDarkMode) "#6b7280" else "#475569"

    transits.forEach { transit ->
        // Convert transit sign and degree to absolute longitude
        val signIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
        val absoluteLongitude = signIndex * 30.0 + transit.degree

        // Position transit planets using TRANSIT ascendant for rotation
        val pos = getChartCoordinates(absoluteLongitude, transitAscendant, transitRadius)
        val pointerStart = getChartCoordinates(absoluteLongitude, transitAscendant, pointerStartRadius)
        val pointerEnd = getChartCoordinates(absoluteLongitude, transitAscendant, pointerEndRadius)

        val color = TRANSIT_COLORS[transit.planetName] ?: "#00CED1"
        val symbol = PLANET_SYMBOLS[transit.planetName.lowercase()] ?: transit.planetName.first().toString()

        // Transit planet group with click handler
        svg.append("""<g class="transit-planet-clickable" onclick="Android.onTransitPlanetClick('${transit.planetName}', '${transit.sign}', ${transit.degree}, ${transit.retrograde})" style="cursor: pointer;">""")

        // Pointer line FROM zodiac ring outer edge (r=525) pointing OUTWARD toward planet (r=540)
        svg.append("""<line x1="${pointerStart.first}" y1="${pointerStart.second}" x2="${pointerEnd.first}" y2="${pointerEnd.second}" stroke="$pointerColor" stroke-width="1.5" opacity="0.8"/>""")

        // Dashed circle around transit planet (matching natal planet style)
        svg.append("""<circle cx="${pos.first}" cy="${pos.second}" r="$circleRadius" fill="none" stroke="$color" stroke-width="2" stroke-dasharray="4,2" opacity="0.8"/>""")

        // Planet symbol - normal weight (matching natal planet style)
        svg.append("""
            <text x="${pos.first}" y="${pos.second}" text-anchor="middle" dominant-baseline="central"
                  font-size="27" fill="$color" font-weight="normal" font-family="Arial">
                $symbol
            </text>
        """.trimIndent())

        // Retrograde indicator for transiting planets
        if (transit.retrograde) {
            val retrogradeColor = if (isDarkMode) "#ff6b6b" else "#FF0000"
            svg.append("""
                <text x="${pos.first + 16}" y="${pos.second - 14}" text-anchor="middle" dominant-baseline="middle"
                      font-size="12" fill="$retrogradeColor" font-weight="bold">℞</text>
            """.trimIndent())
        }

        svg.append("</g>")
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate transit aspect lines between transit planets and natal planets
 */
fun generateTransitAspectLines(
    ascendant: Double,
    transits: List<com.julesmeister.orbitandchill.data.Transit>,
    chartData: NatalChartData,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile"),
    showCelestialAspects: Boolean = false
): String {
    val svg = StringBuilder()
    svg.append("""<g class="transit-aspect-lines">""")

    // Aspect definitions with orbs (same as TransitService)
    val aspectDefinitions = mapOf(
        "conjunction" to Pair(0.0, 8.0),
        "opposition" to Pair(180.0, 8.0),
        "trine" to Pair(120.0, 8.0),
        "square" to Pair(90.0, 7.0),
        "sextile" to Pair(60.0, 6.0)
    )

    // Aspect colors (different from natal aspects to distinguish them)
    val aspectColors = mapOf(
        "conjunction" to "#FFD700",  // Gold
        "opposition" to "#FF6B6B",   // Red
        "trine" to "#4ECDC4",        // Teal
        "square" to "#FF8C00",       // Orange
        "sextile" to "#9B59B6"       // Purple
    )

    // Radii for drawing aspect lines INSIDE the innermost circle
    // Connect to planet tick endpoints at r=200 (same as natal aspect lines)
    val aspectRadius = 200.0  // Updated from 140 to 200 to connect to tick endpoints

    // Main planets for filtering
    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")

    // Calculate transit aspects
    transits.forEach { transit ->
        // Convert transit planet to absolute longitude
        val transitSignIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
        val transitLongitude = transitSignIndex * 30.0 + transit.degree

        chartData.planets.forEach { natalPlanet ->
            // Filter celestial aspects if showCelestialAspects is false
            val shouldShowAspect = if (showCelestialAspects) {
                true  // Show all aspects
            } else {
                // Only show aspects involving main planets
                mainPlanets.contains(natalPlanet.name.lowercase())
            }

            if (!shouldShowAspect) return@forEach
            // Check each aspect type
            aspectDefinitions.forEach { (aspectType, aspectDef) ->
                // Only process if aspect is selected
                if (aspectType in selectedAspects) {
                    val (aspectAngle, orb) = aspectDef

                    // Calculate angular distance
                    var angularDistance = kotlin.math.abs(transitLongitude - natalPlanet.longitude)
                    if (angularDistance > 180) {
                        angularDistance = 360 - angularDistance
                    }

                    // Check if within orb
                    val actualOrb = kotlin.math.abs(angularDistance - aspectAngle)
                    if (actualOrb <= orb) {
                    // Draw aspect line INSIDE innermost circle (r=200)
                    val transitPos = getChartCoordinates(transitLongitude, ascendant, aspectRadius)
                    val natalPos = getChartCoordinates(natalPlanet.longitude, ascendant, aspectRadius)

                    val color = aspectColors[aspectType] ?: "#808080"
                    val strokeWidth = when (aspectType) {
                        "conjunction", "opposition" -> "2"
                        "trine", "square" -> "1.5"
                        else -> "1"
                    }
                    val opacity = when (aspectType) {
                        "conjunction", "opposition" -> "0.7"
                        "trine", "square" -> "0.5"
                        else -> "0.4"
                    }

                        // Dashed line for transit aspects with click handler
                        val transitPlanetName = transit.planetName
                        val natalPlanetName = natalPlanet.name
                        val orbFormat = String.format("%.1f", actualOrb)

                        svg.append("""<line x1="${transitPos.first}" y1="${transitPos.second}" x2="${natalPos.first}" y2="${natalPos.second}" stroke="$color" stroke-width="$strokeWidth" opacity="$opacity" stroke-dasharray="5,3" class="transit-aspect-line" onclick="Android.onTransitAspectClick('$transitPlanetName', '$natalPlanetName', '$aspectType', $orbFormat)" style="cursor: pointer;"/>""")

                        // Shape at midpoint of aspect line (different shapes for different aspects)
                        val midX = (transitPos.first + natalPos.first) / 2
                        val midY = (transitPos.second + natalPos.second) / 2
                        svg.append(getAspectShapeSymbol(midX, midY, aspectType, color))
                    }
                }
            }
        }
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate planet tick marks on the inner circle edge for transit planets (outer wheel)
 * These ticks represent transit planet positions for aspect line connections
 */
fun generateTransitPlanetTicks(transitAscendant: Double, transits: List<com.julesmeister.orbitandchill.data.Transit>, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="transit-planet-ticks">""")

    val innerCircleRadius = 210.0
    val tickInnerRadius = 200.0  // Tick extends inward from r=210 to r=200

    transits.forEach { transit ->
        // Convert transit sign and degree to absolute longitude
        val signIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
        val absoluteLongitude = signIndex * 30.0 + transit.degree

        val color = TRANSIT_COLORS[transit.planetName] ?: "#00CED1"

        // Calculate tick position on inner circle edge
        val tickOuter = getChartCoordinates(absoluteLongitude, transitAscendant, innerCircleRadius)
        val tickInner = getChartCoordinates(absoluteLongitude, transitAscendant, tickInnerRadius)

        // Draw tick line extending inward from the circle
        svg.append("""<line x1="${tickOuter.first}" y1="${tickOuter.second}" x2="${tickInner.first}" y2="${tickInner.second}" stroke="$color" stroke-width="2.5" opacity="0.9"/>""")

        // Add small circle at tick endpoint for better visibility
        svg.append("""<circle cx="${tickInner.first}" cy="${tickInner.second}" r="2.5" fill="$color" opacity="0.9"/>""")
    }

    svg.append("</g>")
    return svg.toString()
}
