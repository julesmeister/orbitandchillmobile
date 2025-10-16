package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Service for generating bi-wheel charts (natal + transits)
 */

/**
 * Generate bi-wheel natal chart with transit overlay
 */
fun generateBiWheelChartSVG(
    chartData: NatalChartData,
    transits: List<com.julesmeister.orbitandchill.data.Transit>,
    width: Int = 1200,
    height: Int = 1200
): String {
    val ascendant = chartData.ascendant

    val svg = StringBuilder()
    // Expanded viewBox to accommodate outer transit wheel
    svg.append("""<svg xmlns="http://www.w3.org/2000/svg" viewBox="-650 -650 1300 1300" preserveAspectRatio="xMidYMid meet">""")

    // Background circles - transit ring touches natal zodiac ring (no gap)
    svg.append("""<circle cx="0" cy="0" r="610" fill="none" stroke="#94a3b8" stroke-width="2"/>""")  // Transit outer
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="#94a3b8" stroke-width="2"/>""")  // Transit inner (same as natal outer)
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="#e5e7eb" stroke-width="1.5"/>""") // Natal outer
    svg.append("""<circle cx="0" cy="0" r="420" fill="none" stroke="#e5e7eb" stroke-width="1.5"/>""") // Natal inner

    // Angle labels (ASC, DSC, IC, MC)
    val ascSign = (ascendant / 30).toInt()
    val ascDegree = (ascendant % 30).toInt()
    val ascSignName = if (ascSign < 12) SIGN_NAMES[ascSign] else "?"
    svg.append("""<text x="-640" y="0" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold" transform="rotate(-90, -640, 0)">ASC: ${ascDegree}° ${ascSignName}</text>""")

    val dsc = chartData.houses[6].cusp
    val dscSign = (dsc / 30).toInt()
    val dscDegree = (dsc % 30).toInt()
    val dscSignName = if (dscSign < 12) SIGN_NAMES[dscSign] else "?"
    svg.append("""<text x="640" y="0" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold" transform="rotate(90, 640, 0)">DSC: ${dscDegree}° ${dscSignName}</text>""")

    val mc = chartData.houses[9].cusp
    val mcSign = (mc / 30).toInt()
    val mcDegree = (mc % 30).toInt()
    val mcSignName = if (mcSign < 12) SIGN_NAMES[mcSign] else "?"
    svg.append("""<text x="0" y="-640" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold">MC: ${mcDegree}° ${mcSignName}</text>""")

    val ic = chartData.houses[3].cusp
    val icSign = (ic / 30).toInt()
    val icDegree = (ic % 30).toInt()
    val icSignName = if (icSign < 12) SIGN_NAMES[icSign] else "?"
    svg.append("""<text x="0" y="640" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold">IC: ${icDegree}° ${icSignName}</text>""")

    // INNER NATAL WHEEL - Zodiac wedges
    svg.append(generateZodiacWedges(ascendant))

    // Degree markers on natal zodiac ring (like ruler marks)
    svg.append(generateNatalZodiacDegreeMarkers(ascendant))

    // House cusp lines and wedges extending to outer transit ring
    svg.append(generateBiWheelHouseCusps(ascendant, chartData))

    // Natal planet info stack
    svg.append(generatePlanetInfoStack(ascendant, chartData))

    // Natal planet markers
    svg.append(generatePlanetMarkers(ascendant, chartData))

    // TRANSIT PLANETS on outer wheel (in their own zodiac ring)
    svg.append(generateTransitPlanets(ascendant, transits))

    // Aspect lines (natal only)
    svg.append(generateAspectLines(ascendant, chartData))

    // Add legend to distinguish natal vs transit
    svg.append("""
        <g transform="translate(-630, 570)">
            <text x="0" y="0" font-size="13" fill="#374151" font-weight="bold">Inner Wheel: Natal Chart</text>
            <text x="0" y="20" font-size="13" fill="#00CED1" font-weight="bold">Outer Wheel: Current Transits</text>
        </g>
    """.trimIndent())

    svg.append("</svg>")
    return svg.toString()
}

/**
 * Generate transit planet markers on outer wheel (for bi-wheel chart)
 */
