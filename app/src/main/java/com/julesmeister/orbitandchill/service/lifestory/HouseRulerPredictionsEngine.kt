package com.julesmeister.orbitandchill.service.lifestory

/**
 * House Ruler Predictions Engine
 * 
 * Contains all prediction generation logic separated from the main analyzer
 * to keep file sizes under 300 lines.
 */

/**
 * Generate the single core prediction for "Ruler of X in Y" format
 */
internal fun generateCorePrediction(ruledHouse: Int, rulerPlanet: String, placementHouse: Int): String {
    // Get base prediction from ruler placement
    val basePrediction = getBasePrediction(ruledHouse, placementHouse)
    
    // Add planet-specific flavor
    return addPlanetFlavor(basePrediction, rulerPlanet, ruledHouse, placementHouse)
}

/**
 * Personalize prediction based on ruler condition
 */
internal fun personalizeByCondition(
    basePrediction: String,
    condition: RulerCondition,
    rulerPlanet: String,
    placement: RulerPlacement,
    chartData: com.julesmeister.orbitandchill.data.NatalChartData
): String {
    val conditionModifier = when (condition) {
        RulerCondition.VERY_STRONG -> when (rulerPlanet) {
            "Jupiter", "Venus" -> " This brings exceptional fortune and blessing."
            "Sun", "Moon" -> " This manifests with great success and visibility."
            "Mercury" -> " This brings skill, recognition, and favorable outcomes."
            "Saturn" -> " This builds lasting success through discipline and mastery."
            "Mars" -> " This brings powerful achievement through focused action."
            else -> " This manifests with great strength and success."
        }
        RulerCondition.STRONG -> when (rulerPlanet) {
            "Jupiter", "Venus" -> " This brings good fortune and positive outcomes."
            "Sun", "Moon" -> " This manifests successfully with natural flow."
            "Mercury" -> " This operates effectively with skill and adaptability."
            "Saturn" -> " This builds steadily toward solid achievement."
            "Mars" -> " This achieves results through determined effort."
            else -> " This manifests with strength and favorable results."
        }
        RulerCondition.MODERATE -> " This operates with normal, balanced outcomes."
        RulerCondition.WEAK -> when (rulerPlanet) {
            "Saturn" -> " This requires patience and persistent effort over time."
            "Mars" -> " This faces delays that test and ultimately strengthen resolve."
            "Jupiter" -> " This brings modest growth through steady application."
            else -> " This requires extra effort and careful cultivation."
        }
        RulerCondition.AFFLICTED -> {
            // Add specific affliction detail based on ruler planet
            val afflictionDetail = when (rulerPlanet) {
                "Saturn" -> " Delays, restrictions, or challenges from authority figures require careful navigation."
                "Mars" -> " Conflict, accidents, or heated situations need strategic management."
                "Mercury" -> " Misunderstandings, communication issues, or technical problems require attention."
                "Venus" -> " Relationship difficulties or financial strain calls for wise choices."
                "Jupiter" -> " Overexpansion or misplaced optimism leads to necessary corrections."
                "Sun" -> " Ego conflicts or authority challenges require humility and patience."
                "Moon" -> " Emotional instability or fluctuating circumstances need grounding."
                else -> " Challenges test resilience and build character through adversity."
            }
            " This area faces significant tests." + afflictionDetail
        }
    }
    
    return basePrediction + conditionModifier
}

/**
 * Get base prediction for ruler placement (Ruler of X in Y)
 */
