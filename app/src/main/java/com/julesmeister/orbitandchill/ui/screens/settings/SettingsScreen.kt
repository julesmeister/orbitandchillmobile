package com.julesmeister.orbitandchill.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.screens.settings.admin.AdminAdSettingsDialog
import com.julesmeister.orbitandchill.util.UserPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    isAdmin: Boolean = false,
    onNavigateBack: () -> Unit,
    onNavigateToUserManagement: () -> Unit = {},
    onNavigateToPremiumManagement: () -> Unit = {},
    onNavigateToSubscriptionPricing: () -> Unit = {},
    onSignIn: () -> Unit = {},
    onSignOut: () -> Unit = {},
    isGoogleSignedIn: Boolean = false,
    googleDisplayName: String = "",
    googleEmail: String = ""
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var hideExportPdf by remember { mutableStateOf(UserPreferences.getHideExportPdf(context)) }
    var hideExportCareerPdf by remember { mutableStateOf(UserPreferences.getHideExportCareerPdf(context)) }
    var hideExportCareerImage by remember { mutableStateOf(UserPreferences.getHideExportCareerImage(context)) }
    var hideAds by remember { mutableStateOf(UserPreferences.getHideAds(context)) }
    var notificationsEnabled by remember { mutableStateOf(UserPreferences.getNotificationsEnabled(context)) }
    var adminMode by remember { mutableStateOf(UserPreferences.getIsAdmin(context)) }
    var copyEnabled by remember { mutableStateOf(UserPreferences.getCopyEnabled(context)) }

    var showAdSettings by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = OrbitSurfaceBg,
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
                googleDisplayName = googleDisplayName,
                googleEmail = googleEmail
            )

            PreferencesSection(
                notificationsEnabled = notificationsEnabled,
                onNotificationsChanged = {
                    notificationsEnabled = it
                    UserPreferences.setNotificationsEnabled(context, it)
                },
                hideAds = hideAds,
                onHideAdsChanged = {
                    hideAds = it
                    UserPreferences.setHideAds(context, it)
                }
            )

            ExportVisibilitySection(
                hideExportPdf = hideExportPdf,
                onHideExportPdfChanged = {
                    hideExportPdf = it
                    UserPreferences.setHideExportPdf(context, it)
                },
                hideExportCareerPdf = hideExportCareerPdf,
                onHideExportCareerPdfChanged = {
                    hideExportCareerPdf = it
                    UserPreferences.setHideExportCareerPdf(context, it)
                },
                hideExportCareerImage = hideExportCareerImage,
                onHideExportCareerImageChanged = {
                    hideExportCareerImage = it
                    UserPreferences.setHideExportCareerImage(context, it)
                },
                copyEnabled = copyEnabled,
                onCopyEnabledChanged = {
                    copyEnabled = it
                    UserPreferences.setCopyEnabled(context, it)
                }
            )

            AdminSection(
                adminMode = adminMode,
                onAdminModeChanged = {
                    adminMode = it
                    UserPreferences.setIsAdmin(context, it)
                }
            )

            if (adminMode) {
                AdminPanelSection(
                    onUserManagementClick = onNavigateToUserManagement,
                    onPremiumManagementClick = onNavigateToPremiumManagement,
                    onSubscriptionPricingClick = onNavigateToSubscriptionPricing,
                    onAdSettingsClick = { showAdSettings = true }
                )
            }

            AboutSection()

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    // Dialogs
    if (showAdSettings) {
        AdminAdSettingsDialog(onDismiss = { showAdSettings = false })
    }
}
