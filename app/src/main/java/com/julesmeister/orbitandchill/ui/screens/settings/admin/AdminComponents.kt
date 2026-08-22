package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.AppConfigViewModel
import java.time.ZoneId
import java.time.format.DateTimeFormatter

/** Corner shape for an item in a visually joined list, per the settings-style grouped card look. */
internal fun joinedListItemShape(index: Int, count: Int): RoundedCornerShape {
    val outer = 20.dp
    val inner = 4.dp
    return when {
        count <= 1 -> RoundedCornerShape(outer)
        index == 0 -> RoundedCornerShape(topStart = outer, topEnd = outer, bottomStart = inner, bottomEnd = inner)
        index == count - 1 -> RoundedCornerShape(topStart = inner, topEnd = inner, bottomStart = outer, bottomEnd = outer)
        else -> RoundedCornerShape(inner)
    }
}

@Composable
internal fun AdminSearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text("Search by name or email", fontSize = 14.sp) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(18.dp)) },
        trailingIcon = if (query.isNotEmpty()) {
            {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Default.Clear, contentDescription = "Clear", modifier = Modifier.size(18.dp))
                }
            }
        } else null,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = OrbitSelectorBg,
            focusedContainerColor = OrbitSelectorBg,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = OrbitPrimary.copy(alpha = 0.5f)
        ),
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyMedium
    )
}

@Composable
internal fun AdminEmptyState(
    icon: ImageVector,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(OrbitPrimary.copy(alpha = 0.1f), RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = OrbitPrimary.copy(alpha = 0.6f), modifier = Modifier.size(32.dp))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = OrbitOnSurface)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            description,
            fontSize = 13.sp,
            color = OrbitOnSurfaceVariant,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}

@Composable
private fun AdminConfirmDialog(
    title: String,
    message: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    confirmColor: Color = Color.Red
) {    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(confirmLabel, color = confirmColor)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
internal fun UserItem(
    user: User,
    onToggleStatus: () -> Unit,
    onRoleChange: (UserRole) -> Unit,
    onDelete: () -> Unit,
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(20.dp)
) {
    val displayName = user.displayName.ifBlank { user.email }
    var showConfirmBan by remember { mutableStateOf(false) }
    var showConfirmUnban by remember { mutableStateOf(false) }
    var showConfirmDelete by remember { mutableStateOf(false) }
    var pendingRole by remember { mutableStateOf<UserRole?>(null) }

    OrbitListCard(
        modifier = Modifier.fillMaxWidth(),
        shape = shape
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        lineHeight = 18.sp,
                        color = OrbitOnSurface
                    )
                    if (user.email != displayName) {
                        Text(
                            text = user.email,
                            fontSize = 12.sp,
                            lineHeight = 14.sp,
                            color = OrbitOnSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OrbitStatusBadge(
                        text = user.role.name,
                        color = when (user.role) {
                            UserRole.SUPER_ADMIN -> Color(0xFFEF4444)
                            UserRole.ADMIN -> OrbitPrimary
                            UserRole.USER -> OrbitOnSurfaceVariant
                        },
                        containerColor = when (user.role) {
                            UserRole.SUPER_ADMIN -> Color(0xFFFEE2E2)
                            UserRole.ADMIN -> OrbitPrimaryContainer
                            UserRole.USER -> OrbitSelectorBg
                        }
                    )

                    if (user.isPremium) {
                        Spacer(modifier = Modifier.width(8.dp))
                        OrbitStatusBadge(
                            text = "PREMIUM",
                            color = Color(0xFFF59E0B),
                            containerColor = Color(0xFFFEF3C7),
                            icon = Icons.Default.Star
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    OrbitTonalButton(
                        text = if (user.isActive) "Active" else "Banned",
                        onClick = {
                            if (user.isActive) showConfirmBan = true
                            else showConfirmUnban = true
                        },
                        enabled = user.role != UserRole.SUPER_ADMIN,
                        color = if (user.isActive) Color(0xFF10B981) else Color.Red,
                        containerColor = if (user.isActive) Color(0xFF10B981).copy(alpha = 0.1f) else Color.Red.copy(alpha = 0.1f)
                    )
                    OrbitTonalButton(
                        icon = Icons.Default.Person,
                        onClick = { pendingRole = UserRole.USER },
                        enabled = user.role != UserRole.USER,
                        color = OrbitOnSurfaceVariant,
                        containerColor = OrbitSelectorBg
                    )
                    OrbitTonalButton(
                        icon = Icons.Default.AdminPanelSettings,
                        onClick = { pendingRole = UserRole.ADMIN },
                        enabled = user.role != UserRole.ADMIN,
                        color = OrbitPrimary,
                        containerColor = OrbitPrimaryContainer
                    )
                    IconButton(
                        onClick = { showConfirmDelete = true },
                        enabled = user.role != UserRole.SUPER_ADMIN,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            "Delete",
                            modifier = Modifier.size(18.dp),
                            tint = if (user.role != UserRole.SUPER_ADMIN) Color.Red.copy(alpha = 0.7f) else Color.Red.copy(alpha = 0.3f)
                        )
                    }
                }
            }
        }
    }

    if (showConfirmBan) {
        AdminConfirmDialog(
            title = "Ban User?",
            message = "This will disable the user's account. They won't be able to sign in.",
            confirmLabel = "Ban",
            onConfirm = { showConfirmBan = false; onToggleStatus() },
            onDismiss = { showConfirmBan = false }
        )
    }

    if (showConfirmUnban) {
        AdminConfirmDialog(
            title = "Unban User?",
            message = "This will re-enable the user's account.",
            confirmLabel = "Unban",
            confirmColor = OrbitPrimary,
            onConfirm = { showConfirmUnban = false; onToggleStatus() },
            onDismiss = { showConfirmUnban = false }
        )
    }

    if (showConfirmDelete) {
        AdminConfirmDialog(
            title = "Delete User?",
            message = "This will permanently delete the user and all their data. This cannot be undone.",
            confirmLabel = "Delete",
            onConfirm = { showConfirmDelete = false; onDelete() },
            onDismiss = { showConfirmDelete = false }
        )
    }

    pendingRole?.let { role ->
        AdminConfirmDialog(
            title = "Change Role to ${role.name}?",
            message = "This will change the user's permissions.",
            confirmLabel = "Change to ${role.name}",
            confirmColor = OrbitPrimary,
            onConfirm = { pendingRole = null; onRoleChange(role) },
            onDismiss = { pendingRole = null }
        )
    }
}

