package com.julesmeister.orbitandchill

import android.app.Application
import com.julesmeister.orbitandchill.auth.GoogleSignInHelper
import com.julesmeister.orbitandchill.data.AppConfig
import com.julesmeister.orbitandchill.data.turso.AppConfigRepositoryTurso
import com.julesmeister.orbitandchill.service.monetization.AdManager
import com.julesmeister.orbitandchill.service.monetization.SubscriptionManager
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer

class OrbitAndChillApplication : Application() {

    companion object {
        var appContext: android.content.Context? = null
    }

    lateinit var googleSignInHelper: GoogleSignInHelper
        private set

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
        initializeMapLibre()
        initializeGoogleSignIn()
        val adTestMode = UserPreferences.getAdTestMode(this)
        AdManager.initialize(this, isTestMode = adTestMode)
        applicationScope.launch {
            runCatching { SubscriptionManager(this@OrbitAndChillApplication).restorePurchases() }
        }
        applicationScope.launch {
            runCatching { AppConfigRepositoryTurso().syncAllToPreferences(this@OrbitAndChillApplication) }
        }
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
