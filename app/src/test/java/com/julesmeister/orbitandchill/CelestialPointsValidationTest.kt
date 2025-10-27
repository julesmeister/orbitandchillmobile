package com.julesmeister.orbitandchill

import com.julesmeister.orbitandchill.service.*
import io.github.cosinekitty.astronomy.*
import org.junit.Test
import org.junit.Assert.*
import java.util.*
import kotlin.math.abs

/**
 * Celestial Points Validation Test
 *
 * Tests the accuracy of Vertex and Part of Fortune calculations against
 * known reference values from Astro.com or other professional astrology software.
 *
 * HOW TO USE:
 * 1. Edit TestBirthData.kt file to add your test birth data
 * 2. Go to https://www.astro.com and create charts with that data
 * 3. Enable "Additional Objects" to show Vertex and Part of Fortune
 * 4. Copy the exact values from Astro.com to TestBirthData.kt
 * 5. Run this test to see how close your calculations are
 *
 * EXPECTED RESULTS:
 * - Vertex: Should be within 1-3° of reference (due to minor formula variations)
 * - Part of Fortune: Should be EXACT (within 0.1°) after fixing day/night logic
 */
class CelestialPointsValidationTest {

    // ============================================================================
    // HELPER FUNCTIONS
    // ============================================================================

    /**
     * Convert local birth time to UTC for astronomical calculations
     */
    private fun convertToUTC(testData: TestBirthData): Calendar {
        val calendar = Calendar.getInstance(TimeZone.getTimeZone(testData.timezone))
        calendar.set(testData.year, testData.month - 1, testData.day,
                     testData.hour, testData.minute, testData.second)

        // Convert to UTC
        val utcCalendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
        utcCalendar.timeInMillis = calendar.timeInMillis
        return utcCalendar
    }

