package com.julesmeister.orbitandchill

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.julesmeister.orbitandchill.ui.theme.OrbitAndChillTheme

class MainActivity : ComponentActivity() {

    private var pendingNavigation: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                Color.WHITE,
                Color.WHITE,
            )
        )

        pendingNavigation = intent.getStringExtra("navigate_to")

        setContent {
            OrbitAndChillTheme(darkTheme = false) {
                OrbitAndChillApp(
                    startDestination = pendingNavigation,
                    onNavigationHandled = { pendingNavigation = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        val navigateTo = intent.getStringExtra("navigate_to")
        if (navigateTo != null) {
            pendingNavigation = navigateTo
            setContent {
                OrbitAndChillTheme(darkTheme = false) {
                    OrbitAndChillApp(
                        startDestination = navigateTo,
                        onNavigationHandled = { pendingNavigation = null }
                    )
                }
            }
        }
    }
}
