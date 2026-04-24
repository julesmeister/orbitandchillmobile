package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import kotlinx.coroutines.launch
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style

/**
 * 3D Globe Map Card for Astrocartography
 * Inspired by three-globe: interactive 3D sphere with glowing planetary lines
 */
@Composable
fun Globe3DMapCard(
    astroData: AstrocartographyResultExtended,
    selectedPlanets: Set<String>,
    selectedLineTypes: Set<AstroLineType>,
    onMapTap: (Double, Double) -> Unit,
    modifier: Modifier = Modifier,
    showParans: Boolean = true,
    fullScreen: Boolean = false,
    onMapReadyForLocation: ((Double, Double) -> Unit) -> Unit = {}
) {
    var mapView by remember { mutableStateOf<MapView?>(null) }
    var mapInstance by remember { mutableStateOf<org.maplibre.android.maps.MapLibreMap?>(null) }
    var style by remember { mutableStateOf<Style?>(null) }

    // Track which lines are currently displayed
    val displayedLines = remember { mutableStateMapOf<String, Boolean>() }
    val coroutineScope = rememberCoroutineScope()
    
    // Create a nested scroll connection that prevents parent scrolling when interacting with map
    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: androidx.compose.ui.geometry.Offset, source: NestedScrollSource): androidx.compose.ui.geometry.Offset {
                // Consume all scroll events to prevent parent from scrolling
                return available
            }
        }
    }

    // Rounded container without card elevation - full screen or compact mode
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(if (fullScreen) 500.dp else 350.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .nestedScroll(nestedScrollConnection)
            .pointerInput(Unit) {
                // Detect any touch to prevent parent scrolling
                detectTapGestures(
                    onPress = { _ ->
                        // Consume press events - this prevents parent scroll
                        awaitPointerEventScope {
                            // Wait for all pointer events to complete
                            while (true) {
                                val event = awaitPointerEvent()
                                if (event.changes.all { !it.pressed }) break
                            }
                        }
                    }
                )
            }
    ) {
        // Map takes full container
        Globe3DView(
            modifier = Modifier.fillMaxSize(),
                    onMapTap = { lat, lng ->
                        onMapTap(lat, lng)
                    },
                    onMapReady = { mv ->
                        mapView = mv
                        mv.getMapAsync { map ->
                            mapInstance = map
                            map.getStyle { s ->
                                style = s
                                // Initial line draw
                                updatePlanetaryLines(
                                    s,
                                    astroData,
                                    selectedPlanets,
                                    selectedLineTypes,
                                    showParans
                                )
                            }
                        }
                    }
        )
        
        // Overlay: Globe indicator
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
        ) {
            Text(
                text = "🌍",
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .background(
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
        
        // My Location FAB
        FloatingActionButton(
            onClick = {
                // Invoke the callback - parent handles permission and location fetching
                // then calls zoomToLocation callback to animate camera
                onMapReadyForLocation { lat, lng ->
                    mapInstance?.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            LatLng(lat, lng),
                            8.0 // Zoom level 8 = city view
                        ),
                        1000 // 1 second animation
                    )
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            Icon(
                imageVector = Icons.Default.MyLocation,
                contentDescription = "Go to my location"
            )
        }

        // Tap hint at bottom (moved left to accommodate FAB)
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 16.dp, end = 80.dp)
                .background(
                    MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                    RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = "Pinch to zoom • Drag to rotate • Tap to analyze",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    
    // Update lines when selections change
    LaunchedEffect(selectedPlanets, selectedLineTypes, showParans, style) {
        style?.let { s ->
            updatePlanetaryLines(s, astroData, selectedPlanets, selectedLineTypes, showParans)
        }
    }
}

/**
 * Update planetary lines on the 3D globe
 */
private fun updatePlanetaryLines(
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
    
    // Add parans as glowing dots
    if (showParans) {
        val majorParans = astroData.parans.filter { 
            it.strength == ParanStrength.MAJOR && 
            (it.planet1 in selectedPlanets || it.planet2 in selectedPlanets)
        }.take(10) // Limit to avoid clutter
        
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
 * Add a paran marker as a glowing point on the globe
 */
private fun addParanMarker(style: Style, paran: Paran, index: Int) {
    // Create a small circle around the paran location
    val radius = 2.0 // degrees
    val circlePoints = mutableListOf<Pair<Double, Double>>()
    
    val paranLat = paran.latitude
    val paranLng = paran.longitude ?: return // Skip if longitude is null
    
    for (angle in 0..360 step 30) {
        val rad = Math.toRadians(angle.toDouble())
        val lat = paranLat + radius * kotlin.math.cos(rad)
        val lng = paranLng + radius * kotlin.math.sin(rad) / kotlin.math.cos(
            Math.toRadians(paranLat)
        )
        circlePoints.add(lat to lng)
    }
    
    // Close the circle
    circlePoints.add(circlePoints.first())
    
    addPlanetaryLine(
        style = style,
        sourceId = "paran_${index}_${paran.planet1}_${paran.planet2}",
        lineCoordinates = circlePoints,
        color = "#FFD700", // Gold color for parans
        width = 2f
    )
}

/**
 * Helper to get hex color from PlanetColors - matches filter chip colors exactly
 */
private fun PlanetColors.getHexColor(planet: String): String {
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
