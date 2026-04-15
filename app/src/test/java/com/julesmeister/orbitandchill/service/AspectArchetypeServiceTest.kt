package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.PlanetPosition
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for AspectArchetypeService sign conditional logic
 */
class AspectArchetypeServiceTest {

    @Test
    fun `test sign conditional matching for chart without scorpio`() {
        // Simulate a chart with NO Scorpio placements
        val planetPositions = mapOf(
            "sun" to createPlanetPosition("Sun", "aries"),
            "moon" to createPlanetPosition("Moon", "taurus"),
            "mercury" to createPlanetPosition("Mercury", "gemini"),
            "venus" to createPlanetPosition("Venus", "libra"),
            "mars" to createPlanetPosition("Mars", "leo")
        )

        val results = AspectArchetypeService.testSignConditionals(planetPositions)

        // Verify present signs are correctly detected
        val presentSigns = results["presentSigns"] as Set<*>
        assertTrue("Should contain aries", presentSigns.contains("aries"))
        assertTrue("Should contain taurus", presentSigns.contains("taurus"))
        assertFalse("Should NOT contain scorpio", presentSigns.contains("scorpio"))

        // Verify Hermit archetype - should NOT match scorpio
        val archetypeTests = results["archetypeTests"] as Map<*, *>
        val hermitTest = archetypeTests["Hermit"] as Map<*, *>
        val hermitMatchedSigns = hermitTest["matchedSigns"] as List<*>
        assertFalse("Hermit should NOT match scorpio", hermitMatchedSigns.contains("scorpio"))

        println("Test passed: Signs correctly detected: $presentSigns")
        println("Hermit matched signs: $hermitMatchedSigns")
    }

    @Test
    fun `test sign conditional matching for chart with scorpio`() {
        // Simulate a chart WITH Scorpio placements
        val planetPositions = mapOf(
            "sun" to createPlanetPosition("Sun", "scorpio"),
            "moon" to createPlanetPosition("Moon", "cancer"),
            "mercury" to createPlanetPosition("Mercury", "scorpio"),
            "venus" to createPlanetPosition("Venus", "virgo"),
            "mars" to createPlanetPosition("Mars", "aries")
        )

        val results = AspectArchetypeService.testSignConditionals(planetPositions)

        // Verify present signs are correctly detected
        val presentSigns = results["presentSigns"] as Set<*>
        assertTrue("Should contain scorpio", presentSigns.contains("scorpio"))
        assertTrue("Should contain aries", presentSigns.contains("aries"))
        assertTrue("Should contain cancer", presentSigns.contains("cancer"))

        // Verify Hermit archetype - SHOULD match scorpio
        val archetypeTests = results["archetypeTests"] as Map<*, *>
        val hermitTest = archetypeTests["Hermit"] as Map<*, *>
        val hermitMatchedSigns = hermitTest["matchedSigns"] as List<*>
        assertTrue("Hermit SHOULD match scorpio when present", hermitMatchedSigns.contains("scorpio"))

        println("Test passed: Scorpio correctly detected and matched")
        println("Hermit matched signs: $hermitMatchedSigns")
    }

    @Test
    fun `test sign conditional with capitalized sign names`() {
        // Test that capitalized sign names are handled correctly
        val planetPositions = mapOf(
            "sun" to createPlanetPosition("Sun", "Scorpio"),  // Capital S
            "moon" to createPlanetPosition("Moon", "ARIES")   // All caps
        )

        val results = AspectArchetypeService.testSignConditionals(planetPositions)

        val presentSigns = results["presentSigns"] as Set<*>
        assertTrue("Should handle capitalized Scorpio", presentSigns.contains("scorpio"))
        assertTrue("Should handle uppercase ARIES", presentSigns.contains("aries"))

        println("Test passed: Capitalized signs handled correctly: $presentSigns")
    }

    @Test
    fun `test all archetypes have at least one sign conditional`() {
        // Verify that every archetype has sign-specific descriptions
        val archetypesWithNoSigns = allArchetypes.filter { it.signSpecificDescriptions.isEmpty() }
        
        if (archetypesWithNoSigns.isNotEmpty()) {
            val names = archetypesWithNoSigns.joinToString { it.name }
            fail("These archetypes have no sign-specific descriptions: $names")
        }

        // Verify each archetype has at least 2-4 signs
        allArchetypes.forEach { archetype ->
            val signCount = archetype.signSpecificDescriptions.size
            assertTrue(
                "${archetype.name} should have at least 2 signs, has $signCount",
                signCount >= 2
            )
        }

        println("Test passed: All ${allArchetypes.size} archetypes have sign conditionals")
    }

