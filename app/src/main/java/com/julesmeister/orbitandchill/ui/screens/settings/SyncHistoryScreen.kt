package com.julesmeister.orbitandchill.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.SyncLogEntry
import com.julesmeister.orbitandchill.data.SyncLogManager
import com.julesmeister.orbitandchill.data.SyncStatus
import com.julesmeister.orbitandchill.data.SyncType
import com.julesmeister.orbitandchill.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SyncHistoryScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var logs by remember { mutableStateOf(SyncLogManager.getLogs(context)) }

    Scaffold(
        containerColor = OrbitSurfaceBg,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Cloud Sync History",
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
                actions = {
                    if (logs.isNotEmpty()) {
                        IconButton(onClick = {
                            SyncLogManager.clearLogs(context)
                            logs = emptyList()
                        }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Clear history",
                                tint = OrbitOnSurfaceVariant
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = OrbitSurfaceBg
                )
            )
        }
    ) { paddingValues ->
        if (logs.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Sync,
                        contentDescription = null,
                        tint = OrbitOnSurfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "No sync history yet",
                        color = OrbitOnSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Sync your data from the Persons tab to see history here",
                        color = OrbitOnSurfaceVariant.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(logs, key = { it.id }) { entry ->
                    SyncLogCard(entry)
                }

                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Showing last ${logs.size} sync events",
                        color = OrbitOnSurfaceVariant.copy(alpha = 0.5f),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
private fun SyncLogCard(entry: SyncLogEntry) {
    val isSuccess = entry.status == SyncStatus.SUCCESS
    val statusColor = if (isSuccess) Color(0xFF4CAF50) else Color(0xFFEF4444)
    val statusIcon = if (isSuccess) Icons.Default.CheckCircle else Icons.Default.Error
    val typeLabel = when (entry.type) {
        SyncType.MANUAL -> "Manual sync"
        SyncType.AUTO_PUSH -> "Auto-sync"
        SyncType.FULL_SYNC -> "Full sync"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = statusIcon,
                        contentDescription = null,
                        tint = statusColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        typeLabel,
                        fontWeight = FontWeight.Medium,
                        color = OrbitOnSurface,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                if (isSuccess && entry.syncedCount > 0) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "${entry.syncedCount} items synced${if (entry.deletedCount > 0) ", ${entry.deletedCount} deleted" else ""}",
                        color = OrbitOnSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                if (!isSuccess && entry.errorMessage != null) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        entry.errorMessage,
                        color = statusColor.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 3
                    )
                }

                Spacer(Modifier.height(4.dp))
                Row {
                    Text(
                        entry.formattedTime(),
                        color = OrbitOnSurfaceVariant.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(
                        " · ",
                        color = OrbitOnSurfaceVariant.copy(alpha = 0.4f),
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(
                        entry.formattedDuration(),
                        color = OrbitOnSurfaceVariant.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

            Icon(
                imageVector = if (isSuccess) Icons.Default.CheckCircle else Icons.Default.Sync,
                contentDescription = null,
                tint = statusColor.copy(alpha = 0.3f),
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
