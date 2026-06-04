package com.julesmeister.orbitandchill.service.monetization

import android.app.Activity
import android.content.Context
import android.util.Log
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class SubscriptionManager(private val context: Context) {

    private val tag = "SubscriptionManager"

    val expiryTimeMillis: Long
        get() = UserPreferences.getSubscriptionExpiry(context)

    fun getFormattedPrice(): String {
        val tier = UserPreferences.getCurrentRegionPricing(context)
        val price = UserPreferences.getSubscriptionPrice(context)
        return "${tier.currency} $price"
    }

    private var pendingPurchaseContinuation: CancellableContinuation<PurchaseOutcome>? = null

    private val purchasesUpdatedListener = PurchasesUpdatedListener { result, purchases ->
        val cont = pendingPurchaseContinuation ?: return@PurchasesUpdatedListener
        pendingPurchaseContinuation = null
        when (result.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                val purchase = purchases?.firstOrNull()
                when (purchase?.purchaseState) {
                    Purchase.PurchaseState.PURCHASED -> {
                        handlePurchase(purchase)
                        cont.resume(PurchaseOutcome.Success)
                    }
                    Purchase.PurchaseState.PENDING -> {
                        cont.resume(PurchaseOutcome.Pending)
                    }
                    else -> {
                        cont.resume(PurchaseOutcome.Error("No purchase returned"))
                    }
                }
            }
            BillingClient.BillingResponseCode.USER_CANCELED -> {
                cont.resume(PurchaseOutcome.Cancelled)
            }
            else -> {
                Log.e(tag, "Purchase failed: ${result.responseCode} ${result.debugMessage}")
                cont.resume(
                    PurchaseOutcome.Error(
                        result.debugMessage.ifBlank { "Error code ${result.responseCode}" }
                    )
                )
            }
        }
    }

    private val billingClient: BillingClient by lazy {
        BillingClient.newBuilder(context)
            .setListener(purchasesUpdatedListener)
            .enablePendingPurchases()
            .build()
    }

    suspend fun ensureConnected(): Boolean = suspendCancellableCoroutine { cont ->
        if (billingClient.isReady) {
            cont.resume(true)
            return@suspendCancellableCoroutine
        }
        billingClient.startConnection(object : BillingClientStateListener {
            override fun onBillingSetupFinished(result: BillingResult) {
                if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                    cont.resume(true)
                } else {
                    Log.e(tag, "Billing setup failed: ${result.responseCode} ${result.debugMessage}")
                    cont.resume(false)
                }
            }

            override fun onBillingServiceDisconnected() {
                Log.w(tag, "Billing service disconnected")
            }
        })
    }

    fun disconnect() {
        if (billingClient.isReady) {
            billingClient.endConnection()
        }
    }

    suspend fun queryProductDetails(sku: String = SKU_PREMIUM_MONTHLY): ProductDetailsInfo? {
        if (!ensureConnected()) return null
        val productList = listOf(
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(sku)
                .setProductType(BillingClient.ProductType.SUBS)
                .build()
        )
        val params = QueryProductDetailsParams.newBuilder()
            .setProductList(productList)
            .build()
        return suspendCancellableCoroutine { cont ->
            billingClient.queryProductDetailsAsync(params) { result, productDetailsList ->
                if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                    cont.resume(productDetailsList.firstOrNull()?.let { details ->
                        val firstOffer = details.subscriptionOfferDetails?.firstOrNull()
                        val price = firstOffer
                            ?.pricingPhases
                            ?.pricingPhaseList
                            ?.firstOrNull()
                            ?.formattedPrice
                            ?: ""
                        ProductDetailsInfo(
                            productId = details.productId,
                            price = price,
                            offerToken = firstOffer?.offerToken.orEmpty(),
                            rawProductDetails = details
                        )
                    })
                } else {
                    Log.e(tag, "queryProductDetails failed: ${result.responseCode} ${result.debugMessage}")
                    cont.resume(null)
                }
            }
        }
    }

    suspend fun launchPurchaseFlow(
        activity: Activity,
        sku: String = SKU_PREMIUM_MONTHLY
    ): PurchaseOutcome {
        val productInfo = queryProductDetails(sku)
            ?: return PurchaseOutcome.Error("Product not available")
        if (productInfo.offerToken.isBlank()) {
            return PurchaseOutcome.Error("No subscription offer available")
        }
        if (!ensureConnected()) {
            return PurchaseOutcome.Error("Billing service unavailable")
        }
        val productDetailsParams = BillingFlowParams.ProductDetailsParams.newBuilder()
            .setProductDetails(productInfo.rawProductDetails)
            .setOfferToken(productInfo.offerToken)
            .build()
        val flowParams = BillingFlowParams.newBuilder()
            .setProductDetailsParamsList(listOf(productDetailsParams))
            .build()
        return suspendCancellableCoroutine { cont ->
            pendingPurchaseContinuation = cont
            val result = billingClient.launchBillingFlow(activity, flowParams)
            if (result.responseCode != BillingClient.BillingResponseCode.OK) {
                pendingPurchaseContinuation = null
                Log.e(tag, "launchBillingFlow failed: ${result.responseCode} ${result.debugMessage}")
                cont.resume(
                    PurchaseOutcome.Error(
                        result.debugMessage.ifBlank { "Could not start purchase" }
                    )
                )
            }
        }
    }

    private fun handlePurchase(purchase: Purchase) {
        if (purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
            val expiry = computeExpiryFromPurchase(purchase)
            UserPreferences.setSubscriptionActive(context, true)
            UserPreferences.setSubscriptionExpiry(context, expiry)
            UserPreferences.setPurchaseToken(context, purchase.purchaseToken)
            if (!purchase.isAcknowledged) {
                acknowledgePurchase(purchase.purchaseToken)
            }
        }
    }

    private fun computeExpiryFromPurchase(purchase: Purchase): Long {
        val isoPeriod = purchase.accountIdentifiers
        val rawJson = try {
            val field = purchase.javaClass.getDeclaredField("originalJson").apply { isAccessible = true }
            field.get(purchase) as? String
        } catch (_: Exception) { null }
        val parsedExpiry = rawJson?.let { json ->
            parseExpiryFromJson(json)
        }
        if (parsedExpiry != null && parsedExpiry > System.currentTimeMillis()) {
            return parsedExpiry
        }
        return purchase.purchaseTime + (30L * 24 * 60 * 60 * 1000)
    }

    private fun parseExpiryFromJson(json: String): Long? {
        return try {
            val obj = org.json.JSONObject(json)
            obj.optLong("expiryTimeMillis", 0L).takeIf { it > 0L }
        } catch (_: Exception) {
            null
        }
    }

    private fun acknowledgePurchase(purchaseToken: String) {
        val params = AcknowledgePurchaseParams.newBuilder()
            .setPurchaseToken(purchaseToken)
            .build()
        billingClient.acknowledgePurchase(params) { result ->
            if (result.responseCode != BillingClient.BillingResponseCode.OK) {
                Log.e(tag, "Acknowledge failed: ${result.responseCode} ${result.debugMessage}")
            }
        }
    }

    suspend fun restorePurchases(): Boolean {
        if (!ensureConnected()) return false
        val params = QueryPurchasesParams.newBuilder()
            .setProductType(BillingClient.ProductType.SUBS)
            .build()
        return suspendCancellableCoroutine { cont ->
            billingClient.queryPurchasesAsync(params) { result, purchases ->
                if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                    val active = purchases.filter {
                        it.purchaseState == Purchase.PurchaseState.PURCHASED
                    }
                    if (active.isNotEmpty()) {
                        active.forEach { handlePurchase(it) }
                        cont.resume(true)
                    } else {
                        UserPreferences.setSubscriptionActive(context, false)
                        cont.resume(false)
                    }
                } else {
                    Log.e(tag, "queryPurchases failed: ${result.responseCode} ${result.debugMessage}")
                    cont.resume(false)
                }
            }
        }
    }

    data class ProductDetailsInfo(
        val productId: String,
        val price: String,
        val offerToken: String,
        val rawProductDetails: ProductDetails
    )

    sealed class PurchaseOutcome {
        object Success : PurchaseOutcome()
        object Pending : PurchaseOutcome()
        object Cancelled : PurchaseOutcome()
        data class Error(val message: String) : PurchaseOutcome()
    }

    companion object {
        const val SKU_PREMIUM_MONTHLY = "premium_monthly"
    }
}
