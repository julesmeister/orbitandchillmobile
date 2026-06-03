package com.julesmeister.orbitandchill

import android.app.Application
import com.julesmeister.orbitandchill.auth.GoogleSignInHelper
import com.julesmeister.orbitandchill.data.AppConfig
import com.julesmeister.orbitandchill.service.monetization.AdManager
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer

class OrbitAndChillApplication : Application() {

    lateinit var googleSignInHelper: GoogleSignInHelper
        private set

    override fun onCreate() {
        super.onCreate()
        initializeMapLibre()
        initializeGoogleSignIn()
        AdManager.initialize(this, isTestMode = true)
    }

    private fun initializeMapLibre() {
        try {
            MapLibre.getInstance(this, null, WellKnownTileServer.MapLibre)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun initializeGoogleSignIn() {
        googleSignInHelper = GoogleSignInHelper(this, AppConfig.GOOGLE_WEB_CLIENT_ID)
        googleSignInHelper.initialize()
    }
}
