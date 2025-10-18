package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import kotlin.math.*

/**
 * Chart Rendering Service - Natal chart generation
 * Bi-wheel charts are in BiWheelChartService.kt
 */

/**
 * Generate SVG natal chart with new design (matching React UnifiedAstrologicalChart)
 */
fun generateNatalChartSVG(
    chartData: NatalChartData,
    width: Int = 1200,
    height: Int = 1200,
    isDarkMode: Boolean = false,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile")
): String {
    val ascendant = chartData.ascendant

    // Dark mode colors
    val lineColor = if (isDarkMode) "#ffffff" else "#e5e7eb"
    val textColor = if (isDarkMode) "#e5e7eb" else "#374151"
    val labelColor = if (isDarkMode) "#ff6b6b" else "#dc2626"

    val svg = StringBuilder()
    // Fixed viewBox, no width/height to allow full height usage
    svg.append("""<svg xmlns="http://www.w3.org/2000/svg" viewBox="-600 -600 1200 1200" preserveAspectRatio="xMidYMid meet">""")

    // Background circles
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="$lineColor" stroke-width="1.5"/>""")
    svg.append("""<circle cx="0" cy="0" r="420" fill="none" stroke="$lineColor" stroke-width="1.5"/>""")

    // Angle labels (ASC, DSC, IC, MC) - positioned vertically/horizontally outside the chart
    // ASC (1st house cusp) - left side, vertical
    val ascSign = (ascendant / 30).toInt()
    val ascDegree = (ascendant % 30).toInt()
    val ascSignName = if (ascSign < 12) SIGN_NAMES[ascSign] else "?"
    svg.append("""<text x="-570" y="0" text-anchor="middle" font-size="14" fill="$labelColor" font-weight="bold" transform="rotate(-90, -570, 0)">ASC: ${ascDegree}° ${ascSignName} (${String.format("%.2f", ascendant)}°)</text>""")

    // DSC (7th house cusp) - right side, vertical
    val dsc = chartData.houses[6].cusp
    val dscSign = (dsc / 30).toInt()
    val dscDegree = (dsc % 30).toInt()
    val dscSignName = if (dscSign < 12) SIGN_NAMES[dscSign] else "?"
    svg.append("""<text x="570" y="0" text-anchor="middle" font-size="14" fill="$labelColor" font-weight="bold" transform="rotate(90, 570, 0)">DSC: ${dscDegree}° ${dscSignName} (${String.format("%.2f", dsc)}°)</text>""")

    // MC (10th house cusp) - top, horizontal
    val mc = chartData.houses[9].cusp
    val mcSign = (mc / 30).toInt()
    val mcDegree = (mc % 30).toInt()
    val mcSignName = if (mcSign < 12) SIGN_NAMES[mcSign] else "?"
    svg.append("""<text x="0" y="-570" text-anchor="middle" font-size="14" fill="$labelColor" font-weight="bold">MC: ${mcDegree}° ${mcSignName} (${String.format("%.2f", mc)}°)</text>""")

    // IC (4th house cusp) - bottom, horizontal
    val ic = chartData.houses[3].cusp
    val icSign = (ic / 30).toInt()
    val icDegree = (ic % 30).toInt()
    val icSignName = if (icSign < 12) SIGN_NAMES[icSign] else "?"
    svg.append("""<text x="0" y="570" text-anchor="middle" font-size="14" fill="$labelColor" font-weight="bold">IC: ${icDegree}° ${icSignName} (${String.format("%.2f", ic)}°)</text>""")

    // Degree markers (positioned relative to Ascendant)
    svg.append(generateDegreeMarkers(ascendant, isDarkMode))

    // Zodiac wedges with custom SVG symbols
    svg.append(generateZodiacWedges(ascendant, isDarkMode))

    // House cusp lines and wedges
    svg.append(generateHouseWedges(ascendant, chartData, isDarkMode))

    // Planet info stack (degrees, signs, minutes, retrograde)
    svg.append(generatePlanetInfoStack(ascendant, chartData, isDarkMode))

    // Planet markers with dashed circles
    svg.append(generatePlanetMarkers(ascendant, chartData, isDarkMode))

    // Aspect lines
    svg.append(generateAspectLines(ascendant, chartData, selectedAspects))

    svg.append("</svg>")
    return svg.toString()
}

/**
 * Generate degree markers (decorative tick marks) - positioned relative to Ascendant
 */
private fun generateDegreeMarkers(ascendant: Double, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="degree-markers">""")

    val outerR = 525.0

    for (i in 0 until 36) {
        // Ecliptic longitude for this degree marker (every 10°)
        val eclipticLongitude = (i * 10.0) % 360
        val signIndex = (eclipticLongitude / 30).toInt() % 12

        val baseColor = ZODIAC_COLORS[signIndex]
        val darkerColor = if (isDarkMode) {
            baseColor  // Use base color in dark mode for better visibility
        } else {
            darkenColor(baseColor, 0.3)
        }

        // Position degree markers using the same coordinate system as zodiac wedges
        val innerR = if (i % 3 == 0) 510.0 else 518.0
        val outer = getChartCoordinates(eclipticLongitude, ascendant, outerR)
        val inner = getChartCoordinates(eclipticLongitude, ascendant, innerR)

        val strokeWidth = if (i % 3 == 0) "2" else "1"
        val opacity = if (i % 3 == 0) "0.8" else "0.6"

        svg.append("""<line x1="${outer.first}" y1="${outer.second}" x2="${inner.first}" y2="${inner.second}" stroke="$darkerColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate zodiac sign wedges with custom SVG symbols
 */
fun generateZodiacWedges(ascendant: Double, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="zodiac-ring">""")

    val innerRadius = 420.0
    val outerRadius = 525.0

    val strokeColor = if (isDarkMode) "#ffffff" else "#19181a"
    val opacity = if (isDarkMode) "0.4" else "0.6"

    println("=== ZODIAC WEDGE DEBUG ===")
    println("Ascendant: $ascendant")

    for (index in 0 until 12) {
        val signStartLongitude = index * 30.0
        val signEndLongitude = signStartLongitude + 30

        val relativeAngle = (signStartLongitude - ascendant + 360) % 360
        val svgAngle = (relativeAngle + 180) % 360
        println("Sign $index (${index * 30}°-${signStartLongitude + 30}°): SVG angle = $svgAngle°")

        val startInner = getChartCoordinates(signStartLongitude, ascendant, innerRadius)
        val startOuter = getChartCoordinates(signStartLongitude, ascendant, outerRadius)
        val endOuter = getChartCoordinates(signEndLongitude, ascendant, outerRadius)
        val endInner = getChartCoordinates(signEndLongitude, ascendant, innerRadius)

        val pathData = """
            M ${startInner.first} ${startInner.second}
            L ${startOuter.first} ${startOuter.second}
            A $outerRadius $outerRadius 0 0 0 ${endOuter.first} ${endOuter.second}
            L ${endInner.first} ${endInner.second}
            A $innerRadius $innerRadius 0 0 1 ${startInner.first} ${startInner.second}
            Z
        """.trimIndent()

        val color = ZODIAC_COLORS[index]

        svg.append("""<path d="$pathData" fill="$color" opacity="$opacity" stroke="$strokeColor" stroke-width="2"/>""")

        // Add custom zodiac symbol
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getChartCoordinates(signStartLongitude + 15, ascendant, textRadius)

        svg.append(renderZodiacSymbol(index, textPos.first, textPos.second, 1.0, isDarkMode))
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate house wedges and cusp lines
 */
private fun generateHouseWedges(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="house-cusp-lines">""")

    val innerRadius = 150.0
    val outerRadius = 200.0
    val lineInnerR = 200.0
    val lineOuterR = 420.0

    // Dark mode colors
    val houseStrokeColor = if (isDarkMode) "#ffffff" else "#19181a"
    val houseTextColor = if (isDarkMode) "#1f2937" else "#374151"
    val cuspStrokeAngular = if (isDarkMode) "#d1d5db" else "#374151"
    val cuspStrokeNormal = if (isDarkMode) "#9ca3af" else "#94a3b8"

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

        val midAngle = (currentHouseCusp + endAngle) / 2
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getChartCoordinates(midAngle, ascendant, textRadius)

        svg.append("""
            <text x="${textPos.first}" y="${textPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="24" fill="$houseTextColor" font-weight="400" font-family="Arial">
                ${house.number}
            </text>
        """.trimIndent())

        val lineInner = getChartCoordinates(house.cusp, ascendant, lineInnerR)
        val lineOuter = getChartCoordinates(house.cusp, ascendant, lineOuterR)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(house.number)
        val strokeWidth = if (isAngularHouse) "3" else "1.5"
        val opacity = if (isAngularHouse) "0.9" else "0.6"
        val strokeColor = if (isAngularHouse) cuspStrokeAngular else cuspStrokeNormal

        svg.append("""<line x1="${lineInner.first}" y1="${lineInner.second}" x2="${lineOuter.first}" y2="${lineOuter.second}" stroke="$strokeColor" stroke-width="$strokeWidth" opacity="$opacity"/>""")
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate planet info stack (degrees, zodiac symbols, minutes, retrograde indicators)
 */
fun generatePlanetInfoStack(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="planet-info-stack">""")

    // Dark mode colors
    val degreesColor = if (isDarkMode) "#e5e7eb" else "#374151"
    val minutesColor = if (isDarkMode) "#9ca3af" else "#64748b"
    val retrogradeColor = if (isDarkMode) "#ff6b6b" else "#dc2626"

    // Use ORIGINAL planet positions to align with planet markers
    chartData.planets.forEach { planet ->
        val longitude = planet.longitude

        // Calculate degree and minute within sign (using ORIGINAL longitude for accuracy)
        val degreeInSign = (longitude % 30).toInt()
        val minuteInSign = (((longitude % 30) - degreeInSign) * 60).toInt()

        // Get zodiac sign index (using ORIGINAL longitude)
        val signIndex = (longitude / 30).toInt() % 12

        // Position info at different radii (using ORIGINAL longitude for positioning to match planet markers)
        val degreesPos = getChartCoordinates(longitude, ascendant, 340.0)
        val signPos = getChartCoordinates(longitude, ascendant, 310.0)
        val minutesPos = getChartCoordinates(longitude, ascendant, 280.0)
        val retrogradePos = getChartCoordinates(longitude, ascendant, 260.0)

        // Degrees text
        svg.append("""
            <text x="${degreesPos.first}" y="${degreesPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="14" fill="$degreesColor" font-weight="600" font-family="Arial">
                ${degreeInSign}°
            </text>
        """.trimIndent())

        // Zodiac sign symbol (small version)
        val symbolScale = 0.8
        svg.append("""
            <g transform="translate(${signPos.first}, ${signPos.second})">
                ${renderZodiacSymbol(signIndex, 0.0, 0.0, symbolScale, isDarkMode)}
            </g>
        """.trimIndent())

        // Minutes text
        svg.append("""
            <text x="${minutesPos.first}" y="${minutesPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="12" fill="$minutesColor" font-family="Arial">
                ${minuteInSign}'
            </text>
        """.trimIndent())

        // Retrograde indicator
        if (planet.retrograde) {
            svg.append("""
                <text x="${retrogradePos.first}" y="${retrogradePos.second}" text-anchor="middle" dominant-baseline="middle"
                      font-size="14" fill="$retrogradeColor" font-weight="bold" font-family="Arial">
                    ℞
                </text>
            """.trimIndent())
        }
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate planet markers with dashed circles
 */
fun generatePlanetMarkers(ascendant: Double, chartData: NatalChartData, isDarkMode: Boolean = false): String {
    val svg = StringBuilder()
    svg.append("""<g class="planets-ring">""")

    val planetRadius = 380.0
    val circleRadius = 20.0

    // Dark mode colors
    val retrogradeColor = if (isDarkMode) "#ff6b6b" else "#FF0000"

    // Use ORIGINAL planet positions for visual placement (not adjusted)
    chartData.planets.forEach { planet ->
        val pos = getChartCoordinates(planet.longitude, ascendant, planetRadius)

        val color = PLANET_COLORS[planet.name] ?: "#333333"
        val symbol = PLANET_SYMBOLS[planet.name] ?: planet.name.first().toString().uppercase()

        // Clickable planet group
        svg.append("""<g class="planet-clickable" onclick="Android.onPlanetClick('${planet.name}')" style="cursor: pointer;">""")

        // Dashed circle around planet
        svg.append("""<circle cx="${pos.first}" cy="${pos.second}" r="$circleRadius" fill="none" stroke="$color" stroke-width="2" stroke-dasharray="4,2" opacity="0.8"/>""")

        // Planet symbol (smaller font size for Vertex)
        val fontSize = if (planet.name == "vertex") "18" else "27"
        svg.append("""
            <text x="${pos.first}" y="${pos.second}" text-anchor="middle" dominant-baseline="central"
                  font-size="$fontSize" fill="$color" font-weight="normal" font-family="Arial">
                $symbol
            </text>
        """.trimIndent())

        // Retrograde indicator
        if (planet.retrograde) {
            svg.append("""
                <text x="${pos.first + 14}" y="${pos.second - 12}" text-anchor="middle" dominant-baseline="middle"
                      font-size="10" fill="$retrogradeColor" font-weight="bold">R</text>
            """.trimIndent())
        }

        svg.append("</g>")
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate aspect lines INSIDE the inner circle at r=150 (hiding celestial point aspects)
 */
fun generateAspectLines(
    ascendant: Double,
    chartData: NatalChartData,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile")
): String {
    val svg = StringBuilder()
    svg.append("""<g class="aspect-lines">""")

    // Main planets only (exclude celestial points)
    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")

    // Filter aspects to only include main planet-to-planet aspects (hide celestial point aspects)
    // AND filter by selected aspect types
    val filteredAspects = chartData.aspects.filter { aspect ->
        mainPlanets.contains(aspect.planet1) &&
        mainPlanets.contains(aspect.planet2) &&
        selectedAspects.contains(aspect.aspect.lowercase())
    }

    // Aspect lines are drawn at r=150 (INSIDE the inner circle)
    val aspectRadius = 150.0

    filteredAspects.forEach { aspect ->
        val planet1 = chartData.planets.find { it.name == aspect.planet1 }
        val planet2 = chartData.planets.find { it.name == aspect.planet2 }

        if (planet1 != null && planet2 != null) {
            val pos1 = getChartCoordinates(planet1.longitude, ascendant, aspectRadius)
            val pos2 = getChartCoordinates(planet2.longitude, ascendant, aspectRadius)

            // Stroke width varies based on applying/separating
            val strokeWidth = if (aspect.applying) "2.5" else "1.5"
            val opacity = if (aspect.applying) "0.8" else "0.6"

            // Get dash pattern based on aspect type
            val dashArray = getStrokeDashArray(aspect.aspect)
            val strokeDashAttr = if (dashArray == "none") "" else """stroke-dasharray="$dashArray""""

            svg.append("""<line x1="${pos1.first}" y1="${pos1.second}" x2="${pos2.first}" y2="${pos2.second}" stroke="${aspect.color}" stroke-width="$strokeWidth" $strokeDashAttr opacity="$opacity"/>""")

            // Shape at midpoint of aspect line (different shapes for different aspects)
            val midX = (pos1.first + pos2.first) / 2
            val midY = (pos1.second + pos2.second) / 2
            svg.append(getAspectShapeSymbol(midX, midY, aspect.aspect, aspect.color))
        }
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Adjust planet positions to avoid overlaps
 */
private fun adjustPlanetPositions(planets: List<PlanetPosition>): List<Double> {
    val minSeparation = 12.0
    val positions = planets.map { it.longitude }.toMutableList()

    for (i in 1 until positions.size) {
        val prevPos = positions[i - 1]
        var currentPos = positions[i]

        var diff = currentPos - prevPos
        if (diff < 0) diff += 360

        if (diff < minSeparation) {
            positions[i] = (prevPos + minSeparation) % 360
        }
    }

    return positions
}
