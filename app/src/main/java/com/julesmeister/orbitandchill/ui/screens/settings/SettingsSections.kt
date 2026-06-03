package com.julesmeister.orbitandchill.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.*

@Composable
internal fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = OrbitPrimary,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}

@Composable
internal fun AccountSection(
    onSignIn: () -> Unit,
    onSignOut: () -> Unit = {},
    isGoogleSignedIn: Boolean = false,
    googleDisplayName: String = "",
    googleEmail: String = ""
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SettingsSectionTitle("Account")
        if (isGoogleSignedIn) {
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = OrbitPrimary
                        )
                    },
                    label = googleDisplayName.ifBlank { "Signed In" },
                    description = googleEmail.ifBlank { "Google account linked" }
                )
                OrbitListDivider()
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error
                        )
                    },
                    label = "Sign Out",
                    description = "Disconnect your Google account",
                    onClick = onSignOut
                )
            }
        } else {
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
        }
    }
}

@Composable
internal fun PreferencesSection(
    notificationsEnabled: Boolean,
    onNotificationsChanged: (Boolean) -> Unit,
    hideAds: Boolean,
    onHideAdsChanged: (Boolean) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
                    OrbitSwitch(
                        checked = notificationsEnabled,
                        onCheckedChange = onNotificationsChanged
                    )
                },
                onClick = { onNotificationsChanged(!notificationsEnabled) }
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
                    OrbitSwitch(
                        checked = hideAds,
                        onCheckedChange = onHideAdsChanged
                    )
                },
                onClick = { onHideAdsChanged(!hideAds) }
            )
        }
    }
}

@Composable
internal fun ExportVisibilitySection(
    hideExportPdf: Boolean,
    onHideExportPdfChanged: (Boolean) -> Unit,
    hideExportCareerPdf: Boolean,
    onHideExportCareerPdfChanged: (Boolean) -> Unit,
    hideExportCareerImage: Boolean,
    onHideExportCareerImageChanged: (Boolean) -> Unit,
    copyEnabled: Boolean,
    onCopyEnabledChanged: (Boolean) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SettingsSectionTitle("Export Visibility")
        OrbitListCard {
            OrbitListRow(
                icon = {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = null,
                        tint = OrbitPrimary
                    )
                },
                label = "Enable Copy Chart",
                description = "Show copy button in chart header",
                trailing = {
                    OrbitSwitch(
                        checked = copyEnabled,
                        onCheckedChange = onCopyEnabledChanged
                    )
                },
                onClick = { onCopyEnabledChanged(!copyEnabled) }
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
                label = "Hide Export Chart PDF",
                description = "Remove chart PDF export from menu",
                trailing = {
                    OrbitSwitch(
                        checked = hideExportPdf,
                        onCheckedChange = onHideExportPdfChanged
                    )
                },
                onClick = { onHideExportPdfChanged(!hideExportPdf) }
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
                    OrbitSwitch(
                        checked = hideExportCareerPdf,
                        onCheckedChange = onHideExportCareerPdfChanged
                    )
                },
                onClick = { onHideExportCareerPdfChanged(!hideExportCareerPdf) }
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
                    OrbitSwitch(
                        checked = hideExportCareerImage,
                        onCheckedChange = onHideExportCareerImageChanged
                    )
                },
                onClick = { onHideExportCareerImageChanged(!hideExportCareerImage) }
            )
        }
    }
}

@Composable
internal fun AdminSection(
    adminMode: Boolean,
    onAdminModeChanged: (Boolean) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
                    OrbitSwitch(
                        checked = adminMode,
                        onCheckedChange = onAdminModeChanged
                    )
                },
                onClick = { onAdminModeChanged(!adminMode) }
            )
        }
    }
}

@Composable
internal fun AdminPanelSection(
    onUserManagementClick: () -> Unit,
    onPremiumManagementClick: () -> Unit,
    onSubscriptionPricingClick: () -> Unit,
    onAdSettingsClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
                onClick = onUserManagementClick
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
                onClick = onPremiumManagementClick
            )

            OrbitListDivider()

            OrbitListRow(
                icon = {
                    Icon(
                        imageVector = Icons.Default.AttachMoney,
                        contentDescription = null,
                        tint = OrbitPrimary
                    )
                },
                label = "Subscription Pricing",
                description = "Set base and per-person prices",
                onClick = onSubscriptionPricingClick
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
                onClick = onAdSettingsClick
            )
        }
    }
}

@Composable
internal fun AboutSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
    }
}
