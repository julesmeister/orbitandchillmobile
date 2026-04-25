package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import com.julesmeister.orbitandchill.data.*
import org.maplibre.android.maps.Style

/**
 * Update planetary lines on the 3D globe
 */
internal fun updatePlanetaryLines(
    style: Style,
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    showParans: Boolean
) {
    // Clear existing lines
    val sourcesToRemove = style.sources
        .filter { it.id.startsWith("planet_line_") || it.id.startsWith("paran_") }
        .map { it.id }
    
    sourcesToRemove.forEach { sourceId ->
        removePlanetaryLine(style, sourceId)
    }
    
    // Add all planetary lines (MC/IC = meridians, AC/DC = horizon curves)
    astroData.planets.filter { it.planet in selectedPlanets }.forEach { planet ->
        val color = PlanetColors.getHexColor(planet.planet)
        
        // MC Line - Career/Public (meridian line at MC longitude)
        if (AstroLineType.MC in selectedLineTypes && planet.mcLine != null) {
            val mcPoints = planet.mcLine.coordinates.map { it.lat to it.lng }
            addPlanetaryLineSafe(
                style = style,
                sourceId = "planet_line_${planet.planet}_mc",
                lineCoordinates = mcPoints,
                color = color,
                width = 3f
            )
        }
        
        // IC Line - Home/Private (meridian line at IC longitude, opposite MC)
        if (AstroLineType.IC in selectedLineTypes && planet.icLine != null) {
            val icPoints = planet.icLine.coordinates.map { it.lat to it.lng }
            addPlanetaryLineSafe(
                style = style,
                sourceId = "planet_line_${planet.planet}_ic",
                lineCoordinates = icPoints,
                color = color,
                width = 2f
            )
        }
        
        // AC Line - Self/Identity (curved horizon line where planet rises)
        if (AstroLineType.AC in selectedLineTypes && planet.acLine != null) {
            val acPoints = planet.acLine.coordinates.map { it.lat to it.lng }
            addPlanetaryLineSafe(
                style = style,
                sourceId = "planet_line_${planet.planet}_ac",
                lineCoordinates = acPoints,
                color = color,
                width = 2.5f
            )
        }
        
        // DC Line - Relationships (curved horizon line where planet sets)
        if (AstroLineType.DC in selectedLineTypes && planet.dcLine != null) {
            val dcPoints = planet.dcLine.coordinates.map { it.lat to it.lng }
            addPlanetaryLineSafe(
                style = style,
                sourceId = "planet_line_${planet.planet}_dc",
                lineCoordinates = dcPoints,
                color = color,
                width = 2.5f
            )
        }
    }
    
    // Add parans as faint horizontal lines at intersection latitudes
    if (showParans) {
        val majorParans = astroData.parans.filter {
            it.strength == ParanStrength.MAJOR &&
            it.planet1 in selectedPlanets &&
            it.planet2 in selectedPlanets
        }.take(15)

        majorParans.forEachIndexed { index, paran ->
            addParanMarker(style, paran, index)
        }
    }
}

/**
 * Split a line at the antimeridian (180°/-180° boundary) for proper MapLibre rendering.
 * Lines crossing the antimeridian must be split into two segments to render correctly.
 */
private fun splitLineAtAntimeridian(coordinates: List<Pair<Double, Double>>): List<List<Pair<Double, Double>>> {
    if (coordinates.isEmpty()) return emptyList()

    val segments = mutableListOf<MutableList<Pair<Double, Double>>>()
    var currentSegment = mutableListOf<Pair<Double, Double>>()
    var prevPoint: Pair<Double, Double>? = null

    coordinates.forEach { point ->
        if (prevPoint != null) {
            val deltaLng = kotlin.math.abs(point.second - prevPoint.second)

            // If longitude jump is > 180°, we've crossed the antimeridian
            if (deltaLng > 180.0) {
                // Calculate interpolation factor to find exact crossing point
                val prevLng = prevPoint.second
                val currLng = point.second

                // Calculate the interpolation to the antimeridian
                val t = if (prevLng > 0) {
                    // Going from positive to negative (crossing 180°)
                    (180.0 - prevLng) / ((180.0 - prevLng) + (currLng + 180.0))
                } else {
                    // Going from negative to positive (crossing -180°)
                    (-180.0 - prevLng) / ((-180.0 - prevLng) + (currLng - 180.0))
                }

                val crossLat = prevPoint.first + t * (point.first - prevPoint.first)
                val crossLng = if (prevLng > 0) 180.0 else -180.0

                // Add crossing point to current segment
                currentSegment.add(crossLat to crossLng)
                segments.add(currentSegment)

                // Start new segment from opposite side of antimeridian
                currentSegment = mutableListOf()
                currentSegment.add(crossLat to -crossLng)
            }
        }
        currentSegment.add(point)
        prevPoint = point
    }

    segments.add(currentSegment)
    return segments.filter { it.isNotEmpty() }
}

