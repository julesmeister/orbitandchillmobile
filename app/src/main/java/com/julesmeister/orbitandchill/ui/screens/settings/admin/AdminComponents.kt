package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import com.julesmeister.orbitandchill.ui.components.*
import java.time.ZoneId
import java.time.format.DateTimeFormatter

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
internal fun UserItem(
    user: User,
    onToggleStatus: () -> Unit,
    onRoleChange: (UserRole) -> Unit
) {
    OrbitListCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = user.displayName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = OrbitOnSurface
                    )
                    Text(
                        text = user.email,
                        fontSize = 12.sp,
                        color = OrbitOnSurfaceVariant
                    )
                }
                
                OrbitSwitch(
                    checked = user.isActive,
                    onCheckedChange = { onToggleStatus() }
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val badgeColor = when (user.role) {
                        UserRole.SUPER_ADMIN -> Color(0xFFEF4444)
                        UserRole.ADMIN -> OrbitPrimary
                        UserRole.USER -> OrbitOnSurfaceVariant
                    }
                    val badgeContainer = when (user.role) {
                        UserRole.SUPER_ADMIN -> Color(0xFFFEE2E2)
                        UserRole.ADMIN -> OrbitPrimaryContainer
                        UserRole.USER -> OrbitSelectorBg
                    }
                    
                    OrbitStatusBadge(
                        text = user.role.name,
                        color = badgeColor,
                        containerColor = badgeContainer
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
                
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OrbitTonalButton(
                        icon = Icons.Default.Person,
                        onClick = { onRoleChange(UserRole.USER) },
                        enabled = user.role != UserRole.USER,
                        color = OrbitOnSurfaceVariant,
                        containerColor = OrbitSelectorBg
                    )
                    OrbitTonalButton(
                        icon = Icons.Default.AdminPanelSettings,
                        onClick = { onRoleChange(UserRole.ADMIN) },
                        enabled = user.role != UserRole.ADMIN,
                        color = OrbitPrimary,
                        containerColor = OrbitPrimaryContainer
                    )
                }
            }
        }
    }
}

@Composable
internal fun UserPremiumItem(
    user: User,
    onGrantPremium: () -> Unit,
    onRevokePremium: () -> Unit
) {
    val formatter = remember { DateTimeFormatter.ofPattern("MMM dd, yyyy").withZone(ZoneId.systemDefault()) }
    
    OrbitListCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = user.displayName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = OrbitOnSurface
                    )
                    if (user.isPremium && user.premiumExpiry != null) {
                        Text(
                            text = "Expires: ${formatter.format(user.premiumExpiry)}",
                            fontSize = 12.sp,
                            color = Color(0xFFF59E0B),
                            fontWeight = FontWeight.Medium
                        )
                    } else if (user.isPremium) {
                        Text(
                            text = "Lifetime Access",
                            fontSize = 12.sp,
                            color = Color(0xFFF59E0B),
                            fontWeight = FontWeight.Medium
                        )
                    } else {
                        Text(
                            text = "Free Tier",
                            fontSize = 12.sp,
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
                    onClick = onGrantPremium,
                    modifier = Modifier.weight(1f),
                    color = OrbitPrimary,
                    containerColor = OrbitPrimaryContainer.copy(alpha = 0.7f)
                )
                
                if (user.isPremium) {
                    OrbitTonalButton(
                        text = "Revoke",
                        onClick = onRevokePremium,
                        modifier = Modifier.weight(1f),
                        color = Color.Red,
                        containerColor = Color.Red.copy(alpha = 0.1f)
                    )
                }
            }
        }
    }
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
            .clip(RoundedCornerShape(50.dp))
            .background(bgColor)
            .then(if (enabled) Modifier.clickable { onClick() } else Modifier)
            .padding(vertical = 8.dp, horizontal = if (text != null) 12.dp else 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) {
                Icon(icon, null, tint = contentColor, modifier = Modifier.size(18.dp))
                if (text != null) Spacer(modifier = Modifier.width(6.dp))
            }
            if (text != null) {
                Text(
                    text = text,
                    color = contentColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
