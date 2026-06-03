package com.julesmeister.orbitandchill

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.activity.result.contract.ActivityResultContracts
import com.julesmeister.orbitandchill.auth.AuthBridgeClient
import com.julesmeister.orbitandchill.auth.GoogleSignInResult
import com.julesmeister.orbitandchill.auth.UserSession
import com.julesmeister.orbitandchill.auth.toAuthInfo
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
import kotlinx.coroutines.launch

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
            OrbitAndChillTheme(
                darkTheme = false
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
        val navigateTo = intent.getStringExtra("navigate_to")
        if (navigateTo != null) {
            pendingNavigation = navigateTo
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
    val context = LocalContext.current
    val application = context.applicationContext as OrbitAndChillApplication
    val googleSignInHelper = application.googleSignInHelper
    val authBridgeClient = remember { AuthBridgeClient() }
    val coroutineScope = rememberCoroutineScope()

    var isAuthenticated by rememberSaveable { mutableStateOf(false) }
    var isGoogleSignedIn by rememberSaveable { mutableStateOf(UserSession.isSignedIn(context)) }
    var googleDisplayName by rememberSaveable { mutableStateOf(UserSession.getDisplayName(context) ?: "") }
    var googleEmail by rememberSaveable { mutableStateOf(UserSession.getEmail(context) ?: "") }
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.CHART) }
    var selectedPersonId by rememberSaveable { mutableStateOf<String?>(null) }
    var showPlanetaryHours by rememberSaveable { mutableStateOf(startDestination == "planetary_hours") }
    var showElectional by rememberSaveable { mutableStateOf(false) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var showUserManagement by rememberSaveable { mutableStateOf(false) }
    var showPremiumManagement by rememberSaveable { mutableStateOf(false) }
    var showSubscriptionPricing by rememberSaveable { mutableStateOf(false) }

    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        Log.d("GoogleSignIn", "Launcher result: ${result.resultCode}")
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            coroutineScope.launch {
                Log.d("GoogleSignIn", "Handling sign-in result...")
                val signInResult = googleSignInHelper.handleSignInResult(result.data!!)
                if (signInResult is GoogleSignInResult.Success) {
                    val authInfo = signInResult.account.toAuthInfo()
                    Log.i("GoogleSignIn", "Got account: email=${authInfo.email}, name=${authInfo.displayName}")
                    Log.d("GoogleSignIn", "ID token: ${authInfo.idToken.take(30)}...")
                    android.widget.Toast.makeText(context, "Signed in as ${authInfo.displayName}", android.widget.Toast.LENGTH_SHORT).show()
                    Log.d("GoogleSignIn", "Calling backend auth bridge...")
                    val authResponse = authBridgeClient.authenticateWithGoogle(authInfo.idToken)
                    authResponse.onSuccess { response ->
                        Log.i("GoogleSignIn", "Backend auth ok! JWT=${response.token?.take(20)}... user=${response.user}")
                        UserSession.saveSession(context, response)
                        isGoogleSignedIn = true
                        googleDisplayName = response.user?.username ?: authInfo.displayName
                        googleEmail = response.user?.email ?: authInfo.email
                        android.widget.Toast.makeText(context, "Account synced with server!", android.widget.Toast.LENGTH_SHORT).show()
                    }.onFailure { error ->
                        Log.e("GoogleSignIn", "Backend auth failed: ${error.message}")
                        android.widget.Toast.makeText(context, "Sync failed, but signed in locally: ${error.message}", android.widget.Toast.LENGTH_LONG).show()
                        // Still save locally so user can see their account in settings
                        isGoogleSignedIn = true
                        googleDisplayName = authInfo.displayName
                        googleEmail = authInfo.email
                    }
                } else if (signInResult is GoogleSignInResult.Error) {
                    Log.e("GoogleSignIn", "Sign-in error: ${signInResult.message}")
                    android.widget.Toast.makeText(context, "Sign in failed: ${signInResult.message}", android.widget.Toast.LENGTH_LONG).show()
                } else {
                    Log.w("GoogleSignIn", "Sign-in cancelled by user")
                    android.widget.Toast.makeText(context, "Sign in cancelled", android.widget.Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val onGoogleSignIn = remember {
        {
            val intent = googleSignInHelper.getSignInIntent()
            if (intent != null) {
                googleSignInLauncher.launch(intent)
            }
        }
    }

    val onGoogleSignOut = remember {
        {
            coroutineScope.launch {
                googleSignInHelper.signOut()
                UserSession.clearSession(context)
                isGoogleSignedIn = false
                googleDisplayName = ""
                googleEmail = ""
            }
            Unit
        }
    }

    LoginDialog(
        onAuthenticated = { isAuthenticated = true },
        content = {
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
                    onNavigateToSubscriptionPricing = { showSubscriptionPricing = true },
                    onSignIn = onGoogleSignIn,
                    onSignOut = onGoogleSignOut,
                    isGoogleSignedIn = isGoogleSignedIn,
                    googleDisplayName = googleDisplayName,
                    googleEmail = googleEmail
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