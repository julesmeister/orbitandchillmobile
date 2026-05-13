package com.julesmeister.orbitandchill.ui.components

import android.view.ViewGroup
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.julesmeister.orbitandchill.service.monetization.AdManager

@Composable
fun BannerAdView(
    modifier: Modifier = Modifier,
    adUnitId: String? = null,
    isTestMode: Boolean = false
) {
    val context = LocalContext.current
    if (!AdManager.shouldShowAds(context)) return

    val unitId = adUnitId ?: AdManager.getBannerAdUnitId(isTestMode)

    Box(modifier = modifier.fillMaxWidth().padding(vertical = 4.dp), contentAlignment = Alignment.Center) {
        AndroidView(
            modifier = Modifier.fillMaxWidth().height(50.dp),
            factory = { ctx ->
                AdView(ctx).apply {
                    setAdUnitId(unitId)
                    setAdSize(AdSize.BANNER)
                    layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
                }
            },
            update = { it.loadAd(AdRequest.Builder().build()) }
        )
    }
}

@Composable
fun CompactBannerAd(modifier: Modifier = Modifier, isTestMode: Boolean = false) {
    val context = LocalContext.current
    if (!AdManager.shouldShowAds(context)) return

    AndroidView(
        modifier = modifier.fillMaxWidth().height(32.dp),
        factory = { ctx ->
            AdView(ctx).apply {
                setAdUnitId(AdManager.getBannerAdUnitId(isTestMode))
                setAdSize(AdSize.BANNER)
                loadAd(AdRequest.Builder().build())
            }
        }
    )
}