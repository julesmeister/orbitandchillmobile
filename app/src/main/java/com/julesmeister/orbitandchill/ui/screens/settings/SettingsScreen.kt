package com.julesmeister.orbitandchill.ui.screens.settings

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.SyncLogManager
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.screens.settings.admin.AdminAdSettingsDialog
import com.julesmeister.orbitandchill.ui.screens.settings.admin.AdminGlobalSettingsDialog
import com.julesmeister.orbitandchill.util.UserPreferences

private const val ADMIN_EMAIL = "orbitandchill@gmail.com"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    scrollState: ScrollState,
    onNavigateBack: () -> Unit,
    onNavigateToUserManagement: () -> Unit = {},
    onNavigateToPremiumManagement: () -> Unit = {},
    onNavigateToSubscriptionPricing: () -> Unit = {},
    onSignIn: () -> Unit = {},
    onSignOut: () -> Unit = {},
    isGoogleSignedIn: Boolean = false,
    isSigningIn: Boolean = false,
    signInMessage: String? = null,
    signInMessageIsError: Boolean = false,
    onSignInMessageShown: () -> Unit = {},
    googleDisplayName: String = "",
    googleEmail: String = ""
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    var notificationsEnabled by remember { mutableStateOf(UserPreferences.getNotificationsEnabled(context)) }
    var copyEnabled by remember { mutableStateOf(UserPreferences.getCopyEnabled(context)) }

    var showAdSettings by remember { mutableStateOf(false) }
    var showGlobalSettings by remember { mutableStateOf(false) }
    var showSyncHistory by remember { mutableStateOf(false) }

    val lastSyncTime = remember { SyncLogManager.getLastSyncTime(context) }
    val lastSyncError = remember { SyncLogManager.getLastSyncError(context) }

    val adminMode = isGoogleSignedIn && googleEmail.equals(ADMIN_EMAIL, ignoreCase = true)

    // Errors stay until dismissed (they explain what to do next); confirmations fade quickly.
    var currentMessageIsError by remember { mutableStateOf(false) }
    LaunchedEffect(signInMessage) {
        signInMessage?.let { message ->
            currentMessageIsError = signInMessageIsError
            snackbarHostState.showSnackbar(
                message = message,
                actionLabel = if (signInMessageIsError) "Dismiss" else null,
                withDismissAction = false,
                duration = if (signInMessageIsError) SnackbarDuration.Indefinite else SnackbarDuration.Short
            )
            onSignInMessageShown()
        }
    }

    Scaffold(
        containerColor = OrbitSurfaceBg,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = if (currentMessageIsError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.inverseSurface,
                    contentColor = if (currentMessageIsError) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.inverseOnSurface,
                    actionColor = if (currentMessageIsError) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.inversePrimary
                )
            }
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Settings",
                        color = OrbitOnSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = OrbitOnSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = OrbitSurfaceBg
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            AccountSection(
                onSignIn = onSignIn,
                onSignOut = onSignOut,
                isGoogleSignedIn = isGoogleSignedIn,
                isSigningIn = isSigningIn,
                googleDisplayName = googleDisplayName,
                googleEmail = googleEmail,
                isAdminEmail = adminMode
            )

            PreferencesSection(
                notificationsEnabled = notificationsEnabled,
                onNotificationsChanged = {
                    notificationsEnabled = it
                    UserPreferences.setNotificationsEnabled(context, it)
                }
            )

            CloudSyncSection(
                isSignedIn = isGoogleSignedIn,
                lastSyncTime = lastSyncTime,
                lastSyncError = lastSyncError,
                onSyncHistoryClick = { showSyncHistory = true }
            )

            if (adminMode) {
                AdminPanelSection(
                    onUserManagementClick = onNavigateToUserManagement,
                    onPremiumManagementClick = onNavigateToPremiumManagement,
                    onSubscriptionPricingClick = onNavigateToSubscriptionPricing,
                    onAdSettingsClick = { showAdSettings = true },
                    onGlobalSettingsClick = { showGlobalSettings = true }
                )
            }

            AboutSection()

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    if (showAdSettings) {
        AdminAdSettingsDialog(onDismiss = { showAdSettings = false })
    }

    if (showGlobalSettings) {
        AdminGlobalSettingsDialog(onDismiss = { showGlobalSettings = false })
    }

    if (showSyncHistory) {
        SyncHistoryScreen(
            onNavigateBack = { showSyncHistory = false }
        )
    }
}
