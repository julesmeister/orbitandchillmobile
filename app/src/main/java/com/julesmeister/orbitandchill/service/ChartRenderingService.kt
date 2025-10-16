package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.ASPECTS
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import kotlin.math.*

/**
 * Chart Rendering Service - Updated to match React UnifiedAstrologicalChart design
 * SVG generation with Ascendant-based coordinate system and custom SVG zodiac symbols
 */

// Zodiac colors (matching React ZodiacSymbols.tsx)
private val ZODIAC_COLORS = listOf(
    "#ff6b6b", "#4ecdc4", "#ffe66d", "#a8e6cf",
    "#ff8b94", "#c7ceea", "#ffd93d", "#6c5ce7",
    "#fd79a8", "#00b894", "#0984e3", "#e17055"
)

// House colors (repeating pattern matching React HouseCusp.tsx)
private val HOUSE_COLORS = listOf(
    "#ff91e9", "#4ade80", "#f2e356", "#6bdbff",
    "#ff8c42", "#ff91e9", "#4ade80", "#f2e356",
    "#6bdbff", "#ff8c42", "#ff91e9", "#4ade80"
)

/**
 * Darken a hex color by a factor (0.0 to 1.0)
 */
private fun darkenColor(hex: String, factor: Double): String {
    val color = hex.replace("#", "")
    val r = color.substring(0, 2).toInt(16)
    val g = color.substring(2, 4).toInt(16)
    val b = color.substring(4, 6).toInt(16)
    val newR = (r * (1 - factor)).toInt().coerceIn(0, 255)
    val newG = (g * (1 - factor)).toInt().coerceIn(0, 255)
    val newB = (b * (1 - factor)).toInt().coerceIn(0, 255)
    return "#${newR.toString(16).padStart(2, '0')}${newG.toString(16).padStart(2, '0')}${newB.toString(16).padStart(2, '0')}"
}

/**
 * Convert astronomical longitude to SVG coordinates with Ascendant at 9 o'clock (180°)
 */
private fun getChartCoordinates(
    astroLongitude: Double,
    ascendantLongitude: Double,
    radius: Double
): Pair<Double, Double> {
    val relativeAngle = (astroLongitude - ascendantLongitude + 360) % 360
    val finalAngleDegrees = (relativeAngle + 180) % 360
    val angleRad = (finalAngleDegrees * PI) / 180

    val x = cos(angleRad) * radius
    val y = -sin(angleRad) * radius

    return Pair(x, y)
}

/**
 * Generate custom SVG zodiac symbol (matching React renderZodiacSymbol)
 */
