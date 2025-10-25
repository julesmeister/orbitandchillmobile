package com.julesmeister.orbitandchill.service.biwheel

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.*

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
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile"),
    showCelestialAspects: Boolean = false
): String {
    val svg = StringBuilder()

    // No background - transparent
    svg.append("""<svg xmlns="http://www.w3.org/2000/svg" viewBox="-650 -650 1300 1300" preserveAspectRatio="xMidYMid meet">""")

    val textColor = if (isDarkMode) "#e5e7eb" else "#374151"
    val lineColor = if (isDarkMode) "#ffffff" else "#94a3b8"
    val lightLineColor = if (isDarkMode) "#9ca3af" else "#e5e7eb"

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
    svg.append(generateInnerDegreeMarkers(0.0, isDarkMode))

    // Person 1 houses (inner wheel)
    svg.append(generateNatalHouseCusps(0.0, chart1, isDarkMode))

    // Person 2 houses (outer wheel)
    svg.append(generateSynastryOuterHouseCusps(0.0, chart2, isDarkMode))

    // Person 1 planets (inner wheel)
    svg.append(generatePlanetInfoStack(0.0, chart1, isDarkMode))
    svg.append(generatePlanetMarkers(0.0, chart1, isDarkMode))

    // Person 2 planets (outer wheel)
    svg.append(generateSynastryOuterPlanets(0.0, chart2, isDarkMode))

    // Planet ticks on inner circle for person 1 planets
    svg.append(generatePlanetTicks(0.0, chart1, isDarkMode))

    // Planet ticks for person 2 planets (outer wheel)
    svg.append(generateSynastryOuterPlanetTicks(0.0, chart2, isDarkMode))

    // Aspect lines between the two charts
    svg.append(generateSynastryAspectLines(0.0, chart1, chart2, selectedAspects, showCelestialAspects))

    // Legend
    val legendSubtextColor = if (isDarkMode) "#d1d5db" else "#374151"  // Darker for better contrast
    svg.append("""
        <g transform="translate(-630, 560)">
            <text x="0" y="0" font-size="13" fill="$textColor" font-weight="bold">Inner Ring: $person1Name</text>
            <text x="0" y="20" font-size="12" fill="$legendSubtextColor">Tap outer ring for detailed interpretation</text>
            <text x="0" y="45" font-size="13" fill="$textColor" font-weight="bold">Outer Ring: $person2Name</text>
            <text x="0" y="65" font-size="12" fill="$legendSubtextColor">Tap outer ring for detailed interpretation</text>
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
    val pointerStartRadius = 525.0  // Start FROM the outer edge of zodiac ring
    val pointerEndRadius = 540.0    // End with gap before planet circle (7.5px distance from outer edge)

    // Pointer color
    val pointerColor = if (isDarkMode) "#6b7280" else "#475569"

    chartData.planets.filter { it.isPlanet && it.name != "Juno" }.forEach { planet ->
        val pos = getChartCoordinates(planet.longitude, ascendant, planetRadius)
        val pointerStart = getChartCoordinates(planet.longitude, ascendant, pointerStartRadius)
        val pointerEnd = getChartCoordinates(planet.longitude, ascendant, pointerEndRadius)
        val color = PLANET_COLORS[planet.name] ?: "#808080"
        val symbol = PLANET_SYMBOLS[planet.name.lowercase()] ?: planet.name.first().toString()

        // Clickable planet group
        svg.append("""<g class="synastry-outer-planet-clickable" onclick="Android.onSynastryOuterPlanetClick('${planet.name}')" style="cursor: pointer;">""")

        // Pointer line FROM zodiac ring outer edge (r=525) pointing OUTWARD toward planet (r=540)
        svg.append("""<line x1="${pointerStart.first}" y1="${pointerStart.second}" x2="${pointerEnd.first}" y2="${pointerEnd.second}" stroke="$pointerColor" stroke-width="1.5" opacity="0.8"/>""")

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

        svg.append("</g>")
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
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile"),
    showCelestialAspects: Boolean = false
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

    val aspectRadius = 200.0  // Updated from 140 to 200 to connect to tick endpoints

    // Filter planets based on celestial aspects visibility
    val planetsToCheck1 = if (showCelestialAspects) chart1.planets else chart1.planets.filter { it.isPlanet }
    val planetsToCheck2 = if (showCelestialAspects) chart2.planets else chart2.planets.filter { it.isPlanet }

    planetsToCheck1.forEach { planet1 ->
        planetsToCheck2.forEach { planet2 ->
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
 * Generate planet tick marks on the inner circle edge for person 2 planets in synastry (outer wheel)
 * These ticks represent person 2's planet positions for aspect line connections
 */
fun generateSynastryOuterPlanetTicks(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="synastry-outer-planet-ticks">""")

    val innerCircleRadius = 210.0
    val tickInnerRadius = 200.0  // Tick extends inward from r=210 to r=200

    chartData.planets.filter { it.isPlanet && it.name != "Juno" }.forEach { planet ->
        val longitude = planet.longitude
        val color = PLANET_COLORS[planet.name] ?: "#333333"

        // Calculate tick position on inner circle edge
        val tickOuter = getChartCoordinates(longitude, ascendant, innerCircleRadius)
        val tickInner = getChartCoordinates(longitude, ascendant, tickInnerRadius)

        // Draw tick line extending inward from the circle
        svg.append("""<line x1="${tickOuter.first}" y1="${tickOuter.second}" x2="${tickInner.first}" y2="${tickInner.second}" stroke="$color" stroke-width="2.5" opacity="0.9"/>""")

        // Add small circle at tick endpoint for better visibility
        svg.append("""<circle cx="${tickInner.first}" cy="${tickInner.second}" r="2.5" fill="$color" opacity="0.9"/>""")
    }

    svg.append("</g>")
    return svg.toString()
}
