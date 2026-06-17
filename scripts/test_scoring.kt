// Quick test to verify ChartScoringService matches Cafe Astrology PDF
// This is a temporary test file - delete after verification

import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.service.ChartScoringService

fun main() {
    println("Testing ChartScoringService against Cafe Astrology PDF")
    println("=" * 60)

    // Test cases from the PDF (page 4-5)
    val testAspects = listOf(
        // Sun-Moon Trine, 0°00' orb, Value: 133
        ChartAspect("Sun", "Moon", "Trine", 120.0, 0.0, "", true),

        // Sun-Venus Conjunction, 3°36' orb, Value: 305
        ChartAspect("Sun", "Venus", "Conjunction", 0.0, 3.6, "", true),

        // Sun-Mars Conjunction, 8°55' orb, Value: 34
        ChartAspect("Sun", "Mars", "Conjunction", 0.0, 8.92, "", true),

        // Sun-Jupiter Square, 1°32' orb, Value: -78
        ChartAspect("Sun", "Jupiter", "Square", 90.0, 1.53, "", true),

        // Moon-Venus Trine, 3°36' orb, Value: 88
        ChartAspect("Moon", "Venus", "Trine", 120.0, 3.6, "", true),

        // Mercury-Saturn Conjunction, 0°52' orb, Value: 438
        ChartAspect("Mercury", "Saturn", "Conjunction", 0.0, 0.87, "", true),

        // Mercury-Pluto Square, 1°38' orb, Value: -98
        ChartAspect("Mercury", "Pluto", "Square", 90.0, 1.63, "", true),

        // Venus-Jupiter Square, 2°03' orb, Value: -79
        ChartAspect("Venus", "Jupiter", "Square", 90.0, 2.05, "", true),

        // Mars-Uranus Conjunction, 9°38' orb, Value: 13
        ChartAspect("Mars", "Uranus", "Conjunction", 0.0, 9.63, "", true),

        // Saturn-Pluto Square, 2°30' orb, Value: -44
        ChartAspect("Saturn", "Pluto", "Square", 90.0, 2.5, "", true),

        // Uranus-Neptune Conjunction, 1°46' orb, Value: 165
        ChartAspect("Uranus", "Neptune", "Conjunction", 0.0, 1.77, "", true)
    )

    val expectedScores = listOf(133, 305, 34, -78, 88, 438, -98, -79, 13, -44, 165)

    println("\nIndividual Aspect Test Results:")
    println("-" * 60)
    var allMatch = true

    testAspects.forEachIndexed { index, aspect ->
        val scoredAspect = ChartScoringService.calculateAspectScore(aspect)
        val expected = expectedScores[index]
        val actual = scoredAspect.score
        val match = (actual == expected)
        val symbol = if (match) "✓" else "✗"

        if (!match) allMatch = false

        println("$symbol ${aspect.planet1} ${aspect.aspect} ${aspect.planet2}")
        println("  Orb: ${String.format("%.2f", aspect.orb)}°")
        println("  Expected: $expected")
        println("  Actual: $actual")
        println("  Difference: ${actual - expected}")
        println()
    }

    println("=" * 60)
    println("\nSummary Test (from PDF bottom line):")
    println("-" * 60)

    // Calculate totals
    val totalPositive = testAspects.mapIndexed { index, aspect ->
        val score = ChartScoringService.calculateAspectScore(aspect).score
        if (score > 0) score else 0
    }.sum()

    val totalNegative = testAspects.mapIndexed { index, aspect ->
        val score = ChartScoringService.calculateAspectScore(aspect).score
        if (score < 0) score else 0
    }.sum()

    val netScore = totalPositive + totalNegative

    println("Expected: 1298 (positive) -490 (negative) = 808 (net)")
    println("Actual:   $totalPositive (positive) $totalNegative (negative) = $netScore (net)")
    println()

    val positiveMatch = (totalPositive == 1298)
    val negativeMatch = (totalNegative == -490)
    val netMatch = (netScore == 808)

    println("Positive match: ${if (positiveMatch) "✓" else "✗"} (diff: ${totalPositive - 1298})")
    println("Negative match: ${if (negativeMatch) "✓" else "✗"} (diff: ${totalNegative - (-490)})")
    println("Net match:      ${if (netMatch) "✓" else "✗"} (diff: ${netScore - 808})")

    println("\n" + "=" * 60)
    if (allMatch && positiveMatch && negativeMatch && netMatch) {
        println("SUCCESS: All scores match Cafe Astrology PDF exactly!")
    } else {
        println("NEEDS ADJUSTMENT: Some scores don't match. Review formula.")
    }
}

operator fun String.times(n: Int) = this.repeat(n)
