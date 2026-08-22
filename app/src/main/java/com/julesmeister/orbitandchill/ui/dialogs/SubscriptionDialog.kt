package com.julesmeister.orbitandchill.ui.dialogs

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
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
import com.julesmeister.orbitandchill.ui.components.OrbitDialogSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun SubscriptionDialog(
    onDismiss: () -> Unit,
    onPurchaseComplete: () -> Unit = {},
    onShowPrivacyPolicy: () -> Unit = {}
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val subscriptionManager = remember { SubscriptionManager(context) }
    val scope = rememberCoroutineScope()
    var isActive by remember { mutableStateOf(UserPreferences.isSubscriptionActive(context)) }
    var livePrice by remember { mutableStateOf(subscriptionManager.getFormattedPrice()) }
    var isProcessing by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var infoMessage by remember { mutableStateOf<String?>(null) }
    val expiryMillis = UserPreferences.getSubscriptionExpiry(context)
    val renewalDateText = if (isActive && expiryMillis > 0L) {
        SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(expiryMillis))
    } else null

    LaunchedEffect(Unit) {
        val details = subscriptionManager.queryProductDetails()
        if (details != null && details.price.isNotBlank()) {
            livePrice = details.price
        }
        subscriptionManager.restorePurchases()
        isActive = UserPreferences.isSubscriptionActive(context)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(28.dp),
            color = OrbitDialogSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, start = 24.dp, end = 24.dp, bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Clean centered header with icon above title
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Icon in a subtle circular background
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(
                                color = OrbitPrimary.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(20.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isActive) Icons.Default.CheckCircle else Icons.Default.Star,
                            contentDescription = null,
                            tint = OrbitPrimary,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = if (isActive) "Premium Active" else "Remove Ads",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = OrbitOnSurface,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = when {
                            isActive && renewalDateText != null -> "Renews $renewalDateText"
                            isActive -> "You're enjoying an ad-free experience"
                            else -> "Subscribe to unlock premium features"
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = OrbitOnSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                if (!isActive) {
                    // Compact pricing row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = livePrice,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = OrbitPrimary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "/month",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OrbitOnSurfaceVariant,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }

                    errorMessage?.let { msg ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = msg,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center
                        )
                    }

                    infoMessage?.let { msg ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = msg,
                            fontSize = 12.sp,
                            color = OrbitPrimary,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val act = activity
                            if (act == null) {
                                errorMessage = "Unable to start purchase"
                                return@Button
                            }
                            if (isProcessing) return@Button
                            isProcessing = true
                            errorMessage = null
                            infoMessage = null
                            scope.launch {
                                val outcome = subscriptionManager.launchPurchaseFlow(act)
                                isProcessing = false
                                when (outcome) {
                                    is SubscriptionManager.PurchaseOutcome.Success -> {
                                        isActive = true
                                        onDismiss()
                                        onPurchaseComplete()
                                    }
                                    is SubscriptionManager.PurchaseOutcome.Pending -> {
                                        errorMessage = null
                                        infoMessage = "Purchase is pending. We'll activate your premium once payment completes."
                                    }
                                    is SubscriptionManager.PurchaseOutcome.Cancelled -> {
                                        errorMessage = null
                                    }
                                    is SubscriptionManager.PurchaseOutcome.Error -> {
                                        errorMessage = outcome.message
                                    }
                                }
                            }
                        },
                        enabled = !isProcessing,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = OrbitPrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        if (isProcessing) {
                            CircularProgressIndicator(
                                color = Color.White,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(20.dp)
                            )
                        } else {
                            Text(
                                text = "Subscribe Now",
                                fontWeight = FontWeight.Medium,
                                fontSize = 16.sp
                            )
                        }
                    }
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
