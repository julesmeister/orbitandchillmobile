package com.julesmeister.orbitandchill.ui.screens.persons

import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.ui.theme.OutfitFamily
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.SyncState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonsTopAppBar(
    personCount: Int,
    syncState: SyncState,
    currentUser: User?,
    isPremium: Boolean,
    appBarState: HideableAppBarState,
    onExport: () -> Unit,
    onImport: () -> Unit,
    onSync: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    OrbitAppBarZone(hideableState = appBarState) {
        TopAppBar(
            title = {
                val subtitle = when (syncState) {
                    is SyncState.Syncing -> "Syncing..."
                    else -> "$personCount saved"
                }
                Column {
                    Text("Persons", fontFamily = OutfitFamily, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Row(
                        modifier = Modifier.offset(y = (-2).dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(subtitle, fontFamily = OutfitFamily, fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f), lineHeight = 16.sp)
                        if (syncState is SyncState.Synced) {
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Synced to cloud",
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            },
            actions = {
                if (syncState is SyncState.Syncing) {
                    PulsatingSyncBadge {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                } else if (syncState is SyncState.Synced) {
                    PulsatingSyncBadge {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Synced to cloud",
                            tint = Color(0xFF4CAF50),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                } else if (syncState is SyncState.Error) {
                    PulsatingSyncBadge {
                        Icon(
                            imageVector = Icons.Default.Sync,
                            contentDescription = "Sync error",
                            tint = Color(0xFFEF4444),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                }
                Box {
                    OrbitAppBarAction(
                        icon = Icons.Default.MoreVert,
                        contentDescription = "More options",
                        onClick = { showMenu = true }
                    )
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false },
                        offset = DpOffset(x = 0.dp, y = 4.dp),
                        modifier = Modifier
                            .widthIn(min = 200.dp)
                            .background(
                                color = Color(0xFF1C1B1F),
                                shape = RoundedCornerShape(20.dp)
                            ),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "Export Persons",
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFFE6E1E5)
                                )
                            },
                            onClick = {
                                showMenu = false
                                onExport()
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Upload,
                                    contentDescription = null,
                                    tint = Color(0xFF938F99),
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            colors = MenuDefaults.itemColors(textColor = Color(0xFFE6E1E5)),
                            modifier = Modifier
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .clip(RoundedCornerShape(14.dp)),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
                        )
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "Import Persons",
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFFE6E1E5)
                                )
                            },
                            onClick = {
                                showMenu = false
                                onImport()
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Download,
                                    contentDescription = null,
                                    tint = Color(0xFF938F99),
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            colors = MenuDefaults.itemColors(textColor = Color(0xFFE6E1E5)),
                            modifier = Modifier
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .clip(RoundedCornerShape(14.dp)),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
                        )

                        if (currentUser != null && isPremium) {
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "Sync with Cloud",
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFFE6E1E5)
                                    )
                                },
                                onClick = {
                                    showMenu = false
                                    onSync()
                                },
                                leadingIcon = {
                                    if (syncState is SyncState.Syncing) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(20.dp),
                                            strokeWidth = 2.dp,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Sync,
                                            contentDescription = null,
                                            tint = Color(0xFF938F99),
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                },
                                enabled = syncState !is SyncState.Syncing,
                                colors = MenuDefaults.itemColors(textColor = Color(0xFFE6E1E5)),
                                modifier = Modifier
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                    .clip(RoundedCornerShape(14.dp)),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
                            )
                        }
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White,
            ),
            windowInsets = WindowInsets(0),
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun PulsatingSyncBadge(
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "syncPulse")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(androidx.compose.foundation.shape.CircleShape)
            .background(Color.White.copy(alpha = alpha)),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}