@Composable
internal fun UserPremiumItem(
    user: User,
    onGrantPremium: () -> Unit,
    onRevokePremium: () -> Unit,
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(20.dp)
) {
    val formatter = remember { DateTimeFormatter.ofPattern("MMM dd, yyyy").withZone(ZoneId.systemDefault()) }
    val displayName = user.displayName.ifBlank { user.email }
    var showConfirmGrant by remember { mutableStateOf(false) }
    var showConfirmRevoke by remember { mutableStateOf(false) }

    OrbitListCard(
        modifier = Modifier.fillMaxWidth(),
        shape = shape
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        lineHeight = 18.sp,
                        color = OrbitOnSurface
                    )
                    if (user.email != displayName) {
                        Text(
                            text = user.email,
                            fontSize = 12.sp,
                            lineHeight = 14.sp,
                            color = OrbitOnSurfaceVariant
                        )
                    }
                    if (user.isPremium && user.premiumExpiry != null) {
                        Text(
                            text = "Expires: ${formatter.format(user.premiumExpiry)}",
                            fontSize = 12.sp,
                            lineHeight = 14.sp,
                            color = Color(0xFFF59E0B),
                            fontWeight = FontWeight.Medium
                        )
                    } else if (user.isPremium) {
                        Text(
                            text = "Lifetime Access",
                            fontSize = 12.sp,
                            lineHeight = 14.sp,
                            color = Color(0xFFF59E0B),
                            fontWeight = FontWeight.Medium
                        )
                    } else {
                        Text(
                            text = "Free Tier",
                            fontSize = 12.sp,
                            lineHeight = 14.sp,
                            color = OrbitOnSurfaceVariant
                        )
                    }
                }

                if (user.isPremium) {
                    OrbitTonalBadge(
                        text = "ACTIVE",
                        icon = Icons.Default.CheckCircle,
                        color = Color(0xFF10B981)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OrbitTonalButton(
                    text = "Grant 30d",
                    onClick = { showConfirmGrant = true },
                    modifier = Modifier.weight(1f),
                    color = OrbitPrimary,
                    containerColor = OrbitPrimaryContainer.copy(alpha = 0.7f)
                )

                if (user.isPremium) {
                    OrbitTonalButton(
                        text = "Revoke",
                        onClick = { showConfirmRevoke = true },
                        modifier = Modifier.weight(1f),
                        color = Color.Red,
                        containerColor = Color.Red.copy(alpha = 0.1f)
                    )
                }
            }
        }
    }

    if (showConfirmGrant) {
        AdminConfirmDialog(
            title = "Grant 30 Days Premium?",
            message = "This will give ${displayName} 30 days of premium access.",
            confirmLabel = "Grant",
            confirmColor = OrbitPrimary,
            onConfirm = { showConfirmGrant = false; onGrantPremium() },
            onDismiss = { showConfirmGrant = false }
        )
    }

    if (showConfirmRevoke) {
        AdminConfirmDialog(
            title = "Revoke Premium?",
            message = "This will remove premium access from ${displayName}.",
            confirmLabel = "Revoke",
            onConfirm = { showConfirmRevoke = false; onRevokePremium() },
            onDismiss = { showConfirmRevoke = false }
        )
    }
}

