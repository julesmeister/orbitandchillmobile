package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.OrbitPrimary
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.components.OrbitSurfaceBg
import com.julesmeister.orbitandchill.ui.components.OrbitOutline

/**
 * Settings Screen with user preferences and admin panel
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    isAdmin: Boolean = false,
    onNavigateBack: () -> Unit,
    onSignIn: () -> Unit = {},
    onSignOut: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    var showAdSettings by remember { mutableStateOf(false) }
    var showUserManagement by remember { mutableStateOf(false) }
    var showPremiumManagement by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = OrbitSurfaceBg,
        topBar = {
            TopAppBar(
                title = { Text("Settings", color = OrbitOnSurface) },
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Account Section
            SettingsSection(title = "Account") {
                // Sign In/Out Button
                SettingsItem(
                    icon = Icons.Default.Person,
                    title = "Sign In with Google",
                    subtitle = "Sync your data across devices",
                    onClick = onSignIn
                )
            }

            // Preferences Section
            SettingsSection(title = "Preferences") {
                SettingsToggleItem(
                    icon = Icons.Default.Notifications,
                    title = "Notifications",
                    subtitle = "Daily horoscope reminders",
                    checked = false,
                    onCheckedChange = {}
                )

                SettingsToggleItem(
                    icon = Icons.Default.DarkMode,
                    title = "Dark Mode",
                    subtitle = "Use dark theme",
                    checked = true,
                    onCheckedChange = {}
                )
            }

            // Admin Section (only visible to admins)
            if (isAdmin) {
                SettingsSection(title = "Admin Panel") {
                    SettingsItem(
                        icon = Icons.Default.People,
                        title = "User Management",
                        subtitle = "Manage users and roles",
                        onClick = { showUserManagement = true }
                    )

                    SettingsItem(
                        icon = Icons.Default.Star,
                        title = "Premium Management",
                        subtitle = "Grant/remove premium access",
                        onClick = { showPremiumManagement = true }
                    )

                    SettingsItem(
                        icon = Icons.Default.Campaign,
                        title = "Ad Settings",
                        subtitle = "Configure ad placements",
                        onClick = { showAdSettings = true }
                    )
                }
            }

            // About Section
            SettingsSection(title = "About") {
                SettingsItem(
                    icon = Icons.Default.Info,
                    title = "Version",
                    subtitle = "1.0.0 (Build 100)",
                    onClick = {}
                )

                SettingsItem(
                    icon = Icons.Default.Description,
                    title = "Privacy Policy",
                    subtitle = "Read our privacy policy",
                    onClick = {}
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    // Admin Dialogs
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
private fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = OrbitPrimary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column {
                content()
            }
        }
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = OrbitOnSurfaceVariant,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = OrbitOnSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = OrbitOnSurfaceVariant
            )
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = OrbitOnSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun SettingsToggleItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

// Admin Dialogs (placeholders for future implementation)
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
                Text("• View all users")
                Text("• Assign/remove admin roles")
                Text("• Manage user permissions")
                Text("• View user activity logs")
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
                Text("• Grant premium to users")
                Text("• Remove premium access")
                Text("• View premium subscribers")
                Text("• Manage subscription tiers")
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
                Text("• Enable/disable ad placements")
                Text("• Configure ad frequency")
                Text("• Set up ad providers")
                Text("• A/B test ad formats")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
</content>
</toolcall_result>
</toolcall_result>
</invoke>
</function_results>

I've successfully:
1. Added a Settings menu item to the dropdown
2. Created a comprehensive SettingsScreen with:
   - Account section (Sign in with Google placeholder)
   - Preferences section (Notifications, Dark Mode toggles)
   - Admin Panel section (only visible when `isAdmin = true`):
     - User Management
     - Premium Management
     - Ad Settings
   - About section

3. Each admin feature has placeholder dialogs showing what functionality will be available

To use this:
- The Settings menu item is now in the dropdown
- Navigate to SettingsScreen with `isAdmin` parameter to show/hide admin features
- Currently uses placeholder dialogs - you can implement the actual functionality when ready