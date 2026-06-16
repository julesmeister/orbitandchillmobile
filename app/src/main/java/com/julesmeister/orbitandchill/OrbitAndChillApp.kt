package com.julesmeister.orbitandchill

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ScrollState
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.auth.AuthBridgeClient
import com.julesmeister.orbitandchill.auth.GoogleSignInResult
import com.julesmeister.orbitandchill.auth.UserSession
import com.julesmeister.orbitandchill.auth.toAuthInfo
import com.julesmeister.orbitandchill.data.repository.UserRepositoryTurso
import com.julesmeister.orbitandchill.data.turso.TursoHttpClient
import com.julesmeister.orbitandchill.ui.components.PremiumUrgeBottomSheet
import com.julesmeister.orbitandchill.ui.dialogs.SubscriptionDialog
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.screens.ChartScreen
import com.julesmeister.orbitandchill.ui.screens.ElectionalScreen
import com.julesmeister.orbitandchill.ui.screens.MoonScreen
import com.julesmeister.orbitandchill.ui.screens.PersonsScreen
import com.julesmeister.orbitandchill.ui.screens.PlanetaryHoursScreen
import com.julesmeister.orbitandchill.ui.screens.SynastryScreen
import com.julesmeister.orbitandchill.ui.screens.TimeScreen
import com.julesmeister.orbitandchill.ui.screens.settings.SettingsScreen
import com.julesmeister.orbitandchill.ui.theme.OrbitAndChillTheme
import com.julesmeister.orbitandchill.util.UserPreferences
import com.julesmeister.orbitandchill.util.preferences.PremiumUrgePreferences
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@PreviewScreenSizes
@Composable
fun OrbitAndChillApp(startDestination: String? = null, onNavigationHandled: () -> Unit = {}) {
    val context = LocalContext.current
    val application = context.applicationContext as OrbitAndChillApplication
    val googleSignInHelper = application.googleSignInHelper
    val authBridgeClient = remember { AuthBridgeClient() }
    val coroutineScope = rememberCoroutineScope()

    var isGoogleSignedIn by rememberSaveable { mutableStateOf(UserSession.isSignedIn(context)) }
    var googleDisplayName by rememberSaveable { mutableStateOf(UserSession.getDisplayName(context) ?: "") }
    var googleEmail by rememberSaveable { mutableStateOf(UserSession.getEmail(context) ?: "") }
    var isSigningIn by remember { mutableStateOf(false) }
    var signInMessage by remember { mutableStateOf<String?>(null) }
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.CHART) }
    var selectedPersonId by rememberSaveable { mutableStateOf<String?>(null) }
    var showPlanetaryHours by rememberSaveable { mutableStateOf(startDestination == "planetary_hours") }
    var showElectional by rememberSaveable { mutableStateOf(false) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var showUserManagement by rememberSaveable { mutableStateOf(false) }
    var showPremiumManagement by rememberSaveable { mutableStateOf(false) }
    var showSubscriptionPricing by rememberSaveable { mutableStateOf(false) }
    var showPremiumUrge by rememberSaveable { mutableStateOf(false) }
    var showUrgeSubscriptionDialog by rememberSaveable { mutableStateOf(false) }
    var isPremium by remember { mutableStateOf(UserPreferences.isSubscriptionActive(context)) }
    val settingsScrollState = remember { ScrollState(0) }

    // Single shared PersonsViewModel — ensures Chart/Synastry dropdowns stay in sync
    val personsViewModel: PersonsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PersonsViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            coroutineScope.launch {
                val signInResult = googleSignInHelper.handleSignInResult(result.data!!)
                if (signInResult is GoogleSignInResult.Success) {
                    val authInfo = signInResult.account.toAuthInfo()
                    val authResponse = authBridgeClient.authenticateWithGoogle(authInfo.idToken)
                    authResponse.onSuccess { response ->
                        UserSession.saveSession(context, response)
                        isGoogleSignedIn = true
                        googleDisplayName = response.user?.username ?: authInfo.displayName
                        googleEmail = response.user?.email ?: authInfo.email
                        isSigningIn = false
                        signInMessage = "Account synced with server!"
                        coroutineScope.launch {
                            UserRepositoryTurso(TursoHttpClient()).signInWithGoogle(
                                authInfo.idToken, authInfo.email, authInfo.displayName, authInfo.photoUrl
                            )
                        }
                    }.onFailure { error ->
                        isGoogleSignedIn = true
                        googleDisplayName = authInfo.displayName
                        googleEmail = authInfo.email
                        isSigningIn = false
                        signInMessage = "Signed in locally (server unavailable)"
                        coroutineScope.launch {
                            UserRepositoryTurso(TursoHttpClient()).signInWithGoogle(
                                authInfo.idToken, authInfo.email, authInfo.displayName, authInfo.photoUrl
                            )
                        }
                    }
                } else if (signInResult is GoogleSignInResult.Error) {
                    isSigningIn = false
                    signInMessage = "Sign in failed: ${signInResult.message}"
                } else {
                    isSigningIn = false
                }
            }
        } else {
            isSigningIn = false
        }
    }

    val onGoogleSignIn = remember {
        {
            val intent = googleSignInHelper.getSignInIntent()
            if (intent != null) {
                isSigningIn = true
                signInMessage = null
                googleSignInLauncher.launch(intent)
            } else {
                signInMessage = "Google Sign-In is not available"
            }
        }
    }

    val onGoogleSignOut = remember {
        {
            coroutineScope.launch {
                googleSignInHelper.signOut()
                UserSession.clearSession(context)
                UserRepositoryTurso(TursoHttpClient()).signOut()
                isGoogleSignedIn = false
                googleDisplayName = ""
                googleEmail = ""
            }
            Unit
        }
    }

    val onNavigateToPersons = remember {
        { currentDestination = AppDestinations.PERSONS }
    }
    val onPersonClick = remember {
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
            scrollState = settingsScrollState,
            onNavigateBack = { showSettings = false },
            onNavigateToUserManagement = { showUserManagement = true },
            onNavigateToPremiumManagement = { showPremiumManagement = true },
            onNavigateToSubscriptionPricing = { showSubscriptionPricing = true },
            onSignIn = onGoogleSignIn,
            onSignOut = onGoogleSignOut,
            isGoogleSignedIn = isGoogleSignedIn,
            isSigningIn = isSigningIn,
            signInMessage = signInMessage,
            onSignInMessageShown = { signInMessage = null },
            googleDisplayName = googleDisplayName,
            googleEmail = googleEmail
        )
    } else {
        NavigationSuiteScaffold(
            layoutType = NavigationSuiteType.NavigationBar,
            containerColor = Color(0xFFFFFBF5),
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
                            onNavigateToSettings = { showSettings = true },
                            personsViewModel = personsViewModel
                        )
                    }
                    AppDestinations.PERSONS -> {
                        PersonsScreen(
                            onPersonClick = onPersonClick,
                            personsViewModel = personsViewModel
                        )
                    }
                    AppDestinations.MOON -> {
                        MoonScreen()
                    }
                    AppDestinations.SYNASTRY -> {
                        SynastryScreen(
                            personsViewModel = personsViewModel
                        )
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

        LaunchedEffect(currentDestination) {
            if (!isPremium && !showPremiumUrge && PremiumUrgePreferences.shouldShowUrge(context)) {
                PremiumUrgePreferences.markUrgeShown(context)
                delay(8_000L)
                showPremiumUrge = true
            }
        }

        if (showPremiumUrge) {
            PremiumUrgeBottomSheet(
                onSubscribe = {
                    showPremiumUrge = false
                    showUrgeSubscriptionDialog = true
                },
                onDismiss = { showPremiumUrge = false }
            )
        }

        if (showUrgeSubscriptionDialog) {
            SubscriptionDialog(
                onDismiss = { showUrgeSubscriptionDialog = false },
                onPurchaseComplete = {
                    showUrgeSubscriptionDialog = false
                    isPremium = UserPreferences.isSubscriptionActive(context)
                },
                onShowPrivacyPolicy = { showUrgeSubscriptionDialog = false }
            )
        }
    }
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "$name Screen - Coming Soon!")
        }
    }
}