private fun getBasePrediction(ruledHouse: Int, placementHouse: Int): String {
    val predictions = mapOf(
        // Ruler of 1st in each house
        (1 to 1) to "Your life centers on self-development and personal identity",
        (1 to 2) to "Your personal path builds resources and self-worth",
        (1 to 3) to "Communication and learning drive your growth",
        (1 to 4) to "Home and family foundations shape your identity",
        (1 to 5) to "Creativity, pleasure, and self-expression define you",
        (1 to 6) to "Service and daily work become central to who you are",
        (1 to 7) to "Partnerships and relationships shape your personal path",
        (1 to 8) to "Transformation and shared resources mark your life journey",
        (1 to 9) to "Travel, wisdom, and higher learning expand your identity",
        (1 to 10) to "Career and public achievement become your primary focus",
        (1 to 11) to "Social connections and community involvement define you",
        (1 to 12) to "Solitude, hidden matters, and spiritual pursuits shape your path",
        
        // Ruler of 2nd in each house
        (2 to 1) to "Your personal efforts generate resources and income",
        (2 to 2) to "Resources accumulate through steady, focused effort",
        (2 to 3) to "Skills, communication, and commerce build your wealth",
        (2 to 4) to "Property, land, and family provide financial foundation",
        (2 to 5) to "Creative ventures and speculation bring income",
        (2 to 6) to "Daily work and service generate your resources",
        (2 to 7) to "Partnerships contribute to your financial wellbeing",
        (2 to 8) to "Inheritance and investments benefit your resources",
        (2 to 9) to "Foreign connections and publishing bring resources",
        (2 to 10) to "Career achievement generates income and wealth",
        (2 to 11) to "Friends and networks provide financial opportunities",
        (2 to 12) to "Hidden sources or institutions affect your resources",
        
        // Ruler of 3rd in each house
        (3 to 1) to "Your identity and presence influence communication and siblings",
        (3 to 2) to "Resources and values connect with skills and short journeys",
        (3 to 3) to "Strong communication skills and sibling bonds define this area",
        (3 to 4) to "Home and family ties influence sibling relationships",
        (3 to 5) to "Creative expression connects with communication",
        (3 to 6) to "Daily routines involve siblings or communication",
        (3 to 7) to "Partnerships and negotiations shape sibling relationships",
        (3 to 8) to "Shared resources affect siblings and communication",
        (3 to 9) to "Travel and higher learning expand communication",
        (3 to 10) to "Career influences sibling matters and communication",
        (3 to 11) to "Friends connect with siblings and communication",
        (3 to 12) to "Hidden matters or distance affect sibling relationships",
        
        // Ruler of 4th in each house
        (4 to 1) to "Your identity is deeply rooted in home and family",
        (4 to 2) to "Resources connect with property and family",
        (4 to 3) to "Communication relates to home and family matters",
        (4 to 4) to "Strong home foundations and family ties define this area",
        (4 to 5) to "Home becomes a place of creativity and children",
        (4 to 6) to "Daily work affects home life",
        (4 to 7) to "Partnerships shape your home and living situation",
        (4 to 8) to "Inheritance affects home and family",
        (4 to 9) to "Foreign connections influence home environment",
        (4 to 10) to "Career affects home and family",
        (4 to 11) to "Friends connect with home life",
        (4 to 12) to "Home life involves solitude or hidden matters",
        
        // Ruler of 5th in each house
        (5 to 1) to "Your identity centers on creativity, children, and pleasure",
        (5 to 2) to "Resources connect with children and creative ventures",
        (5 to 3) to "Skills relate to children and pleasure",
        (5 to 4) to "Home supports creativity and children",
        (5 to 5) to "Strong creative expression defines this area",
        (5 to 6) to "Daily work involves children or creative pursuits",
        (5 to 7) to "Partnerships shape experiences with children",
        (5 to 8) to "Transformation affects children",
        (5 to 9) to "Travel expands creative pursuits",
        (5 to 10) to "Career influences children and creativity",
        (5 to 11) to "Friends support creative endeavors",
        (5 to 12) to "Hidden dimensions affect children and pleasure",
        
        // Ruler of 6th in each house
        (6 to 1) to "Your identity centers on service and daily work",
        (6 to 2) to "Resources connect with health and service work",
        (6 to 3) to "Skills relate to daily work",
        (6 to 4) to "Home affects health and service",
        (6 to 5) to "Creative work connects with service",
        (6 to 6) to "Strong focus on health and daily routines",
        (6 to 7) to "Partnerships shape working relationships",
        (6 to 8) to "Transformation affects health and service",
        (6 to 9) to "Travel influences service work",
        (6 to 10) to "Career connects with service work",
        (6 to 11) to "Friends support daily work",
        (6 to 12) to "Hidden matters or institutions indicated",
        
        // Ruler of 7th in each house
        (7 to 1) to "Your identity is defined through partnerships",
        (7 to 2) to "Resources connect with marriage",
        (7 to 3) to "Communication relates to partnerships",
        (7 to 4) to "Home supports marriage",
        (7 to 5) to "Love connects with partnerships",
        (7 to 6) to "Daily work affects partnerships",
        (7 to 7) to "Strong partnership focus defines this area",
        (7 to 8) to "Transformation deeply affects partnerships",
        (7 to 9) to "Foreigners influence partnerships",
        (7 to 10) to "Career connects with marriage",
        (7 to 11) to "Friends support partnerships",
        (7 to 12) to "Hidden matters affect partnerships",
        
        // Ruler of 8th in each house
        (8 to 1) to "Your identity undergoes significant transformation",
        (8 to 2) to "Resources transform through inheritance",
        (8 to 3) to "Communication affected by transformation",
        (8 to 4) to "Home experiences deep change",
        (8 to 5) to "Children connect with transformation",
        (8 to 6) to "Health affected by crisis",
        (8 to 7) to "Partnerships involve deep transformation",
        (8 to 8) to "Intense focus on transformation",
        (8 to 9) to "Travel expands through transformation",
        (8 to 10) to "Career transforms significantly",
        (8 to 11) to "Friends affected by transformation",
        (8 to 12) to "Hidden matters mark transformation",
        
        // Ruler of 9th in each house
        (9 to 1) to "Your identity expands through travel and wisdom",
        (9 to 2) to "Resources connect with foreign matters",
        (9 to 3) to "Skills relate to travel",
        (9 to 4) to "Home supports foreign connections",
        (9 to 5) to "Children connect with travel",
        (9 to 6) to "Daily work involves foreign elements",
        (9 to 7) to "Partnerships with foreigners",
        (9 to 8) to "Transformation through wisdom",
        (9 to 9) to "Strong focus on travel and higher learning",
        (9 to 10) to "Career connects with foreign matters",
        (9 to 11) to "Friends support travel",
        (9 to 12) to "Spiritual pursuits mark this area",
        
        // Ruler of 10th in each house
        (10 to 1) to "Your identity becomes your career",
        (10 to 2) to "Resources connect with career",
        (10 to 3) to "Skills drive career success",
        (10 to 4) to "Home supports career",
        (10 to 5) to "Creative work connects with career",
        (10 to 6) to "Service builds career",
        (10 to 7) to "Partnerships shape career",
        (10 to 8) to "Transformation affects career",
        (10 to 9) to "Travel expands career",
        (10 to 10) to "Strong career focus defines this area",
        (10 to 11) to "Friends support career",
        (10 to 12) to "Hidden work indicated",
        
        // Ruler of 11th in each house
        (11 to 1) to "Your identity connects with friends",
        (11 to 2) to "Resources connect with friendships",
        (11 to 3) to "Communication relates to friendships",
        (11 to 4) to "Home supports friendships",
        (11 to 5) to "Children connect with social circles",
        (11 to 6) to "Daily work relates to friendships",
        (11 to 7) to "Partnerships shape friendships",
        (11 to 8) to "Transformation affects friendships",
        (11 to 9) to "Travel expands through friendships",
        (11 to 10) to "Career connects with social networks",
        (11 to 11) to "Strong focus on friends and hopes",
        (11 to 12) to "Hidden friendships indicated",
        
        // Ruler of 12th in each house
        (12 to 1) to "Your identity involves solitude and hidden matters",
        (12 to 2) to "Resources affected by hidden matters",
        (12 to 3) to "Communication involves secrets",
        (12 to 4) to "Home has hidden dimensions",
        (12 to 5) to "Children connect with hidden affairs",
        (12 to 6) to "Daily work involves institutions",
        (12 to 7) to "Partnerships have hidden dimensions",
        (12 to 8) to "Deep transformation through hidden matters",
        (12 to 9) to "Travel connects with spiritual matters",
        (12 to 10) to "Career involves hidden work",
        (12 to 11) to "Friends affected by hidden matters",
        (12 to 12) to "Deep focus on hidden and spiritual matters"
    )
    
    return predictions[ruledHouse to placementHouse] 
        ?: "House $ruledHouse matters manifest in life area $placementHouse"
}

