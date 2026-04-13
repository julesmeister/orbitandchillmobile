package com.julesmeister.orbitandchill.service.lifestory

/**
 * House Ruler Predictions Engine
 * 
 * Contains all prediction generation logic separated from the main analyzer
 * to keep file sizes under 300 lines.
 */

/**
 * Convert house number to Roman numeral
 */
private fun toRomanNumeral(num: Int): String {
    return when (num) {
        1 -> "I"
        2 -> "II"
        3 -> "III"
        4 -> "IV"
        5 -> "V"
        6 -> "VI"
        7 -> "VII"
        8 -> "VIII"
        9 -> "IX"
        10 -> "X"
        11 -> "XI"
        12 -> "XII"
        else -> num.toString()
    }
}

/**
 * Generate the single core prediction for "Ruler of X in Y" format
 * Using Muchery classical style with Roman numerals
 */
internal fun generateCorePrediction(ruledHouse: Int, rulerPlanet: String, placementHouse: Int): String {
    val ruledRoman = toRomanNumeral(ruledHouse)
    val placementRoman = toRomanNumeral(placementHouse)
    
    // Get base prediction from ruler placement
    val basePrediction = getBasePrediction(ruledHouse, placementHouse)
    
    // Format as "Ruler of X house in Y house: [prediction]"
    return "Ruler of $ruledRoman house in $placementRoman house: $basePrediction"
}

/**
 * Personalize prediction based on ruler condition - Muchery style
 */
internal fun personalizeByCondition(
    basePrediction: String,
    condition: RulerCondition,
    rulerPlanet: String,
    placement: RulerPlacement,
    chartData: com.julesmeister.orbitandchill.data.NatalChartData
): String {
    // Extract the core prediction text (after the colon)
    val coreText = if (basePrediction.contains(": ")) {
        basePrediction.substringAfter(": ")
    } else {
        basePrediction
    }
    
    val conditionVariation = when (condition) {
        RulerCondition.VERY_STRONG -> "Well placed signifies $coreText"
        RulerCondition.STRONG -> "Well placed signifies $coreText"
        RulerCondition.MODERATE -> "$coreText"
        RulerCondition.WEAK -> "This area requires patience and steady effort for $coreText"
        RulerCondition.AFFLICTED -> {
            val afflictionText = when (rulerPlanet) {
                "Saturn" -> "delays, restrictions, or obstacles"
                "Mars" -> "conflict, accidents, or heated situations"
                "Mercury" -> "misunderstandings, communication issues, or technical problems"
                "Venus" -> "relationship difficulties or financial strain"
                "Jupiter" -> "overexpansion or misplaced optimism"
                "Sun" -> "ego conflicts or authority challenges"
                "Moon" -> "emotional instability or fluctuating circumstances"
                else -> "challenges and tests"
            }
            "When inoperative or beheld by bad stars, it signifies $afflictionText"
        }
    }
    
    // Just return the condition variation (basePrediction already has Roman numerals)
    return basePrediction.replaceAfter(": ", conditionVariation)
}

/**
 * Get base prediction for ruler placement (Ruler of X in Y)
 * Based on Muchery (1927) and Rhetorius classical texts
 * Verbose style: full paragraphs with planet-specific details
 */
