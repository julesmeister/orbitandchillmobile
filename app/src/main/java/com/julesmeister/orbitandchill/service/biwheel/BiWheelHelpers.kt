package com.julesmeister.orbitandchill.service.biwheel

import com.julesmeister.orbitandchill.service.*
import kotlin.math.abs

/**
 * Generate natal house cusps for bi-wheel charts (inner only, 210-255, then lines extend to 420)
 */
fun generateNatalHouseCusps(ascendant: Double, chartData: com.julesmeister.orbitandchill.data.NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="natal-house-cusps">""")

    val houseLineColor = if (isDarkMode) "#d1d5db" else "#374151"
    val houseTextColor = if (isDarkMode) "#1f2937" else "#374151"
    val houseStrokeColor = if (isDarkMode) "#ffffff" else "#19181a"

    val innerRadius = 210.0  // Expanded from 150 to 210
    val outerRadius = 255.0  // Expanded from 195 to 255 (45px wide house ring)
    val lineInnerR = 255.0   // House cusp lines start from new outer edge
    val lineOuterR = 420.0   // Only go to natal zodiac ring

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
            darkenColor(baseColor, 0.4)  // Darken even in dark mode for visibility
        } else {
            darkenColor(baseColor, 0.5)  // Darken more in light mode
        }

        // Determine line size based on degree interval (thicker and more opaque)
        val (lineLength, strokeWidth, opacity) = when {
            i % 30 == 0 -> Triple(20.0, "3.5", "1.0")      // Every 30° (sign boundaries) - largest
            i % 10 == 0 -> Triple(12.0, "2.5", "0.9")      // Every 10° - medium
            i % 5 == 0 -> Triple(7.0, "2", "0.75")         // Every 5° - small
            else -> Triple(4.0, "1.5", "0.5")              // Every 1° - tiny
        }

        val outer = getChartCoordinates(eclipticLongitude, ascendant, outerR)
        val inner = getChartCoordinates(eclipticLongitude, ascendant, outerR - lineLength)

        svg.append("""<line x1="${outer.first}" y1="${outer.second}" x2="${inner.first}" y2="${inner.second}" stroke="$darkerColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")
    }

    svg.append("</g>")
    return svg.toString()
}