/**
 * Add planet-specific flavor to prediction
 */
private fun addPlanetFlavor(base: String, planet: String, ruledHouse: Int, placementHouse: Int): String {
    // Most base predictions are already clear, but we can add specific flavor
    // based on the traditional significations of each planet
    return when (planet) {
        "Saturn" -> when (ruledHouse) {
            2, 8 -> base // Financial houses - Saturn adds structure/limits
            7 -> base.replace("partnerships", "committed partnerships with age or maturity differences")
            10 -> base.replace("career", "career built through steady effort and seniority")
            else -> base
        }
        "Jupiter" -> when (ruledHouse) {
            2, 8 -> base.replace("resources", "abundant resources")
            9 -> base.replace("travel", "extensive travel and wisdom")
            else -> base
        }
        "Mars" -> when (ruledHouse) {
            1, 6 -> base.replace("work", "active, competitive work")
            7 -> base.replace("partnerships", "dynamic, potentially challenging partnerships")
            else -> base
        }
        "Venus" -> when (ruledHouse) {
            2 -> base.replace("resources", "resources through beauty, art, or relationships")
            5, 7 -> base // Already pleasure/relationship focused
            else -> base
        }
        "Mercury" -> when (ruledHouse) {
            2 -> base.replace("skills", "intellectual skills and commerce")
            3 -> base.replace("communication", "skilled communication")
            else -> base
        }
        "Sun" -> when (ruledHouse) {
            1 -> base.replace("identity", "strong, visible identity")
            10 -> base.replace("career", "leadership career")
            else -> base
        }
        "Moon" -> when (ruledHouse) {
            1 -> base.replace("identity", "emotionally responsive identity")
            4 -> base // Already home-focused
            else -> base
        }
        else -> base
    }
}

