package com.julesmeister.orbitandchill.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import android.util.Log

/**
 * Debug utility to track recomposition in Composables
 *
 * Usage:
 * @Composable
 * fun MyScreen() {
 *     TraceRecomposition("MyScreen")
 *     // ... rest of composable
 * }
 */
@Composable
fun TraceRecomposition(tag: String, key: Any? = null) {
    val count = remember { RecompositionCounter() }
    SideEffect {
        count.increment()
        val keyInfo = if (key != null) " [key=$key]" else ""
        Log.d("Recomposition", "$tag recomposed ${count.value} times$keyInfo")
    }
}

private class RecompositionCounter {
    var value = 0
        private set

    fun increment() {
        value++
    }
}

/**
 * Extension to trace recomposition causes
 */
@Composable
fun <T> T.trace(label: String): T {
    SideEffect {
        Log.d("RecompositionTrace", "$label value changed to: $this")
    }
    return this
}
