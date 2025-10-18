// Temporary test file to check synastry interpretation keys
// Run this in Android Studio to see all available keys

package com.julesmeister.orbitandchill

import com.julesmeister.orbitandchill.service.SynastryInterpretationService

fun main() {
    println("=== ALL SYNASTRY INTERPRETATION KEYS ===")
    val allKeys = SynastryInterpretationService.getAllInterpretations().keys.sorted()
    allKeys.forEach { key ->
        println(key)
    }
    println("\nTotal keys: ${allKeys.size}")

    // Test a specific lookup
    println("\n=== TEST LOOKUPS ===")
    val testCases = listOf(
        Triple("Sun", "Moon", "Conjunction"),
        Triple("sun", "moon", "conjunction"),
        Triple("Sun", "Moon", "conjunction"),
        Triple("Sun", "Sun", "Conjunction")
    )

    testCases.forEach { (p1, p2, aspect) ->
        val result = SynastryInterpretationService.getSynastryInterpretation(p1, p2, aspect)
        println("$p1 - $p2 - $aspect: ${if (result != null) "FOUND" else "NOT FOUND"}")
    }
}
