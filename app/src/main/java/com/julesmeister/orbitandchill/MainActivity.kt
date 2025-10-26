package com.julesmeister.orbitandchill

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.screens.ChartScreen
import com.julesmeister.orbitandchill.ui.screens.ElectionalScreen
import com.julesmeister.orbitandchill.ui.screens.LoginDialog
import com.julesmeister.orbitandchill.ui.screens.MoonScreen
import com.julesmeister.orbitandchill.ui.screens.PersonsScreen
import com.julesmeister.orbitandchill.ui.screens.PlanetaryHoursScreen
import com.julesmeister.orbitandchill.ui.screens.SynastryScreen
import com.julesmeister.orbitandchill.ui.theme.OrbitAndChillTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OrbitAndChillTheme(
                darkTheme = false  // Force light mode throughout the app
            ) {
                OrbitAndChillApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun OrbitAndChillApp() {
    var isAuthenticated by rememberSaveable { mutableStateOf(false) }
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.CHART) }
    var selectedPersonId by rememberSaveable { mutableStateOf<String?>(null) }
    var showPlanetaryHours by rememberSaveable { mutableStateOf(false) }

    // Wrap entire app in login dialog overlay
    LoginDialog(
        onAuthenticated = { isAuthenticated = true },
        content = {
            // Stable callbacks to prevent recreation on every recomposition
            val onNavigateToPersons = androidx.compose.runtime.remember {
                { currentDestination = AppDestinations.PERSONS }
            }
            val onPersonClick = androidx.compose.runtime.remember {
                { person: com.julesmeister.orbitandchill.data.Person ->
                    selectedPersonId = person.id
                    currentDestination = AppDestinations.CHART
                }
            }

            if (showPlanetaryHours) {
                // Show Planetary Hours screen as overlay
                PlanetaryHoursScreen(
                    onNavigateBack = { showPlanetaryHours = false }
                )
            } else {
                NavigationSuiteScaffold(
                    layoutType = NavigationSuiteType.NavigationBar,
                    navigationSuiteItems = {
                        AppDestinations.entries.forEach {
                            item(
                                icon = {
                                    Icon(
                                        it.icon,
                                        contentDescription = it.label
                                    )
                                },
                                label = { Text(it.label) },
                                selected = it == currentDestination,
                                onClick = {
                                    val clickTime = System.currentTimeMillis()
                                    android.util.Log.d("PERF_NAV", "🔘 Navigation clicked: ${it.label} at $clickTime")
                                    currentDestination = it
                                }
                            )
                        }
                    }
                ) {
                    android.util.Log.d("PERF_NAV", "📱 NavigationSuiteScaffold content composing for: ${currentDestination.label}")
                    // CRITICAL FIX: Use keys to prevent unnecessary recomposition
                    // Each screen is now stable and won't recompose when other screens update
                    androidx.compose.runtime.key(currentDestination) {
                        val screenStartTime = System.currentTimeMillis()
                        android.util.Log.d("PERF_NAV", "🚀 Screen switching to: ${currentDestination.label}")
                        when (currentDestination) {
                            AppDestinations.CHART -> {
                                android.util.Log.d("PERF_NAV", "📊 Creating ChartScreen")
                                ChartScreen(
                                    onNavigateToPersons = onNavigateToPersons,
                                    preselectedPersonId = selectedPersonId
                                )
                            }
                            AppDestinations.PERSONS -> {
                                android.util.Log.d("PERF_NAV", "👥 Creating PersonsScreen")
                                PersonsScreen(
                                    onPersonClick = onPersonClick
                                )
                            }
                            AppDestinations.MOON -> {
                                android.util.Log.d("PERF_NAV", "🌙 Creating MoonScreen")
                                MoonScreen()
                            }
                            AppDestinations.SYNASTRY -> {
                                android.util.Log.d("PERF_NAV", "💕 Creating SynastryScreen")
                                SynastryScreen()
                            }
                            AppDestinations.TIME -> {
                                android.util.Log.d("PERF_NAV", "⏰ Creating ElectionalScreen")
                                ElectionalScreen(
                                    onNavigateToPlanetaryHours = { showPlanetaryHours = true }
                                )
                            }
                        }
                    }
                }
            }
        }
    )
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    CHART("Chart", Icons.Default.Home),
    PERSONS("Persons", Icons.Default.Person),
    MOON("Moon", Icons.Default.DarkMode),
    SYNASTRY("Synastry", Icons.Default.Favorite),
    TIME("Time", Icons.Default.AccessTime),
}

@Composable
fun PlaceholderScreen(name: String) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "$name Screen - Coming Soon!")
        }
    }
}