package com.julesmeister.orbitandchill.ui.screens.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
    isSigningIn: Boolean = false,
    googleDisplayName: String = "",
    googleEmail: String = "",
    isAdminEmail: Boolean = false
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SettingsSectionTitle("Account")
        if (isGoogleSignedIn) {
            OrbitListCard {
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = if (isAdminEmail) Icons.Default.Shield else Icons.Default.Person,
                            contentDescription = null,
                            tint = if (isAdminEmail) MaterialTheme.colorScheme.primary else OrbitPrimary
                        )
                    },
                    label = buildString {
                        append(googleDisplayName.ifBlank { "Signed In" })
                        if (isAdminEmail) append(" (Admin)")
                    },
                    description = googleEmail.ifBlank { "Google account linked" }
                )
                OrbitListDivider()
                OrbitListRow(
                    icon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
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
                    label = if (isSigningIn) "Signing in..." else "Sign In with Google",
                    description = if (isSigningIn) "Please wait..." else "Sync your data across devices",
                    onClick = if (isSigningIn) null else onSignIn,
                    trailing = {
                        if (isSigningIn) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                                color = OrbitPrimary
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
internal fun PreferencesSection(
    notificationsEnabled: Boolean,
    onNotificationsChanged: (Boolean) -> Unit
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
        }
    }
}

/** Circular tinted icon used for admin panel rows so each destination reads distinctly at a glance. */
@Composable
private fun AdminRowIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .background(color.copy(alpha = 0.12f), androidx.compose.foundation.shape.RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
    }
}

@Composable
internal fun AdminPanelSection(
    onUserManagementClick: () -> Unit,
    onPremiumManagementClick: () -> Unit,
    onSubscriptionPricingClick: () -> Unit,
    onAdSettingsClick: () -> Unit,
    onGlobalSettingsClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SettingsSectionTitle("Admin Panel")
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f), androidx.compose.foundation.shape.RoundedCornerShape(50))
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Shield,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    "Owner only",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        OrbitListCard {
            OrbitListRow(
                icon = { AdminRowIcon(Icons.Default.People, Color(0xFF6366F1)) },
                label = "User Management",
                description = "Search, ban, and change roles",
                onClick = onUserManagementClick
            )

            OrbitListDivider()

            OrbitListRow(
                icon = { AdminRowIcon(Icons.Default.Star, Color(0xFFF59E0B)) },
                label = "Premium Management",
                description = "Grant or revoke premium access",
                onClick = onPremiumManagementClick
            )

            OrbitListDivider()

            OrbitListRow(
                icon = { AdminRowIcon(Icons.Default.AttachMoney, Color(0xFF10B981)) },
                label = "Subscription Pricing",
                description = "Set base and per-person prices",
                onClick = onSubscriptionPricingClick
            )

            OrbitListDivider()

            OrbitListRow(
                icon = { AdminRowIcon(Icons.Default.Campaign, Color(0xFF8B5CF6)) },
                label = "Ad Settings",
                description = "Configure ad placements and frequency",
                onClick = onAdSettingsClick
            )

            OrbitListDivider()

            OrbitListRow(
                icon = { AdminRowIcon(Icons.Default.Settings, Color(0xFF64748B)) },
                label = "Global Settings",
                description = "Hide ads, export visibility",
                onClick = onGlobalSettingsClick
            )
        }
    }
}

@Composable
internal fun CloudSyncSection(
    isSignedIn: Boolean,
    lastSyncTime: Long?,
    lastSyncError: String?,
    onSyncHistoryClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SettingsSectionTitle("Cloud Sync")
        OrbitListCard {
            when {
                !isSignedIn -> {
                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Sync,
                                contentDescription = null,
                                tint = OrbitPrimary
                            )
                        },
                        label = "Cloud Sync",
                        description = "Sign in to sync your data"
                    )
                }
                lastSyncError != null -> {
                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Sync,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error
                            )
                        },
                        label = "Cloud Sync",
                        description = "Last sync failed: $lastSyncError",
                        onClick = onSyncHistoryClick
                    )
                }
                lastSyncTime != null -> {
                    val timeAgo = getRelativeTime(lastSyncTime)
                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFF4CAF50)
                            )
                        },
                        label = "Cloud Sync",
                        description = "Last synced $timeAgo",
                        onClick = onSyncHistoryClick
                    )
                }
                else -> {
                    OrbitListRow(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Sync,
                                contentDescription = null,
                                tint = OrbitPrimary
                            )
                        },
                        label = "Cloud Sync",
                        description = "Tap to sync your data",
                        onClick = onSyncHistoryClick
                    )
                }
            }
        }
    }
}

private fun getRelativeTime(timestamp: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    return when {
        diff < 60_000 -> "just now"
        diff < 3_600_000 -> "${diff / 60_000} min ago"
        diff < 86_400_000 -> "${diff / 3_600_000}h ago"
        diff < 604_800_000 -> "${diff / 86_400_000}d ago"
        else -> "${diff / 604_800_000}w ago"
    }
}

@Composable
internal fun AboutSection() {
    val context = LocalContext.current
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
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://orbitandchill.com/privacy"))
                    context.startActivity(intent)
                }
            )
        }
    }
}
