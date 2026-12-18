package com.julesmeister.orbitandchill

import android.app.Activity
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
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.ui.components.OrbitNavBarContainer
import com.julesmeister.orbitandchill.ui.components.OrbitNavIndicator
import com.julesmeister.orbitandchill.ui.components.OrbitNavSelected
import com.julesmeister.orbitandchill.ui.components.OrbitNavUnselected
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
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
import com.julesmeister.orbitandchill.auth.toFriendlyAuthMessage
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
    var signInMessageIsError by remember { mutableStateOf(false) }
    fun showSignInMessage(text: String, isError: Boolean) {
        signInMessageIsError = isError
        signInMessage = text
    }
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AppRoutes.CHART
    val initialRoute = startDestination ?: AppRoutes.CHART
    var selectedPersonId by rememberSaveable { mutableStateOf<String?>(null) }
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
        // Google reports failures (wrong signing key, no Play Services...) as RESULT_CANCELED
        // with the error inside the intent, so always inspect the result.
        if (result.data == null && result.resultCode != Activity.RESULT_OK) {
            isSigningIn = false
            showSignInMessage("Sign-in didn't finish. If you didn't cancel it, check your connection and Google Play Services, then try again.", isError = true)
            return@rememberLauncherForActivityResult
        }
        coroutineScope.launch {
            when (val signInResult = googleSignInHelper.handleSignInResult(result.data)) {
                is GoogleSignInResult.Cancelled -> {
                    isSigningIn = false
                    showSignInMessage("Sign-in cancelled.", isError = false)
                }
                is GoogleSignInResult.Error -> {
                    isSigningIn = false
                    showSignInMessage(signInResult.message, isError = true)
                }
                is GoogleSignInResult.Success -> {
                    val authInfo = signInResult.account.toAuthInfo()
                    if (authInfo.idToken.isBlank()) {
                        isSigningIn = false
                        showSignInMessage("Google didn't return a sign-in token, so your account can't be verified. Please try again.", isError = true)
                        return@launch
                    }
                    authBridgeClient.authenticateWithGoogle(authInfo.idToken).onSuccess { response ->
                        UserSession.saveSession(context, response)
                        isGoogleSignedIn = true
                        googleDisplayName = response.user?.username ?: authInfo.displayName
                        googleEmail = response.user?.email ?: authInfo.email
                        isSigningIn = false
                        showSignInMessage("Signed in as ${googleEmail.ifBlank { googleDisplayName }}. Your charts will sync to the cloud.", isError = false)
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
                        showSignInMessage(
                            "Signed in on this device only: ${error.toFriendlyAuthMessage()}. " +
                                "Cloud sync is off, so your people and charts aren't backed up yet. Sign in again once you're online.",
                            isError = true
                        )
                        coroutineScope.launch {
                            UserRepositoryTurso(TursoHttpClient()).signInWithGoogle(
                                authInfo.idToken, authInfo.email, authInfo.displayName, authInfo.photoUrl
                            )
                        }
                    }
                }
            }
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
                showSignInMessage("Google Sign-In isn't available on this device. Check that Google Play Services is installed and up to date.", isError = true)
            }
        }
    }

    val onGoogleSignOut = remember {
        {
            coroutineScope.launch {
                val googleResult = googleSignInHelper.signOut()
                UserSession.clearSession(context)
                UserRepositoryTurso(TursoHttpClient()).signOut()
                isGoogleSignedIn = false
                googleDisplayName = ""
                googleEmail = ""
                if (googleResult.isSuccess) {
                    showSignInMessage("Signed out.", isError = false)
                } else {
                    showSignInMessage("Signed out of Orbit & Chill, but Google couldn't be reached to finish. You may stay signed in on your Google account.", isError = true)
                }
            }
            Unit
        }
    }

    LaunchedEffect(startDestination) {
        if (startDestination != null) {
            onNavigationHandled()
        }
    }

    val onNavigateToPersons = remember {
        {
            navController.navigate(AppRoutes.PERSONS) {
                popUpTo(AppRoutes.CHART) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }
    val onPersonClick = remember {
        { person: com.julesmeister.orbitandchill.data.Person ->
            selectedPersonId = person.id
            navController.navigate(AppRoutes.CHART) {
                popUpTo(AppRoutes.CHART) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val navItemColors = NavigationSuiteDefaults.itemColors(
        navigationBarItemColors = NavigationBarItemDefaults.colors(
            selectedIconColor = OrbitNavSelected,
            selectedTextColor = OrbitNavSelected,
            indicatorColor = OrbitNavIndicator,
            unselectedIconColor = OrbitNavUnselected,
            unselectedTextColor = OrbitNavUnselected,
        )
    )

    NavigationSuiteScaffold(
        layoutType = NavigationSuiteType.NavigationBar,
        containerColor = com.julesmeister.orbitandchill.ui.theme.OrbitSurface,
        navigationSuiteColors = NavigationSuiteDefaults.colors(
            navigationBarContainerColor = OrbitNavBarContainer,
            navigationBarContentColor = OrbitNavUnselected,
        ),
        navigationSuiteItems = {
            AppDestinations.entries.forEach { destination ->
                val selected = destination.route == currentRoute
                item(
                    icon = { Icon(destination.icon, contentDescription = destination.label) },
                    label = {
                        Text(
                            destination.label,
                            fontFamily = com.julesmeister.orbitandchill.ui.theme.OutfitFamily,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    },
                    colors = navItemColors,
                    selected = selected,
                    onClick = {
                        navController.navigate(destination.route) {
                            popUpTo(AppRoutes.CHART) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) {
        NavHost(navController = navController, startDestination = initialRoute) {
            composable(AppRoutes.CHART) {
                ChartScreen(
                    onNavigateToPersons = onNavigateToPersons,
                    preselectedPersonId = selectedPersonId,
                    onNavigateToSettings = { navController.navigate(AppRoutes.SETTINGS) },
                    personsViewModel = personsViewModel
                )
            }
            composable(AppRoutes.PERSONS) {
                PersonsScreen(onPersonClick = onPersonClick, personsViewModel = personsViewModel)
            }
            composable(AppRoutes.MOON) { MoonScreen() }
            composable(AppRoutes.SYNASTRY) { SynastryScreen(personsViewModel = personsViewModel) }
            composable(AppRoutes.TIME) {
                TimeScreen(
                    onNavigateToPlanetaryHours = { navController.navigate(AppRoutes.PLANETARY_HOURS) },
                    onNavigateToElectional = { navController.navigate(AppRoutes.ELECTIONAL) }
                )
            }
            composable(AppRoutes.PLANETARY_HOURS) {
                PlanetaryHoursScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(AppRoutes.ELECTIONAL) {
                ElectionalScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToPlanetaryHours = { navController.navigate(AppRoutes.PLANETARY_HOURS) }
                )
            }
            composable(AppRoutes.SETTINGS) {
                SettingsScreen(
                    scrollState = settingsScrollState,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToUserManagement = { navController.navigate(AppRoutes.USER_MANAGEMENT) },
                    onNavigateToPremiumManagement = { navController.navigate(AppRoutes.PREMIUM_MANAGEMENT) },
                    onNavigateToSubscriptionPricing = { navController.navigate(AppRoutes.SUBSCRIPTION_PRICING) },
                    onSignIn = onGoogleSignIn,
                    onSignOut = onGoogleSignOut,
                    isGoogleSignedIn = isGoogleSignedIn,
                    isSigningIn = isSigningIn,
                    signInMessage = signInMessage,
                    signInMessageIsError = signInMessageIsError,
                    onSignInMessageShown = { signInMessage = null },
                    googleDisplayName = googleDisplayName,
                    googleEmail = googleEmail
                )
            }
            composable(AppRoutes.USER_MANAGEMENT) {
                com.julesmeister.orbitandchill.ui.screens.settings.admin.UserManagementScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(AppRoutes.PREMIUM_MANAGEMENT) {
                com.julesmeister.orbitandchill.ui.screens.settings.admin.PremiumManagementScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(AppRoutes.SUBSCRIPTION_PRICING) {
                com.julesmeister.orbitandchill.ui.screens.settings.admin.SubscriptionPricingScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }

    LaunchedEffect(currentRoute) {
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

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
    val route: String,
) {
    CHART("Chart", Icons.Default.Home, AppRoutes.CHART),
    PERSONS("Persons", Icons.Default.Person, AppRoutes.PERSONS),
    MOON("Moon", Icons.Default.DarkMode, AppRoutes.MOON),
    SYNASTRY("Synastry", Icons.Default.Favorite, AppRoutes.SYNASTRY),
    TIME("Time", Icons.Default.AccessTime, AppRoutes.TIME),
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