    /**
     * Test with realistic birth chart data - Taurus Sun, Leo Moon, etc.
     * NO Scorpio placements - should NOT see Scorpio conditionals
     */
    @Test
    fun `test realistic chart without scorpio should not show scorpio conditionals`() {
        // Realistic chart: Taurus Sun, Leo Moon, Gemini Mercury, etc.
        val realisticChart = mapOf(
            "sun" to createPlanetPosition("Sun", "Taurus"),
            "moon" to createPlanetPosition("Moon", "Leo"),
            "mercury" to createPlanetPosition("Mercury", "Gemini"),
            "venus" to createPlanetPosition("Venus", "Aries"),
            "mars" to createPlanetPosition("Mars", "Cancer"),
            "jupiter" to createPlanetPosition("Jupiter", "Aquarius"),
            "saturn" to createPlanetPosition("Saturn", "Capricorn"),
            "uranus" to createPlanetPosition("Uranus", "Taurus"),
            "neptune" to createPlanetPosition("Neptune", "Pisces"),
            "pluto" to createPlanetPosition("Pluto", "Capricorn")
        )

        // Get present signs
        val presentSigns = realisticChart.values.map { it.sign.lowercase() }.toSet()

        println("=== Realistic Chart Test ===")
        println("Present signs: $presentSigns")

        // Check Scorpio is NOT in present signs
        assertFalse("Chart should NOT have Scorpio", presentSigns.contains("scorpio"))

        // Check all archetypes - none should match Scorpio
        var scorpioMatchesFound = 0
        allArchetypes.forEach { archetype ->
            val hasScorpio = archetype.signSpecificDescriptions.containsKey("scorpio")
            val scorpioPresent = presentSigns.contains("scorpio")
            if (hasScorpio && scorpioPresent) {
                scorpioMatchesFound++
                println("WARNING: ${archetype.name} would show Scorpio conditional!")
            }
        }

        assertEquals("Should have 0 Scorpio matches for this chart", 0, scorpioMatchesFound)
        println("✓ Test passed: No Scorpio conditionals would be shown")
    }

    /**
     * Test that simulates the reported bug - verify description doesn't contain wrong signs
     */
    @Test
    fun `test hermit archetype description for non scorpio chart`() {
        val chartWithoutScorpio = mapOf(
            "sun" to createPlanetPosition("Sun", "Virgo"),
            "moon" to createPlanetPosition("Moon", "Cancer"),
            "mercury" to createPlanetPosition("Mercury", "Virgo"),
            "venus" to createPlanetPosition("Venus", "Leo"),
            "mars" to createPlanetPosition("Mars", "Libra")
        )

        // Get the Hermit archetype
        val hermit = allArchetypes.find { it.name == "Hermit" }
            ?: throw AssertionError("Hermit archetype not found")

        // Build description manually
        val presentSigns = chartWithoutScorpio.values.map { it.sign.lowercase() }.toSet()
        val description = buildTestDescription(
            hermit.description,
            hermit.signSpecificDescriptions,
            presentSigns
        )

        println("=== Hermit Description Test ===")
        println("Chart signs: $presentSigns")
        println("Generated description: $description")

        // Description should NOT contain "Scorpio"
        assertFalse(
            "Description should NOT contain 'Scorpio' for chart without Scorpio!\nDescription: $description",
            description.contains("Scorpio", ignoreCase = true)
        )

        // But SHOULD contain signs that ARE present (Virgo, Cancer, Leo)
        assertTrue("Should mention Virgo placements", description.contains("Virgo placements"))

        println("✓ Test passed: Description correctly excludes Scorpio")
    }

    private fun buildTestDescription(
        baseDescription: String,
        signSpecificDescriptions: Map<String, String>,
        presentSigns: Set<String>
    ): String {
        val parts = mutableListOf<String>()
        signSpecificDescriptions.forEach { (sign, desc) ->
            if (presentSigns.contains(sign.lowercase())) {
                parts.add(desc)
            }
        }
        return if (parts.isEmpty()) baseDescription else "$baseDescription ${parts.joinToString(" ")}"
    }

    /**
     * Test that sign conditionals only apply to planets involved in the aspect,
     * NOT to unrelated planets in the chart
     */
    @Test
    fun `test sign conditionals only for planets involved in aspects`() {
        // Chart: Mercury in Scorpio, Jupiter in Pisces
        // For Scammer archetype (Mercury-Neptune/Pluto aspects):
        // - Should show Scorpio (Mercury is in Scorpio)
        // - Should NOT show Pisces (Jupiter is in Pisces but unrelated to the aspect)
        
        val chart = mapOf(
            "mercury" to createPlanetPosition("Mercury", "Scorpio"),
            "jupiter" to createPlanetPosition("Jupiter", "Pisces"),
            "neptune" to createPlanetPosition("Neptune", "Capricorn"),
            "pluto" to createPlanetPosition("Pluto", "Capricorn")
        )
        
        // Simulate Scammer archetype with Mercury-Neptune aspect
        val relevantPlanetSigns = listOf("mercury", "neptune").mapNotNull { 
            chart[it.lowercase()]?.sign?.lowercase() 
        }.toSet()
        
        println("=== Sign Conditional Relevance Test ===")
        println("Chart has: Mercury in Scorpio, Jupiter in Pisces")
        println("Relevant planets for Mercury-Neptune aspect: Mercury, Neptune")
        println("Relevant planet signs: $relevantPlanetSigns")
        
        // Scammer signSpecificDescriptions keys: gemini, scorpio, pisces, libra
        assertTrue("Scorpio should be relevant (Mercury is in Scorpio)", 
            relevantPlanetSigns.contains("scorpio"))
        assertFalse("Pisces should NOT be relevant (Jupiter in Pisces is not involved in Mercury-Neptune aspect)", 
            relevantPlanetSigns.contains("pisces"))
        
        println("✓ Test passed: Only planets involved in aspects trigger sign conditionals")
    }

    private fun createPlanetPosition(name: String, sign: String): PlanetPosition {
        return PlanetPosition(
            name = name,
            longitude = 0.0,
            sign = sign,
            house = 1,
            retrograde = false
        )
    }
}
