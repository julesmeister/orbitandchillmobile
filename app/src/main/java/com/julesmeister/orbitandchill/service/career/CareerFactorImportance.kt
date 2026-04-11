package com.julesmeister.orbitandchill.service.career

/**
 * Dynamic importance weighting for career calculation factors.
 * Mirrors the logic in CareerImportanceLogic.
 * Separated from CareerPathCalculator for better maintainability.
 */
internal object CareerFactorImportance {

    /**
     * Factor types for dynamic importance weighting.
     */
    enum class FactorType {
        STELLIUM,           // CRITICAL - stelliums in career houses
        CAREER_RULER,       // MAJOR - MC ruler planet
        HOUSE_10,           // MAJOR - 10th house/MC
        ELEMENT,            // MAJOR - dominant element
        JUPITER,            // SUPPORTING - Jupiter expansion
        HOUSE_11,           // SUPPORTING - 11th house/networks
        PART_OF_FORTUNE,    // SUPPORTING - Part of Fortune
        WORK_STYLE,         // CONTEXTUAL - work style analysis
        INDIVIDUAL_PLANET,  // MINOR - individual planets in houses
        SIGN_CONFLICT       // PENALTY - career conflicts with sign preferences
    }

    /**
     * Dynamic importance weights based on chart analysis.
     */
    data class DynamicFactorImportance(
        val stelliumWeight: Float,
        val careerRulerWeight: Float,
        val house10Weight: Float,
        val elementWeight: Float,
        val jupiterWeight: Float,
        val house11Weight: Float,
        val partOfFortuneWeight: Float,
        val workStyleWeight: Float,
        val individualPlanetWeight: Float,
        val signConflictWeight: Float = 1.0f  // Consistent weight for sign conflicts
    )

    /**
     * Calculate dynamic importance weights based on chart analysis.
     */
    fun calculateDynamicFactorImportance(
        house10: HouseCareerAnalysis,
        house11: House11Analysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile,
        clusters: List<PlanetaryCluster>,
        jupiterCareer: JupiterCareerAnalysis
    ): DynamicFactorImportance {
        // Determine critical factors (stelliums)
        val hasStrongStellium = clusters.any { it.planets.size >= 4 && it.house in listOf(2, 6, 10, 11) }
        val hasStellium = clusters.any { it.planets.size >= 3 }
        val house10PlanetCount = house10.planetsInHouse.size

        // Stellium weight: 1.5-2.0x if critical, 1.2x if present, 1.0x if none
        val stelliumWeight = when {
            hasStrongStellium -> 2.0f
            hasStellium -> 1.5f
            else -> 1.0f
        }

        // House 10 weight: 1.5x if planets present, 1.2x if just sign emphasis
        val house10Weight = if (house10PlanetCount > 0) 1.5f else 1.2f

        // Career ruler weight: 1.3-1.5x based on influence score
        val careerRulerWeight = 1.0f + (careerRuler.influenceScore * 0.5f)

        // Element weight: 1.2-1.4x based on how dominant the element is
        val maxElement = maxOf(elementalProfile.fire, elementalProfile.earth, elementalProfile.air, elementalProfile.water)
        val elementWeight = 1.0f + (maxElement * 0.4f)

        // Jupiter weight: 1.4x if career ruler, 1.2x otherwise
        val jupiterWeight = if (jupiterCareer.isCareerRuler) 1.4f else 1.2f

        // House 11 weight: 1.2x if planets present, 1.0x otherwise
        val house11Weight = if (house11.planetsInHouse.isNotEmpty()) 1.2f else 1.0f

        // Part of Fortune weight: consistent 1.1x
        val partOfFortuneWeight = 1.1f

        // Work style weight: consistent 1.0x (contextual)
        val workStyleWeight = 1.0f

        // Individual planet weight: 0.8x (minor factor)
        val individualPlanetWeight = 0.8f

        return DynamicFactorImportance(
            stelliumWeight = stelliumWeight,
            careerRulerWeight = careerRulerWeight,
            house10Weight = house10Weight,
            elementWeight = elementWeight,
            jupiterWeight = jupiterWeight,
            house11Weight = house11Weight,
            partOfFortuneWeight = partOfFortuneWeight,
            workStyleWeight = workStyleWeight,
            individualPlanetWeight = individualPlanetWeight
        )
    }

    /**
     * Get the weight multiplier for a specific factor type.
     */
    fun DynamicFactorImportance.getWeightForFactorType(factorType: FactorType): Float {
        return when (factorType) {
            FactorType.STELLIUM -> stelliumWeight
            FactorType.CAREER_RULER -> careerRulerWeight
            FactorType.HOUSE_10 -> house10Weight
            FactorType.ELEMENT -> elementWeight
            FactorType.JUPITER -> jupiterWeight
            FactorType.HOUSE_11 -> house11Weight
            FactorType.PART_OF_FORTUNE -> partOfFortuneWeight
            FactorType.WORK_STYLE -> workStyleWeight
            FactorType.INDIVIDUAL_PLANET -> individualPlanetWeight
            FactorType.SIGN_CONFLICT -> signConflictWeight
        }
    }
}
