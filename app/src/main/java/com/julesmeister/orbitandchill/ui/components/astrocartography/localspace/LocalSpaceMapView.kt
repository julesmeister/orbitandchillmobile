package com.julesmeister.orbitandchill.ui.components.astrocartography.localspace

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
 * Safely call MapView lifecycle methods with try-catch to prevent crashes
 */
private fun safeMapLifecycle(mapView: MapView, block: () -> Unit) {
    try { block() } catch (_: Exception) { }
}

/**
 * Helper to get hex color for planets — matches PlanetColors source of truth
 */
private fun getHexColor(planet: String): String {
    return when (planet) {
        "Sun" -> "#FFA500"
        "Moon" -> "#C0C0C0"
        "Mercury" -> "#8B8B83"
        "Venus" -> "#E39FF6"
        "Mars" -> "#FF4444"
        "Jupiter" -> "#8B6914"
        "Saturn" -> "#2F4F4F"
        "Uranus" -> "#40E0D0"
        "Neptune" -> "#4682B4"
        "Pluto" -> "#800080"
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
                                .target(LatLng(centerLat, centerLng))
                                .zoom(12.0)
                                .bearing(0.0)
                                .tilt(0.0)
                                .build()

                            map.uiSettings.apply {
                                isCompassEnabled = true
                                isRotateGesturesEnabled = true
                                isTiltGesturesEnabled = false
                                isZoomGesturesEnabled = true
                                isScrollGesturesEnabled = true
                                isDoubleTapGesturesEnabled = true
                                isQuickZoomGesturesEnabled = true
                            }

                            map.addOnMapClickListener { latLng ->
                                onMapTap(latLng.latitude, latLng.longitude)
                                true
                            }

                            addCenterMarker(style, centerLat, centerLng)
                            updateLocalSpaceLines(
                                style,
                                centerLat,
                                centerLng,
                                localSpaceData,
                                selectedPlanets
                            )

                            onMapReady(mapView)
                        }
                    } catch (_: Exception) { }
                }
            } catch (_: Exception) { }

            mapView
        },
        update = { mapView ->
            try {
                mapView.getMapAsync { map ->
                    try {
                        map.getStyle { style ->
                            updateLocalSpaceLines(
                                style,
                                centerLat,
                                centerLng,
                                localSpaceData,
                                selectedPlanets
                            )
                        }
                    } catch (_: Exception) { }
                }
            } catch (_: Exception) { }
        },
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

/**
 * Add a center point marker to the map
 */
private fun addCenterMarker(style: Style, lat: Double, lng: Double) {
    val sourceId = "local_space_center"

    style.getLayer("${sourceId}_layer")?.let { style.removeLayer(it) }
    style.getSource(sourceId)?.let { style.removeSource(it) }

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
 */
private fun updateLocalSpaceLines(
    style: Style,
    centerLat: Double,
    centerLng: Double,
    localSpaceData: LocalSpaceResult,
    selectedPlanets: Set<String>
) {
    try {
        val sourcesToRemove = style.sources
            .filter { it.id.startsWith("local_line_") }
            .map { it.id }

        sourcesToRemove.forEach { sourceId ->
            try {
                style.getLayer("${sourceId}_layer")?.let { style.removeLayer(it) }
                style.getSource(sourceId)?.let { style.removeSource(it) }
            } catch (_: Exception) { }
        }

        val lineDistanceKm = 10000.0 // Extend lines far enough to cover any zoom level
        val lines = localSpaceData.lines.filter { it.planet in selectedPlanets }
        lines.forEach { line ->
            try {
                val color = getHexColor(line.planet)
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
            } catch (_: Exception) { }
        }
    } catch (_: Exception) { }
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
    if (!azimuthDegrees.isFinite() || !startLat.isFinite() || !startLng.isFinite()) {
        return Pair(startLat, startLng)
    }

    val earthRadiusKm = 6371.0
    val startLatRad = Math.toRadians(startLat)
    val startLngRad = Math.toRadians(startLng)
    val azimuthRad = Math.toRadians(azimuthDegrees)
    val angularDistance = distanceKm / earthRadiusKm

    val endLatRad = asin(
        (sin(startLatRad) * cos(angularDistance) +
        cos(startLatRad) * sin(angularDistance) * cos(azimuthRad)).coerceIn(-1.0, 1.0)
    )

    val endLngRad = startLngRad + atan2(
        sin(azimuthRad) * sin(angularDistance) * cos(startLatRad),
        cos(angularDistance) - sin(startLatRad) * sin(endLatRad)
    )

    val endLat = Math.toDegrees(endLatRad)
    val endLng = Math.toDegrees(endLngRad)

    val safeEndLat = if (endLat.isFinite()) endLat.coerceIn(-90.0, 90.0) else startLat
    val safeEndLng = if (endLng.isFinite()) endLng.coerceIn(-180.0, 180.0) else startLng

    return Pair(safeEndLat, safeEndLng)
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
        if (style.getSource(sourceId) != null) return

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
    } catch (_: Exception) { }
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
