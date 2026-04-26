package com.julesmeister.orbitandchill

import android.app.Application
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer

/**
 * Application class for OrbitAndChill
 * Initializes MapLibre SDK globally before any Activity or MapView is created
 */
class OrbitAndChillApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize MapLibre SDK
        // This MUST happen before any MapView is created
        initializeMapLibre()
    }
    
    private fun initializeMapLibre() {
        try {
            MapLibre.getInstance(
                this,
                null, // No API key needed for free tiles
                WellKnownTileServer.MapLibre
            )
        } catch (e: Exception) {
            // If initialization fails, log but don't crash
            // MapLibre might already be initialized in some edge cases
            e.printStackTrace()
        }
    }
}