private fun renderZodiacSymbol(index: Int, x: Double, y: Double, sizeMultiplier: Double = 1.0): String {
    val symbolSize = 27.0 * sizeMultiplier
    val scale = symbolSize / 20.0
    val pathProps = """stroke="#374151" stroke-width="1.5" fill="none" stroke-linecap="round" stroke-linejoin="round""""

    val symbol = when (index) {
        0 -> """<path d="m2.8867 9.53c-0.48441-0.48454-0.84187-1.0811-1.0407-1.7367-0.19883-0.65567-0.2329-1.3502-0.0992-2.0222 0.13371-0.67198 0.43106-1.3006 0.86572-1.8302 0.43467-0.52963 0.99323-0.9439 1.6262-1.2061 0.63299-0.26222 1.3209-0.36429 2.0027-0.29718 0.68187 0.06711 1.3367 0.30134 1.9064 0.68193 0.56973 0.38059 1.0368 0.8958 1.3599 1.5s0.49216 1.2788 0.49228 1.9639m0 0c1.1e-4 -0.68516 0.16921-1.3597 0.49231-1.9639 0.323-0.60421 0.7901-1.1194 1.3599-1.5 0.5697-0.38059 1.2245-0.61482 1.9063-0.68193 0.6819-0.06711 1.3698 0.03496 2.0028 0.29718 0.633 0.26221 1.1915 0.67648 1.6262 1.2061 0.4347 0.52962 0.732 1.1583 0.8657 1.8302 0.1337 0.67199 0.0997 1.3666-0.0992 2.0222-0.1988 0.65568-0.5563 1.2522-1.0407 1.7367m-7.1133-2.9467v12.5" $pathProps/>""" // Aries
        1 -> """<path d="m15.555 1.9167c0 1.4733-0.5852 2.8862-1.627 3.928-1.0418 1.0418-2.4539 1.6279-3.9272 1.6279-1.4732 0-2.887-0.58609-3.9288-1.6279-1.0418-1.0418-1.627-2.4547-1.627-3.928" $pathProps/><path d="m10.001 18.585c3.0686 0 5.5562-2.4876 5.5562-5.5562 0-3.0687-2.4876-5.5563-5.5562-5.5563-3.0687 0-5.5563 2.4876-5.5563 5.5563 0 3.0686 2.4876 5.5562 5.5563 5.5562z" $pathProps/>""" // Taurus
        2 -> """<path d="m5.8333 3.87v13.26m8.3334-13.26v13.26m4.1666-14.963c-2.5333 1.4636-5.4075 2.2342-8.3333 2.2342-2.9258 0-5.8-0.77058-8.3333-2.2342m16.667 16.667c-2.5337-1.4626-5.4077-2.2326-8.3333-2.2326-2.9256 0-5.7996 0.77-8.3333 2.2326" $pathProps/>""" // Gemini
        3 -> """<path d="m18.333 10.5c0-0.3649-0.0718-0.72614-0.2115-1.0632-0.1396-0.33709-0.3442-0.64337-0.6022-0.90136s-0.5643-0.46264-0.9014-0.60227c-0.3371-0.13962-0.6983-0.21148-1.0632-0.21148s-0.7261 0.07186-1.0632 0.21148c-0.3371 0.13963-0.6434 0.34428-0.9014 0.60227s-0.4626 0.56427-0.6022 0.90136c-0.1397 0.33708-0.2115 0.69832-0.2115 1.0632 0 0.7369 0.2927 1.4435 0.8137 1.9646 0.5211 0.521 1.2277 0.8137 1.9646 0.8137s1.4435-0.2927 1.9646-0.8137c0.521-0.5211 0.8137-1.2277 0.8137-1.9646zm0 0c-3e-4 -1.6479-0.4893-3.2587-1.405-4.6288s-2.217-2.4379-3.7395-3.0685c-1.5225-0.63058-3.1978-0.79561-4.8141-0.47421-1.6163 0.3214-3.101 1.1148-4.2664 2.2799m-2.4417 5.8917c0 0.3649 0.07187 0.7261 0.21149 1.0632 0.13963 0.3371 0.34428 0.6434 0.60227 0.9014s0.56427 0.4626 0.90136 0.6022c0.33708 0.1397 0.69836 0.2115 1.0632 0.2115 0.36485 0 0.72614-0.0718 1.0632-0.2115 0.33708-0.1396 0.64336-0.3442 0.90136-0.6022 0.25799-0.258 0.46264-0.5643 0.60226-0.9014 0.13963-0.3371 0.21149-0.6983 0.21149-1.0632 0-0.73686-0.29272-1.4435-0.81375-1.9646-0.52104-0.52104-1.2277-0.81375-1.9646-0.81375s-1.4435 0.29271-1.9646 0.81375-0.81376 1.2277-0.81376 1.9646zm0 0c3.6e-4 1.6479 0.48929 3.2587 1.405 4.6288s2.2171 2.4379 3.7396 3.0685 3.1978 0.7956 4.8141 0.4742c1.6162-0.3214 3.1009-1.1148 4.2664-2.2798" $pathProps/>""" // Cancer
        4 -> """<path d="m7.9167 12.583c0-2.0833-2.0833-4.1666-2.0833-6.25 0-1.1051 0.43899-2.1649 1.2204-2.9463s1.8412-1.2204 2.9463-1.2204c1.1051 0 2.1649 0.43899 2.9463 1.2204s1.2204 1.8412 1.2204 2.9463c0 4.1667-2.0834 6.25-2.0834 10.417 0 0.5525 0.2195 1.0824 0.6102 1.4731s0.9206 0.6102 1.4732 0.6102c0.5525 0 1.0824-0.2195 1.4731-0.6102s0.6102-0.9206 0.6102-1.4731m-8.3333-4.1667c0-0.5525-0.2195-1.0824-0.6102-1.4731s-0.9206-0.6102-1.4731-0.6102c-0.55253 0-1.0824 0.2195-1.4731 0.6102s-0.61019 0.9206-0.61019 1.4731c0 0.5526 0.21949 1.0825 0.61019 1.4732s0.92061 0.6102 1.4731 0.6102c0.55254 0 1.0824-0.2195 1.4731-0.6102s0.6102-0.9206 0.6102-1.4732z" $pathProps/>""" // Leo
        5 -> """<path d="m1.5043 7.094c-0.26642-0.30638-0.46302-0.68357-0.57238-1.0982-0.10936-0.41459-0.1281-0.85378-0.05456-1.2787 0.073536-0.4249 0.23708-0.82239 0.47615-1.1573 0.23906-0.33488 0.54627-0.59683 0.89442-0.76263s0.72649-0.23034 1.1015-0.1879c0.37502 0.04243 0.73516 0.19053 1.0485 0.43118s0.57024 0.56643 0.74793 0.94847 0.27069 0.80857 0.27076 1.2418m0 0v10.538m0-10.538c0-0.69874 0.24144-1.3689 0.67121-1.863 0.42977-0.49408 1.0127-0.77165 1.6204-0.77165s1.1907 0.27757 1.6204 0.77165c0.42977 0.49409 0.67121 1.1642 0.67121 1.863m4.5833 2.6346c0-0.69874 0.2415-1.3689 0.6713-1.863 0.4297-0.49408 1.0126-0.77166 1.6204-0.77166s1.1907 0.27758 1.6205 0.77166c0.4297 0.49409 0.6712 1.1642 0.6712 1.863 0 2.0962-0.7244 4.1066-2.0137 5.5888-1.2893 1.4823-3.038 2.315-4.8613 2.315m-2.2917-10.538c0-0.69874 0.2415-1.3689 0.6712-1.863 0.4298-0.49408 1.0127-0.77165 1.6205-0.77165s1.1907 0.27757 1.6204 0.77165c0.4298 0.49409 0.6712 1.1642 0.6712 1.863v10.538c0 1.4543 1.0267 2.6346 2.2917 2.6346m-6.875-13.173v10.538" $pathProps/>""" // Virgo
        6 -> """<path d="m1.6667 10.5h4.1667c0-1.1051 0.43898-2.1649 1.2204-2.9463 0.7814-0.7814 1.8412-1.2204 2.9463-1.2204 1.1051 0 2.1649 0.43899 2.9463 1.2204s1.2204 1.8412 1.2204 2.9463h4.1666m-16.667 4.1667h16.667" $pathProps/>""" // Libra
        7 -> """<path d="m16.933 14.766v-2.3796h2.2338m-17.679-4.9629c-0.25971-0.27673-0.45134-0.6174-0.55794-0.99186-0.1066-0.37446-0.12486-0.77114-0.053182-1.1549s0.23109-0.74279 0.46413-1.0453c0.23303-0.30247 0.53248-0.53906 0.87184-0.68882 0.33936-0.14975 0.70814-0.20804 1.0737-0.16971 0.36556 0.03832 0.7166 0.17209 1.022 0.38945 0.30544 0.21735 0.55585 0.51159 0.72905 0.85666 0.1732 0.34506 0.26385 0.7303 0.26392 1.1216m0 0v9.5184m0-9.5184c0-0.63111 0.23534-1.2364 0.65427-1.6826 0.41892-0.44626 0.98709-0.69697 1.5795-0.69697 0.59244 0 1.1606 0.25071 1.5795 0.69697s0.65427 1.0515 0.65427 1.6826m0 0v9.5184m0-9.5184c0-0.63111 0.23532-1.2364 0.65422-1.6826 0.419-0.44626 0.9871-0.69697 1.5796-0.69697 0.5924 0 1.1606 0.25071 1.5795 0.69697 0.419 0.44626 0.6543 1.0515 0.6543 1.6826v9.5184c1e-4 0.3913 0.0907 0.7766 0.2639 1.1216 0.1732 0.3451 0.4236 0.6393 0.7291 0.8567 0.3054 0.2173 0.6565 0.3511 1.022 0.3894 0.3656 0.0384 0.7344-0.0199 1.0737-0.1697 0.3394-0.1497 0.6388-0.3863 0.8719-0.6888 0.233-0.3025 0.3924-0.6615 0.4641-1.0453 0.0717-0.3837 0.0534-0.7804-0.0532-1.1549-0.1066-0.3744-0.2982-0.7151-0.5579-0.9918l-0.8936-0.9519" $pathProps/>""" // Scorpio
        8 -> """<path d="m6.25 6.75 7.5 7.5m-11.25 3.75 15-15m0 0h-3.75m3.75 0v3.75" $pathProps/>""" // Sagittarius
        9 -> """<path d="m1.4167 7.7217h2.7783l2.7767 11.112 2.7783-11.112h5.555c0.6112-7e-5 1.2053-0.20182 1.6902-0.57397 0.4849-0.37214 0.8334-0.89387 0.9916-1.4843 0.1581-0.59042 0.117-1.2165-0.1169-1.7812-0.234-0.56468-0.6477-1.0364-1.1771-1.342-0.5293-0.30558-1.1447-0.42796-1.7507-0.34815s-1.1687 0.35734-1.6009 0.78956c-0.4322 0.43221-0.7097 0.99495-0.7895 1.601-0.0797 0.606 0.0427 1.2214 0.3483 1.7507l4.8117 8.3334c0.2134 0.3691 0.3391 0.7823 0.3672 1.2078 0.0282 0.4254-0.042 0.8516-0.205 1.2456s-0.4146 0.7451-0.7351 1.0263c-0.3205 0.2811-0.7015 0.4848-1.1133 0.5951-0.4119 0.1103-0.8436 0.1243-1.2617 0.041-0.4182-0.0833-0.8116-0.2617-1.1497-0.5215-0.3381-0.2597-0.6119-0.5938-0.8002-0.9763-0.1883-0.3826-0.286-0.8033-0.2856-1.2297" $pathProps/>""" // Capricorn
        10 -> """<path d="m1.6667 13.417c0.55302-0.5517 1.3022-0.8614 2.0833-0.8614s1.5303 0.3097 2.0833 0.8614c0.2735 0.2737 0.59827 0.4909 0.95574 0.639 0.35747 0.1482 0.74063 0.2244 1.1276 0.2244s0.77013-0.0762 1.1276-0.2244c0.35747-0.1481 0.68223-0.3653 0.95573-0.639 0.553-0.5517 1.3022-0.8614 2.0833-0.8614s1.5304 0.3097 2.0834 0.8614c0.2735 0.2737 0.5982 0.4909 0.9557 0.639 0.3575 0.1482 0.7406 0.2244 1.1276 0.2244s0.7701-0.0762 1.1276-0.2244c0.3575-0.1481 0.6822-0.3653 0.9557-0.639m-16.667-5.8334c0.55302-0.55162 1.3022-0.86141 2.0833-0.86141s1.5303 0.30979 2.0833 0.86141c0.2735 0.27374 0.59827 0.4909 0.95574 0.63906s0.74063 0.22442 1.1276 0.22442 0.77013-0.07626 1.1276-0.22442 0.68223-0.36532 0.95573-0.63906c0.553-0.55162 1.3022-0.86141 2.0833-0.86141s1.5304 0.30979 2.0834 0.86141c0.2735 0.27374 0.5982 0.4909 0.9557 0.63906s0.7406 0.22442 1.1276 0.22442 0.7701-0.07626 1.1276-0.22442 0.6822-0.36532 0.9557-0.63906" $pathProps/>""" // Aquarius
        11 -> """<path d="m15.208 3.2833c-1.2667 0.73143-2.3186 1.7834-3.0499 3.0502-0.7314 1.2668-1.1164 2.7038-1.1164 4.1665 0 1.4627 0.385 2.8997 1.1164 4.1665 0.7313 1.2668 1.7832 2.3187 3.0499 3.0502m-10.417 0c1.2667-0.7315 2.3186-1.7834 3.05-3.0502 0.73133-1.2668 1.1164-2.7038 1.1164-4.1665 0-1.4627-0.38502-2.8997-1.1164-4.1665-0.73134-1.2668-1.7832-2.3188-3.05-3.0502m-3.125 7.2134h16.672" $pathProps/>""" // Pisces
        else -> ""
    }

    return """
        <g transform="translate($x, $y) scale($scale) translate(-10, -10)">
            $symbol
        </g>
    """.trimIndent()
}