/**
 * Generate timing note based on condition
 */
internal fun generateTimingNote(condition: RulerCondition, rulerPlanet: String, houseNum: Int): String {
    return when (condition) {
        RulerCondition.VERY_STRONG -> "Excellent timing for this life area"
        RulerCondition.STRONG -> "Favorable outcomes likely"
        RulerCondition.MODERATE -> "Mixed results, depend on transits"
        RulerCondition.WEAK -> when (rulerPlanet) {
            "Saturn" -> "Results come with patience and time"
            "Mars" -> "Proceed with strategic caution"
            else -> "Proceed with careful planning"
        }
        RulerCondition.AFFLICTED -> when (rulerPlanet) {
            "Saturn" -> "Significant delays or obstacles; prepare accordingly"
            "Mars" -> "Conflict or danger possible; strategic defense needed"
            else -> "Challenges require wisdom and preparation"
        }
    }
}

/**
 * Get traditional quote for house
 */
internal fun getTraditionalQuote(houseNum: Int): String? {
    return when (houseNum) {
        3 -> "Ruler of III well placed signifies increase of fortune before death, but inoperative signifies suffering."
        7 -> "Ruler of VII indicates the quality of marriage and partnerships."
        9 -> "Ruler of IX with foreigners and travel."
        8 -> "Ruler of VIII for death and transformation matters."
        else -> null
    }
}

/**
 * Build personalized summary based on strongest/afflicted rulers
 */
internal fun buildPersonalizedSummary(
    predictions: List<HouseRulerPrediction>,
    chartData: com.julesmeister.orbitandchill.data.NatalChartData
): String {
    val strongPredictions = predictions.filter { 
        it.condition == RulerCondition.VERY_STRONG || it.condition == RulerCondition.STRONG 
    }
    val afflictedPredictions = predictions.filter { 
        it.condition == RulerCondition.AFFLICTED 
    }
    
    return buildString {
        if (strongPredictions.isNotEmpty()) {
            val areas = strongPredictions.take(2).joinToString(" and ") { 
                it.ruledHouseName.split("(").first().trim() 
            }
            append("Strength in $areas indicates natural advantages. ")
        }
        
        if (afflictedPredictions.isNotEmpty()) {
            val area = afflictedPredictions.first().ruledHouseName.split("(").first().trim()
            append("Careful attention needed in $area.")
        }
        
        if (isEmpty()) {
            append("Balanced ruler placements indicate steady life development.")
        }
    }
}

/**
 * Build traditional advice summary
 */
internal fun buildTraditionalAdvice(predictions: List<HouseRulerPrediction>): String {
    val marriagePred = predictions.find { it.ruledHouse == 7 }
    val travelPred = predictions.find { it.ruledHouse == 9 }
    val thirdPred = predictions.find { it.ruledHouse == 3 }
    
    return buildString {
        append("Traditional guidance: ")
        
        marriagePred?.let {
            when (it.condition) {
                RulerCondition.VERY_STRONG, RulerCondition.STRONG -> 
                    append("Partnership timing favorable. ")
                RulerCondition.AFFLICTED -> 
                    append("Exercise caution in alliances. ")
                else -> {}
            }
        }
        
        travelPred?.let {
            when (it.condition) {
                RulerCondition.VERY_STRONG, RulerCondition.STRONG -> 
                    append("Travel is beneficial. ")
                RulerCondition.AFFLICTED, RulerCondition.WEAK -> 
                    append("Plan carefully for foreign ventures. ")
                else -> {}
            }
        }
        
        thirdPred?.let {
            if (it.condition == RulerCondition.AFFLICTED) {
                append("Prepare spiritually and practically for later years.")
            }
        }
    }.trim()
}

/**
 * Get house name with signification for display
 */
internal fun getHouseNameWithSignification(houseNum: Int): String {
    return when (houseNum) {
        1 -> "1st House (Self, Body)"
        2 -> "2nd House (Resources, Income)"
        3 -> "3rd House (Siblings, Communication, Death Timing)"
        4 -> "4th House (Home, Parents, End of Life)"
        5 -> "5th House (Children, Pleasure, Creativity)"
        6 -> "6th House (Health, Service, Daily Work)"
        7 -> "7th House (Marriage, Partnerships)"
        8 -> "8th House (Death, Transformation, Others' Resources)"
        9 -> "9th House (Travel, Foreigners, Wisdom)"
        10 -> "10th House (Career, Status, Authority)"
        11 -> "11th House (Friends, Hopes, Benefactors)"
        12 -> "12th House (Hidden Matters, Secrets)"
        else -> "${houseNum}th House"
    }
}