private fun getBasePrediction(ruledHouse: Int, placementHouse: Int): String {
    return when (ruledHouse to placementHouse) {
        // RULER OF I IN XI - Social individuals, health and success
        (1 to 11) -> """Social individuals, health and success. Ruler of I well placed signifies good health and vitality, but inoperative and beheld by bad stars, it signifies suffering. 
            
If Saturn is with the I, he causes suffering through cold, melancholy or chronic conditions. Mars causes harm through fevers, inflammations or accidents. Jupiter brings good health and vitality through proper regimen. Venus causes pleasure and enjoyment. Mercury gives mental agility and sound intellect. The Sun brings honor and vitality. The Moon gives fluctuating health according to her phases."""

        // RULER OF II IN XI - Expenditures for celebrations, friends and community  
        (2 to 11) -> """Expenditures for celebrations, friends and the community. If Saturn or Mars are with the II, V, VIII and XI, they harm livelihood and the accumulation of wealth. Loss is signified by the Ruler of the II, especially if inoperative or beheld by bad stars. 

Saturn causes loss from land, inheritance, old people, tombs, dead or worthless persons. Jupiter causes loss from superiors and public affairs. Mars causes loss from military affairs, wars, fires, lawsuits, fights or robbery. The Sun causes loss from the father, paternal relatives or on account of loans. Venus causes loss from affairs, graceful individuals or women. Mercury causes loss from education, lawsuits, inheritances, deception or separations. The Moon causes loss from the mother, or maternal relatives or suchlike persons."""

        // RULER OF III IN XI - Ruler of III well placed
        (3 to 11) -> """Ruler of III well placed signifies increase of fortune and authority before death, but inoperative and beheld by bad stars, it signifies suffering around that time.
            
If with fertile signs (Cancer, Scorpio, Pisces), it signifies many siblings. Conversely, if with infertile images (Aries, Gemini, Leo, Virgo, Sagittarius, Aquarius), it signifies few siblings or grief from such. Angular and with good stars upon the X makes them distinguished. With the VI or XII, it signifies enmity between the siblings or that the siblings are injured."""

        // RULER OF IV IN VII - Harmony at home, good death
        (4 to 7) -> """Harmony at home, good death or at home. Ruler of IV in the VII indicates that partnerships affect domestic life and that the end of life comes peacefully. 
            
When well placed and angular, it signifies inheritance of property and a peaceful home life. If inoperative and beheld by malefics, it indicates troubles at home, disputes over property, or difficulties with parents. Saturn here causes delays in inheritance or property from elders. Mars indicates disputes over land or home."""

        // RULER OF V IN XI - Cheerful and social individuals
        (5 to 11) -> """Cheerful and social individuals, wealth and reputation after death. Ruler of V in XI signifies pleasure derived from friendships and gain through social connections. 
            
Ruler of V or Children with Cancer, Scorpio or Pisces with V signifies many children. Conversely, if with infertile images, it signifies few children or grief from such. Angular and with good stars upon the X makes them distinguished. With the VI or XII, it signifies enmity or that the children are injured. If the Lot and the Ruler are in harmony with the Hour-Marker and the Lot of Fortune, the children will be dear to their parents, they will be attractive, inherit the patrimony, but if they are unconfigured or diametrical, they will be quarrelsome, trouble-makers, injurious and will not succeed to their patrimony. When Jupiter, Venus and Mercury are well configured, they signify brotherly affection and mutual respect amongst the children, but if they are unconfigured or diametrical, they will be quarrelsome and scheming."""

        // RULER OF VI IN XI - Ruler of VI when inoperative
        (6 to 11) -> """Ruler of VI when inoperative or beheld by bad stars signifies infirmities and accusations related to the image or the natural significations of the stars - Mars through fevers and lawsuits, Venus because of women, Mercury because of hearing, speech or throat impairments and similarly for the rest. 
            
If well placed, it signifies fortune before old age, or good relationship with subordinates. Angular and with good stars indicates service to the community brings honor. With the XII, it signifies hidden enemies amongst servants or subordinates."""

        // RULER OF VII IN XI - Good affairs and many friendships
        (7 to 11) -> """Good affairs and many friendships. Ruler of VII in XI signifies that partnerships and friendships are intertwined, and that social connections bring romantic opportunities.
            
Ruler of VII, Ruler of Affairs and Venus with changeable or double-bodied images (Gemini, Virgo, Sagittarius, Pisces) signify many affairs. When they are under the beams, it signifies grief from affairs, or it makes them hidden. When well placed with benefics, it indicates fortunate marriages through friends."""

        // RULER OF VIII IN XI - Gradual increase of property
        (8 to 11) -> """Gradual increase of property through inheritance or others' resources. Ruler of VIII in XI indicates inheritances coming through friends or community connections. 
            
When well placed, it signifies legacies from friends or gain through the death of associates. If inoperative and beheld by bad stars, it signifies loss through the death of friends or troubles concerning inheritances. Saturn here indicates inheritance from elders or property from the dead."""

        // RULER OF IX IN VIII - Ruler of IX when operative
        (9 to 8) -> """Ruler of IX when operative and beheld by good stars signifies good education and benefits from travel and foreigners. If inoperative and beheld by bad stars, it signifies misfortune in youth, dangers abroad or harm from foreign matters.
            
Death abroad is indicated if the Ruler of IX is afflicted and in the VIII, especially if Mars or Saturn are involved. Jupiter well placed here brings wisdom through transformation. The Sun indicates honor through foreign matters or teaching."""

        // RULER OF X IN XII - Toilsome occupation and adulthood
        (10 to 12) -> """Toilsome occupation and adulthood. Ruler of X in XII indicates a career involving hidden work, institutions, or that requires solitude. 
            
When inoperative and beheld by bad stars, it signifies loss of reputation, scandals, or career troubles. When well placed, it indicates success in secretive professions, hospitals, institutions, or foreign service. Saturn here brings authority through patience in hidden matters. Mars indicates military service or work in dangerous institutions."""

        // RULER OF XI IN XII - Injured friends
        (11 to 12) -> """Injured friends, or those who are harmed from hidden enemies. Ruler of XI in XII indicates that friends may become secret enemies or that friendships involve hidden agendas.
            
When inoperative and beheld by bad stars, it signifies betrayal by friends, hidden enemies masquerading as friends, or loss through associations. When well placed with benefics, it indicates charitable work, spiritual friendships, or secret benefactors."""

        // RULER OF XII IN VIII - Ruler of XII when inoperative  
        (12 to 8) -> """Ruler of XII when inoperative or beheld by bad stars signifies suffering and accusations related to the image or the natural significations of the stars, or from servants, and sometimes it indicates uprisings of the multitudes and the victory of hidden enemies.
            
Death may occur in institutions, prisons, or foreign lands. When well placed, it indicates transformation through spiritual work, hidden service to others, or inheritance through institutions."""

        // Additional key combinations - RULER OF I (Life, Body, Self)
        (1 to 1) -> """Long life and vitality. The native is self-determined and independent. Ruler of I in its own place gives strong constitution and control over one's destiny."""
        
        (1 to 2) -> """Gain through own efforts. Financial independence. Money comes through personal merit. The native's resources and self are intertwined, indicating one who profits from their own labor."""
        
        (1 to 3) -> """Profitable journeys. Harmonious relations with those around. Good education, aptitude for study. The native is curious, communicative, and gains through short journeys and siblings."""
        
        (1 to 4) -> """Peaceful and happy home life. Increase of inheritance from parents. The native is attached to home and family, with strong parental influence on character."""
        
        (1 to 5) -> """Good for speculations, gambling, pleasure. Pleasure on account of children. The native is pleasure-loving, creative, and fortunate in risk-taking."""
        
        (1 to 6) -> """Not fortunate for health. Indicates unsatisfactory heredity, chronic disease. The native must pay attention to health and service to others."""
        
        (1 to 7) -> """Grave trouble coming through marriage or partners when afflicted. Identity defined through partnerships. The native's self is shaped by relationships, for better or worse."""
        
        (1 to 8) -> """Short life, or violent death according to the planet when afflicted. A rich marriage when well-placed. The native undergoes deep transformation and may gain through others' resources."""
        
        (1 to 9) -> """Long journeys. Union with a foreigner. Death in foreign country when afflicted. The native is philosophical, wisdom-seeking, and connected to foreign lands."""
        
        (1 to 10) -> """Very favorable for worldly position. Notable reputation and standing. The native's identity is shaped by public career and honor."""
        
        (1 to 12) -> """Grave troubles in early life, more prosperous ending. Hidden strengths emerge later. The native has a private nature with hidden resilience."""

        // RULER OF II (Wealth) combinations
        (2 to 1) -> """Gains and success through native's own merit. Financial independence through initiative. The native profits from their own efforts and identity."""
        (2 to 2) -> """Easy and rapid acquisition of fortune. Wealthy marriage indicated. Resources accumulate steadily through personal work."""
        (2 to 3) -> """Family helps create position. Influential and helpful relatives. Profitable journeys. Wealth comes through communication and siblings."""
        (2 to 4) -> """Father's name or wealth helps native progress. Property and inheritance. Wealth is connected to home and family assets."""
        (2 to 5) -> """Fortunate speculations. Gain through children, investments, creative ventures. Wealth comes through pleasure and risk-taking."""
        (2 to 6) -> """Inheritance from uncle or aunt. Occupation carried on in the home. Wealth through service and work."""
        (2 to 7) -> """Wealthy marriage. Rich partner brings financial benefit. Partnerships increase resources."""
        (2 to 8) -> """Fortune after inharmonious circumstances. Inheritances and shared resources. Wealth through others' resources and transformation."""
        (2 to 9) -> """Import or export business. Profitable voyages. Foreign trade. Wealth through foreign connections and travel."""
        (2 to 10) -> """Comfortable worldly position and rapidly acquired wealth through career. Status brings resources."""
        (2 to 12) -> """Numerous difficulties in establishing position. If dignified: gains through farming or leases. Hidden sources of income."""

        // RULER OF III (Siblings, Journeys)
        (3 to 1) -> """Investigating mind in search of knowledge. Success in intellectual occupation. Siblings and communication shape identity."""
        (3 to 2) -> """Fortunate undertakings with brothers and sisters. Profitable journeys. Communication skills bring wealth."""
        (3 to 3) -> """Harmonious relations with environment. Many short journeys. Strong connection to immediate surroundings."""
        (3 to 4) -> """Will succeed to father. Many journeys in connection with family matters. Family connections in local area."""
        (3 to 5) -> """Many journeys for pleasure or business. Communication with children. Pleasant short journeys."""
        (3 to 6) -> """Chronic illness necessitating treatment or change of residence. Siblings affect health. Work involves communication."""
        (3 to 7) -> """Lawsuit with parents or neighbors regarding property. Legal troubles with siblings. Communication central to partnerships."""
        (3 to 8) -> """Journey for gaining possession of inheritance. Change of residence after death. Communication about shared resources."""
        (3 to 9) -> """Change of residence toward middle age. Traveling to acquire knowledge. Long journeys for learning."""
        (3 to 10) -> """Numerous journeys, or occupation that necessitates traveling. Career involves communication and travel."""
        (3 to 12) -> """Legal trouble with written documents. Danger of accident while traveling. Premature death of siblings. Secret communications."""

        // RULER OF IV (Home, Parents)
        (4 to 1) -> """Increase of inherited property. Gains through real estate transactions. Family and home shape identity."""
        (4 to 2) -> """Sale and purchase of landed estates. Marriage with someone from country. Family wealth and inheritance."""
        (4 to 3) -> """Family supports intellectual pursuits. Many journeys regarding family matters. Communication within family."""
        (4 to 4) -> """Peaceful and happy home life. Strong attachment to roots. Home as place of security."""
        (4 to 5) -> """Home as place of enjoyment. Children benefit from family support. Pleasure derived from home life."""
        (4 to 6) -> """Work from home or domestic occupation. Health connected to home. Service to family."""
        (4 to 7) -> """Partnership affects home. Marriage brings domestic changes. Home life shaped by partnerships."""
        (4 to 8) -> """Inheritance of property. Changes in home through death. Transformation of home life."""
        (4 to 9) -> """Home in foreign lands. Family supports higher education. Long journeys related to home."""
        (4 to 10) -> """Career affects home life. Public reputation connects to family. Status influences home."""
        (4 to 12) -> """Solitude or institutions in home life. Hidden family matters. Secrets within the home."""

        // RULER OF V (Children, Pleasure)
        (5 to 1) -> """Creative and pleasure-loving nature. Children central to identity. Pleasure shapes self-expression."""
        (5 to 2) -> """Wealth through speculation. Children affect financial matters. Gain through creative ventures."""
        (5 to 3) -> """Pleasant short journeys. Communication with children. Pleasure derived from siblings and local travel."""
        (5 to 4) -> """Home as place of enjoyment. Family supports creativity. Children benefit from home environment."""
        (5 to 5) -> """Good for speculations and pleasure. Children bring joy. Strong creative self-expression."""
        (5 to 6) -> """Work involves children or creativity. Health affects pleasure. Service through creative work."""
        (5 to 7) -> """Pleasure through partnerships. Romantic relationships prominent. Children through marriage."""
        (5 to 8) -> """Loss through speculation. Deep transformation through children. Intense creative experiences."""
        (5 to 9) -> """Creative work has international appeal. Children travel abroad. Pleasure from foreign matters."""
        (5 to 10) -> """Career involves creativity or children. Public recognition for talents. Status through pleasure."""
        (5 to 12) -> """Pleasures kept hidden. Secret romantic life. Hidden creative work or children."""

        // RULER OF VI (Health, Service)
        (6 to 1) -> """Health and work central to life. Service-oriented identity. Self shaped by service to others."""
        (6 to 2) -> """Wealth through work. Health affects resources. Service brings material gain."""
        (6 to 3) -> """Work involves communication. Siblings affect health. Short journeys related to work."""
        (6 to 4) -> """Health influenced by home. Work from home. Service to family."""
        (6 to 5) -> """Work involves children or entertainment. Health affects pleasure. Service through creativity."""
        (6 to 6) -> """Not fortunate for health when afflicted. Chronic disease indicated. Good service when well-placed."""
        (6 to 7) -> """Health affected by marriage. Lawsuits with servants or subordinates. Partners bring health matters."""
        (6 to 8) -> """Dangerous illness indicated. Health crises lead to transformation. Crisis work."""
        (6 to 9) -> """Work involves foreign matters. Health affected by travel. Service through teaching."""
        (6 to 10) -> """Career involves service or health. Public reputation through work. Status through service."""
        (6 to 12) -> """Work in institutions. Hidden health factors. Chronic illness. Secret service."""

        // RULER OF VII (Marriage, Partnerships)
        (7 to 1) -> """Grave trouble through marriage when afflicted. Identity defined through partnerships. Self shaped by relationships."""
        (7 to 2) -> """Wealthy marriage indicated. Partnerships bring resources. Gain through others."""
        (7 to 3) -> """Lawsuits with partners. Partners are communicative. Siblings involved in partnerships."""
        (7 to 4) -> """Partnership affects home. Marriage brings domestic changes. Home shaped by relationships."""
        (7 to 5) -> """Pleasure through partnerships. Romantic relationships bring enjoyment. Children through affairs."""
        (7 to 6) -> """Servitude indicated. Marriage to servant, or partner of inferior condition. Work with partners."""
        (7 to 7) -> """Good affairs and friendships when well-placed. Grave trouble, divorce, or lawsuits when afflicted."""
        (7 to 8) -> """Death of partner indicated when afflicted. Deep emotional bonds. Shared resources in marriage."""
        (7 to 9) -> """Marriage to foreigner. Partnerships through travel. Legal disputes with foreigners."""
        (7 to 10) -> """Marriage brings honor or public standing. Career affected by partnerships. Status through marriage."""
        (7 to 12) -> """Secret relationships. Enemies conspire in secret. Hidden partnerships."""

        // RULER OF VIII (Death, Others' Resources)
        (8 to 1) -> """Short life or violent death when afflicted. Dangerous illnesses. Transformation shapes identity."""
        (8 to 2) -> """Wealth through inheritances. Others' resources benefit finances. Gain through death."""
        (8 to 3) -> """Journeys for inheritance matters. Siblings share in legacies. Communication about resources."""
        (8 to 4) -> """Inheritance of property. Family transformations through death. Home shaped by inheritance."""
        (8 to 5) -> """Death of children indicated when afflicted. Transformation through pleasure. Intense experiences."""
        (8 to 6) -> """Violent or painful death when afflicted. Health crises lead to transformation. Crisis work."""
        (8 to 7) -> """Death of partner indicated. Partnerships involve shared finances. Marriage brings transformation."""
        (8 to 8) -> """Gradual increase of property through inheritance when well-placed. Self-transformation."""
        (8 to 9) -> """Death abroad indicated when afflicted. Transformation through foreign travel. Dangers abroad."""
        (8 to 10) -> """Honorable death. Career involves crisis management. Status through handling others' resources."""
        (8 to 12) -> """Hidden enemies cause suffering. Death in institutions. Secret dangers."""

        // RULER OF IX (Travel, Religion, Wisdom)
        (9 to 1) -> """Wisdom-seeking nature. Long journeys. Identity shaped by beliefs and philosophy."""
        (9 to 2) -> """Wealth through foreign connections. Resources from publishing. Gain through wisdom."""
        (9 to 3) -> """Short journeys for learning. Siblings share wisdom. Communication about beliefs."""
        (9 to 4) -> """Home in foreign lands. Family supports education. Home shaped by beliefs."""
        (9 to 5) -> """Pleasure through travel. Children benefit from wisdom. Creative teaching."""
        (9 to 6) -> """Work involves teaching or publishing. Health affected by travel. Service through wisdom."""
        (9 to 7) -> """Marriage to foreigner. Legal disputes involving foreigners. Partners share beliefs."""
        (9 to 9) -> """Good education and travel when well-placed. Misfortune abroad when afflicted. Deep wisdom."""
        (9 to 10) -> """Career involves teaching, publishing, or foreign matters. Honor through wisdom."""
        (9 to 11) -> """Friends from foreign countries. Community supports wisdom. Social connections abroad."""
        (9 to 12) -> """Secret studies. Hidden wisdom. Work in institutions abroad."""

        // RULER OF X (Career, Status)
        (10 to 1) -> """Career shapes identity. Public standing central to self. Self defined by reputation."""
        (10 to 2) -> """Rapidly acquire wealth through career. Status brings resources. Career income."""
        (10 to 3) -> """Career involves communication and travel. Public speaking. Siblings help career."""
        (10 to 4) -> """Career affects home. Family influences profession. Home shaped by status."""
        (10 to 5) -> """Career involves pleasure or children. Creative profession. Status through creativity."""
        (10 to 6) -> """Career involves service or health. Work builds reputation. Status through service."""
        (10 to 7) -> """Partnerships affect career. Marriage influences public standing. Career shaped by relationships."""
        (10 to 8) -> """Career undergoes transformation. Death of career then rebirth. Crisis management career."""
        (10 to 9) -> """Career involves foreign matters, teaching, or publishing. Honor through wisdom."""
        (10 to 10) -> """Very favorable for worldly position when well-placed. High honor. Strong status."""
        (10 to 12) -> """Hidden work or career in institutions. Secret authority. Status through hidden means."""

        // RULER OF XI (Friends, Hopes)
        (11 to 1) -> """Identity defined through friendships. Social nature brings success. Self shaped by community."""
        (11 to 2) -> """Friends support financial goals. Wealth through community connections. Gain through friends."""
        (11 to 3) -> """Friends in different places. Siblings become friends. Communication with friends."""
        (11 to 4) -> """Home as gathering place. Family friends support position. Home shaped by community."""
        (11 to 5) -> """Cheerful and social pleasure. Children through community. Pleasure with friends."""
        (11 to 6) -> """Friends connected to work. Service to community. Health supported by friends."""
        (11 to 7) -> """Partners become friends. Good affairs through social connections. Marriage through friends."""
        (11 to 9) -> """Friends from foreign countries. Wisdom through community. Foreign social connections."""
        (11 to 10) -> """Friends support professional goals. Career benefits from community. Status through friends."""
        (11 to 11) -> """Influential and numerous acquaintances when well-placed. Strong community position."""

        // RULER OF XII (Enemies, Hidden Matters)
        (12 to 1) -> """Grave troubles in early life. Hidden enemies undermine identity. Secret self."""
        (12 to 2) -> """Numerous difficulties in establishing position. Hidden losses. Secret resources."""
        (12 to 3) -> """Secret communications. Hidden matters with siblings. Dangerous journeys."""
        (12 to 4) -> """Home involves solitude or institutions. Hidden family matters. Secrets at home."""
        (12 to 5) -> """Pleasures kept hidden. Secret romantic life. Loss through pleasure."""
        (12 to 6) -> """Work in institutions. Hidden health factors. Chronic illness. Secret service."""
        (12 to 7) -> """Secret enemies through marriage. Hidden partnerships. Enemies in relationships."""
        (12 to 9) -> """Secret spiritual work. Hidden wisdom. Foreign institutions."""
        (12 to 10) -> """Career involves hidden work. Secret authority. Status through hidden means."""
        (12 to 12) -> """Deep focus on hidden matters. Work in institutions. Hidden enemies multiply. Secrets abound."""

        else -> "Ruler of ${toRomanNumerals(ruledHouse)} house in ${toRomanNumerals(placementHouse)} house."
    }
}

