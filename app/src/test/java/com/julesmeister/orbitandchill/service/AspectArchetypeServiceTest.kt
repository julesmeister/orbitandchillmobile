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
