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
    
    // Build specific condition text based on dignity score and angular type
    val conditionVariation = buildSpecificConditionText(
        condition = condition,
        rulerPlanet = rulerPlanet,
        coreText = coreText,
        dignityScore = placement.dignityScore,
        angularType = placement.angularType,
        sign = placement.sign
    )
    
    // Just return the condition variation (basePrediction already has Roman numerals)
    return basePrediction.replaceAfter(": ", conditionVariation)
}

/**
 * Build specific condition text using actual chart data
 * This makes predictions specific to the native's chart rather than generic
 */
private fun buildSpecificConditionText(
    condition: RulerCondition,
    rulerPlanet: String,
    coreText: String,
    dignityScore: Int,
    angularType: AngularType,
    sign: String
): String {
    // Determine dignity description based on score - simplified
    val dignityDesc = when {
        dignityScore >= 10 -> "very powerful in ${sign}"
        dignityScore >= 5 -> "strong in ${sign}"
        dignityScore >= 2 -> "comfortable in ${sign}"
        dignityScore >= -1 -> "neutral in ${sign}"
        dignityScore >= -4 -> "somewhat uncomfortable in ${sign}"
        dignityScore >= -8 -> "struggling in ${sign}"
        else -> "challenged in ${sign}"
    }
    
    // Determine angular strength - simplified for clarity
    val angularDesc = when (angularType) {
        AngularType.ANGULAR -> "prominently placed"
        AngularType.SUCCEDENT -> "steadily positioned"
        AngularType.CADENT -> "working behind the scenes"
    }
    
    // Build planet-specific effects
    val planetEffect = getPlanetSpecificEffect(rulerPlanet, condition)
    
    return when (condition) {
        RulerCondition.VERY_STRONG -> 
            """$rulerPlanet is $dignityDesc and $angularDesc. This brings fortunate results: $coreText

$planetEffect"""
            
        RulerCondition.STRONG -> 
            """$rulerPlanet is $dignityDesc and $angularDesc. This indicates: $coreText

$planetEffect"""
            
        RulerCondition.MODERATE -> 
            """$rulerPlanet is $dignityDesc and $angularDesc. $coreText"""
            
        RulerCondition.WEAK -> 
            """$rulerPlanet is $dignityDesc and $angularDesc. This requires patience and persistence: $coreText

$planetEffect"""
            
        RulerCondition.AFFLICTED -> {
            val afflictionType = when {
                dignityScore <= -8 && angularType == AngularType.CADENT -> "in a very difficult position"
                dignityScore <= -8 -> "in a challenging sign placement"
                angularType == AngularType.CADENT -> "working behind the scenes"
                else -> "facing obstacles"
            }
            """$rulerPlanet is $afflictionType in $sign. This brings challenges: $coreText

$planetEffect"""
        }
    }
}

/**
 * Get planet-specific effects based on the planet and condition
 */
private fun getPlanetSpecificEffect(planet: String, condition: RulerCondition): String {
    val isStrong = condition == RulerCondition.VERY_STRONG || condition == RulerCondition.STRONG
    val isAfflicted = condition == RulerCondition.AFFLICTED || condition == RulerCondition.WEAK
    
    return when (planet) {
        "Saturn" -> when {
            isStrong -> "Saturn's strength here brings lasting results through patience and discipline."
            isAfflicted -> "Saturn afflicted causes delays, restrictions, and obstacles that test endurance."
            else -> "Saturn requires steady effort and long-term planning."
        }
        "Mars" -> when {
            isStrong -> "Mars strong gives courage, initiative, and the power to overcome opposition."
            isAfflicted -> "Mars afflicted brings conflict, accidents, rash actions, or heated disputes."
            else -> "Mars brings energy and drive, but watch for impulsive actions."
        }
        "Jupiter" -> when {
            isStrong -> "Jupiter strong expands opportunities, brings fortune and protection."
            isAfflicted -> "Jupiter afflicted may bring overexpansion, excess, or misplaced optimism."
            else -> "Jupiter offers growth and blessings, though not without some moderation needed."
        }
        "Venus" -> when {
            isStrong -> "Venus strong brings harmony, pleasure, beneficial relationships, and artistic success."
            isAfflicted -> "Venus afflicted may cause relationship difficulties, financial strain, or indulgence."
            else -> "Venus brings pleasure and connection, with some ups and downs."
        }
        "Mercury" -> when {
            isStrong -> "Mercury strong gives clear communication, sharp intellect, and skill in commerce."
            isAfflicted -> "Mercury afflicted brings misunderstandings, communication issues, or technical problems."
            else -> "Mercury's influence is variable - adaptability serves well here."
        }
        "Sun" -> when {
            isStrong -> "The Sun strong brings honor, authority, vitality, and recognition."
            isAfflicted -> "The Sun afflicted may cause ego conflicts, authority challenges, or health issues."
            else -> "The Sun brings light and presence, though not without some tests."
        }
        "Moon" -> when {
            isStrong -> "The Moon strong brings emotional security, public favor, and responsive intuition."
            isAfflicted -> "The Moon afflicted causes emotional instability, fluctuating circumstances, or public challenges."
            else -> "The Moon brings changing conditions - flexibility serves well here."
        }
        else -> ""
    }
}

/**
 * Get base prediction for ruler placement (Ruler of X in Y)
 * Based on Muchery (1927) and Rhetorius classical texts
 * Verbose style: full paragraphs with planet-specific details
 */