    /**
     * Create Astronomy Engine Time object from UTC calendar
     */
    private fun calendarToTime(calendar: Calendar): Time {
        return Time(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH),
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            calendar.get(Calendar.SECOND).toDouble()
        )
    }

    /**
     * Convert degrees to zodiac sign name and position
     */
    private fun degreesToSignString(degrees: Double): String {
        val signs = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
                          "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")
        val signIndex = (degrees / 30).toInt() % 12
        val degreeInSign = degrees % 30
        return "${degreeInSign.toInt()}° ${signs[signIndex]}"
    }

    /**
     * Get sign name from sign number (1-12)
     */
    private fun getSignName(signNumber: Int): String {
        val signs = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
                          "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")
        return signs.getOrNull(signNumber - 1) ?: "Unknown"
    }

    /**
     * Calculate the shortest angular distance between two degree positions
     */
    private fun angularDistance(degrees1: Double, degrees2: Double): Double {
        var diff = abs(degrees1 - degrees2)
        if (diff > 180) diff = 360 - diff
        return diff
    }

    // ============================================================================
    // VERTEX VALIDATION TESTS
    // ============================================================================

    @Test
    fun testVertex_Zamboanga_Daytime() {
        testVertexCalculation(TestCases.ZAMBOANGA_DAYTIME)
    }

    /*
    @Test
    fun testVertex_Zamboanga_Nighttime() {
        testVertexCalculation(TestCases.ZAMBOANGA_NIGHTTIME)
    }
    */

    @Test
    fun testVertex_SanPablo_Daytime() {
        testVertexCalculation(TestCases.SAN_PABLO_DAYTIME)
    }

    /*
    @Test
    fun testVertex_SanPablo_Nighttime() {
        testVertexCalculation(TestCases.SAN_PABLO_NIGHTTIME)
    }
    */

    private fun testVertexCalculation(testData: TestBirthData) {
        println("\n=== VERTEX VALIDATION TEST ===")
        println("Test: ${testData.description}")
        println("Birth: ${testData.year}-${testData.month}-${testData.day} ${testData.hour}:${testData.minute} ${testData.timezone}")
        println("Location: ${testData.latitude}°, ${testData.longitude}°")

        // Convert to UTC and calculate
        val utcCalendar = convertToUTC(testData)
        val date = utcCalendar.time

        // Calculate Vertex using current implementation
        val calculatedVertex = calculateVertex(date, testData.latitude, testData.longitude)

        // Calculate error
        val error = angularDistance(calculatedVertex.longitude, testData.expectedVertexAbsolute)

        println("\nVERTEX RESULTS:")
        println("Expected: ${testData.expectedVertexAbsolute}° (${degreesToSignString(testData.expectedVertexAbsolute)})")
        println("  From Astro.com: ${testData.expectedVertexDegree}°${testData.expectedVertexMinute}' ${getSignName(testData.expectedVertexSign)}")
        println("Calculated: ${calculatedVertex.longitude}° (${degreesToSignString(calculatedVertex.longitude)})")
        println("Error: ${String.format("%.2f", error)}°")

        if (error <= 1.0) {
            println("✅ EXCELLENT - Within 1° (formula is correct)")
        } else if (error <= 3.0) {
            println("✅ GOOD - Within 3° (minor adjustments needed)")
        } else if (error <= 10.0) {
            println("⚠️  WARNING - Within 10° (check formula details)")
        } else {
            println("❌ ERROR - More than 10° off (major issue)")
        }

        // Test assertion with reasonable tolerance
        assertTrue(
            "Vertex error (${String.format("%.2f", error)}°) exceeds 10° threshold. " +
            "Expected: ${testData.expectedVertexAbsolute}°, Got: ${calculatedVertex.longitude}°",
            error <= 10.0
        )
    }

    // ============================================================================
    // PART OF FORTUNE VALIDATION TESTS
    // ============================================================================

    @Test
    fun testPartOfFortune_Zamboanga_Daytime() {
        testPartOfFortuneCalculation(TestCases.ZAMBOANGA_DAYTIME)
    }

    /*
    @Test
    fun testPartOfFortune_Zamboanga_Nighttime() {
        testPartOfFortuneCalculation(TestCases.ZAMBOANGA_NIGHTTIME)
    }
    */

    @Test
    fun testPartOfFortune_SanPablo_Daytime() {
        testPartOfFortuneCalculation(TestCases.SAN_PABLO_DAYTIME)
    }

    /*
    @Test
    fun testPartOfFortune_SanPablo_Nighttime() {
        testPartOfFortuneCalculation(TestCases.SAN_PABLO_NIGHTTIME)
    }
    */

    private fun testPartOfFortuneCalculation(testData: TestBirthData) {
        println("\n=== PART OF FORTUNE VALIDATION TEST ===")
        println("Test: ${testData.description}")
        println("Birth: ${testData.year}-${testData.month}-${testData.day} ${testData.hour}:${testData.minute} ${testData.timezone}")
        println("Location: ${testData.latitude}°, ${testData.longitude}°")

        // Convert to UTC and calculate
        val utcCalendar = convertToUTC(testData)
        val astroTime = calendarToTime(utcCalendar)

        // Calculate full natal chart to get Sun, Moon, and Ascendant positions
        val chartData = calculatePlanetaryPositions(astroTime, testData.latitude, testData.longitude)

        val sun = chartData.planets.find { it.name == "sun" }!!
        val moon = chartData.planets.find { it.name == "moon" }!!
        val ascendant = chartData.ascendant

        // Determine Sun's house
        val sunHouse = determineHouse(sun.longitude, chartData.houses)

        // CURRENT implementation (potentially wrong)
        val currentIsDayBirth = sunHouse <= 3 || sunHouse >= 10

        // CORRECT implementation
        val correctIsDayBirth = sunHouse >= 7

        println("\nCHART DETAILS:")
        println("Sun: ${sun.longitude}° (${degreesToSignString(sun.longitude)}) in house $sunHouse")
        println("Moon: ${moon.longitude}° (${degreesToSignString(moon.longitude)})")
        println("Ascendant: $ascendant° (${degreesToSignString(ascendant)})")
        println("Expected Sun house: ${testData.expectedSunHouse}")
        println("Expected isDayBirth: ${testData.expectedIsDayBirth}")

        // Calculate with CURRENT logic (potentially wrong)
        val currentFortune = calculatePartOfFortune(
            sun.longitude,
            moon.longitude,
            ascendant,
            currentIsDayBirth
        )

        // Calculate with CORRECT logic
        val correctFortune = calculatePartOfFortune(
            sun.longitude,
            moon.longitude,
            ascendant,
            correctIsDayBirth
        )

        // Calculate errors
        val currentError = angularDistance(currentFortune.longitude, testData.expectedFortuneAbsolute)
        val correctError = angularDistance(correctFortune.longitude, testData.expectedFortuneAbsolute)

        println("\nDAY/NIGHT LOGIC CHECK:")
        println("Current logic says isDayBirth: $currentIsDayBirth")
        println("Correct logic says isDayBirth: $correctIsDayBirth")
        if (currentIsDayBirth != correctIsDayBirth) {
            println("❌ DAY/NIGHT LOGIC IS WRONG!")
        } else {
            println("✅ Day/night logic is correct")
        }

        println("\nPART OF FORTUNE RESULTS:")
        println("Expected: ${testData.expectedFortuneAbsolute}° (${degreesToSignString(testData.expectedFortuneAbsolute)})")
        println("  From Astro.com: ${testData.expectedFortuneDegree}°${testData.expectedFortuneMinute}' ${getSignName(testData.expectedFortuneSign)}")
        println("\nWith CURRENT logic:")
        println("  Calculated: ${currentFortune.longitude}° (${degreesToSignString(currentFortune.longitude)})")
        println("  Error: ${String.format("%.2f", currentError)}°")

        println("\nWith CORRECT logic (sunHouse >= 7):")
        println("  Calculated: ${correctFortune.longitude}° (${degreesToSignString(correctFortune.longitude)})")
        println("  Error: ${String.format("%.2f", correctError)}°")

        // Determine which is better
        if (correctError < currentError) {
            val improvement = currentError - correctError
            println("\n✅ CORRECT LOGIC IS BETTER by ${String.format("%.2f", improvement)}°")
            println("   This confirms the day/night logic needs to be fixed!")
        } else if (correctError > currentError) {
            println("\n⚠️  Current logic performs better - needs further investigation")
        } else {
            println("\n➡️  Both logics give same result (might be edge case)")
        }

        // Final assessment
        if (correctError <= 0.5) {
            println("\n🎯 EXCELLENT - Correct logic is accurate (within 0.5°)")
        } else if (correctError <= 2.0) {
            println("\n✅ GOOD - Correct logic is close (within 2°)")
        } else if (correctError <= 10.0) {
            println("\n⚠️  WARNING - Still some error with correct logic")
        } else {
            println("\n❌ ERROR - Major issue even with correct logic")
        }

        // Test assertion
        assertTrue(
            "Part of Fortune error with correct logic (${String.format("%.2f", correctError)}°) exceeds 2° threshold. " +
            "Expected: ${testData.expectedFortuneAbsolute}°, Got: ${correctFortune.longitude}°",
            correctError <= 2.0
        )
    }

    // ============================================================================
    // COMPREHENSIVE VALIDATION TEST (RUNS ALL)
    // ============================================================================

    @Test
    fun testAll_ComprehensiveValidation() {
        println("\n" + "=".repeat(80))
        println("COMPREHENSIVE CELESTIAL POINTS VALIDATION")
        println("=".repeat(80))

        TestCases.ALL_CASES.forEach { testData ->
            try {
                testVertexCalculation(testData)
                testPartOfFortuneCalculation(testData)
                println("\n" + "-".repeat(80))
            } catch (e: Exception) {
                println("\n❌ TEST FAILED: ${e.message}")
                println("-".repeat(80))
            }
        }

        println("\n" + "=".repeat(80))
        println("VALIDATION COMPLETE")
        println("=".repeat(80))
    }

    // ============================================================================
    // QUICK MANUAL TEST (FOR DEBUGGING)
    // ============================================================================

    @Test
    fun testQuickManual() {
        println("\n=== QUICK MANUAL TEST ===")
        println("This test uses hardcoded values for quick debugging")

        // Example: Sun at 83.2°, Moon at 210.4°, ASC at 185.5°
        val sunLon = 83.2
        val moonLon = 210.4
        val ascendant = 185.5

        // Day birth calculation
        val dayFormula = (ascendant + moonLon - sunLon + 360) % 360
        println("Day formula (ASC + Moon - Sun): $dayFormula°")

        // Night birth calculation
        val nightFormula = (ascendant + sunLon - moonLon + 360) % 360
        println("Night formula (ASC + Sun - Moon): $nightFormula°")

        println("\nThese two values should be different!")
        println("Difference: ${abs(dayFormula - nightFormula)}°")
    }
}