/**
 * Add a line to the map, automatically handling antimeridian crossings
 */
private fun addPlanetaryLineSafe(
    style: Style,
    sourceId: String,
    lineCoordinates: List<Pair<Double, Double>>,
    color: String,
    width: Float = 2f
) {
    // Check if line crosses antimeridian
    var crossesAntimeridian = false
    for (i in 1 until lineCoordinates.size) {
        val deltaLng = kotlin.math.abs(lineCoordinates[i].second - lineCoordinates[i-1].second)
        if (deltaLng > 180.0) {
            crossesAntimeridian = true
            break
        }
    }

    if (crossesAntimeridian) {
        // Split and add as multiple segments
        val segments = splitLineAtAntimeridian(lineCoordinates)
        segments.forEachIndexed { index, segment ->
            addPlanetaryLine(
                style = style,
                sourceId = "${sourceId}_seg${index}",
                lineCoordinates = segment,
                color = color,
                width = width
            )
        }
    } else {
        // Normal line - add directly
        addPlanetaryLine(
            style = style,
            sourceId = sourceId,
            lineCoordinates = lineCoordinates,
            color = color,
            width = width
        )
    }
}

/**
 * Generate points for a meridian line (MC/IC)
 * Creates a great circle line from North to South pole at given longitude
 * Uses dense sampling for continuous appearance
 */
private fun generateMeridianPoints(longitude: Double): List<Pair<Double, Double>> {
    val points = mutableListOf<Pair<Double, Double>>()
    // Dense sampling from North pole to South pole (2 degree steps for smooth lines)
    for (lat in 90 downTo -90 step 2) {
        points.add(lat.toDouble() to longitude)
    }
    // Ensure we have the south pole point
    points.add(-90.0 to longitude)
    return points
}

/**
 * Add a paran marker as a faint horizontal line at the intersection latitude
 * Shows where two selected planets' lines cross as a line spanning the globe
 */
private fun addParanMarker(style: Style, paran: Paran, index: Int) {
    // Create a faint horizontal line at paran latitude spanning the entire globe
    val paranLat = paran.latitude
    val linePoints = mutableListOf<Pair<Double, Double>>()

    // Draw horizontal line from -180 to +180 longitude at paran latitude
    // Use small steps to ensure smooth line across the map
    for (lng in -180..180 step 2) {
        linePoints.add(paranLat to lng.toDouble())
    }

    addPlanetaryLineSafe(
        style = style,
        sourceId = "paran_${index}_${paran.planet1}_${paran.planet2}",
        lineCoordinates = linePoints,
        color = "#FFD700", // Gold color for parans
        width = 1f // Thin line for faint appearance
    )
}

/**
 * Helper to get hex color from PlanetColors - matches filter chip colors exactly
 */
internal fun PlanetColors.getHexColor(planet: String): String {
    return when (planet) {
        "Sun" -> "#FDD835"     // Yellow (matches filter)
        "Moon" -> "#E0E0E0"    // Light gray (matches filter)
        "Mercury" -> "#4FC3F7" // Light blue (matches filter)
        "Venus" -> "#FF80AB"   // Pink (matches filter)
        "Mars" -> "#EF5350"    // Coral red (matches filter)
        "Jupiter" -> "#BA68C8" // Light purple (matches filter)
        "Saturn" -> "#90A4AE"  // Blue-gray (matches filter)
        "Uranus" -> "#4DD0E1"  // Cyan (matches filter)
        "Neptune" -> "#7E57C2" // Deep purple (matches filter)
        "Pluto" -> "#AB47BC"   // Purple (matches filter)
        else -> "#FFFFFF"      // White
    }
}