private fun getBasePrediction(ruledHouse: Int, placementHouse: Int): String {
    return when (ruledHouse to placementHouse) {
        // RULER OF I IN XI - Social individuals, health and success
        (1 to 11) -> """The life force and bodily vitality flow into friendships, community, and collective endeavors. The native finds strength and vigor through social connections and group participation. Health improves through belonging to communities, societies, or organizations. The physical body draws energy from being among friends and like-minded individuals. Recognition comes through humanitarian efforts and social causes. The personality shines brightest when working toward shared goals rather than in isolation."""

        // RULER OF II IN XI - Expenditures for celebrations, friends and community  
        (2 to 11) -> """Resources and possessions circulate through social networks, group activities, and community celebrations. Money flows toward collective endeavors, humanitarian causes, and supporting friends. The native gains financially through networking, social connections, and group enterprises. Wealth comes through associations, societies, and collaborative ventures. There is generosity toward friends and the wider community. Financial security is linked to social standing and the support of influential acquaintances. Material success depends upon maintaining good relations with associates and benefactors."""

        // RULER OF III IN XI - Siblings and communication
        (3 to 11) -> """Communication, short journeys, and relationships with siblings intertwine with friendships and community involvement. The native's brothers and sisters become part of their social circle, or friends take on sibling-like importance. Success comes through networking, writing, teaching, or media within group settings. Short travels connect to social purposes or community organizing. Mental pursuits gain strength through collaboration and exchange with associates. The mind works best when engaged with groups, societies, or collective learning environments."""

        // RULER OF IV IN VII - Home and partnerships
        (4 to 7) -> """Home, family, and roots connect deeply to partnerships and marriage. The domestic life becomes centered around the spouse or partner. Family and marriage blend together, with home serving as the foundation of the partnership. Property matters involve the partner or are affected by marriage. The end of life comes through or with the partner. Heritage and ancestry link to the partner's family. Real estate dealings involve legal contracts and binding agreements with others."""

        // RULER OF V IN XI - Children and pleasure
        (5 to 11) -> """Children, creativity, and pleasures flow toward friendships and community. The native's children become part of their social circle, or they find joy through creative pursuits within groups. Romantic and social pleasures blend together. Entertainment involves friends and collective gatherings. Creative projects succeed through collaboration and group support. Speculation and risk-taking involve partnerships with friends. The heart finds fulfillment through contributing to community well-being. Pleasure comes from belonging and being valued by groups."""

        // RULER OF VI IN XI - Health and service
        (6 to 11) -> """Health matters, daily work, and service connect to friendships and community. Employment involves working with groups, societies, or humanitarian organizations. The native serves others through community involvement or social causes. Health improves through belonging to supportive groups. Daily routines involve collaboration with associates. Service to others brings recognition within social circles. Work relationships blend with friendships. Physical well-being depends upon social harmony and belonging."""

        // RULER OF VII IN XI - Partnerships and friends
        (7 to 11) -> """Marriage, partnerships, and close relationships intertwine with friendships and community. The partner becomes a friend, or friends become partners. Business partnerships form through social connections. The native marries someone from within their social circle or community. Romantic opportunities arise through group activities or social gatherings. Partnerships serve collective goals or humanitarian purposes. Close relationships enhance social standing. The spouse or partner brings influential connections. Affairs of the heart and social life blend together seamlessly."""

        // RULER OF VIII IN XI - Inheritance and friends
        (8 to 11) -> """Death, transformation, and others' resources connect to friendships and community. Legacies and inheritances come through friends, groups, or collective resources. The native benefits financially from the death of friends or community members. Transformation occurs through social causes or group experiences. Shared resources involve friends or community partnerships. Crisis brings support from the social circle. Regeneration happens through belonging to groups. The mysteries of life and death are explored within community contexts."""

        // RULER OF IX IN VIII - Travel and transformation
        (9 to 8) -> """Long journeys, higher learning, and wisdom connect to death and transformation. Travel and education bring profound changes, endings, and new beginnings. The native undergoes deep transformation through foreign experiences, higher education, or philosophical study. Wisdom comes through crisis, loss, or encounters with mortality. Understanding deepens through facing the mysteries of life. Educational pursuits involve research into hidden subjects. Travel leads to transformative experiences that alter the course of life."""

        // RULER OF X IN XII - Career and hidden matters
        (10 to 12) -> """Career, status, and public standing involve hidden work, institutions, or require solitude. Professional life connects to behind-the-scenes activities, research, or work in secluded settings. The native's reputation is built through quiet effort or service in institutions. Authority is exercised through managing hidden resources or working in isolation. Career involves hospitals, prisons, spiritual institutions, or foreign service. Public recognition comes through sacrifice or unseen effort. Status is linked to mastery of hidden arts or service to those in seclusion. The profession serves those who are unseen or in need of care."""

        // RULER OF XI IN XI - Friends and community
        (11 to 11) -> """Friendships, hopes, and community involvement find their natural home. The native is deeply embedded in social networks and collective endeavors. Hopes and wishes are pursued through group activities and community participation. Benefactors and supporters are abundant. Success comes through collaboration and mutual support. The social circle provides strength and resources. Friends become like family. Collective goals are achieved through sustained effort. The future is built through connections with others who share similar visions."""

        // RULER OF XI IN XII - Friends and hidden matters
        (11 to 12) -> """Friends, hopes, and social connections involve hidden matters or require solitude. The native's friends may have private struggles or secret sides. Community work involves behind-the-scenes activities or institutions. Hopes are pursued in isolation or through spiritual groups. Friendships form in quiet, hidden settings. The social circle includes those who work in institutions or secluded environments. Collective endeavors require sacrifice or hidden effort. Dreams are realized through inner work as much as outer connection."""

        // Additional key combinations - RULER OF I (Life, Body, Self)
        (1 to 1) -> """The life force finds its natural home, granting long life and vitality. The native is self-determined, independent, and possesses a strong constitution. Identity is clear and self-directed, with the personality shining through without obstruction. Physical vitality supports all endeavors, providing energy and resilience. The body and self are in harmony, allowing the native to project their essence into the world effectively. Self-awareness comes naturally, and decisions are made with confidence in one's own authority."""
        
        (1 to 2) -> """The life force flows into resources and possessions, connecting identity to material security. Financial independence comes through personal merit and self-directed effort. The native profits from their own labor, with money reflecting their initiative and determination. Self-worth is tied to material stability, driving the native to build secure foundations. Physical energy supports the accumulation of wealth through steady, persistent work. The body serves as the instrument through which resources are gathered and maintained."""
        
        (1 to 3) -> """The life force extends into communication, learning, and local environment. The native is curious, mentally agile, and gains through short journeys and connections with siblings. The mind serves the self, gathering information that supports personal goals. Communication skills come naturally, helping the native navigate daily interactions successfully. Education is approached with personal interest and practical application. The immediate surroundings provide opportunities for growth and development. Siblings and neighbors become allies in the native's journey."""
        
        (1 to 4) -> """The life force settles into home, family, and roots, providing a strong foundation for identity. The native is deeply attached to home, finding strength and security in domestic life. Parental influence shapes character significantly, with family heritage supporting self-development. Inheritance from parents or family strengthens position and provides material foundation. The end of life comes peacefully, surrounded by the comforts of home and family. Real estate and property matters connect to personal security and identity. The physical body finds rest and regeneration in the home environment."""
        
        (1 to 5) -> """The life force flows into creativity, pleasure, and self-expression. The native is pleasure-loving, creative, and finds joy in artistic pursuits and entertainment. Children become a central focus, bringing happiness and creative fulfillment. Speculation and risk-taking are approached with personal confidence and can bring fortunate outcomes. The heart and self are aligned, allowing authentic expression of personality. Games, romance, and creative ventures provide outlets for vital energy. The native shines through creative work and finds recognition for their unique contributions."""
        
        (1 to 6) -> """The life force encounters challenges in health, daily work, and service. The native may face unsatisfactory heredity or chronic health conditions that require attention. Physical vitality is directed toward work and service to others, sometimes at the expense of personal well-being. Identity is shaped through dedication to duty, routine, and helping those in need. The body serves as an instrument of work, requiring careful maintenance and health awareness. Service to others becomes a defining feature of the self, with daily routines structuring life. Pets and small animals may provide comfort and connection."""
        
        (1 to 7) -> """The life force extends into partnerships, marriage, and close relationships. The native's identity is deeply shaped by relationships, with the self defined through significant others. Marriage becomes a central life focus, with the partner influencing personal development profoundly. Business partnerships affect the course of life and public standing. The native projects their essence through one-to-one connections, finding themselves reflected in others. Legal matters and contracts involve personal identity and physical presence. The shadow self is encountered through partnerships, revealing hidden aspects of identity."""
        
        (1 to 8) -> """The life force flows into transformation, crisis, and others' resources. The native undergoes profound personal transformation through encounters with mortality, crisis, and shared resources. Identity is reshaped through loss, inheritance, and deep emotional bonds. Marriage brings access to others' resources, with partnerships involving shared finances and intimate merging. The physical body is sensitive to transformative processes, regenerating through crisis. The end of life involves transformation and legacy. Hidden aspects of the self emerge through intimate connections and shared experiences."""
        
        (1 to 9) -> """The life force expands into long journeys, higher learning, and foreign connections. The native is philosophical, wisdom-seeking, and finds identity through exploration of distant horizons. Travel to foreign lands shapes character and broadens perspective. Union with foreigners or those from different backgrounds influences life path. Education at higher levels supports self-development and public standing. Beliefs and philosophy become central to identity, guiding life decisions. The physical body may travel extensively or find vitality through exposure to different cultures and ideas."""
        
        (1 to 10) -> """The life force rises into public standing, career, and honor. The native's identity is shaped by professional achievement and public reputation. Career success brings recognition and authority, with status becoming central to self-definition. Honor and dignity are maintained through public conduct and professional excellence. The physical body serves the demands of career and public life. Parents and authority figures support position and standing. Government and institutional connections strengthen identity. The native is seen by many and recognized for their contributions to society."""
        
        (1 to 12) -> """The life force retreats into hidden matters, institutions, and solitude. The native has a private nature, with much of their strength hidden from public view. Early life may involve challenges or isolation that build inner resilience. Hidden strengths emerge through time, revealing capabilities not initially apparent. The physical body may require periods of retreat or work best in secluded settings. Identity is shaped through inner work, spiritual practice, or service in institutions. Enemies may be hidden, requiring discernment and caution. The end of life may involve withdrawal, spiritual focus, or work in isolation."""

        // RULER OF II (Wealth) combinations
        (2 to 1) -> """Resources and possessions support personal identity and self-determination. Financial independence comes through initiative and personal effort. The native profits from their own labor, with wealth reflecting individual merit. Money serves the self, providing means for self-expression and personal goals. Income is earned through activities that align with identity. The body and physical presence are instruments for generating resources. Self-worth is directly connected to material success and financial standing."""
        (2 to 2) -> """Resources find their natural home, bringing easy and rapid acquisition of fortune. Wealthy marriage is indicated, with partners contributing to material security. Money accumulates steadily through persistent work and sound financial management. The native has a natural talent for attracting and maintaining resources. Self-worth is strongly connected to material abundance. Values and possessions align harmoniously, supporting financial growth. Banking, investments, and resource management come naturally."""
        (2 to 3) -> """Resources flow into communication, short journeys, and family connections. Money is earned through writing, speaking, teaching, or media. Siblings and relatives help create financial position and provide support. Short travels bring profitable opportunities and expand resource networks. The mind serves wealth generation, with ideas and information becoming valuable commodities. Money moves through local networks and daily interactions. Financial success comes through staying informed and connected. Resources support education and intellectual pursuits."""
        (2 to 4) -> """Resources settle into home, property, and family heritage. Wealth comes through inheritance from parents or family assets. Real estate and land provide material security and foundation. The father's name or wealth helps the native progress in life. Money serves domestic life and family needs. Financial security is tied to home ownership and property investments. Resources support the establishment of a comfortable domestic environment. The end of life brings legacy and inheritance matters to the forefront."""
        (2 to 5) -> """Resources flow into creativity, pleasure, and speculation. Money comes through investments, creative ventures, and artistic pursuits. Children may bring financial benefit or be a source of resource expenditure. Speculation and risk-taking can bring fortunate outcomes when approached wisely. Wealth supports enjoyment, entertainment, and leisure activities. Financial success comes through following one's heart and taking calculated risks. Resources are invested in creative projects that bring both pleasure and profit. The native's values align with creative expression and joy."""
        (2 to 6) -> """Resources encounter challenges in health, work, and service. Wealth comes through steady work, service to others, and dedication to duty. Money is earned in the home or through domestic occupations. Inheritance may come from aunts, uncles, or through service-related connections. Financial security requires attention to health and daily routines. Resources support pets, small animals, and those who serve. Money flows from occupations that help others or maintain systems. The body serves as the primary instrument of wealth generation through labor."""
        (2 to 7) -> """Resources extend into partnerships, marriage, and close relationships. Wealthy marriage brings financial benefit through the partner's resources. Money is earned through business partnerships and joint ventures. Contracts and agreements involve shared resources and financial cooperation. The partner contributes significantly to material security. Financial decisions are made in consultation with others. Resources support legal matters and professional partnerships. Money reflects the values and resources of significant others."""
        (2 to 8) -> """Resources flow into transformation, crisis, and others' wealth. Fortune comes through inheritance, legacies, and shared financial resources. Money is earned through managing others' resources, crisis management, or financial counseling. Partnerships bring access to resources beyond personal earnings. The native's values are shaped by encounters with loss and transformation. Financial security may come after challenging circumstances. Resources support research, investigation, and hidden matters. Money is invested in transformation, regeneration, and profound change."""
        (2 to 9) -> """Resources expand into long journeys, foreign connections, and higher learning. Wealth comes through import and export businesses, foreign trade, and international connections. Money is earned through publishing, teaching, or philosophical pursuits. Travel brings profitable opportunities and expands resource networks. The native's values are shaped by exposure to different cultures and belief systems. Financial security comes through broadening horizons and exploring distant markets. Resources support education, travel, and the pursuit of wisdom. Money flows from connecting different peoples and places."""
        (2 to 10) -> """Resources rise into public standing, career, and honor. Wealth comes through professional achievement and public reputation. Money is earned through career success, government connections, and institutional roles. Status brings financial opportunities and material security. The native's values align with public service and professional excellence. Financial security is tied to career advancement and recognition. Resources support the pursuit of honor and dignified position. Money reflects professional standing and contribution to society."""
        (2 to 12) -> """Resources retreat into hidden matters, institutions, and solitude. Wealth may come through hidden or secretive means, requiring careful management. Money is earned through work in institutions, behind-the-scenes activities, or secluded settings. Financial challenges may arise from hidden enemies or undisclosed factors. The native's values are shaped by spiritual or contemplative pursuits. Resources support work in hospitals, prisons, or spiritual institutions. Money flows from serving those in isolation or need. Financial security requires discernment and awareness of hidden factors."""

        // RULER OF III (Siblings, Journeys)
        (3 to 1) -> """Communication, learning, and environment serve personal identity and self-expression. The mind investigates in search of knowledge, shaping who the native becomes. Success comes through intellectual occupations and clear communication. Siblings and local connections influence character development. Short journeys expand perspective and support personal growth. The immediate surroundings provide opportunities for self-discovery. Mental agility serves the life force, gathering information that supports vitality."""
        (3 to 2) -> """Communication and connections serve resource accumulation and material security. Money comes through writing, speaking, media, or information exchange. Siblings and relatives support financial endeavors and provide valuable connections. Short journeys bring profitable opportunities and expand business networks. The mind generates wealth through ideas, information, and communication skills. Money moves through local commerce and daily transactions. Financial success comes through staying informed and connected. Resources support intellectual pursuits and continuous learning."""
        (3 to 3) -> """Communication, learning, and environment find their natural home. The native has harmonious relations with their immediate surroundings and community. Short journeys are frequent and bring positive experiences. Siblings and neighbors become allies and sources of support. The mind is active, curious, and naturally communicative. Local connections provide a strong foundation for all endeavors. Information flows freely, supporting daily activities and decisions. The immediate environment is a source of strength and comfort."""
        (3 to 4) -> """Communication and learning serve home, family, and roots. Short journeys connect to family matters and domestic responsibilities. Siblings influence home life and family dynamics. The mind supports domestic activities and household management. Local environment provides foundation for family life. Education is supported by family and pursued close to home. Communication within the family is important for harmony. The native may succeed to the father or inherit family communication patterns."""
        (3 to 5) -> """Communication and learning serve creativity, pleasure, and children. Short journeys bring enjoyment and expand creative horizons. Siblings and peers support creative pursuits and recreational activities. The mind is imaginative, playful, and naturally expressive. Communication with children is important for their development. Pleasure comes from learning, reading, and intellectual games. Short travels bring joy and creative inspiration. The immediate environment supports artistic expression and entertainment."""
        (3 to 6) -> """Communication and learning encounter challenges in health, work, and service. Daily routines may involve managing health conditions or supporting others who do. Siblings may have health challenges or be involved in healthcare. Work involves communication, writing, or information management. The mind serves practical tasks and daily responsibilities. Short journeys connect to work or medical appointments. Communication skills are essential for service to others. The environment requires adaptation for health and work needs."""
        (3 to 7) -> """Communication and learning serve partnerships, marriage, and close relationships. The mind is engaged through dialogue with significant others and partners. Siblings may become business partners or influence marriage choices. Short journeys connect to partner's family or shared activities. Communication is central to relationship success and business partnerships. Legal matters involving neighbors or siblings may require attention. Contracts and agreements depend on clear communication. The environment is shared with partners, requiring mutual understanding."""
        (3 to 8) -> """Communication and learning serve transformation, crisis, and others' resources. Short journeys may involve inheritance matters or crisis situations. Siblings may share in legacies or face challenges together. The mind investigates hidden matters, research, or secrets. Communication about shared resources, wills, and inheritance is important. The environment changes through loss or transformation. Local connections may involve crisis management or support. Information gathering supports understanding of complex financial or emotional situations."""
        (3 to 9) -> """Communication and learning expand into long journeys, higher education, and foreign connections. The mind seeks knowledge through travel and exposure to different cultures. Higher education brings opportunities for growth and understanding. Foreign travel expands communication skills and worldview. Siblings may live abroad or connect to international matters. The environment extends beyond local surroundings to distant horizons. Communication bridges different cultures and belief systems. Learning continues throughout life through diverse experiences."""
        (3 to 10) -> """Communication and learning serve public standing, career, and honor. Career involves writing, speaking, media, or communication professions. Short journeys support professional activities and public engagement. The mind serves career goals and public reputation. Siblings and peers may support professional advancement. The environment includes professional networks and public platforms. Communication skills are central to career success. Public recognition comes through clear expression and intellectual contribution."""
        (3 to 12) -> """Communication and learning encounter hidden matters, isolation, or challenges. The mind may work with secrets, hidden information, or behind-the-scenes communication. Siblings may face hidden difficulties or require support. Short journeys may involve secluded places or institutions. Communication may need to be private or carefully guarded. The environment includes hidden elements or requires discernment. Writing and documents may involve confidential matters. Learning comes through solitary study or spiritual pursuits."""

        // RULER OF IV (Home, Parents)
        (4 to 1) -> """Home, family, and roots serve personal identity and self-expression. Inheritance of property increases through family connections. Real estate transactions bring gains and strengthen position. The native's character is shaped by home environment and parental influence. Family heritage supports self-development and public standing. The domestic foundation provides security for personal growth. Property ownership reflects and reinforces identity."""
        (4 to 2) -> """Home and family serve resource accumulation and material security. Sale and purchase of landed estates brings wealth. Marriage connects to family assets or someone from the country. Family wealth provides foundation for financial stability. Real estate and property are central to resource management. The domestic environment supports income generation. Heritage and ancestry contribute to material well-being."""
        (4 to 3) -> """Home and family serve communication, learning, and local connections. Family supports intellectual pursuits and educational goals. Short journeys connect to family matters and domestic responsibilities. Communication within the family is important for harmony. Siblings influence home life and family dynamics. The local environment provides foundation for family activities. Education is pursued with family support and encouragement."""
        (4 to 4) -> """Home and family find their natural home, providing peaceful and happy domestic life. The native has strong attachment to roots and finds security at home. Property matters are stable and bring comfort. Family relationships are harmonious and supportive. The end of life comes peacefully, surrounded by family. Real estate provides lasting security and foundation. Heritage and ancestry are honored and preserved."""
        (4 to 5) -> """Home and family serve creativity, pleasure, and children. The domestic environment becomes a place of enjoyment and recreation. Children benefit from strong family support and nurturing. Pleasure comes from home life, family gatherings, and domestic comfort. Creative activities flourish in the home environment. Entertainment and leisure are centered around family. The heart finds fulfillment through family connections and home-centered joy."""
        (4 to 6) -> """Home and family encounter practical demands of health, work, and service. Work may be conducted from home or involve domestic occupations. Health is connected to home environment and family care. Service to family members becomes a central responsibility. Daily routines center around household management. The domestic environment requires attention to practical details. Health matters may involve family heredity or home conditions."""
        (4 to 7) -> """Home and family serve partnerships, marriage, and close relationships. Partnership affects home deeply, with marriage bringing domestic changes. Home life is shaped by partnerships, with the domestic environment reflecting relationship status. Real estate decisions are made with the partner. The end of life may involve the spouse or partner. Family matters include in-laws and the partner's relatives. The home becomes a place of partnership and shared life."""
        (4 to 8) -> """Home and family encounter transformation, crisis, and others' resources. Inheritance of property comes through family connections or the partner. Changes in home occur through death or profound transformation. Home life undergoes deep transformation through loss or crisis. The domestic environment may be affected by others' resources or shared finances. Family heritage includes experiences of profound change. The end of life brings transformation and legacy matters."""
        (4 to 9) -> """Home and family expand into long journeys, higher learning, and foreign connections. Home may be in foreign lands or shaped by different cultures. Family supports higher education and intellectual pursuits. Long journeys connect to family matters or domestic responsibilities. The end of life may involve travel or foreign connections. Heritage includes exposure to different worldviews. Real estate may involve foreign property or educational institutions."""
        (4 to 10) -> """Home and family serve public standing, career, and honor. Career affects home life, with professional demands influencing domestic arrangements. Public reputation connects to family background and heritage. Status influences home environment and property choices. Parents may be prominent or supportive of career goals. The domestic foundation supports professional achievement. Government or institutional connections may affect home life."""
        (4 to 11) -> """Home, family, and roots connect deeply to friendships and community. The domestic life becomes a gathering place for friends and associates. Family and friends blend together, with the home serving as a center for social activities. Property matters involve partnerships with friends or community members. The end of life is surrounded by friends and social connections rather than isolation. Heritage and ancestry link to community traditions or social organizations. Real estate dealings involve partnerships, groups, or collective ownership."""
        (4 to 12) -> """Home and family encounter hidden matters, solitude, or institutional influences. Home life may involve periods of seclusion or retreat. Hidden family matters require discretion and careful handling. Secrets within the home affect family dynamics. The domestic environment may connect to institutions or secluded settings. The end of life may involve institutional care or isolated circumstances. Family heritage includes hidden elements or spiritual traditions."""

        // RULER OF V (Children, Pleasure)
        (5 to 1) -> """Creativity, pleasure, and children serve personal identity and self-expression. The native has a creative and pleasure-loving nature that defines who they are. Children become central to identity and life purpose. Pleasure and joy shape how the self is expressed to the world. Artistic and creative pursuits are essential to vitality. The heart's desires drive personal decisions and activities. Self-expression comes through creative work and enjoyment."""
        (5 to 2) -> """Creativity, pleasure, and children serve resource accumulation and material security. Wealth comes through speculation, creative ventures, and artistic pursuits. Children affect financial matters, either as expense or source of support. Money is invested in pleasure, entertainment, and creative activities. Financial success comes through following the heart and taking calculated risks. Resources support creative expression and enjoyment of life. Values align with pleasure and artistic fulfillment."""
        (5 to 3) -> """Creativity, pleasure, and children serve communication, learning, and local connections. Pleasant short journeys bring enjoyment and expand creative horizons. Communication with children is important for their development. Pleasure is derived from siblings and local travel. The mind is imaginative and playful in daily interactions. Creative pursuits involve local connections and short trips. The immediate environment supports artistic expression and entertainment."""
        (5 to 4) -> """Creativity, pleasure, and children serve home, family, and roots. Home becomes a place of enjoyment and recreation. Family supports creativity and artistic pursuits. Children benefit from the home environment and family nurturing. Pleasure comes from domestic life, family gatherings, and home-centered activities. Creative activities flourish in the home setting. The heart finds fulfillment through family connections and home-centered joy."""
        (5 to 5) -> """Creativity, pleasure, and children find their natural home. Good for speculations and pleasure, with creative ventures bringing joy. Children bring fulfillment and happiness to life. Strong creative self-expression comes naturally. The heart's desires are pursued with enthusiasm. Artistic and creative pursuits are central to existence. Pleasure and enjoyment support vitality and well-being."""
        (5 to 6) -> """Creativity and pleasure encounter practical demands of health, work, and service. Work involves children, creativity, or entertainment. Health affects capacity for pleasure and enjoyment. Service comes through creative work or helping children. Daily routines balance practical needs with desire for enjoyment. The body requires care to maintain capacity for pleasure. Work environments may involve creative or recreational activities."""
        (5 to 7) -> """Creativity, pleasure, and children serve partnerships, marriage, and close relationships. Pleasure comes through partnerships, with romantic relationships being prominent. Children come through marriage or partnerships. Affairs of the heart bring joy and creative fulfillment. Artistic pursuits may involve collaboration with partners. The heart finds fulfillment through significant relationships. Pleasure is shared with the partner."""
        (5 to 8) -> """Creativity, pleasure, and children encounter transformation, crisis, and others' resources. Deep transformation comes through experiences with children or creative pursuits. Intense creative experiences reshape identity and values. Others' resources may support or be affected by creative ventures. Crisis brings profound changes to pleasure and enjoyment. Speculation involves risk that can bring transformation. The mysteries of creation and pleasure are explored deeply."""
        (5 to 9) -> """Creativity, pleasure, and children expand into long journeys, higher learning, and foreign connections. Creative work has international appeal and broad audience. Children may travel abroad or benefit from foreign connections. Pleasure comes from exploring different cultures and horizons. Artistic expression is influenced by diverse perspectives. The heart finds fulfillment through travel and discovery. Enjoyment comes from expanding creative horizons."""
        (5 to 10) -> """Creativity, pleasure, and children serve public standing, career, and honor. Career involves creative professions or work with children. Public recognition comes for artistic talents and creative contributions. Status is achieved through pleasure and enjoyment of life. The heart's work becomes publicly visible and appreciated. Creative expression supports professional reputation. Professional life brings joy and fulfillment."""
        (5 to 12) -> """Creativity, pleasure, and children encounter hidden matters, solitude, or isolation. Pleasures may be kept hidden or enjoyed in private. Romantic life may involve secrecy or discretion. Creative work may be conducted behind the scenes or in isolation. Children may have hidden needs or private circumstances. The heart's desires are pursued in quiet or secluded settings. Enjoyment comes through inner work or spiritual practice."""

        // RULER OF VI (Health, Service)
        (6 to 1) -> """Health, work, and service serve personal identity and self-expression. The native's identity is shaped by dedication to duty and helping others. Service to others becomes central to who they are. Work is not just occupation but expression of self. Health conditions may influence character and life path. Daily routines structure personal identity. The body serves as instrument through which service is provided."""
        (6 to 2) -> """Health, work, and service serve resource accumulation and material security. Wealth comes through steady work, service, and dedication to duty. Health affects capacity to earn and manage resources. Service to others brings material gain and financial stability. Money is earned through practical skills and helpful activities. Resources support health maintenance and daily needs. Values align with practical service and steady effort."""
        (6 to 3) -> """Health, work, and service serve communication, learning, and local connections. Work involves communication, writing, or information management. Siblings may affect health or be involved in healthcare matters. Short journeys connect to work or medical appointments. The mind serves practical tasks and daily responsibilities. Communication skills are essential for service to others. The local environment includes work and health-related activities."""
        (6 to 4) -> """Health, work, and service serve home, family, and roots. Health is influenced by the home environment and family care. Work may be conducted from home or involve domestic occupations. Service to family members becomes a central responsibility. Daily routines center around household management and family care. The domestic environment affects well-being. Health matters may involve family heredity or home conditions."""
        (6 to 5) -> """Health, work, and service serve creativity, pleasure, and children. Work involves children, creativity, or entertainment fields. Health affects capacity for pleasure and enjoyment. Service comes through creative work or helping children. Daily routines balance practical needs with desire for enjoyment. The body requires care to maintain capacity for pleasure. Work environments may involve creative or recreational activities."""
        (6 to 6) -> """Health, work, and service find their natural home. Not fortunate for health when afflicted, with chronic disease indicated. Good service comes when the placement is well-supported. The native dedicates themselves to duty and helping others. Work is not just occupation but expression of self. Health conditions may influence character and life path. Daily routines structure personal identity and well-being."""
        (6 to 7) -> """Health, work, and service serve partnerships, marriage, and close relationships. Health is affected by marriage and partnerships. Lawsuits may involve servants, subordinates, or work relationships. Partners bring health matters into the relationship. Business partnerships affect daily routines and work life. Service to others influences partnership dynamics. Work relationships may become personal partnerships."""
        (6 to 8) -> """Health, work, and service encounter transformation, crisis, and others' resources. Health crises lead to profound transformation and regeneration. Dangerous illness may indicate need for deep healing or lifestyle change. Work involves crisis management, healing, or serving those in transformation. Others' resources may support health needs or be affected by illness. Service comes through helping others navigate crisis and change. The body undergoes transformation through health challenges."""
        (6 to 9) -> """Health, work, and service expand into long journeys, higher learning, and foreign connections. Work involves foreign matters, teaching, or international service. Health may be affected by travel or exposure to different environments. Service comes through sharing knowledge or helping others learn. Daily routines may involve preparation for travel or study. The body requires care when traveling abroad. Practical skills support educational or foreign service work."""
        (6 to 10) -> """Health, work, and service serve public standing, career, and honor. Career involves service, health professions, or practical work. Public reputation comes through dedication and helpful activities. Status is built through serving others. Professional life involves daily work and practical contributions. Government or institutional roles may involve service. Honor comes through helping those in need."""
        (6 to 12) -> """Health, work, and service encounter hidden matters, solitude, or institutional influences. Work occurs in institutions, hospitals, or secluded settings. Hidden health factors affect well-being. Chronic illness may require care in isolated environments. Secret service is provided behind the scenes. Daily routines involve private or confidential activities. The body may require retreat for health maintenance. Service comes through helping those in seclusion."""

        // RULER OF VII (Marriage, Partnerships)
        (7 to 1) -> """Partnerships, marriage, and close relationships serve personal identity and self-expression. The native's identity is deeply shaped by significant others and relationships. Marriage becomes a defining feature of who they are. Partnerships influence character development and life path. The self is reflected through one-to-one connections. Business partnerships affect public standing and reputation. Legal matters involving others become personal matters."""
        (7 to 2) -> """Partnerships, marriage, and relationships serve resource accumulation and material security. Wealthy marriage brings financial benefit and shared resources. Money is earned through business partnerships and joint ventures. Contracts and agreements create financial opportunities. The partner contributes significantly to material well-being. Values are shaped through negotiation and shared financial goals. Resources support legal matters and professional partnerships."""
        (7 to 3) -> """Partnerships and marriage serve communication, learning, and local connections. Partners are communicative and intellectually engaged. Siblings may become business partners or influence relationship choices. Short journeys connect to partner's activities or shared errands. Communication is central to relationship harmony. Legal matters may involve neighbors or require clear documentation. The local environment includes partners and shared spaces."""
        (7 to 4) -> """Partnerships, marriage, and relationships serve home, family, and domestic life. Marriage brings changes to home environment and living arrangements. Partners influence family dynamics and household management. Real estate decisions are made together with significant others. The end of life may involve the partner or spouse. Home life centers around relationships and shared domestic space. Family matters involve in-laws and partner's relatives."""
        (7 to 5) -> """Partnerships and marriage serve creativity, pleasure, and children. Romantic relationships bring joy and creative fulfillment. Children come through marriage or partnerships. Pleasure is found through shared creative activities with partners. Affairs of the heart are prominent and enjoyable. Artistic pursuits may involve collaboration with partners. The heart finds fulfillment through significant relationships."""
        (7 to 6) -> """Partnerships and marriage encounter practical demands of health, work, and service. Partners may be met through work or service environments. Marriage involves dedication to practical matters and daily routines. Business partnerships require attention to detail and service. Health matters may affect relationships or be shared with partners. Service to others influences partnership dynamics. Work relationships may become personal partnerships."""
        (7 to 7) -> """Partnerships and marriage find their natural home. Marriage and close relationships are central to life. The native has good affairs and strong partnerships when dignity supports this placement. Business partnerships are favored and bring success. Legal matters proceed with clarity when dignity is strong. Contracts and agreements work smoothly. The shadow side involves potential for conflict when dignity is poor, including disputes or separations."""
        (7 to 8) -> """Partnerships and marriage encounter transformation, crisis, and others' resources. Marriage involves deep emotional bonds and shared finances. Partners' resources become intertwined with personal wealth. Crisis and transformation affect relationships profoundly. The end of a partner's life may bring profound change. Intimacy involves exploration of hidden emotional depths. Legacies and inheritances connect to partners."""
        (7 to 9) -> """Partnerships and marriage expand into long journeys, higher learning, and foreign connections. Marriage to a foreigner or someone from a different background. Partnerships form through travel or educational pursuits. Legal matters may involve international connections or foreign laws. Partners share philosophical or religious interests. Travel with partners broadens both perspectives. The partner brings wisdom and expanded worldview."""
        (7 to 10) -> """Partnerships and marriage serve public standing, career, and honor. Marriage brings honor or enhances public reputation. Career is affected by partnerships and public relationships. Status comes through marriage or business alliances. The partner supports professional advancement. Public recognition connects to relationship success. Business partnerships contribute to career achievement."""
        (7 to 11) -> """Partnerships and marriage flow into friendships and community. Partners become friends, or friends become partners. Business partnerships form through social connections. The native marries someone from within their social circle or community. Romantic opportunities arise through group activities or social gatherings. Partnerships serve collective goals or humanitarian purposes. Close relationships enhance social standing. The spouse or partner brings influential connections. Affairs of the heart and social life blend together seamlessly."""
        (7 to 12) -> """Partnerships and marriage encounter hidden matters, solitude, or institutional influences. Secret relationships may need discretion or privacy. Hidden partnerships operate behind the scenes. Enemies may conspire secretly against the native's interests. The partner may have hidden aspects or private struggles. Marriage may involve periods of separation or isolation. Business partnerships require careful discernment of hidden factors."""

        // RULER OF VIII (Death, Others' Resources)
        (8 to 1) -> """Transformation, crisis, and others' resources serve personal identity and self-expression. The native undergoes profound personal transformation that shapes who they become. Encounters with mortality and crisis influence character. Identity is reshaped through loss and regeneration. The physical body undergoes transformation through health challenges. Self-expression comes through navigating profound change. The mysteries of life and death are central to the self."""
        (8 to 2) -> """Transformation, crisis, and others' resources serve resource accumulation and material security. Wealth comes through inheritances, legacies, and managing others' resources. Money is earned through financial counseling, crisis management, or handling estates. Others' resources become intertwined with personal finances. Values are shaped by encounters with loss and transformation. Financial security may come after challenging circumstances. Resources support research, investigation, and hidden matters."""
        (8 to 3) -> """Transformation, crisis, and others' resources serve communication, learning, and local connections. Short journeys may involve inheritance matters or crisis situations. Siblings may share in legacies or face challenges together. Communication about shared resources, wills, and estate matters is important. The mind investigates hidden matters, research, or secrets. Information gathering supports understanding of complex financial or emotional situations. The local environment may involve crisis management or support services."""
        (8 to 4) -> """Transformation, crisis, and others' resources serve home, family, and roots. Inheritance of property comes through family connections and legacy. Home life undergoes transformation through loss or crisis. Family heritage includes experiences of profound change and regeneration. The domestic environment may involve caring for those in crisis. Real estate matters involve shared resources or inheritance. The end of life brings transformation and legacy matters to the forefront."""
        (8 to 5) -> """Transformation, crisis, and others' resources serve creativity, pleasure, and children. Deep transformation comes through experiences with children or creative pursuits. Intense creative experiences reshape identity and values. Others' resources may support or be affected by creative ventures. Crisis brings profound changes to pleasure and enjoyment. Speculation involves risk that can bring transformation. The mysteries of creation, pleasure, and transformation are explored deeply."""
        (8 to 6) -> """Transformation, crisis, and others' resources encounter practical demands of health, work, and service. Health crises lead to profound transformation and regeneration. Dangerous illness may indicate need for deep healing or lifestyle change. Work involves crisis management, healing, or serving those in transformation. Others' resources may support health needs or be affected by illness. Service comes through helping others navigate crisis and change. The body undergoes transformation through health challenges."""
        (8 to 7) -> """Transformation, crisis, and others' resources serve partnerships, marriage, and close relationships. Marriage involves deep emotional bonds and shared finances. Partners' resources become intertwined with personal wealth. Crisis and transformation affect relationships profoundly. The end of a partner's life may bring profound change. Intimacy involves exploration of hidden emotional depths. Legacies and inheritances connect to partners."""
        (8 to 8) -> """Transformation, crisis, and others' resources find their natural home. Gradual increase of property comes through inheritance and managing others' resources. The native undergoes profound self-transformation through encounters with crisis and mortality. Shared resources provide material security and foundation. Values are deeply shaped by experiences of loss and regeneration. Financial stability comes through handling others' wealth. The mysteries of life, death, and rebirth are central to existence."""
        (8 to 9) -> """Transformation, crisis, and others' resources expand into long journeys, higher learning, and foreign connections. Death or profound transformation may occur abroad. Foreign travel brings experiences of crisis and change. Higher education involves research into profound subjects. Others' resources may connect to international matters. Values are transformed through exposure to different cultures. Long journeys bring encounters with mortality and mystery. The unknown is explored through travel and education."""
        (8 to 10) -> """Transformation, crisis, and others' resources serve public standing, career, and honor. Career involves crisis management, healing, or handling others' resources. Status comes through managing wealth, estates, or institutions. Public recognition comes through navigating profound change. Professional life involves encounters with mortality and transformation. Government or institutional roles may involve crisis response. Honor comes through service to those in profound need."""
        (8 to 12) -> """Transformation, crisis, and others' resources encounter hidden matters, solitude, or institutional influences. Hidden enemies may cause suffering through secret means. Death or profound change may occur in institutions or secluded settings. Others' resources may involve hidden factors or require careful investigation. Values are shaped by spiritual or contemplative encounters with mortality. Service comes through work in hospitals, prisons, or institutions. The mysteries of life and death are explored in quiet or hidden settings."""

        // RULER OF IX (Travel, Religion, Wisdom)
        (9 to 1) -> """Long journeys, higher learning, and foreign connections serve personal identity and self-expression. The native is wisdom-seeking and philosophical, with identity shaped by beliefs and worldview. Long journeys broaden perspective and define character. Exposure to different cultures influences self-concept. Higher education supports personal development and public standing. Beliefs and philosophy become central to who the native is. The self is expressed through exploration of distant horizons."""
        (9 to 2) -> """Long journeys, higher learning, and foreign connections serve resource accumulation and material security. Wealth comes through foreign trade, publishing, or international connections. Money is earned through sharing wisdom, teaching, or writing. Resources support education and travel. Values are shaped by exposure to different cultures and belief systems. Financial security comes through broadening horizons. The mind generates wealth through knowledge and understanding."""
        (9 to 3) -> """Long journeys, higher learning, and foreign connections serve communication, learning, and local connections. Short journeys expand into longer educational travels. Siblings may share wisdom or connect to learning. Communication involves teaching, publishing, or sharing beliefs. The mind seeks knowledge through diverse sources. Local environment supports intellectual growth. Education is pursued with enthusiasm and dedication."""
        (9 to 4) -> """Long journeys, higher learning, and foreign connections serve home, family, and roots. Home may be in foreign lands or shaped by different cultures. Family supports higher education and intellectual pursuits. Beliefs and philosophy influence domestic life. The end of life may involve travel or spiritual matters. Heritage includes exposure to different worldviews. Real estate may involve foreign property or educational institutions."""
        (9 to 5) -> """Long journeys, higher learning, and foreign connections serve creativity, pleasure, and children. Pleasure comes from travel, learning, and exploring new horizons. Children benefit from wisdom and diverse experiences. Creative teaching and sharing knowledge brings joy. Travel with children broadens their perspective. The heart finds fulfillment through exploration and discovery. Artistic expression is influenced by different cultures."""
        (9 to 6) -> """Long journeys, higher learning, and foreign connections encounter practical demands of health, work, and service. Work involves teaching, publishing, or foreign matters. Health may be affected by travel or exposure to different environments. Service comes through sharing wisdom or helping others learn. Daily routines may involve preparation for travel or study. The body requires care when traveling abroad. Practical skills support educational or foreign service work."""
        (9 to 7) -> """Long journeys, higher learning, and foreign connections serve partnerships, marriage, and close relationships. Marriage to a foreigner or someone from a different background. Legal matters may involve international connections or foreign laws. Partners share philosophical or religious interests. Travel with partners broadens both perspectives. The partner brings wisdom and expanded worldview. Business partnerships may involve international connections."""
        (9 to 9) -> """Long journeys, higher learning, and foreign connections find their natural home. Good education and travel bring opportunities for growth. The native seeks wisdom through diverse experiences and higher learning. Foreign travel expands understanding and perspective. Beliefs and philosophy are central to life. The mind is engaged with profound questions and spiritual matters. Wisdom comes through exploration of distant horizons."""
        (9 to 10) -> """Long journeys, higher learning, and foreign connections serve public standing, career, and honor. Career involves teaching, publishing, or foreign matters. Status comes through sharing wisdom or international connections. Public recognition comes through educational or philosophical contributions. Professional life involves exploration and discovery. Government or institutional roles may connect to education or foreign affairs. Honor comes through pursuit and sharing of knowledge."""
        (9 to 11) -> """Long journeys, higher learning, and wisdom connect to friendships and community. Foreign travel involves groups, societies, or collective expeditions. Education succeeds through study groups, academic communities, or collaborative learning. Philosophy and religion are explored within social contexts. The native finds wisdom through diverse friendships and cultural exchange. Publishing and teaching involve community platforms. Spiritual growth comes through belonging to meaningful groups. International connections bring knowledge and understanding."""
        (9 to 12) -> """Long journeys, higher learning, and foreign connections encounter hidden matters, solitude, or isolation. Secret studies or hidden wisdom may be pursued. Work in institutions abroad or secluded educational settings. Spiritual or philosophical exploration occurs in private. Foreign travel may involve secluded locations or spiritual retreats. The mind explores hidden dimensions of knowledge. Wisdom comes through solitary study or mystical pursuits."""

        // RULER OF X (Career, Status)
        (10 to 1) -> """Public standing, career, and honor serve personal identity and self-expression. Career shapes identity profoundly, with professional achievement defining who the native becomes. Public standing is central to self-concept and self-worth. Honor and reputation guide personal decisions and conduct. The native is recognized by many for their contributions. Authority and leadership come naturally when dignity supports this placement. The self is expressed through professional excellence and public service."""
        (10 to 2) -> """Public standing, career, and honor serve resource accumulation and material security. Wealth is rapidly acquired through career success and professional achievement. Status brings financial opportunities and material security. Money comes through career income, government connections, and institutional roles. Resources support the pursuit of honor and dignified position. Financial stability is tied to professional advancement. Values align with public service and professional excellence."""
        (10 to 3) -> """Public standing, career, and honor serve communication, learning, and local connections. Career involves writing, speaking, media, or communication professions. Public speaking and clear expression support professional advancement. Short journeys support professional activities and public engagement. Siblings and peers may help career development. The mind serves career goals and public reputation. Professional networks and public platforms support success."""
        (10 to 4) -> """Public standing, career, and honor serve home, family, and roots. Career affects home life, with professional demands influencing domestic arrangements. Family influences profession and career choices. Public reputation connects to family background and heritage. Status influences home environment and property choices. Parents may be prominent or supportive of career goals. The domestic foundation supports professional achievement."""
        (10 to 5) -> """Public standing, career, and honor serve creativity, pleasure, and children. Career involves creative professions or work with children. Status comes through artistic talent and creative contribution. Public recognition comes through creative work. The heart finds fulfillment through career that brings joy. Children may be involved in or benefit from professional life. Creative expression supports public standing and reputation."""
        (10 to 6) -> """Public standing, career, and honor encounter practical demands of health, work, and service. Career involves service, health professions, or practical work. Status is built through dedication and helpful activities. Public reputation comes through serving others. Health matters may affect career or be part of professional work. Daily routines structure professional life. The body serves as instrument of career success."""
        (10 to 7) -> """Public standing, career, and honor serve partnerships, marriage, and close relationships. Partnerships affect career success and public reputation. Marriage influences public standing and professional image. Business partnerships contribute to career achievement. The partner supports professional advancement. Public recognition connects to relationship success. Contracts and agreements support professional goals."""
        (10 to 8) -> """Public standing, career, and honor encounter transformation, crisis, and others' resources. Career undergoes profound transformation or crisis. Professional life involves managing others' resources or crisis situations. Death of career brings rebirth and regeneration. Status comes through navigating profound change. Public recognition comes through handling crisis. The profession serves those in transformation or crisis."""
        (10 to 9) -> """Public standing, career, and honor expand into long journeys, higher learning, and foreign connections. Career involves foreign affairs, teaching, publishing, or international matters. Status comes through sharing wisdom or exploration. Public recognition comes through educational or philosophical contributions. Professional life involves travel and discovery. Government or institutional roles may connect to foreign affairs or education. Honor comes through pursuit and sharing of knowledge."""
        (10 to 10) -> """Public standing, career, and honor find their natural home. Very favorable for worldly position and professional success. High honor comes through public service and achievement. Strong status is achieved through career excellence. The native is recognized by many and holds positions of authority. Government or institutional roles bring prominence. Parents or authority figures support professional standing. Dignity strengthens this fortunate position."""
        (10 to 11) -> """Career, status, and public standing flow into friendships and community. Professional success comes through networking and social connections. The native's reputation is built within group contexts or collective endeavors. Authority is exercised through leading communities or social organizations. Career involves working with groups, societies, or humanitarian causes. Public recognition comes through service to the community. Status is linked to social standing and influential friendships. The profession serves collective goals or public welfare."""
        (10 to 12) -> """Public standing, career, and honor encounter hidden matters, solitude, or institutional influences. Career involves hidden work, institutions, or requires solitude. Status is achieved through behind-the-scenes effort or service in secluded settings. Authority is exercised through managing hidden resources. Public recognition comes through sacrifice or unseen effort. Work in hospitals, prisons, or spiritual institutions. The profession serves those who are unseen or in need of care."""

        // RULER OF XI (Friends, Hopes)
        (11 to 1) -> """Friendships, hopes, and community serve personal identity and self-expression. Identity is defined through friendships and social connections. The native's social nature brings success and fulfillment. Self is shaped by community involvement and collective endeavors. Friends become like family and provide essential support. Hopes and wishes are pursued through group activities. The future is built through connections with others who share similar visions."""
        (11 to 2) -> """Friendships, hopes, and community serve resource accumulation and material security. Friends support financial goals and business endeavors. Wealth comes through community connections and group enterprises. Money is earned through networking and social circles. Resources are shared within the community. Values are shaped by collective goals and humanitarian purposes. Financial success comes through collaboration and mutual support."""
        (11 to 3) -> """Friendships, hopes, and community serve communication, learning, and local connections. Friends are found in different places and connected through communication. Siblings may become friends or allies. The mind is engaged with social networks and group discussions. Local connections provide a foundation for community involvement. Communication skills support social success. Information flows through the social network."""
        (11 to 4) -> """Friendships, hopes, and community serve home, family, and roots. Home becomes a gathering place for friends and community. Family friends support position and provide assistance. Home life is shaped by community involvement. The domestic environment welcomes others and supports social connections. Heritage includes community traditions and social organizations. Real estate may involve group ownership or collective spaces."""
        (11 to 5) -> """Friendships, hopes, and community serve creativity, pleasure, and children. Cheerful and social pleasure comes through community involvement. Children are supported by the wider community. Pleasure is found through friendship and group activities. Creative pursuits succeed through collaboration. The heart finds fulfillment through belonging to groups. Joy comes from shared experiences and collective endeavors."""
        (11 to 6) -> """Friendships, hopes, and community encounter practical demands of health, work, and service. Friends are connected to work or serve together. Service to the community becomes a shared endeavor. Health is supported by belonging to supportive groups. Daily routines involve collaboration with friends and associates. Work relationships blend with friendships. Physical well-being is enhanced through social harmony."""
        (11 to 7) -> """Friendships, hopes, and community serve partnerships, marriage, and close relationships. Partners become friends, or friends become partners. Good affairs and romantic connections form through social networks. Marriage often comes through friendship or community connections. Business partnerships are supported by the social circle. Close relationships enhance social standing. The spouse or partner is also a friend and ally."""
        (11 to 8) -> """Friendships, hopes, and community encounter transformation, crisis, and others' resources. Gain comes through friends' resources and shared wealth. Inheritance may come from community connections or collective resources. Hidden support is provided by associates and friends. Crisis brings the community together. Transformation occurs through social causes or group experiences. The social circle provides strength during difficult times."""
        (11 to 9) -> """Friendships, hopes, and community expand into long journeys, higher learning, and foreign connections. Friends come from foreign countries or different backgrounds. Wisdom is gained through community and collective learning. Foreign social connections broaden perspective. The community includes diverse perspectives and cultures. Spiritual growth comes through belonging to meaningful groups. International connections bring knowledge and understanding."""
        (11 to 10) -> """Friendships, hopes, and community serve public standing, career, and honor. Friends support professional goals and career advancement. Career benefits from community connections and social networks. Status comes through influential friendships and social standing. Public recognition is enhanced by community involvement. Professional life is supported by the social circle. The profession serves collective goals or public welfare."""
        (11 to 11) -> """Friendships, hopes, and community find their natural home. Influential and numerous acquaintances provide support and opportunity. Strong community position brings fulfillment and success. The native is deeply embedded in social networks and collective endeavors. Benefactors and supporters are abundant. Hopes and wishes are achieved through collaboration. The future is bright through connections with others."""

        // RULER OF XII (Enemies, Hidden Matters)
        (12 to 1) -> """Hidden matters, institutions, and solitude serve personal identity and self-expression. Grave troubles in early life may shape character profoundly. Hidden enemies undermine identity and require discernment. The secret self is known only to the native. Identity is shaped through inner work and spiritual practice. The physical body may be sensitive to hidden factors. Self-expression comes through private or secluded means."""
        (12 to 2) -> """Hidden matters, institutions, and solitude serve resource accumulation and material security. Numerous difficulties may be encountered in establishing position. Hidden losses require careful management. Secret resources may provide unseen support. Wealth comes through hidden or behind-the-scenes means. Values are shaped by spiritual or contemplative pursuits. Financial security requires discernment and awareness of hidden factors."""
        (12 to 3) -> """Hidden matters, institutions, and solitude serve communication, learning, and local connections. Secret communications may be necessary or carefully guarded. Hidden matters involve siblings or close associates. Dangerous journeys may lead to secluded places or institutions. The mind works with secrets or confidential information. Short journeys may involve isolated locations. Communication requires privacy and discernment."""
        (12 to 4) -> """Hidden matters, institutions, and solitude serve home, family, and roots. Home involves solitude, retreat, or institutional connections. Hidden family matters require discretion and careful handling. Secrets at home affect family dynamics. The domestic environment may connect to spiritual or secluded settings. The end of life may involve institutional care or isolated circumstances. Family heritage includes hidden elements or spiritual traditions."""
        (12 to 5) -> """Hidden matters, institutions, and solitude serve creativity, pleasure, and children. Pleasures are kept hidden or enjoyed in private. Secret romantic life requires discretion. Loss may come through pleasure or hidden indulgence. Creative work is conducted behind the scenes or in isolation. Children may have hidden needs or private circumstances. The heart's desires are pursued in quiet or secluded settings."""
        (12 to 6) -> """Hidden matters, institutions, and solitude encounter practical demands of health, work, and service. Work occurs in institutions, hospitals, or secluded settings. Hidden health factors affect well-being. Chronic illness may require care in isolated environments. Secret service is provided behind the scenes. Daily routines involve private or confidential activities. The body may require retreat for health maintenance. Service comes through helping those in seclusion."""
        (12 to 7) -> """Hidden matters, institutions, and solitude serve partnerships, marriage, and close relationships. Secret enemies may emerge through marriage or partnerships. Hidden partnerships operate behind the scenes. Enemies in relationships require discernment and caution. The partner may have hidden aspects or private struggles. Marriage may involve periods of separation or isolation. Business partnerships require careful investigation of hidden factors."""
        (12 to 8) -> """Hidden enemies, secrets, and suffering connect to death and others' resources. Institutions and hidden matters intertwine with transformation and legacies. Death may occur in institutions, hospitals, or secluded places. Hidden service relates to others' resources. Secret enemies affect inheritances. The native's undoing connects to shared resources or transformation. Suffering in secret or through institutions leads to profound change. Hidden work with those near death or in crisis."""
        (12 to 9) -> """Hidden matters, institutions, and solitude expand into long journeys, higher learning, and foreign connections. Secret spiritual work is pursued in private or secluded settings. Hidden wisdom comes through solitary study or mystical pursuits. Foreign institutions or distant locations provide isolation for spiritual work. The mind explores hidden dimensions of knowledge. Wisdom comes through inner work as much as outer study."""
        (12 to 10) -> """Hidden matters, institutions, and solitude serve public standing, career, and honor. Career involves hidden work, research, or service in secluded settings. Secret authority is exercised behind the scenes. Status comes through hidden means or managing confidential matters. Public recognition comes through sacrifice or unseen effort. Work in hospitals, prisons, or spiritual institutions. The profession serves those who are unseen or in need of care."""
        (12 to 11) -> """Hidden matters, institutions, and solitude serve friendships, hopes, and community. Hidden enemies may be found among friends, requiring discernment. Secret alliances form within the community. Suffering may come through social connections when dignity is poor. Friends may have hidden struggles or require support. Community work involves behind-the-scenes activities. Hopes are pursued in isolation or through spiritual groups."""
        (12 to 12) -> """Hidden matters, institutions, and solitude find their natural home. Deep focus on hidden matters comes naturally. Work in institutions, hospitals, or secluded settings is favored. Hidden enemies may multiply, requiring constant discernment. Secrets abound and must be carefully managed. The native is deeply introspective and spiritually inclined. Service comes through helping others in isolation or crisis."""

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
