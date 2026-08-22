package com.julesmeister.orbitandchill.ui.components.astrocartography.map

import android.view.ViewGroup
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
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
 * Safely call MapView lifecycle methods with try-catch to prevent crashes
 */
private fun safeMapLifecycle(mapView: MapView, block: () -> Unit) {
    try { block() } catch (_: Exception) { }
}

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
    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = { ctx ->
            val mapView = MapView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
            safeMapLifecycle(mapView) { mapView.onCreate(null) }
            safeMapLifecycle(mapView) { mapView.onStart() }
            safeMapLifecycle(mapView) { mapView.onResume() }

            try {
                mapView.getMapAsync { map ->
                    try {
                        map.setStyle("https://basemaps.cartocdn.com/gl/voyager-gl-style/style.json") { style ->
                            map.cameraPosition = CameraPosition.Builder()
                                .target(LatLng(20.0, 0.0))
                                .zoom(0.6)
                                .bearing(0.0)
                                .tilt(0.0)
                                .build()

                            map.uiSettings.isCompassEnabled = true
                            map.uiSettings.isRotateGesturesEnabled = true
                            map.uiSettings.isTiltGesturesEnabled = true
                            map.uiSettings.isZoomGesturesEnabled = true
                            map.uiSettings.isScrollGesturesEnabled = true
                            map.uiSettings.isDoubleTapGesturesEnabled = true
                            map.uiSettings.isQuickZoomGesturesEnabled = true
                            map.addOnMapClickListener { point ->
                                onMapTap(point.latitude, point.longitude)
                                true
                            }

                            onMapReady(mapView)
                        }
                    } catch (_: Exception) { }
                }
            } catch (_: Exception) { }

            mapView
        },
        update = { mapView -> },
        onReset = { mapView ->
            safeMapLifecycle(mapView) { mapView.onPause() }
            safeMapLifecycle(mapView) { mapView.onStop() }
        },
        onRelease = { mapView ->
            safeMapLifecycle(mapView) { mapView.onPause() }
            safeMapLifecycle(mapView) { mapView.onStop() }
            safeMapLifecycle(mapView) { mapView.onDestroy() }
        }
    )
}

fun addPlanetaryLine(
    style: Style,
    sourceId: String,
    lineCoordinates: List<Pair<Double, Double>>,
    color: String,
    width: Float = 2f
) {
    try {
        if (style.getSource(sourceId) != null) return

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

        val source = GeoJsonSource(sourceId, geoJson.toString())
        style.addSource(source)

        val lineLayer = LineLayer("${sourceId}_layer", sourceId).apply {
            setProperties(
                PropertyFactory.lineColor(color),
                PropertyFactory.lineWidth(width),
                PropertyFactory.lineOpacity(0.85f),
                PropertyFactory.lineBlur(0.3f)
            )
        }
        style.addLayer(lineLayer)
    } catch (_: Exception) { }
}

fun removePlanetaryLine(style: Style, sourceId: String) {
    try { style.removeLayer("${sourceId}_layer") } catch (_: Exception) { }
    try { style.removeSource(sourceId) } catch (_: Exception) { }
}
