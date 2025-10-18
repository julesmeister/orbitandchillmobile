package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import io.github.cosinekitty.astronomy.Time
import java.time.LocalDateTime
import kotlin.math.abs

/**
 * Generate synastry bi-wheel chart comparing two natal charts
 */
fun generateSynastryChartSVG(
    chart1: NatalChartData,
    chart2: NatalChartData,
    person1Name: String,
    person2Name: String,
    width: Int = 1200,
    height: Int = 1200,
    isDarkMode: Boolean = false,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile")
): String {
    val svg = StringBuilder()

    // No background - transparent
    svg.append("""<svg xmlns="http://www.w3.org/2000/svg" viewBox="-650 -650 1300 1300" preserveAspectRatio="xMidYMid meet">""")

    val textColor = if (isDarkMode) "#e5e7eb" else "#374151"
    val lineColor = if (isDarkMode) "#ffffff" else "#94a3b8"
    val lightLineColor = if (isDarkMode) "#9ca3af" else "#e5e7eb"
    val houseLineColor = if (isDarkMode) "#d1d5db" else "#374151"

    // Background circles - bi-wheel structure
    svg.append("""<circle cx="0" cy="0" r="610" fill="none" stroke="$lineColor" stroke-width="2"/>""")  // Outer
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="$lineColor" stroke-width="2"/>""")  // Middle
    svg.append("""<circle cx="0" cy="0" r="420" fill="none" stroke="$lightLineColor" stroke-width="1.5"/>""") // Inner

    // Labels
    svg.append("""<text x="-640" y="0" text-anchor="middle" font-size="12" fill="$textColor" font-weight="bold" transform="rotate(-90, -640, 0)">$person1Name (Inner)</text>""")
    svg.append("""<text x="640" y="0" text-anchor="middle" font-size="12" fill="$textColor" font-weight="bold" transform="rotate(90, 640, 0)">$person2Name (Outer)</text>""")

    // Zodiac ring (fixed reference)
    svg.append(generateZodiacWedges(0.0, isDarkMode))
    svg.append(generateNatalZodiacDegreeMarkers(0.0, isDarkMode))

    // Person 1 houses (inner wheel)
    svg.append(generateNatalHouseCusps(0.0, chart1, isDarkMode))

    // Person 2 houses (outer wheel)
    svg.append(generateSynastryOuterHouseCusps(0.0, chart2, isDarkMode))

    // Person 1 planets (inner wheel)
    svg.append(generatePlanetInfoStack(0.0, chart1, isDarkMode))
    svg.append(generatePlanetMarkers(0.0, chart1, isDarkMode))

    // Person 2 planets (outer wheel)
    svg.append(generateSynastryOuterPlanets(0.0, chart2, isDarkMode))

    // Aspect lines between the two charts
    svg.append(generateSynastryAspectLines(0.0, chart1, chart2, selectedAspects))

    // Legend
    val legendSubtextColor = if (isDarkMode) "#9ca3af" else "#6b7280"
    svg.append("""
        <g transform="translate(-630, 560)">
            <text x="0" y="0" font-size="13" fill="$textColor" font-weight="bold">Inner Ring: $person1Name</text>
            <text x="0" y="20" font-size="12" fill="$legendSubtextColor">Natal chart & houses</text>
            <text x="0" y="45" font-size="13" fill="$textColor" font-weight="bold">Outer Ring: $person2Name</text>
            <text x="0" y="65" font-size="12" fill="$legendSubtextColor">Natal chart & houses</text>
        </g>
    """.trimIndent())

    svg.append("</svg>")
    return svg.toString()
}

/**
 * Generate outer ring houses for person 2 in synastry
 */
fun generateSynastryOuterHouseCusps(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="synastry-outer-houses">""")

    val houseLineColor = if (isDarkMode) "#d1d5db" else "#374151"
    val houseTextColor = if (isDarkMode) "#e5e7eb" else "#374151"

    val lineInnerR = 525.0
    val lineOuterR = 610.0

    for (i in 0 until 12) {
        val currentHouse = chartData.houses[i]
        val nextHouse = chartData.houses[(i + 1) % 12]

        val currentHouseCusp = currentHouse.cusp
        var nextHouseCusp = nextHouse.cusp

        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360.0
        }

        // House cusp lines
        val lineInner = getChartCoordinates(currentHouseCusp, ascendant, lineInnerR)
        val lineOuter = getChartCoordinates(currentHouseCusp, ascendant, lineOuterR)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(currentHouse.number)
        val strokeWidth = if (isAngularHouse) "2.5" else "1"
        val opacity = if (isAngularHouse) "0.8" else "0.5"

        svg.append("""<line x1="${lineInner.first}" y1="${lineInner.second}" x2="${lineOuter.first}" y2="${lineOuter.second}" stroke="$houseLineColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")

        // House numbers
        val midAngle = (currentHouseCusp + nextHouseCusp) / 2.0
        val textRadius = 567.5
        val textPos = getChartCoordinates(midAngle, ascendant, textRadius)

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
 * Generate outer ring planets for person 2 in synastry
 */
fun generateSynastryOuterPlanets(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="synastry-outer-planets">""")

    val planetRadius = 567.5
    val circleRadius = 20.0

    chartData.planets.filter { it.isPlanet && it.name != "Juno" }.forEach { planet ->
        val pos = getChartCoordinates(planet.longitude, ascendant, planetRadius)
        val color = PLANET_COLORS[planet.name] ?: "#808080"
        val symbol = PLANET_SYMBOLS[planet.name.lowercase()] ?: planet.name.first().toString()

        // Planet circle
        svg.append("""<circle cx="${pos.first}" cy="${pos.second}" r="$circleRadius" fill="none" stroke="$color" stroke-width="2" stroke-dasharray="4,2" opacity="0.8"/>""")

        // Planet symbol
        svg.append("""
            <text x="${pos.first}" y="${pos.second}" text-anchor="middle" dominant-baseline="central"
                  font-size="27" fill="$color" font-weight="normal" font-family="Arial">
                $symbol
            </text>
        """.trimIndent())

        // Retrograde indicator
        if (planet.retrograde) {
            val retrogradeColor = if (isDarkMode) "#ff6b6b" else "#FF0000"
            svg.append("""
                <text x="${pos.first + 16}" y="${pos.second - 14}" text-anchor="middle" dominant-baseline="middle"
                      font-size="12" fill="$retrogradeColor" font-weight="bold">℞</text>
            """.trimIndent())
        }
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate aspect lines between two charts for synastry
 */
fun generateSynastryAspectLines(
    ascendant: Double,
    chart1: NatalChartData,
    chart2: NatalChartData,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile")
): String {
    val svg = StringBuilder()
    svg.append("""<g class="synastry-aspects">""")

    val aspectDefinitions = mapOf(
        "conjunction" to Pair(0.0, 8.0),
        "opposition" to Pair(180.0, 8.0),
        "trine" to Pair(120.0, 8.0),
        "square" to Pair(90.0, 7.0),
        "sextile" to Pair(60.0, 6.0)
    )

    val aspectColors = mapOf(
        "conjunction" to "#FFD700",
        "opposition" to "#FF6B6B",
        "trine" to "#4ECDC4",
        "square" to "#FF8C00",
        "sextile" to "#9B59B6"
    )

    val aspectRadius = 150.0

    chart1.planets.filter { it.isPlanet }.forEach { planet1 ->
        chart2.planets.filter { it.isPlanet }.forEach { planet2 ->
            aspectDefinitions.forEach { (aspectType, aspectDef) ->
                // Only process if aspect is selected
                if (aspectType in selectedAspects) {
                    val (aspectAngle, orb) = aspectDef

                    var angularDistance = kotlin.math.abs(planet1.longitude - planet2.longitude)
                    if (angularDistance > 180) {
                        angularDistance = 360 - angularDistance
                    }

                    val actualOrb = kotlin.math.abs(angularDistance - aspectAngle)
                    if (actualOrb <= orb) {
                        val pos1 = getChartCoordinates(planet1.longitude, ascendant, aspectRadius)
                        val pos2 = getChartCoordinates(planet2.longitude, ascendant, aspectRadius)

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

                        // Draw aspect line
                        svg.append("""<line x1="${pos1.first}" y1="${pos1.second}" x2="${pos2.first}" y2="${pos2.second}" stroke="$color" stroke-width="$strokeWidth" opacity="$opacity" stroke-dasharray="5,3"/>""")

                        // Add aspect shape symbol at midpoint
                        val midX = (pos1.first + pos2.first) / 2
                        val midY = (pos1.second + pos2.second) / 2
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
 * Service for generating bi-wheel charts (natal + transits)
 */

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
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile")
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
    val houseLineColor = if (isDarkMode) "#d1d5db" else "#374151"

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

    // NATAL house cusp lines and wedges (inner only, 200-420)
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

    // Aspect lines (natal only)
    // Use 0.0 for fixed zodiac reference
    svg.append(generateAspectLines(0.0, chartData, selectedAspects))

    // Transit aspect lines (between transit planets and natal planets)
    svg.append(generateTransitAspectLines(0.0, transits, chartData, selectedAspects))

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
 * Generate natal house cusps (inner only, 200-420)
 */
fun generateNatalHouseCusps(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="natal-house-cusps">""")

    val houseLineColor = if (isDarkMode) "#d1d5db" else "#374151"
    val houseTextColor = if (isDarkMode) "#1f2937" else "#374151"
    val houseStrokeColor = if (isDarkMode) "#ffffff" else "#19181a"

    val innerRadius = 150.0
    val outerRadius = 200.0
    val lineInnerR = 200.0
    val lineOuterR = 420.0  // Only go to natal zodiac ring

    for (i in 0 until 12) {
        val house = chartData.houses[i]
        val nextHouse = chartData.houses[(i + 1) % 12]

        val currentHouseCusp = house.cusp
        var nextHouseCusp = nextHouse.cusp

        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360
        }

        val houseSize = nextHouseCusp - currentHouseCusp
        val endAngle = if (houseSize < 5) currentHouseCusp + 5 else nextHouseCusp

        // Inner house wedges
        val startInner = getChartCoordinates(currentHouseCusp, ascendant, innerRadius)
        val startOuter = getChartCoordinates(currentHouseCusp, ascendant, outerRadius)
        val endOuter = getChartCoordinates(endAngle, ascendant, outerRadius)
        val endInner = getChartCoordinates(endAngle, ascendant, innerRadius)

        val angleDiff = abs(endAngle - currentHouseCusp)
        val largeArcFlag = if (angleDiff > 180) 1 else 0

        val pathData = """
            M ${startInner.first} ${startInner.second}
            L ${startOuter.first} ${startOuter.second}
            A $outerRadius $outerRadius 0 $largeArcFlag 0 ${endOuter.first} ${endOuter.second}
            L ${endInner.first} ${endInner.second}
            A $innerRadius $innerRadius 0 $largeArcFlag 1 ${startInner.first} ${startInner.second}
            Z
        """.trimIndent()

        val color = HOUSE_COLORS[i]
        svg.append("""<path d="$pathData" fill="$color" opacity="0.5" stroke="$houseStrokeColor" stroke-width="2"/>""")

        // House number
        val midAngle = (currentHouseCusp + endAngle) / 2
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getChartCoordinates(midAngle, ascendant, textRadius)
        svg.append("""
            <text x="${textPos.first}" y="${textPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="24" fill="$houseTextColor" font-weight="400" font-family="Arial">
                ${house.number}
            </text>
        """.trimIndent())

        // House cusp line (only to natal zodiac ring)
        val lineInner = getChartCoordinates(house.cusp, ascendant, lineInnerR)
        val lineOuter = getChartCoordinates(house.cusp, ascendant, lineOuterR)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(house.number)
        val strokeWidth = if (isAngularHouse) "3" else "1.5"
        val opacity = if (isAngularHouse) "0.9" else "0.6"

        svg.append("""<line x1="${lineInner.first}" y1="${lineInner.second}" x2="${lineOuter.first}" y2="${lineOuter.second}" stroke="$houseLineColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")
    }

    svg.append("</g>")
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

    transits.forEach { transit ->
        // Convert transit sign and degree to absolute longitude
        val signIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
        val absoluteLongitude = signIndex * 30.0 + transit.degree

        // Position transit planets using TRANSIT ascendant for rotation
        val pos = getChartCoordinates(absoluteLongitude, transitAscendant, transitRadius)

        val color = TRANSIT_COLORS[transit.planetName] ?: "#00CED1"
        val symbol = PLANET_SYMBOLS[transit.planetName.lowercase()] ?: transit.planetName.first().toString()

        // Transit planet group with click handler
        svg.append("""<g class="transit-planet-clickable" onclick="Android.onTransitPlanetClick('${transit.planetName}', '${transit.sign}', ${transit.degree}, ${transit.retrograde})" style="cursor: pointer;">""")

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
 * Generate degree markers on natal zodiac ring (between inner and outer zodiac edges)
 */
fun generateNatalZodiacDegreeMarkers(ascendant: Double, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="natal-zodiac-degree-markers">""")

    val outerR = 525.0  // Outer edge of natal zodiac

    // Add degree markers at different intervals
    // Every 1 degree = 360 markers (tiny)
    for (i in 0 until 360) {
        val eclipticLongitude = i.toDouble()
        val signIndex = (eclipticLongitude / 30).toInt() % 12

        val baseColor = ZODIAC_COLORS[signIndex]
        val darkerColor = if (isDarkMode) {
            // In dark mode, lighten the colors instead of darkening
            baseColor  // Use the base color directly for better visibility
        } else {
            darkenColor(baseColor, 0.3)
        }

        // Determine line size based on degree interval
        val (lineLength, strokeWidth, opacity) = when {
            i % 30 == 0 -> Triple(20.0, "3", "0.9")      // Every 30° (sign boundaries) - largest
            i % 10 == 0 -> Triple(12.0, "2", "0.7")       // Every 10° - medium
            i % 5 == 0 -> Triple(7.0, "1.5", "0.5")       // Every 5° - small
            else -> Triple(4.0, "1", "0.3")                // Every 1° - tiny
        }

        val outer = getChartCoordinates(eclipticLongitude, ascendant, outerR)
        val inner = getChartCoordinates(eclipticLongitude, ascendant, outerR - lineLength)

        svg.append("""<line x1="${outer.first}" y1="${outer.second}" x2="${inner.first}" y2="${inner.second}" stroke="$darkerColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")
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
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile")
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
    // Same as natal aspect lines - at r=150 (inside the house wedges)
    val aspectRadius = 150.0

    // Calculate transit aspects
    transits.forEach { transit ->
        // Convert transit planet to absolute longitude
        val transitSignIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
        val transitLongitude = transitSignIndex * 30.0 + transit.degree

        chartData.planets.forEach { natalPlanet ->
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
                    // Draw aspect line INSIDE innermost circle (r=150, same as natal aspects)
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

                        // Dashed line for transit aspects to distinguish from solid natal aspects
                        svg.append("""<line x1="${transitPos.first}" y1="${transitPos.second}" x2="${natalPos.first}" y2="${natalPos.second}" stroke="$color" stroke-width="$strokeWidth" opacity="$opacity" stroke-dasharray="5,3"/>""")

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