private fun toRomanNumerals(num: Int): String = when (num) {
    1 -> "I"
    2 -> "II" 
    3 -> "III"
    4 -> "IV"
    5 -> "V"
    6 -> "VI"
    7 -> "VII"
    8 -> "VIII"
    9 -> "IX"
    10 -> "X"
    11 -> "XI"
    12 -> "XII"
    else -> num.toString()
}
/**
 * Add planet-specific flavor to the base prediction - Classical style
 * Uses traditional planetary significations (benefic/malefic, sect, etc.)
 */
private fun addPlanetFlavor(basePrediction: String, rulerPlanet: String, ruledHouse: Int, placementHouse: Int): String {
    // Classical astrology uses brief planetary descriptors
    // In classical style, the base prediction stands on its own
    // Planet flavor is minimal and traditional
    val planetNote = when (rulerPlanet) {
        "Jupiter" -> " Fortunate with Jupiter."
        "Venus" -> " Pleasant with Venus."
        "Saturn" -> " Requires patience with Saturn."
        "Mars" -> " Active and energetic with Mars."
        "Mercury" -> " Variable with Mercury."
        "Sun" -> " Honorable with the Sun."
        "Moon" -> " Fluctuating with the Moon."
        else -> ""
    }
    
    return basePrediction + planetNote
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
