package com.julesmeister.orbitandchill.service.monetization

import android.app.Activity
import android.content.Context
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.SkuDetailsParams
import com.julesmeister.orbitandchill.util.UserPreferences

class SubscriptionManager(private val context: Context) : PurchasesUpdatedListener {

    private var billingClient: BillingClient? = null
    private var isReady = false

    object ProductIds {
        const val BASE_SUBSCRIPTION = "premium_monthly"
    }

    interface SubscriptionCallback {
        fun onSubscriptionResult(success: Boolean, message: String)
    }

    private var callback: SubscriptionCallback? = null

    fun startConnection(onReady: () -> Unit = {}) {
        billingClient = BillingClient.newBuilder(context)
            .setListener(this)
            .build()

        billingClient?.startConnection(object : BillingClientStateListener {
            override fun onBillingSetupFinished(result: BillingResult) {
                isReady = result.responseCode == BillingClient.BillingResponseCode.OK
                if (isReady) onReady()
            }

            override fun onBillingServiceDisconnected() {
                isReady = false
            }
        })
    }

    fun launchSubscriptionFlow(activity: Activity, onResult: SubscriptionCallback) {
        callback = onResult

        if (!isReady) {
            onResult.onSubscriptionResult(false, "Billing not ready")
            return
        }

        val params = SkuDetailsParams.newBuilder()
            .setSkuList(listOf(ProductIds.BASE_SUBSCRIPTION))
            .setType(BillingClient.SkuType.SUBS)
            .build()

        billingClient?.querySkuDetailsAsync(params) { result, skuDetailsList ->
            if (result.responseCode == BillingClient.BillingResponseCode.OK && skuDetailsList?.isNotEmpty() == true) {
                val flowParams = BillingFlowParams.newBuilder()
                    .setSkuDetails(skuDetailsList.first())
                    .build()
                billingClient?.launchBillingFlow(activity, flowParams)
            } else {
                onResult.onSubscriptionResult(false, "Failed to query products")
            }
        }
    }

    fun queryPurchases(onComplete: (List<Purchase>) -> Unit) {
        if (!isReady) {
            onComplete(emptyList())
            return
        }
        billingClient?.queryPurchasesAsync(BillingClient.SkuType.SUBS) { result, purchases ->
            if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                onComplete(purchases ?: emptyList())
            } else {
                onComplete(emptyList())
            }
        }
    }

    fun syncSubscriptionStatus() {
        queryPurchases { purchases ->
            val active = purchases.firstOrNull { it.purchaseState == Purchase.PurchaseState.PURCHASED }
            if (active != null) {
                UserPreferences.setSubscriptionExpiry(context, active.expiryTimeMillis)
                UserPreferences.setSubscriptionActive(context, true)
            } else {
                UserPreferences.setSubscriptionActive(context, false)
                UserPreferences.setSubscriptionExpiry(context, 0L)
            }
        }
    }

    fun getCurrentPrice(): Int = UserPreferences.getSubscriptionPrice(context)
    fun getFormattedPrice(): String = "${getCurrentPrice()} PHP/month"

    override fun onPurchasesUpdated(result: BillingResult, purchases: List<Purchase>?) {
        when (result.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                purchases?.firstOrNull { it.purchaseState == Purchase.PurchaseState.PURCHASED }?.let { purchase ->
                    UserPreferences.setSubscriptionExpiry(context, purchase.expiryTimeMillis)
                    UserPreferences.setSubscriptionActive(context, true)
                    callback?.onSubscriptionResult(true, "Subscription activated!")
                } ?: callback?.onSubscriptionResult(false, "No purchase found")
            }
            BillingClient.BillingResponseCode.USER_CANCELED -> {
                callback?.onSubscriptionResult(false, "Purchase cancelled")
            }
            BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> {
                syncSubscriptionStatus()
                callback?.onSubscriptionResult(true, "Subscription restored")
            }
            else -> {
                callback?.onSubscriptionResult(false, "Error: ${result.debugMessage}")
            }
        }
    }

    fun endConnection() {
        billingClient?.endConnection()
        isReady = false
    }
}