fun generateTransitPlanets(ascendant: Double, transits: List<com.julesmeister.orbitandchill.data.Transit>): String {
    val svg = StringBuilder()
    svg.append("""<g class="transit-planets-ring">""")

    val transitRadius = 567.5  // In the middle of the outer transit wheel (525-610)

    transits.forEach { transit ->
        // Convert transit sign and degree to absolute longitude
        val signIndex = com.julesmeister.orbitandchill.constants.SIGNS.indexOf(transit.sign.lowercase())
        val absoluteLongitude = signIndex * 30.0 + transit.degree

        // Transit wheel uses absolute zodiac positions (0 as ascendant)
        val pos = getChartCoordinates(absoluteLongitude, 0.0, transitRadius)

        val color = TRANSIT_COLORS[transit.planetName] ?: "#00CED1"
        val symbol = PLANET_SYMBOLS[transit.planetName.lowercase()] ?: transit.planetName.first().toString()

        // Transit planet group with NO circle, larger symbol
        svg.append("""<g class="transit-planet">""")

        // Planet symbol only - larger and bolder
        svg.append("""
            <text x="${pos.first}" y="${pos.second}" text-anchor="middle" dominant-baseline="central"
                  font-size="32" fill="$color" font-weight="bold" font-family="Arial">
                $symbol
            </text>
        """.trimIndent())

        // Retrograde indicator for transiting planets
        if (transit.retrograde) {
            svg.append("""
                <text x="${pos.first + 16}" y="${pos.second - 14}" text-anchor="middle" dominant-baseline="middle"
                      font-size="12" fill="#FF0000" font-weight="bold">℞</text>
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
fun generateNatalZodiacDegreeMarkers(ascendant: Double): String {
    val svg = StringBuilder()
    svg.append("""<g class="natal-zodiac-degree-markers">""")

    val outerR = 525.0  // Outer edge of natal zodiac

    // Add degree markers at different intervals
    // Every 1 degree = 360 markers (tiny)
    for (i in 0 until 360) {
        val eclipticLongitude = i.toDouble()
        val signIndex = (eclipticLongitude / 30).toInt() % 12

        val baseColor = ZODIAC_COLORS[signIndex]
        val darkerColor = darkenColor(baseColor, 0.3)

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
 * Generate house cusp lines extending to outer transit ring for bi-wheel
 */
fun generateBiWheelHouseCusps(ascendant: Double, chartData: NatalChartData): String {
    val svg = StringBuilder()
    svg.append("""<g class="biwheel-house-cusps">""")

    val innerRadius = 150.0
    val outerRadius = 200.0
    val lineInnerR = 200.0
    val lineOuterR = 610.0  // Extend to outer transit ring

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

        // Inner house number wedges (same as before)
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

        svg.append("""<path d="$pathData" fill="$color" opacity="0.5" stroke="#19181a" stroke-width="2"/>""")

        // Inner house number
        val midAngle = (currentHouseCusp + endAngle) / 2
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getChartCoordinates(midAngle, ascendant, textRadius)

        svg.append("""
            <text x="${textPos.first}" y="${textPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="24" fill="#374151" font-weight="400" font-family="Arial">
                ${house.number}
            </text>
        """.trimIndent())

        // Outer house number (in transit ring)
        val outerTextRadius = 567.5  // Middle of transit ring
        val outerTextPos = getChartCoordinates(midAngle, ascendant, outerTextRadius)
        svg.append("""
            <text x="${outerTextPos.first}" y="${outerTextPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="18" fill="#6b7280" font-weight="600" font-family="Arial">
                ${house.number}
            </text>
        """.trimIndent())

        // House cusp line extending to outer transit ring
        val lineInner = getChartCoordinates(house.cusp, ascendant, lineInnerR)
        val lineOuter = getChartCoordinates(house.cusp, ascendant, lineOuterR)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(house.number)
        val strokeWidth = if (isAngularHouse) "3" else "1.5"
        val opacity = if (isAngularHouse) "0.9" else "0.6"
        val strokeColor = if (isAngularHouse) "#374151" else "#94a3b8"

        svg.append("""<line x1="${lineInner.first}" y1="${lineInner.second}" x2="${lineOuter.first}" y2="${lineOuter.second}" stroke="$strokeColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")
    }

    svg.append("</g>")
    return svg.toString()
}
