package com.julesmeister.orbitandchill.util

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.os.Looper
import androidx.core.content.ContextCompat
import com.google.android.gms.location.*
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

/**
 * Helper class for getting the user's current location
 * Uses Google Play Services FusedLocationProviderClient
 */
object LocationHelper {

    /**
     * Check if location permissions are granted
     */
    fun hasLocationPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    /**
     * Get current location as a suspend function
     * Returns Pair<latitude, longitude> or null if unavailable
     */
    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(context: Context): Pair<Double, Double>? {
        if (!hasLocationPermission(context)) {
            return null
        }

        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

        return suspendCoroutine { continuation ->
            try {
                // Try to get last known location first (fastest)
                fusedLocationClient.lastLocation
                    .addOnSuccessListener { location: Location? ->
                        if (location != null) {
                            continuation.resume(location.latitude to location.longitude)
                        } else {
                            // If no last location, request a fresh one
                            requestFreshLocation(fusedLocationClient, continuation)
                        }
                    }
                    .addOnFailureListener { exception ->
                        continuation.resumeWithException(exception)
                    }
            } catch (e: Exception) {
                continuation.resumeWithException(e)
            }
        }
    }

    /**
     * Request a fresh location update when last location is unavailable
     */
    @SuppressLint("MissingPermission")
    private fun requestFreshLocation(
        fusedLocationClient: FusedLocationProviderClient,
        continuation: kotlin.coroutines.Continuation<Pair<Double, Double>?>
    ) {
        val locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_BALANCED_POWER_ACCURACY,
            10000L // 10 second timeout
        ).build()

        val locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val location = result.lastLocation
                if (location != null) {
                    continuation.resume(location.latitude to location.longitude)
                } else {
                    continuation.resume(null)
                }
                fusedLocationClient.removeLocationUpdates(this)
            }
        }

        try {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
            )

            // Timeout after 10 seconds
            android.os.Handler(Looper.getMainLooper()).postDelayed({
                fusedLocationClient.removeLocationUpdates(locationCallback)
                try {
                    continuation.resume(null)
                } catch (_: IllegalStateException) {
                    // Continuation already resumed, ignore
                }
            }, 10000)
        } catch (e: Exception) {
            continuation.resumeWithException(e)
        }
    }

    /**
     * Get current location with callback (for non-suspend usage)
     */
    @SuppressLint("MissingPermission")
    fun getCurrentLocationCallback(
        context: Context,
        onSuccess: (Double, Double) -> Unit,
        onError: (Exception) -> Unit = {}
    ) {
        if (!hasLocationPermission(context)) {
            onError(SecurityException("Location permission not granted"))
            return
        }

        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location? ->
                if (location != null) {
                    onSuccess(location.latitude, location.longitude)
                } else {
                    onError(Exception("Location unavailable"))
                }
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }
}