/**
 * Generate SVG natal chart with new design (matching React UnifiedAstrologicalChart)
 */
fun generateNatalChartSVG(
    chartData: NatalChartData,
    width: Int = 1200,
    height: Int = 1200
): String {
    val ascendant = chartData.ascendant

    val svg = StringBuilder()
    // Fixed viewBox, no width/height to allow full height usage
    svg.append("""<svg xmlns="http://www.w3.org/2000/svg" viewBox="-600 -600 1200 1200" preserveAspectRatio="xMidYMid meet">""")

    // Background circles
    svg.append("""<circle cx="0" cy="0" r="525" fill="none" stroke="#e5e7eb" stroke-width="1.5"/>""")
    svg.append("""<circle cx="0" cy="0" r="420" fill="none" stroke="#e5e7eb" stroke-width="1.5"/>""")

    // Angle labels (ASC, DSC, IC, MC) - positioned vertically/horizontally outside the chart
    val signNames = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo", "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")

    // ASC (1st house cusp) - left side, vertical
    val ascSign = (ascendant / 30).toInt()
    val ascDegree = (ascendant % 30).toInt()
    val ascSignName = if (ascSign < 12) signNames[ascSign] else "?"
    svg.append("""<text x="-570" y="0" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold" transform="rotate(-90, -570, 0)">ASC: ${ascDegree}° ${ascSignName} (${String.format("%.2f", ascendant)}°)</text>""")

    // DSC (7th house cusp) - right side, vertical
    val dsc = chartData.houses[6].cusp
    val dscSign = (dsc / 30).toInt()
    val dscDegree = (dsc % 30).toInt()
    val dscSignName = if (dscSign < 12) signNames[dscSign] else "?"
    svg.append("""<text x="570" y="0" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold" transform="rotate(90, 570, 0)">DSC: ${dscDegree}° ${dscSignName} (${String.format("%.2f", dsc)}°)</text>""")

    // MC (10th house cusp) - top, horizontal
    val mc = chartData.houses[9].cusp
    val mcSign = (mc / 30).toInt()
    val mcDegree = (mc % 30).toInt()
    val mcSignName = if (mcSign < 12) signNames[mcSign] else "?"
    svg.append("""<text x="0" y="-570" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold">MC: ${mcDegree}° ${mcSignName} (${String.format("%.2f", mc)}°)</text>""")

    // IC (4th house cusp) - bottom, horizontal
    val ic = chartData.houses[3].cusp
    val icSign = (ic / 30).toInt()
    val icDegree = (ic % 30).toInt()
    val icSignName = if (icSign < 12) signNames[icSign] else "?"
    svg.append("""<text x="0" y="570" text-anchor="middle" font-size="14" fill="#dc2626" font-weight="bold">IC: ${icDegree}° ${icSignName} (${String.format("%.2f", ic)}°)</text>""")

    // Degree markers (positioned relative to Ascendant)
    svg.append(generateDegreeMarkers(ascendant))

    // Zodiac wedges with custom SVG symbols
    svg.append(generateZodiacWedges(ascendant))

    // House cusp lines and wedges
    svg.append(generateHouseWedges(ascendant, chartData))

    // Planet info stack (degrees, signs, minutes, retrograde)
    svg.append(generatePlanetInfoStack(ascendant, chartData))

    // Planet markers with dashed circles
    svg.append(generatePlanetMarkers(ascendant, chartData))

    // Aspect lines
    svg.append(generateAspectLines(ascendant, chartData))

    svg.append("</svg>")
    return svg.toString()
}

