package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.julesmeister.orbitandchill.service.monetization.SubscriptionManager
import com.julesmeister.orbitandchill.ui.components.OrbitPrimary
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.util.UserPreferences

@Composable
fun SubscriptionDialog(
    onDismiss: () -> Unit,
    onSubscribeClick: () -> Unit,
    onShowPrivacyPolicy: () -> Unit = {}
) {
    val context = LocalContext.current
    val subscriptionManager = remember { SubscriptionManager(context) }
    val price = remember { subscriptionManager.getFormattedPrice() }
    val isActive = remember { UserPreferences.isSubscriptionActive(context) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(OrbitPrimary.copy(alpha = 0.1f))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = OrbitPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (isActive) "Premium Active" else "Remove Ads",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = OrbitOnSurface
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (isActive) {
                    Text(
                        text = "You're enjoying ad-free experience!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = OrbitOnSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                } else {
                    Text(
                        text = "Subscribe to remove ads and unlock premium features",
                        style = MaterialTheme.typography.bodyLarge,
                        color = OrbitOnSurfaceVariant,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Pricing card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF5F9FF)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = price,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = OrbitPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "per month",
                                style = MaterialTheme.typography.bodyMedium,
                                color = OrbitOnSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            onDismiss()
                            onSubscribeClick()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = OrbitPrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Text(
                            text = "Subscribe Now",
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = {
                        onDismiss()
                        onShowPrivacyPolicy()
                    }) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Security, null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Privacy", color = OrbitOnSurfaceVariant, fontSize = 12.sp)
                        }
                    }

                    TextButton(onClick = onDismiss) {
                        Text(
                            text = if (isActive) "Close" else "Maybe Later",
                            color = OrbitOnSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
