package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import android.content.Context
import android.view.ViewGroup
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource
import com.google.gson.JsonObject
import com.google.gson.JsonArray

/**
 * 3D Globe using MapLibre - inspired by three-globe visualization
 * Shows astrocartography planetary lines on an interactive 3D globe
 */
@Composable
fun Globe3DView(
    modifier: Modifier = Modifier,
    onMapTap: (Double, Double) -> Unit = { _, _ -> },
    onMapReady: (MapView) -> Unit = {}
) {
    val context = LocalContext.current
    
    // Initialize MapLibre once
    DisposableEffect(Unit) {
        try {
            MapLibre.getInstance(context.applicationContext)
        } catch (e: Exception) {
            // Already initialized or error
        }
        onDispose { }
    }
    
    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = { ctx ->
            // Create MapView programmatically
            val mapView = MapView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
            
            mapView.getMapAsync { map ->
                // Use default style
                map.setStyle(Style.getPredefinedStyle("MapLibre")) { style ->
                    // Configure for globe-like view
                    map.cameraPosition = CameraPosition.Builder()
                        .target(LatLng(20.0, 0.0))
                        .zoom(1.0) // Low zoom for globe effect
                        .tilt(0.0)
                        .build()
                    
                    // Enable rotation and gestures
                    map.uiSettings.isCompassEnabled = true
                    map.uiSettings.isRotateGesturesEnabled = true
                    map.uiSettings.isTiltGesturesEnabled = true
                    map.uiSettings.isZoomGesturesEnabled = true
                    map.uiSettings.isScrollGesturesEnabled = true
                    
                    onMapReady(mapView)
                }
            }
            
            mapView
        },
        update = { mapView ->
            // Updates when recomposed
        },
        onReset = { mapView ->
            // Cleanup when removed from composition
            mapView.onPause()
            mapView.onStop()
            mapView.onDestroy()
        },
        onRelease = { mapView ->
            // Final cleanup
            mapView.onDestroy()
        }
    )
}

/**
 * Extension function to add planetary lines to MapLibre map
 */
fun addPlanetaryLine(
    style: Style,
    sourceId: String,
    lineCoordinates: List<Pair<Double, Double>>,
    color: String,
    width: Float = 2f
) {
    // Create GeoJSON for the line
    val geoJson = JsonObject().apply {
        addProperty("type", "Feature")
        
        val geometry = JsonObject().apply {
            addProperty("type", "LineString")
            val coordinates = JsonArray()
            lineCoordinates.forEach { (lat, lng) ->
                val point = JsonArray().apply {
                    add(lng)
                    add(lat)
                }
                coordinates.add(point)
            }
            add("coordinates", coordinates)
        }
        add("geometry", geometry)
        
        val properties = JsonObject()
        add("properties", properties)
    }
    
    // Add source
    val source = GeoJsonSource(sourceId, geoJson.toString())
    style.addSource(source)
    
    // Add line layer with glowing effect
    val lineLayer = LineLayer("${sourceId}_layer", sourceId).apply {
        setProperties(
            PropertyFactory.lineColor(color),
            PropertyFactory.lineWidth(width),
            PropertyFactory.lineOpacity(0.8f),
            PropertyFactory.lineBlur(0.5f) // Slight glow effect
        )
    }
    style.addLayer(lineLayer)
}

/**
 * Remove planetary lines from map
 */
fun removePlanetaryLine(style: Style, sourceId: String) {
    style.removeLayer("${sourceId}_layer")
    style.removeSource(sourceId)
}