/**
 * Generate degree markers (decorative tick marks) - positioned relative to Ascendant
 */
private fun generateDegreeMarkers(ascendant: Double): String {
    val svg = StringBuilder()
    svg.append("""<g class="degree-markers">""")

    val outerR = 525.0

    for (i in 0 until 36) {
        // Ecliptic longitude for this degree marker (every 10°)
        val eclipticLongitude = (i * 10.0) % 360
        val signIndex = (eclipticLongitude / 30).toInt() % 12

        val baseColor = ZODIAC_COLORS[signIndex]
        val darkerColor = darkenColor(baseColor, 0.3)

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
private fun generateZodiacWedges(ascendant: Double): String {
    val svg = StringBuilder()
    svg.append("""<g class="zodiac-ring">""")

    val innerRadius = 420.0
    val outerRadius = 525.0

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

        svg.append("""<path d="$pathData" fill="$color" opacity="0.6" stroke="#19181a" stroke-width="2"/>""")

        // Add custom zodiac symbol
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getChartCoordinates(signStartLongitude + 15, ascendant, textRadius)

        svg.append(renderZodiacSymbol(index, textPos.first, textPos.second))
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Generate house wedges and cusp lines
 */
private fun generateHouseWedges(ascendant: Double, chartData: NatalChartData): String {
    val svg = StringBuilder()
    svg.append("""<g class="house-cusp-lines">""")

    val innerRadius = 150.0
    val outerRadius = 200.0
    val lineInnerR = 200.0
    val lineOuterR = 420.0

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

        svg.append("""<path d="$pathData" fill="$color" opacity="0.5" stroke="#19181a" stroke-width="2"/>""")

        val midAngle = (currentHouseCusp + endAngle) / 2
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getChartCoordinates(midAngle, ascendant, textRadius)

        svg.append("""
            <text x="${textPos.first}" y="${textPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="24" fill="#374151" font-weight="400" font-family="Arial">
                ${house.number}
            </text>
        """.trimIndent())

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

/**
 * Generate planet info stack (degrees, zodiac symbols, minutes, retrograde indicators)
 */
private fun generatePlanetInfoStack(ascendant: Double, chartData: NatalChartData): String {
    val svg = StringBuilder()
    svg.append("""<g class="planet-info-stack">""")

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
                  font-size="14" fill="#374151" font-weight="600" font-family="Arial">
                ${degreeInSign}°
            </text>
        """.trimIndent())

        // Zodiac sign symbol (small version)
        val symbolScale = 0.8
        svg.append("""
            <g transform="translate(${signPos.first}, ${signPos.second})">
                ${renderZodiacSymbol(signIndex, 0.0, 0.0, symbolScale)}
            </g>
        """.trimIndent())

        // Minutes text
        svg.append("""
            <text x="${minutesPos.first}" y="${minutesPos.second}" text-anchor="middle" dominant-baseline="middle"
                  font-size="12" fill="#64748b" font-family="Arial">
                ${minuteInSign}'
            </text>
        """.trimIndent())

        // Retrograde indicator
        if (planet.retrograde) {
            svg.append("""
                <text x="${retrogradePos.first}" y="${retrogradePos.second}" text-anchor="middle" dominant-baseline="middle"
                      font-size="14" fill="#dc2626" font-weight="bold" font-family="Arial">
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
private fun generatePlanetMarkers(ascendant: Double, chartData: NatalChartData): String {
    val svg = StringBuilder()
    svg.append("""<g class="planets-ring">""")

    val planetSymbols = mapOf(
        "sun" to "☉", "moon" to "☽", "mercury" to "☿",
        "venus" to "♀", "mars" to "♂", "jupiter" to "♃",
        "saturn" to "♄", "uranus" to "♅", "neptune" to "♆",
        "pluto" to "♇", "lilith" to "⚸", "chiron" to "⚷",
        "northNode" to "☊", "southNode" to "☋", "partOfFortune" to "⊕",
        "vertex" to "Vx"
    )

    val planetColors = mapOf(
        "sun" to "#FFD700", "moon" to "#C0C0C0", "mercury" to "#FFA500",
        "venus" to "#FF69B4", "mars" to "#FF4500", "jupiter" to "#9932CC",
        "saturn" to "#8B4513", "uranus" to "#4169E1", "neptune" to "#00CED1",
        "pluto" to "#8B0000", "lilith" to "#800080", "chiron" to "#228B22",
        "northNode" to "#4682B4", "southNode" to "#708090", "partOfFortune" to "#DAA520",
        "vertex" to "#DC143C"
    )

    val planetRadius = 380.0
    val circleRadius = 20.0

    // Use ORIGINAL planet positions for visual placement (not adjusted)
    chartData.planets.forEach { planet ->
        val pos = getChartCoordinates(planet.longitude, ascendant, planetRadius)

        val color = planetColors[planet.name] ?: "#333333"
        val symbol = planetSymbols[planet.name] ?: planet.name.first().toString().uppercase()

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
                      font-size="10" fill="#FF0000" font-weight="bold">R</text>
            """.trimIndent())
        }

        svg.append("</g>")
    }

    svg.append("</g>")
    return svg.toString()
}

/**
 * Get stroke dash array for different aspect types (matching React)
 */
private fun getStrokeDashArray(aspectType: String): String {
    return when (aspectType) {
        "conjunction", "opposition" -> "none"
        "trine", "sextile" -> "4,2"
        "square" -> "8,4"
        else -> "2,2" // minor aspects
    }
}

/**
 * Generate aspect lines INSIDE the inner circle at r=150 (hiding celestial point aspects)
 */
private fun generateAspectLines(ascendant: Double, chartData: NatalChartData): String {
    val svg = StringBuilder()
    svg.append("""<g class="aspect-lines">""")

    // Main planets only (exclude celestial points)
    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")

    // Filter aspects to only include main planet-to-planet aspects (hide celestial point aspects)
    val filteredAspects = chartData.aspects.filter { aspect ->
        mainPlanets.contains(aspect.planet1) && mainPlanets.contains(aspect.planet2)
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

            // Small circle at midpoint of aspect line
            val midX = (pos1.first + pos2.first) / 2
            val midY = (pos1.second + pos2.second) / 2
            svg.append("""<circle cx="$midX" cy="$midY" r="4" fill="${aspect.color}" opacity="0.7"/>""")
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