@Composable
internal fun AdminGlobalSettingsDialog(
    onDismiss: () -> Unit,
    viewModel: AppConfigViewModel = viewModel()
) {
    val globalSettings by viewModel.globalSettings.collectAsState()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Global Settings") },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 480.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AdminDialogSectionLabel("Ads")
                OrbitListCard {
                    OrbitListRow(
                        icon = { Icon(Icons.Default.VisibilityOff, null, tint = OrbitPrimary) },
                        label = "Hide Ads",
                        description = "Remove banner and interstitial ads globally",
                        trailing = {
                            OrbitSwitch(
                                checked = globalSettings.hideAds,
                                onCheckedChange = { viewModel.updateHideAds(it) }
                            )
                        },
                        onClick = { viewModel.updateHideAds(!globalSettings.hideAds) }
                    )
                }

                AdminDialogSectionLabel("Export Visibility")
                OrbitListCard {
                    OrbitListRow(
                        icon = { Icon(Icons.Default.PictureAsPdf, null, tint = OrbitPrimary) },
                        label = "Hide Export Chart PDF",
                        description = "Remove chart PDF export from menu",
                        trailing = {
                            OrbitSwitch(
                                checked = globalSettings.hideExportPdf,
                                onCheckedChange = { viewModel.updateHideExportPdf(it) }
                            )
                        },
                        onClick = { viewModel.updateHideExportPdf(!globalSettings.hideExportPdf) }
                    )

                    OrbitListDivider()

                    OrbitListRow(
                        icon = { Icon(Icons.Default.PictureAsPdf, null, tint = OrbitPrimary) },
                        label = "Hide Export Career PDF",
                        description = "Remove career PDF export from menu",
                        trailing = {
                            OrbitSwitch(
                                checked = globalSettings.hideExportCareerPdf,
                                onCheckedChange = { viewModel.updateHideExportCareerPdf(it) }
                            )
                        },
                        onClick = { viewModel.updateHideExportCareerPdf(!globalSettings.hideExportCareerPdf) }
                    )

                    OrbitListDivider()

                    OrbitListRow(
                        icon = { Icon(Icons.Default.Image, null, tint = OrbitPrimary) },
                        label = "Hide Export Career Image",
                        description = "Remove career image export from menu",
                        trailing = {
                            OrbitSwitch(
                                checked = globalSettings.hideExportCareerImage,
                                onCheckedChange = { viewModel.updateHideExportCareerImage(it) }
                            )
                        },
                        onClick = { viewModel.updateHideExportCareerImage(!globalSettings.hideExportCareerImage) }
                    )
                }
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
fun OrbitTonalButton(
    text: String? = null,
    icon: ImageVector? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    color: Color = OrbitPrimary,
    containerColor: Color = color.copy(alpha = 0.12f)
) {
    val contentColor = if (enabled) color else color.copy(alpha = 0.38f)
    val bgColor = if (enabled) containerColor else containerColor.copy(alpha = 0.06f)

    Box(
        modifier = modifier
            .heightIn(min = 32.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(bgColor)
            .then(if (enabled) Modifier.clickable { onClick() } else Modifier)
            .padding(vertical = 6.dp, horizontal = if (text != null) 10.dp else 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) {
                Icon(icon, null, tint = contentColor, modifier = Modifier.size(18.dp))
                if (text != null) Spacer(modifier = Modifier.width(4.dp))
            }
            if (text != null) {
                Text(
                    text = text,
                    color = contentColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
