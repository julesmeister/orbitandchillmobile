package com.julesmeister.orbitandchill

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import androidx.activity.compose.BackHandler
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
import com.julesmeister.orbitandchill.ui.screens.PlanetaryHoursScreen
import com.julesmeister.orbitandchill.ui.screens.PersonsScreen
import com.julesmeister.orbitandchill.ui.screens.settings.SettingsScreen
import com.julesmeister.orbitandchill.ui.screens.SynastryScreen
import com.julesmeister.orbitandchill.ui.screens.TimeScreen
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

        // Check if we need to navigate to a specific screen from widget
        pendingNavigation = intent.getStringExtra("navigate_to")

        setContent {
            OrbitAndChillTheme(
                darkTheme = false  // Force light mode throughout the app
            ) {
                OrbitAndChillApp(
                    startDestination = pendingNavigation,
                    onNavigationHandled = { pendingNavigation = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        // Handle widget click when app is already running
        val navigateTo = intent.getStringExtra("navigate_to")
        if (navigateTo != null) {
            pendingNavigation = navigateTo
            // Recreate the composition to pick up the new navigation
            setContent {
                OrbitAndChillTheme(
                    darkTheme = false
                ) {
                    OrbitAndChillApp(
                        startDestination = navigateTo,
                        onNavigationHandled = { pendingNavigation = null }
                    )
                }
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun OrbitAndChillApp(startDestination: String? = null, onNavigationHandled: () -> Unit = {}) {
    var isAuthenticated by rememberSaveable { mutableStateOf(false) }
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.CHART) }
    var selectedPersonId by rememberSaveable { mutableStateOf<String?>(null) }
    var showPlanetaryHours by rememberSaveable { mutableStateOf(startDestination == "planetary_hours") }
    var showElectional by rememberSaveable { mutableStateOf(false) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var showUserManagement by rememberSaveable { mutableStateOf(false) }
    var showPremiumManagement by rememberSaveable { mutableStateOf(false) }
    var showSubscriptionPricing by rememberSaveable { mutableStateOf(false) }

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
                BackHandler { showPlanetaryHours = false }
                PlanetaryHoursScreen(
                    onNavigateBack = { showPlanetaryHours = false }
                )
            } else if (showElectional) {
                BackHandler { showElectional = false }
                ElectionalScreen(
                    onNavigateBack = { showElectional = false },
                    onNavigateToPlanetaryHours = {
                        showElectional = false
                        showPlanetaryHours = true
                    }
                )
            } else if (showUserManagement) {
                BackHandler { showUserManagement = false }
                com.julesmeister.orbitandchill.ui.screens.settings.admin.UserManagementScreen(
                    onNavigateBack = { showUserManagement = false }
                )
            } else if (showPremiumManagement) {
                BackHandler { showPremiumManagement = false }
                com.julesmeister.orbitandchill.ui.screens.settings.admin.PremiumManagementScreen(
                    onNavigateBack = { showPremiumManagement = false }
                )
            } else if (showSubscriptionPricing) {
                BackHandler { showSubscriptionPricing = false }
                com.julesmeister.orbitandchill.ui.screens.settings.admin.SubscriptionPricingScreen(
                    onNavigateBack = { showSubscriptionPricing = false }
                )
            } else if (showSettings) {
                BackHandler { showSettings = false }
                SettingsScreen(
                    onNavigateBack = { showSettings = false },
                    onNavigateToUserManagement = { showUserManagement = true },
                    onNavigateToPremiumManagement = { showPremiumManagement = true },
                    onNavigateToSubscriptionPricing = { showSubscriptionPricing = true }
                )
            } else {
                NavigationSuiteScaffold(
                    layoutType = NavigationSuiteType.NavigationBar,
                    containerColor = androidx.compose.ui.graphics.Color(0xFFFFFBF5),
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
                                    currentDestination = it
                                }
                            )
                        }
                    }
                ) {
                    // CRITICAL FIX: Use keys to prevent unnecessary recomposition
                    // Each screen is now stable and won't recompose when other screens update
                    androidx.compose.runtime.key(currentDestination) {
                        when (currentDestination) {
                            AppDestinations.CHART -> {
                                ChartScreen(
                                    onNavigateToPersons = onNavigateToPersons,
                                    preselectedPersonId = selectedPersonId,
                                    onNavigateToSettings = { showSettings = true }
                                )
                            }
                            AppDestinations.PERSONS -> {
                                PersonsScreen(
                                    onPersonClick = onPersonClick
                                )
                            }
                            AppDestinations.MOON -> {
                                MoonScreen()
                            }
                            AppDestinations.SYNASTRY -> {
                                SynastryScreen()
                            }
                            AppDestinations.TIME -> {
                                TimeScreen(
                                    onNavigateToPlanetaryHours = { showPlanetaryHours = true },
                                    onNavigateToElectional = { showElectional = true }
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