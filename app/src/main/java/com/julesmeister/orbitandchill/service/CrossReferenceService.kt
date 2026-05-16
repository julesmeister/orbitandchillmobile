package com.julesmeister.orbitandchill.service

/**
 * Cross-Reference Service for Interpretations
 * 
 * Connects related interpretations across different domains (signs, houses, aspects, dignities)
 * so users can explore related topics and understand how different chart factors interact.
 * 
 * This creates a web of interconnected interpretations rather than isolated readings.
 */
object CrossReferenceService {

    /**
     * Get related interpretations for a planet in a sign
     */
    fun getRelatedForPlanetInSign(planet: String, sign: String): List<CrossReference> {
        val references = mutableListOf<CrossReference>()
        val p = planet.lowercase()
        val s = sign.lowercase()
        
        // Related aspects involving this planet
        references.add(CrossReference(
            type = "aspects",
            title = "$planet Aspects",
            description = "How $planet interacts with other planets in your chart"
        ))
        
        // Related house placements
        references.add(CrossReference(
            type = "houses",
            title = "$planet in Houses",
            description = "How $planet expresses in different life areas"
        ))
        
        // Related dignity information
        val dignity = DignityInterpretationService.getDignity(p, s)
        if (dignity != null) {
            val dignityName = when (dignity) {
                DignityType.DOMICILE -> "Domicile"
                DignityType.EXALTATION -> "Exalted"
                DignityType.DETRIMENT -> "Detriment"
                DignityType.FALL -> "Fall"
            }
            references.add(CrossReference(
                type = "dignity",
                title = "$planet $dignityName in $sign",
                description = "How ${dignityName.lowercase()} affects $planet's expression"
            ))
        }
        
        // Related sign on house cusp
        references.add(CrossReference(
            type = "house_cusp",
            title = "$sign on House Cusps",
            description = "How $sign energy influences different life areas when on house cusps"
        ))
        
        return references
    }

    /**
     * Get related interpretations for a planet in a house
     */
    fun getRelatedForPlanetInHouse(planet: String, house: Int): List<CrossReference> {
        val references = mutableListOf<CrossReference>()
        val p = planet.lowercase()
        
        // Related sign placements
        references.add(CrossReference(
            type = "signs",
            title = "$planet in Signs",
            description = "How $planet expresses through different zodiac signs"
        ))
        
        // Related aspects
        references.add(CrossReference(
            type = "aspects",
            title = "$planet Aspects",
            description = "How $planet interacts with other planets"
        ))
        
        // Related house cusp interpretations
        references.add(CrossReference(
            type = "house_cusp",
            title = "House $house Cusp Signs",
            description = "How different signs on the ${house}th house cusp modify this placement"
        ))
        
        return references
    }

    /**
     * Get related interpretations for an aspect
     */
    fun getRelatedForAspect(planet1: String, planet2: String, aspect: String): List<CrossReference> {
        val references = mutableListOf<CrossReference>()
        val p1 = planet1.lowercase()
        val p2 = planet2.lowercase()
        val a = aspect.lowercase()
        
        // Related sign placements for both planets
        references.add(CrossReference(
            type = "signs",
            title = "$planet1 and $planet2 in Signs",
            description = "How the signs modify this $planet1-$planet2 $aspect aspect"
        ))
        
        // Related house placements
        references.add(CrossReference(
            type = "houses",
            title = "$planet1 and $planet2 in Houses",
            description = "How house positions affect this aspect's expression"
        ))
        
        // Related dignity information
        references.add(CrossReference(
            type = "dignity",
            title = "Planetary Dignities",
            description = "How essential dignities strengthen or weaken this aspect"
        ))
        
        return references
    }

    /**
     * Get related interpretations for a dignity
     */
    fun getRelatedForDignity(planet: String, sign: String, dignityType: DignityType): List<CrossReference> {
        val references = mutableListOf<CrossReference>()
        val p = planet.lowercase()
        val s = sign.lowercase()
        
        // Related planet in sign interpretation
        references.add(CrossReference(
            type = "signs",
            title = "$planet in $sign",
            description = "Detailed interpretation of $planet in $sign"
        ))
        
        // Related aspects
        val dignityName = when (dignityType) {
            DignityType.DOMICILE -> "domicile"
            DignityType.EXALTATION -> "exalted"
            DignityType.DETRIMENT -> "detriment"
            DignityType.FALL -> "fall"
        }
        references.add(CrossReference(
            type = "aspects",
            title = "$planet Aspects",
            description = "How $planet's $dignityName state affects its aspects"
        ))
        
        return references
    }

    /**
     * Get all cross-references for a complete chart reading
     */
    fun getChartCrossReferences(chartData: com.julesmeister.orbitandchill.data.NatalChartData): List<CrossReference> {
        val references = mutableListOf<CrossReference>()
        
        // Add references for major chart factors
        val planets = chartData.planets.filter { it.name.lowercase() in listOf("sun", "moon", "mercury", "venus", "mars") }
        
        planets.forEach { planet ->
            references.add(CrossReference(
                type = "planet_sign",
                title = "${planet.name} in ${planet.sign}",
                description = "How ${planet.name.toLowerCase()} expresses through ${planet.sign.toLowerCase()}"
            ))
            references.add(CrossReference(
                type = "planet_house",
                title = "${planet.name} in House ${planet.house}",
                description = "How ${planet.name.toLowerCase()} influences the ${planet.house}th house area of life"
            ))
        }
        
        // Add references for major aspects
        chartData.aspects.take(5).forEach { aspect ->
            references.add(CrossReference(
                type = "aspect",
                title = "${aspect.planet1} ${aspect.aspect} ${aspect.planet2}",
                description = "The dynamic between ${aspect.planet1.toLowerCase()} and ${aspect.planet2.toLowerCase()}"
            ))
        }
        
        return references
    }
}

/**
 * Data class representing a cross-reference to related interpretations
 */
data class CrossReference(
    val type: String,        // "signs", "houses", "aspects", "dignity", "house_cusp", "planet_sign", "planet_house", "aspect"
    val title: String,       // Display title
    val description: String  // Brief description of the relationship
)
