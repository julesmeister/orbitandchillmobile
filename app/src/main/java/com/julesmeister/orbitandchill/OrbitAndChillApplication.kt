package com.julesmeister.orbitandchill

import android.app.Application
import com.julesmeister.orbitandchill.service.monetization.AdManager
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer

class OrbitAndChillApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initializeMapLibre()
        AdManager.initialize(this, isTestMode = true)
    }

    private fun initializeMapLibre() {
        try {
            MapLibre.getInstance(this, null, WellKnownTileServer.MapLibre)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
