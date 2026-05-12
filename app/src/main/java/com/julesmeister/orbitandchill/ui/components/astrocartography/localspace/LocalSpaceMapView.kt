package com.julesmeister.orbitandchill.ui.components.astrocartography.localspace

import android.content.Context
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.julesmeister.orbitandchill.data.*
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource
import com.google.gson.JsonObject
import com.google.gson.JsonArray
import kotlin.math.*

/**
 * Helper to get hex color for planets
 */
private fun getHexColor(planet: String): String {
    return when (planet) {
        "Sun" -> "#FDD835"
        "Moon" -> "#E0E0E0"
        "Mercury" -> "#4FC3F7"
        "Venus" -> "#FF80AB"
        "Mars" -> "#EF5350"
        "Jupiter" -> "#BA68C8"
        "Saturn" -> "#90A4AE"
        "Uranus" -> "#4DD0E1"
        "Neptune" -> "#7E57C2"
        "Pluto" -> "#AB47BC"
        else -> "#FFFFFF"
    }
}

/**
 * MapLibre-based Local Space Map View
 * Shows a local map centered on a point with planetary lines radiating outward
 */
@Composable
fun LocalSpaceMapView(
    modifier: Modifier = Modifier,
    centerLat: Double,
    centerLng: Double,
    localSpaceData: LocalSpaceResult,
    selectedPlanets: Set<String>,
    onMapTap: (Double, Double) -> Unit = { _, _ -> },
    onMapReady: (MapView) -> Unit = {}
) {
    val context = LocalContext.current
    
    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = { ctx ->
            // MapLibre is initialized in OrbitAndChillApplication.onCreate()
            val mapView = MapView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
            
            try {
                mapView.getMapAsync { map ->
                    map.setStyle("https://basemaps.cartocdn.com/gl/voyager-gl-style/style.json") { style ->
                        // Zoom to show a local area (city/region scale)
                        map.cameraPosition = CameraPosition.Builder()
                            .target(LatLng(centerLat, centerLng))
                            .zoom(12.0) // City-level zoom
                            .bearing(0.0)
                            .tilt(0.0)
                            .build()
                        
                        // Enable all gestures
                        map.uiSettings.apply {
                            isCompassEnabled = true
                            isRotateGesturesEnabled = true
                            isTiltGesturesEnabled = false // Keep 2D for Local Space
                            isZoomGesturesEnabled = true
                            isScrollGesturesEnabled = true
                            isDoubleTapGesturesEnabled = true
                            isQuickZoomGesturesEnabled = true
                        }
                        
                        // Add tap listener
                        map.addOnMapClickListener { latLng ->
                            onMapTap(latLng.latitude, latLng.longitude)
                            true
                        }
                        
                        // Add center point marker
                        addCenterMarker(style, centerLat, centerLng)
                        
                        // Add planetary lines
                        updateLocalSpaceLines(
                            style,
                            centerLat,
                            centerLng,
                            localSpaceData,
                            selectedPlanets
                        )
                        
                        onMapReady(mapView)
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("LocalSpaceMap", "Error initializing map: ${e.message}")
            }
            
            mapView
        },
        update = { mapView ->
            mapView.getMapAsync { map ->
                map.getStyle { style ->
                    // Update lines when selected planets change
                    updateLocalSpaceLines(
                        style,
                        centerLat,
                        centerLng,
                        localSpaceData,
                        selectedPlanets
                    )
                }
            }
        },
        onReset = { mapView ->
            mapView.onPause()
            mapView.onStop()
        },
        onRelease = { mapView ->
            mapView.onDestroy()
        }
    )
}

/**
 * Add a center point marker to the map
 */
private fun addCenterMarker(style: Style, lat: Double, lng: Double) {
    val sourceId = "local_space_center"
    
    // Remove existing if present
    style.getSource(sourceId)?.let { style.removeSource(it) }
    style.getLayer("${sourceId}_layer")?.let { style.removeLayer(it) }
    
    val pointGeoJson = JsonObject().apply {
        addProperty("type", "Feature")
        add("geometry", JsonObject().apply {
            addProperty("type", "Point")
            add("coordinates", JsonArray().apply {
                add(lng)
                add(lat)
            })
        })
        add("properties", JsonObject())
    }
    
    val source = GeoJsonSource(sourceId, pointGeoJson.toString())
    style.addSource(source)
    
    // Add a circle layer for the center point
    val circleLayer = org.maplibre.android.style.layers.CircleLayer(
        "${sourceId}_layer",
        sourceId
    ).withProperties(
        PropertyFactory.circleRadius(8f),
        PropertyFactory.circleColor("#333333"),
        PropertyFactory.circleStrokeWidth(2f),
        PropertyFactory.circleStrokeColor("#FFFFFF")
    )
    style.addLayer(circleLayer)
}

/**
 * Update planetary lines on the map
 * Draws straight lines radiating from the center point at azimuth angles
 */
private fun updateLocalSpaceLines(
    style: Style,
    centerLat: Double,
    centerLng: Double,
    localSpaceData: LocalSpaceResult,
    selectedPlanets: Set<String>
) {
    try {
        // Clear existing lines
        val sourcesToRemove = style.sources
            .filter { it.id.startsWith("local_line_") }
            .map { it.id }
        
        sourcesToRemove.forEach { sourceId ->
            try {
                style.getSource(sourceId)?.let { style.removeSource(it) }
                style.getLayer("${sourceId}_layer")?.let { style.removeLayer(it) }
            } catch (e: Exception) {
                // Ignore removal errors
            }
        }
        
        // Calculate line length based on zoom (about 20-50km visible at city zoom)
        val lineDistanceKm = 50.0
        
        // Add lines for selected planets
        val lines = localSpaceData.lines.filter { it.planet in selectedPlanets }
        lines.forEach { line ->
            try {
                val color = getHexColor(line.planet)
                
                // Calculate end point from center + azimuth + distance
                val endPoint = calculateEndPoint(centerLat, centerLng, line.azimuthDegrees, lineDistanceKm)
                
                addLocalSpaceLine(
                    style = style,
                    sourceId = "local_line_${line.planet}",
                    centerLat = centerLat,
                    centerLng = centerLng,
                    endLat = endPoint.first,
                    endLng = endPoint.second,
                    color = color,
                    width = 4f,
                    opacity = 0.95f
                )
            } catch (e: Exception) {
                // Skip individual line errors
            }
        }
    } catch (e: Exception) {
        // Log error but don't crash
        android.util.Log.e("LocalSpaceMap", "Error updating lines: ${e.message}")
    }
}

/**
 * Calculate the end point of a line given start point, azimuth, and distance
 */
private fun calculateEndPoint(
    startLat: Double,
    startLng: Double,
    azimuthDegrees: Double,
    distanceKm: Double
): Pair<Double, Double> {
    // Earth's radius in km
    val earthRadiusKm = 6371.0
    
    // Convert to radians
    val startLatRad = Math.toRadians(startLat)
    val startLngRad = Math.toRadians(startLng)
    val azimuthRad = Math.toRadians(azimuthDegrees)
    
    // Calculate angular distance
    val angularDistance = distanceKm / earthRadiusKm
    
    // Calculate end latitude
    val endLatRad = asin(
        sin(startLatRad) * cos(angularDistance) +
        cos(startLatRad) * sin(angularDistance) * cos(azimuthRad)
    )
    
    // Calculate end longitude
    val endLngRad = startLngRad + atan2(
        sin(azimuthRad) * sin(angularDistance) * cos(startLatRad),
        cos(angularDistance) - sin(startLatRad) * sin(endLatRad)
    )
    
    // Convert back to degrees
    val endLat = Math.toDegrees(endLatRad)
    val endLng = Math.toDegrees(endLngRad)
    
    return Pair(endLat, endLng)
}

/**
 * Add a line to the map
 */
private fun addLocalSpaceLine(
    style: Style,
    sourceId: String,
    centerLat: Double,
    centerLng: Double,
    endLat: Double,
    endLng: Double,
    color: String,
    width: Float = 2f,
    opacity: Float = 0.9f
) {
    try {
        // Create GeoJSON for the line
        val lineGeoJson = JsonObject().apply {
            addProperty("type", "Feature")
            add("geometry", JsonObject().apply {
                addProperty("type", "LineString")
                add("coordinates", JsonArray().apply {
                    add(JsonArray().apply {
                        add(centerLng)
                        add(centerLat)
                    })
                    add(JsonArray().apply {
                        add(endLng)
                        add(endLat)
                    })
                })
            })
            add("properties", JsonObject())
        }
        
        val source = GeoJsonSource(sourceId, lineGeoJson.toString())
        style.addSource(source)
        
        val lineLayer = LineLayer("${sourceId}_layer", sourceId).withProperties(
            PropertyFactory.lineColor(color),
            PropertyFactory.lineWidth(width),
            PropertyFactory.lineOpacity(opacity)
        )
        style.addLayer(lineLayer)
    } catch (e: Exception) {
        android.util.Log.e("LocalSpaceMap", "Error adding line $sourceId: ${e.message}")
    }
}

/**
 * Extension to animate camera to specific location
 */
fun MapLibreMap.animateToLocation(lat: Double, lng: Double, zoom: Double = 12.0, durationMs: Int = 1000) {
    animateCamera(
        CameraUpdateFactory.newLatLngZoom(LatLng(lat, lng), zoom),
        durationMs
    )
}
