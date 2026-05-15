package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.util.UserPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    isAdmin: Boolean = false,
    onNavigateBack: () -> Unit,
    onSignIn: () -> Unit = {},
    onSignOut: () -> Unit = {}
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var hideExportPdf by remember { mutableStateOf(UserPreferences.getHideExportPdf(context)) }
    var hideExportCareerPdf by remember { mutableStateOf(UserPreferences.getHideExportCareerPdf(context)) }
    var hideExportCareerImage by remember { mutableStateOf(UserPreferences.getHideExportCareerImage(context)) }
    var hideAds by remember { mutableStateOf(UserPreferences.getHideAds(context)) }
    var notificationsEnabled by remember { mutableStateOf(UserPreferences.getNotificationsEnabled(context)) }
    var adminMode by remember { mutableStateOf(UserPreferences.getIsAdmin(context)) }

    var showAdSettings by remember { mutableStateOf(false) }
    var showUserManagement by remember { mutableStateOf(false) }
    var showPremiumManagement by remember { mutableStateOf(false) }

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
            SettingsSectionTitle("Account")
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Sign In with Google",
                    description = "Sync your data across devices",
                    onClick = onSignIn
                )
            }

            SettingsSectionTitle("Preferences")
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Notifications",
                    description = "Daily horoscope reminders",
                    trailing = {
                        Switch(
                            checked = notificationsEnabled,
                            onCheckedChange = {
                                notificationsEnabled = it
                                UserPreferences.setNotificationsEnabled(context, it)
                            }
                        )
                    },
                    onClick = {
                        notificationsEnabled = !notificationsEnabled
                        UserPreferences.setNotificationsEnabled(context, notificationsEnabled)
                    }
                )

                OrbitListDivider()

                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.VisibilityOff,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Hide Ads",
                    description = "Remove banner and interstitial ads",
                    trailing = {
                        Switch(
                            checked = hideAds,
                            onCheckedChange = {
                                hideAds = it
                                UserPreferences.setHideAds(context, it)
                            }
                        )
                    },
                    onClick = {
                        hideAds = !hideAds
                        UserPreferences.setHideAds(context, hideAds)
                    }
                )
            }

            SettingsSectionTitle("Export Visibility")
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.PictureAsPdf,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Hide Export Chart PDF",
                    description = "Remove chart PDF export from menu",
                    trailing = {
                        Switch(
                            checked = hideExportPdf,
                            onCheckedChange = {
                                hideExportPdf = it
                                UserPreferences.setHideExportPdf(context, it)
                            }
                        )
                    },
                    onClick = {
                        hideExportPdf = !hideExportPdf
                        UserPreferences.setHideExportPdf(context, hideExportPdf)
                    }
                )

                OrbitListDivider()

                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.PictureAsPdf,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Hide Export Career PDF",
                    description = "Remove career PDF export from menu",
                    trailing = {
                        Switch(
                            checked = hideExportCareerPdf,
                            onCheckedChange = {
                                hideExportCareerPdf = it
                                UserPreferences.setHideExportCareerPdf(context, it)
                            }
                        )
                    },
                    onClick = {
                        hideExportCareerPdf = !hideExportCareerPdf
                        UserPreferences.setHideExportCareerPdf(context, hideExportCareerPdf)
                    }
                )

                OrbitListDivider()

                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Image,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Hide Export Career Image",
                    description = "Remove career image export from menu",
                    trailing = {
                        Switch(
                            checked = hideExportCareerImage,
                            onCheckedChange = {
                                hideExportCareerImage = it
                                UserPreferences.setHideExportCareerImage(context, it)
                            }
                        )
                    },
                    onClick = {
                        hideExportCareerImage = !hideExportCareerImage
                        UserPreferences.setHideExportCareerImage(context, hideExportCareerImage)
                    }
                )
            }

            SettingsSectionTitle("Admin")
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.AdminPanelSettings,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Admin Mode",
                    description = "Enable admin features and controls",
                    trailing = {
                        Switch(
                            checked = adminMode,
                            onCheckedChange = {
                                adminMode = it
                                UserPreferences.setIsAdmin(context, it)
                            }
                        )
                    },
                    onClick = {
                        adminMode = !adminMode
                        UserPreferences.setIsAdmin(context, adminMode)
                    }
                )
            }

            if (adminMode) {
                SettingsSectionTitle("Admin Panel")
                OrbitListCard {
                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.People,
                                contentDescription = null,
                                tint = OrbitPrimary
                            )
                        },
                        label = "User Management",
                        description = "Manage users and roles",
                        onClick = { showUserManagement = true }
                    )

                    OrbitListDivider()

                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = OrbitPrimary
                            )
                        },
                        label = "Premium Management",
                        description = "Grant/remove premium access",
                        onClick = { showPremiumManagement = true }
                    )

                    OrbitListDivider()

                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Campaign,
                                contentDescription = null,
                                tint = OrbitPrimary
                            )
                        },
                        label = "Ad Settings",
                        description = "Configure ad placements",
                        onClick = { showAdSettings = true }
                    )
                }
            }

            SettingsSectionTitle("About")
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Version",
                    description = "1.0.0 (Build 100)",
                    onClick = {}
                )

                OrbitListDivider()

                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = "Privacy Policy",
                    description = "Read our privacy policy",
                    onClick = {}
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    if (showUserManagement) {
        AdminUserManagementDialog(
            onDismiss = { showUserManagement = false }
        )
    }

    if (showPremiumManagement) {
        AdminPremiumManagementDialog(
            onDismiss = { showPremiumManagement = false }
        )
    }

    if (showAdSettings) {
        AdminAdSettingsDialog(
            onDismiss = { showAdSettings = false }
        )
    }
}

@Composable
private fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = OrbitPrimary,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}

@Composable
private fun AdminUserManagementDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("User Management") },
        text = {
            Column {
                Text("User management features will be available here:")
                Spacer(modifier = Modifier.height(8.dp))
                Text("\u2022 View all users")
                Text("\u2022 Assign/remove admin roles")
                Text("\u2022 Manage user permissions")
                Text("\u2022 View user activity logs")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
private fun AdminPremiumManagementDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Premium Management") },
        text = {
            Column {
                Text("Premium management features will be available here:")
                Spacer(modifier = Modifier.height(8.dp))
                Text("\u2022 Grant premium to users")
                Text("\u2022 Remove premium access")
                Text("\u2022 View premium subscribers")
                Text("\u2022 Manage subscription tiers")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
private fun AdminAdSettingsDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ad Settings") },
        text = {
            Column {
                Text("Ad configuration features will be available here:")
                Spacer(modifier = Modifier.height(8.dp))
                Text("\u2022 Enable/disable ad placements")
                Text("\u2022 Configure ad frequency")
                Text("\u2022 Set up ad providers")
                Text("\u2022 A/B test ad formats")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}