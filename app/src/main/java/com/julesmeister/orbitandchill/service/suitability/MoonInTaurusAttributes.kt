package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Taurus Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Taurus: Fixed Earth - Stable, sensual, practical, security-oriented, value-driven
 *
 * Moon in Taurus = Emotionally grounded, need for comfort and stability, sensual feelings
 * EXALTED placement - Moon is strongest in Taurus!
 */
object MoonInTaurusAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> taurus1stHouse()
            2 -> taurus2ndHouse()
            3 -> taurus3rdHouse()
            4 -> taurus4thHouse()
            5 -> taurus5thHouse()
            6 -> taurus6thHouse()
            7 -> taurus7thHouse()
            8 -> taurus8thHouse()
            9 -> taurus9thHouse()
            10 -> taurus10thHouse()
            11 -> taurus11thHouse()
            12 -> taurus12thHouse()
            else -> null
        }
    }

    private fun taurus1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 1,

        strengths = listOf("Emotional stability", "Grounded presence", "Sensual nature", "Reliable feelings", "Calm demeanor"),
        challenges = listOf("Emotional stubbornness", "Resistance to change", "Possessiveness", "Slow emotional processing"),
        motivations = listOf("Emotional security", "Comfort and pleasure", "Stability in feelings", "Material wellbeing"),
        talents = listOf("Creating comfort", "Sensual expression", "Steady emotions", "Practical nurturing"),
        coreTraits = listOf("Emotionally stable", "Sensually grounded", "Comfort-seeking", "Practically nurturing", "Steadfast"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Calm, stable emotional presence, sensual and grounded, comfort radiates from identity",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Banking/finance", "Real estate", "Agriculture/farming", "Culinary arts",
            "Massage therapy", "Interior design", "Luxury goods", "Art dealing",
            "Horticulture", "Music/singing", "Comfort product design"
        ),
        businessIdeas = listOf(
            "Organic farm or garden center",
            "Comfort food restaurant",
            "Luxury home goods store",
            "Sensory wellness spa",
            "Art gallery or antique shop",
            "High-end real estate",
            "Artisan food production",
            "Sustainable farming business"
        ),
        workStyle = "Steady, reliable, needs comfortable environment, values security and routine",
        idealWorkEnvironment = "Comfortable, stable, aesthetically pleasing, good compensation, sensory-friendly",
        leadershipStyle = "Leads through calm stability and practical reliability, creates comfortable team environment",

        // LOVE & RELATIONSHIPS
        loveStyle = "Loyal, sensual, stable love, expresses affection through touch and material comfort",
        romanticNeeds = listOf("Physical affection", "Stability", "Sensual pleasure", "Financial security", "Loyalty", "Comfort together"),
        idealPartnerTraits = listOf("Stable", "Loyal", "Sensual", "Financially responsible", "Affectionate", "Reliable"),
        relationshipChallenges = listOf("Stubbornness", "Possessiveness", "Resistance to relationship changes", "Materialistic focus"),
        dealbreakers = listOf("Instability", "Disloyalty", "Financial irresponsibility", "Lack of physical affection", "Constant change"),

        // MONEY & FINANCES
        moneyApproach = "Conservative, security-focused, values financial stability, good with savings",
        incomeStreams = listOf(
            "Steady employment income", "Real estate investments", "Agricultural income",
            "Luxury goods sales", "Comfort services", "Art/music revenue"
        ),
        spendingTendencies = "Spends on quality comfort items, good food, sensual pleasures, home beautification",
        wealthBuildingTips = listOf(
            "Build steady savings habit",
            "Invest in real estate and tangible assets",
            "Use natural money management skills",
            "Create multiple stable income streams"
        ),

        // LEARNING & GROWTH
        learningStyle = "Slow, steady, hands-on learning, needs practical application and sensory engagement",
        educationApproach = "Values practical education, learns best in comfortable environment, steady progress",
        skillDevelopment = listOf("Practical skills", "Sensory arts", "Financial management", "Patience", "Reliability"),
        mentalStrengths = listOf("Practical thinking", "Steady focus", "Good memory", "Common sense"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Throat", "Neck", "Thyroid", "Vocal cords", "Lower jaw"),
        wellnessActivities = listOf(
            "Yoga", "Walking in nature", "Gardening", "Massage",
            "Singing", "Cooking healthy food", "Gentle exercise", "Sensory wellness"
        ),
        stressManagement = "Physical comfort, nature time, good food, massage, music, sensory pleasures",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Shoulders", "Jaw"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Gardening", "Cooking/baking", "Music (singing/instruments)", "Art collecting",
            "Nature walks", "Interior decorating", "Wine tasting", "Pottery/sculpture"
        ),
        creativeOutlets = listOf("Sensory arts", "Music", "Cooking as art", "Sculpture", "Interior design"),
        leisureActivities = listOf("Enjoying nature", "Fine dining", "Spa days", "Art appreciation", "Relaxing at home"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Stability", "Sensual pleasure", "Material security", "Grounded living"),
        soulPurpose = "To create stability and beauty, ground emotions, appreciate sensory life",
        karmaLessons = listOf("Flexibility", "Non-attachment to material", "Embracing change", "Emotional openness"),
        spiritualGifts = listOf("Grounding presence", "Creating comfort", "Appreciation of beauty", "Emotional stability"),

        // HOME & FAMILY
        homeStyle = "Comfortable, beautiful, stable, filled with quality items, sensory-pleasing environment",
        familyRole = "The stable grounding force, reliable nurturer, provider of comfort",
        domesticNeeds = listOf("Comfortable furniture", "Beautiful environment", "Good kitchen", "Quality over quantity"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Calm, steady social presence, loyal friendships, enjoys comfortable social settings",
        communicationStrengths = listOf("Calm speaking", "Reliable word", "Practical advice", "Soothing voice"),
        networkingApproach = "Steady, builds long-term connections, values quality over quantity",
        friendshipStyle = "Loyal, stable, provides comfort and reliability, long-lasting bonds"
    )

    private fun taurus2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 2,

        strengths = listOf("Excellent money management", "Strong earning potential", "Values stability", "Practical resource use", "Sensory value appreciation"),
        challenges = listOf("Overly materialistic", "Emotional attachment to possessions", "Resistance to financial change", "Comfort spending"),
        motivations = listOf("Financial security", "Material comfort", "Building wealth", "Sensory pleasure ownership"),
        talents = listOf("Natural money sense", "Value assessment", "Resource management", "Wealth attraction"),
        coreTraits = listOf("Financially grounded", "Materially secure", "Sensually oriented", "Stability-seeking", "Value-conscious"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions tied to money and possessions, values comfort and stability, sensual relationship with resources",

        careerFields = listOf(
            "Financial planning", "Banking", "Real estate investment", "Antique dealing",
            "Luxury goods sales", "Agricultural investment", "Art appraising", "Resource management",
            "Wealth management", "Property management", "Food industry"
        ),
        businessIdeas = listOf(
            "Investment property portfolio",
            "High-end resale shop",
            "Financial consulting practice",
            "Luxury goods boutique",
            "Farm-to-table business",
            "Art investment consulting",
            "Comfort product line",
            "Real estate development"
        ),
        workStyle = "Focuses on steady earning, values financial stability, practical approach to income",
        idealWorkEnvironment = "Financially stable company, good benefits, comfortable workspace, values compensation",
        leadershipStyle = "Leads through financial wisdom and practical resource management",

        loveStyle = "Shows love through gifts and providing material comfort, values partner's financial stability",
        romanticNeeds = listOf("Financial security together", "Shared values", "Material comfort", "Loyalty", "Sensual pleasures"),
        idealPartnerTraits = listOf("Financially responsible", "Values quality", "Generous", "Stable", "Appreciates comfort"),
        relationshipChallenges = listOf("Materialism in relationships", "Possessiveness", "Stubbornness about money", "Emotional attachment to gifts"),
        dealbreakers = listOf("Financial irresponsibility", "Wastefulness", "Instability", "Not valuing quality", "Disloyalty"),

        moneyApproach = "Conservative, security-focused, excellent at saving and building wealth, values tangible assets",
        incomeStreams = listOf(
            "Stable employment", "Real estate income", "Investment returns",
            "Agricultural revenue", "Luxury sales commissions", "Property rentals"
        ),
        spendingTendencies = "Buys quality over quantity, comfort items, sensory pleasures, beautiful possessions",
        wealthBuildingTips = listOf(
            "Continue building savings (natural talent)",
            "Invest in real estate and land",
            "Trust financial instincts",
            "Build passive income from assets",
            "Balance spending on comfort with wealth-building"
        ),

        learningStyle = "Learns about money through practical experience, values financial education",
        educationApproach = "Invests in education that increases earning potential, practical financial learning",
        skillDevelopment = listOf("Financial management mastery", "Investment knowledge", "Value assessment", "Resource optimization"),
        mentalStrengths = listOf("Practical money thinking", "Long-term financial planning", "Value instincts", "Resource awareness"),

        healthFocus = listOf("Throat/neck tension from money stress", "Comfort eating", "Weight management", "Thyroid from financial anxiety"),
        wellnessActivities = listOf(
            "Mindful eating", "Nature walks", "Massage therapy", "Yoga",
            "Cooking healthy gourmet food", "Gardening", "Singing for throat health"
        ),
        stressManagement = "Financial security actions, physical comfort, good food, nature, sensory pleasures",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Lower jaw", "Vocal cords"),

        hobbySuggestions = listOf(
            "Collecting valuable items", "Gardening for food", "Gourmet cooking",
            "Wine collecting", "Art appreciation", "Antique hunting", "Financial podcasts",
            "Real estate browsing", "Sustainable farming hobbies"
        ),
        creativeOutlets = listOf("Creating valuable art", "Culinary arts", "Crafts for sale", "Interior design"),
        leisureActivities = listOf("Shopping for quality", "Fine dining", "Nature appreciation", "Visiting museums"),

        lifeThemes = listOf("Financial security", "Material abundance", "Sensory pleasure", "Resource mastery"),
        soulPurpose = "To master financial security and share abundance, appreciate material world's beauty",
        karmaLessons = listOf("Non-attachment to possessions", "Sharing wealth", "Flexibility with resources", "Spiritual value beyond material"),
        spiritualGifts = listOf("Wealth manifestation", "Resource wisdom", "Grounding through material", "Appreciation mastery"),

        homeStyle = "Filled with beautiful quality possessions, comfortable luxury, valuable items, sensory-pleasing",
        familyRole = "Financial provider, resource manager, creates material security for family",
        domesticNeeds = listOf("Quality furnishings", "Financial security", "Beautiful possessions", "Comfortable environment"),

        socialStyle = "Values friends who appreciate quality, loyal, shares resources generously",
        communicationStrengths = listOf("Practical financial advice", "Calm value discussions", "Reliable money talk"),
        networkingApproach = "Builds valuable connections, financial networking, long-term professional relationships",
        friendshipStyle = "Generous with resources, loyal, values lasting friendships, shares abundance"
    )

    private fun taurus3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 3,

        strengths = listOf("Calm communication", "Practical thinking", "Reliable speaker", "Sensual voice", "Steady mind"),
        challenges = listOf("Stubborn in opinions", "Slow to change mind", "Resistance to new ideas", "Overly practical thinking"),
        motivations = listOf("Comfortable communication", "Practical knowledge", "Stable learning", "Sensory education"),
        talents = listOf("Soothing voice", "Practical teaching", "Grounded thinking", "Reliable messaging"),
        coreTraits = listOf("Calm communicator", "Practical thinker", "Steady learner", "Sensory-oriented speaker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Calm, steady communication style, practical thinking, sensual voice and messaging",

        careerFields = listOf(
            "Voice acting", "Radio broadcasting", "Practical writing", "Teaching practical subjects",
            "Counseling (calm approach)", "Music education", "Agricultural journalism",
            "Food writing", "Real estate communications", "Nature education"
        ),
        businessIdeas = listOf(
            "Practical education courses",
            "Voiceover business",
            "Food blogging/writing",
            "Nature guide services",
            "Calm communication coaching",
            "Practical knowledge publishing",
            "Gardening workshops",
            "Sensory learning programs"
        ),
        workStyle = "Communicates steadily and reliably, thinks practically, values comfortable learning environment",
        idealWorkEnvironment = "Calm, aesthetically pleasing, allows steady thinking, comfortable communication spaces",
        leadershipStyle = "Leads through calm practical communication and reliable messaging",

        loveStyle = "Expresses love through calm words and practical communication, values steady conversations",
        romanticNeeds = listOf("Calm communication", "Practical discussions", "Pleasant voice tones", "Steady conversations", "Sensory verbal connection"),
        idealPartnerTraits = listOf("Calm speaker", "Practical thinker", "Pleasant voice", "Reliable communicator", "Good listener"),
        relationshipChallenges = listOf("Stubbornness in arguments", "Resistance to partner's ideas", "Slow to apologize", "Overly practical in romance"),
        dealbreakers = listOf("Harsh communication", "Constantly changing opinions", "Unreliable words", "Loud arguments", "Disrespect"),

        moneyApproach = "Earns through practical communication, steady writing/speaking income, values communication education",
        incomeStreams = listOf(
            "Teaching income", "Writing fees", "Voice work payments",
            "Communication consulting", "Practical course sales", "Publishing revenue"
        ),
        spendingTendencies = "Spends on quality books, comfortable learning tools, pleasant communication devices",
        wealthBuildingTips = listOf(
            "Monetize calm communication skills",
            "Publish practical knowledge",
            "Build teaching business",
            "Create steady content income"
        ),

        learningStyle = "Slow, steady, practical learning, needs hands-on sensory engagement with material",
        educationApproach = "Values practical education, comfortable learning environment, steady knowledge building",
        skillDevelopment = listOf("Public speaking (calm style)", "Practical writing", "Teaching skills", "Voice training", "Listening mastery"),
        mentalStrengths = listOf("Practical thinking", "Steady focus", "Common sense", "Calm analysis", "Sensory memory"),

        healthFocus = listOf("Throat/voice health", "Shoulder tension", "Arm/hand strain from writing", "Nervous system needs calm"),
        wellnessActivities = listOf(
            "Singing", "Gentle yoga", "Walking and talking", "Massage for shoulders",
            "Handwriting/journaling", "Breathing exercises", "Nature observation"
        ),
        stressManagement = "Calm conversations, nature walks, pleasant reading, soothing music, comfortable communication",
        bodyAreas = listOf("Throat", "Shoulders", "Arms", "Hands", "Lungs"),

        hobbySuggestions = listOf(
            "Writing (practical topics)", "Singing", "Gardening with siblings", "Nature journaling",
            "Book clubs", "Cooking classes", "Local food tours", "Craft communications",
            "Neighborhood beautification", "Practical podcasting"
        ),
        creativeOutlets = listOf("Practical writing", "Singing", "Food blogging", "Nature poetry", "Calm storytelling"),
        leisureActivities = listOf("Reading comfortably", "Pleasant conversations", "Nature walks", "Sensory learning"),

        lifeThemes = listOf("Practical communication", "Steady learning", "Calm expression", "Sensory knowledge"),
        soulPurpose = "To communicate practical wisdom calmly and build steady knowledge",
        karmaLessons = listOf("Mental flexibility", "Openness to new ideas", "Quick thinking when needed", "Releasing stubbornness"),
        spiritualGifts = listOf("Soothing voice", "Practical wisdom", "Calm presence", "Grounding communication"),

        homeStyle = "Comfortable reading spaces, pleasant communication areas, quality books, calm atmosphere",
        familyRole = "Calm communicator, practical advisor, reliable sibling/relative, soothing presence",
        domesticNeeds = listOf("Quiet spaces for thinking", "Comfortable study area", "Pleasant communication zones", "Quality learning tools"),

        socialStyle = "Calm in local community, pleasant neighbor, practical communicator, steady friendships nearby",
        communicationStrengths = listOf("Calm delivery", "Practical content", "Soothing voice", "Reliable messaging", "Good listening"),
        networkingApproach = "Steady local connections, practical knowledge sharing, calm networking",
        friendshipStyle = "Calm conversations, practical advice giving, loyal local friendships, steady communication"
    )

    private fun taurus4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 4,

        strengths = listOf("Deep emotional security", "Stable home foundation", "Strong family bonds", "Comfortable private life", "Grounded roots"),
        challenges = listOf("Resistance to leaving home", "Stubborn family patterns", "Overly attached to past", "Materialistic home focus"),
        motivations = listOf("Creating beautiful home", "Family security", "Emotional comfort", "Stable foundation"),
        talents = listOf("Home beautification", "Family grounding", "Creating comfort", "Stable nurturing"),
        coreTraits = listOf("Deeply rooted", "Home-loving", "Family-oriented", "Comfort-creating", "Emotionally stable"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Strongest emotions at home, deeply rooted in family and comfort, stable private foundation",

        careerFields = listOf(
            "Real estate (especially home)", "Interior design", "Home staging", "Family counseling",
            "Property management", "Home-based businesses", "Family farming", "Domestic services",
            "Heritage preservation", "Home comfort products"
        ),
        businessIdeas = listOf(
            "Home comfort business from house",
            "Real estate focusing on family homes",
            "Interior design for comfort",
            "Family heirloom sales",
            "Home-based food business",
            "Property rental business",
            "Heritage crafts",
            "Sustainable home products"
        ),
        workStyle = "Prefers working from comfortable home, values work-life balance for family time",
        idealWorkEnvironment = "Home office or very comfortable workplace, family-friendly, stable",
        leadershipStyle = "Leads like stable family head, creates comfortable team culture, nurturing but firm",

        loveStyle = "Creates comfortable beautiful home together, strong family values, stable domestic partnership",
        romanticNeeds = listOf("Shared home values", "Creating comfort together", "Family planning alignment", "Domestic stability", "Beautiful living space"),
        idealPartnerTraits = listOf("Home-loving", "Family-oriented", "Stable", "Appreciates comfort", "Reliable", "Good provider"),
        relationshipChallenges = listOf("Stubbornness about home decisions", "Resistance to moving", "Overly focused on domestic life", "Possessive of home"),
        dealbreakers = listOf("Instability", "No interest in home", "Constant moving", "Disrespect for family", "Uncomfortable living"),

        moneyApproach = "Earns to create beautiful secure home, invests in property, saves for family security",
        incomeStreams = listOf(
            "Home-based business income", "Real estate investments", "Property rentals",
            "Family business", "Domestic services", "Home comfort product sales"
        ),
        spendingTendencies = "Spends heavily on home beautification, quality furniture, family comfort, property improvements",
        wealthBuildingTips = listOf(
            "Invest in real estate (natural strength)",
            "Build home-based income",
            "Create family wealth",
            "Balance home spending with savings",
            "Property appreciation focus"
        ),

        learningStyle = "Learns best at home, emotionally invested in family history, practical domestic knowledge",
        educationApproach = "Values education that supports family, comfortable home learning, heritage studies",
        skillDevelopment = listOf("Home management mastery", "Family relations", "Interior design", "Domestic arts", "Property knowledge"),
        mentalStrengths = listOf("Strong emotional foundation", "Family wisdom", "Practical home thinking", "Stable inner world"),

        healthFocus = listOf("Stomach/digestive issues from family stress", "Chest/breast health", "Emotional eating at home", "Comfort food tendencies"),
        wellnessActivities = listOf(
            "Home yoga", "Gardening", "Cooking healthy comfort food", "Family walks",
            "Home spa treatments", "Comfortable home exercise", "Domestic meditation"
        ),
        stressManagement = "Time at home, family comfort, beautifying living space, cooking, domestic pleasures, nature at home",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system", "Womb"),

        hobbySuggestions = listOf(
            "Home improvement projects", "Gardening", "Genealogy research", "Cooking/baking",
            "Interior decorating", "Family history preservation", "Home crafts",
            "Antique collecting for home", "Sustainable homesteading"
        ),
        creativeOutlets = listOf("Home decoration", "Family recipes", "Domestic arts", "Heritage crafts", "Garden design"),
        leisureActivities = listOf("Relaxing at home", "Family gatherings", "Home entertaining", "Domestic pleasures", "Property care"),

        lifeThemes = listOf("Home and family", "Emotional security", "Stable foundation", "Comfortable roots"),
        soulPurpose = "To create beautiful stable home and provide grounded family foundation",
        karmaLessons = listOf("Flexibility in living situations", "Leaving nest when appropriate", "Non-attachment to property", "Emotional openness beyond family"),
        spiritualGifts = listOf("Deep grounding", "Family wisdom", "Creating sanctuary", "Emotional stability"),

        homeStyle = "BEAUTIFUL, comfortable, stable, filled with quality items, sensory paradise, family-centered",
        familyRole = "The grounding stable force, home creator, family anchor, comfort provider",
        domesticNeeds = listOf("Beautiful comfortable home", "Quality furnishings", "Stable living situation", "Family gathering spaces", "Nature access"),

        socialStyle = "Private but hospitable, welcomes close ones to beautiful home, family-focused socially",
        communicationStrengths = listOf("Calm family discussions", "Practical home advice", "Soothing domestic presence"),
        networkingApproach = "Family and home-based connections, private but loyal, stable networks",
        friendshipStyle = "Welcomes friends to comfortable home, loyal family-like friendships, stable bonds"
    )

    private fun taurus5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 5,

        strengths = listOf("Sensual creativity", "Stable romance", "Practical artistry", "Patient with children", "Reliable joy"),
        challenges = listOf("Possessive in romance", "Stubborn in play", "Resistant to creative change", "Comfort zone creativity"),
        motivations = listOf("Sensual pleasure", "Creative comfort", "Stable romance", "Beautiful expression"),
        talents = listOf("Sensory arts", "Loyal romance", "Patient parenting", "Beautiful creation"),
        coreTraits = listOf("Sensually creative", "Loyally romantic", "Patiently playful", "Comfortably expressive"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through sensual creativity and stable romance, comfortable joyful expression",

        careerFields = listOf(
            "Fine arts", "Music performance", "Culinary arts", "Children's sensory education",
            "Art dealing", "Creative comfort design", "Early childhood music",
            "Luxury entertainment", "Sensory play therapy", "Artisan crafts"
        ),
        businessIdeas = listOf(
            "Art studio or gallery",
            "Music lessons business",
            "Children's sensory programs",
            "Comfort toy creation",
            "Gourmet food art",
            "Luxury creative goods",
            "Sensory play spaces",
            "Artisan craft business"
        ),
        workStyle = "Creative work in comfortable environment, steady artistic production, values creative security",
        idealWorkEnvironment = "Beautiful creative space, stable income from creativity, comfortable studio, sensory-rich",
        leadershipStyle = "Leads creatively with calm stability, creates comfortable creative culture",

        loveStyle = "Loyal, sensual, stable romance, expresses love through gifts and physical affection",
        romanticNeeds = listOf("Physical affection", "Stable relationship", "Sensual pleasure", "Beautiful dates", "Loyalty", "Comfort together"),
        idealPartnerTraits = listOf("Loyal", "Sensual", "Affectionate", "Stable", "Appreciates beauty", "Generous", "Patient"),
        relationshipChallenges = listOf("Possessiveness", "Stubbornness in romance", "Resistance to relationship evolution", "Jealousy"),
        dealbreakers = listOf("Infidelity", "Instability", "Lack of affection", "Disloyalty", "No sensual connection", "Cheapness"),

        moneyApproach = "Conservative with creative finances, steady artistic income, invests in creative pleasures wisely",
        incomeStreams = listOf(
            "Art sales", "Music performances", "Creative teaching", "Craft sales",
            "Children's programs", "Luxury creative services", "Artisan goods"
        ),
        spendingTendencies = "Spends on quality art supplies, sensual pleasures, beautiful creative items, children's comfort",
        wealthBuildingTips = listOf(
            "Build steady creative income",
            "Sell quality art consistently",
            "Invest creative earnings wisely",
            "Balance pleasure spending with savings"
        ),

        learningStyle = "Learns creatively through sensory engagement, hands-on artistic practice, patient skill-building",
        educationApproach = "Values creative education, comfortable learning environment, practical artistic training",
        skillDevelopment = listOf("Artistic mastery", "Musical skills", "Patient teaching", "Sensory awareness", "Creative stability"),
        mentalStrengths = listOf("Creative practical thinking", "Steady artistic focus", "Sensory intelligence", "Patient creativity"),

        healthFocus = listOf("Heart health (enjoyment area)", "Back issues", "Throat from creative expression", "Pleasure balance for health"),
        wellnessActivities = listOf(
            "Dancing", "Singing", "Sensual movement", "Creative play",
            "Gardening with children", "Art therapy", "Music therapy", "Joyful exercise"
        ),
        stressManagement = "Creative expression, sensual pleasures, music, art, play, romance, beautiful experiences",
        bodyAreas = listOf("Heart", "Upper back", "Spine", "Throat (creative expression)"),

        hobbySuggestions = listOf(
            "Painting/sculpting", "Music (playing/singing)", "Gourmet cooking", "Gardening for beauty",
            "Collecting art", "Romantic dates", "Children's creative activities", "Sensory crafts",
            "Wine appreciation", "Theater/concerts"
        ),
        creativeOutlets = listOf("Visual arts", "Music creation", "Culinary arts", "Sensory crafts", "Performance"),
        leisureActivities = listOf("Art appreciation", "Romantic pleasures", "Beautiful experiences", "Sensual enjoyment", "Creative play"),

        lifeThemes = listOf("Sensual creativity", "Stable romance", "Beautiful joy", "Comfortable pleasure"),
        soulPurpose = "To create beauty and experience sensual joy while providing stable creative love",
        karmaLessons = listOf("Non-possessive love", "Creative risk-taking", "Spontaneity in romance", "Sharing creative joy"),
        spiritualGifts = listOf("Grounded creativity", "Loyal love", "Beauty appreciation", "Patient nurturing"),

        homeStyle = "Beautiful creative spaces, comfortable play areas, sensory-rich for children, artistic touches",
        familyRole = "Creative patient parent, loyal romantic partner, playful but stable, artistic family member",
        domesticNeeds = listOf("Creative studio space", "Beautiful environment", "Comfortable play areas", "Sensory-rich home"),

        socialStyle = "Enjoys beautiful social events, loyal playful friendships, comfortable entertaining",
        communicationStrengths = listOf("Creative expression", "Calm playful talk", "Artistic sharing", "Patient child communication"),
        networkingApproach = "Creative community building, stable artistic connections, sensory event networking",
        friendshipStyle = "Loyal playful friendships, shares creative pleasures, stable joyful bonds"
    )

    private fun taurus6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 6,

        strengths = listOf("Steady work ethic", "Practical health approach", "Reliable service", "Comfortable routines", "Patient daily work"),
        challenges = listOf("Stubborn routines", "Resistance to schedule changes", "Comfort eating", "Slow health adjustments"),
        motivations = listOf("Comfortable work life", "Health stability", "Practical service", "Steady routines"),
        talents = listOf("Creating comfortable routines", "Practical health management", "Reliable daily work", "Patient service"),
        coreTraits = listOf("Steadily diligent", "Health-conscious", "Routine-loving", "Practically helpful", "Comfort-oriented worker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through daily work and health routines, comfortable steady service",

        careerFields = listOf(
            "Nutrition/dietetics", "Massage therapy", "Nursing (comfort care)", "Personal training (gentle approach)",
            "Agricultural work", "Food service", "Health spa services", "Veterinary care",
            "Occupational therapy", "Practical healthcare", "Stable service jobs"
        ),
        businessIdeas = listOf(
            "Wellness spa",
            "Healthy meal prep service",
            "Gentle fitness studio",
            "Nutrition consulting",
            "Comfortable workspace design",
            "Organic farming",
            "Pet care services",
            "Health food business"
        ),
        workStyle = "Steady, reliable, needs comfortable work environment, values routine and stability",
        idealWorkEnvironment = "Comfortable, stable hours, good benefits, pleasant workspace, health-conscious company",
        leadershipStyle = "Leads through steady example and creating comfortable work culture",

        loveStyle = "Shows love through daily acts of service, creates comfortable routines together, practical care",
        romanticNeeds = listOf("Shared healthy routines", "Practical daily life", "Comfortable home life", "Service appreciation", "Health-conscious partner"),
        idealPartnerTraits = listOf("Healthy lifestyle", "Appreciates service", "Stable routines", "Practical", "Comfortable presence"),
        relationshipChallenges = listOf("Stubbornness about routines", "Health obsession", "Resistance to schedule changes", "Service without boundaries"),
        dealbreakers = listOf("Unhealthy lifestyle", "Chaotic routines", "Taking service for granted", "Instability", "Poor hygiene"),

        moneyApproach = "Earns through steady reliable work, values health-related income, practical daily earnings",
        incomeStreams = listOf(
            "Stable employment", "Health services income", "Agricultural revenue",
            "Service work pay", "Nutrition consulting fees", "Wellness coaching"
        ),
        spendingTendencies = "Spends on quality health products, comfortable work items, organic food, wellness services",
        wealthBuildingTips = listOf(
            "Build steady service income",
            "Monetize health knowledge",
            "Create wellness business",
            "Invest health earnings wisely"
        ),

        learningStyle = "Practical hands-on health learning, steady skill-building, comfortable educational environment",
        educationApproach = "Values practical health education, steady certification programs, comfortable learning pace",
        skillDevelopment = listOf("Health knowledge", "Service skills", "Practical techniques", "Routine optimization", "Body awareness"),
        mentalStrengths = listOf("Practical health thinking", "Steady work focus", "Common sense wellness", "Routine intelligence"),

        healthFocus = listOf("Digestive health IMPORTANT", "Weight management", "Throat issues", "Comfort eating tendencies", "Steady exercise needed"),
        wellnessActivities = listOf(
            "Gentle yoga", "Walking", "Gardening for health", "Healthy cooking",
            "Massage", "Swimming", "Steady exercise routine", "Nature therapy"
        ),
        stressManagement = "Healthy eating, comfortable routines, nature time, massage, gentle exercise, sensory self-care",
        bodyAreas = listOf("Intestines", "Digestive system", "Pancreas", "Lower abdomen", "Throat"),

        hobbySuggestions = listOf(
            "Healthy cooking", "Gardening", "Gentle fitness", "Pet care",
            "Meal planning", "Wellness research", "Nature walks", "Sustainable living practices",
            "Herb growing", "Yoga practice"
        ),
        creativeOutlets = listOf("Healthy recipe creation", "Garden design", "Wellness blogging", "Practical crafts"),
        leisureActivities = listOf("Spa treatments", "Healthy dining", "Nature time", "Comfortable rest", "Pet time"),

        lifeThemes = listOf("Health and wellness", "Steady service", "Comfortable routines", "Practical daily life"),
        soulPurpose = "To serve through creating health and comfort in daily life",
        karmaLessons = listOf("Flexibility in routines", "Balanced health focus", "Accepting help", "Change adaptation"),
        spiritualGifts = listOf("Grounding service", "Health wisdom", "Routine mastery", "Practical healing"),

        homeStyle = "Comfortable organized home, healthy kitchen, stable routines, pet-friendly, wellness-focused",
        familyRole = "Health-conscious family member, steady routine keeper, reliable daily helper",
        domesticNeeds = listOf("Comfortable workspace at home", "Healthy kitchen", "Stable schedule", "Wellness environment"),

        socialStyle = "Serves community practically, comfortable with coworkers, steady workplace friendships",
        communicationStrengths = listOf("Practical health advice", "Calm work communication", "Reliable feedback"),
        networkingApproach = "Steady professional connections, health community involvement, practical networking",
        friendshipStyle = "Shows friendship through service, shares health interests, comfortable reliable bonds"
    )

    private fun taurus7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 7,

        strengths = listOf("Loyal partnerships", "Stable relationships", "Attracts reliable partners", "Sensual bonding", "Committed love"),
        challenges = listOf("Possessive in relationships", "Stubborn with partners", "Resistance to relationship growth", "Materialistic in partnerships"),
        motivations = listOf("Stable committed partnership", "Comfortable togetherness", "Loyal bonds", "Sensual connection"),
        talents = listOf("Creating stable relationships", "Loyal commitment", "Sensual partnership", "Practical relating"),
        coreTraits = listOf("Relationship-oriented", "Loyalty-seeking", "Sensually connected", "Partnership-stable", "Committed"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through partnerships, attracts stable sensual partners, committed loyal relating",

        careerFields = listOf(
            "Marriage counseling (stability-focused)", "Partnership consulting", "Relationship coaching",
            "Mediation (calm approach)", "Wedding planning", "Couples therapy",
            "Business partnership law", "Luxury event planning", "Relationship finance"
        ),
        businessIdeas = listOf(
            "Relationship stability coaching",
            "Wedding planning business",
            "Couples retreat center",
            "Partnership financial planning",
            "Commitment ceremony services",
            "Relationship product line",
            "Mediation practice",
            "Luxury couple experiences"
        ),
        workStyle = "Works well in stable partnerships, values long-term business relationships, reliable collaborations",
        idealWorkEnvironment = "Partnership-based but stable, comfortable collaborative spaces, loyal team culture",
        leadershipStyle = "Leads through stable partnerships and creating comfortable collaborative environment",

        loveStyle = "Deeply loyal, sensual, committed partnerships, seeks marriage or long-term bond, stable love",
        romanticNeeds = listOf("Loyalty", "Physical affection", "Stability", "Commitment", "Sensual connection", "Financial security together", "Beautiful shared life"),
        idealPartnerTraits = listOf("Loyal", "Stable", "Sensual", "Committed", "Reliable", "Affectionate", "Financially responsible", "Patient"),
        relationshipChallenges = listOf("Possessiveness", "Stubbornness in conflicts", "Resistance to relationship changes", "Jealousy", "Materialistic focus"),
        dealbreakers = listOf("Infidelity", "Instability", "Disloyalty", "Lack of commitment", "No physical affection", "Financial irresponsibility"),

        moneyApproach = "Earns through stable partnerships, values joint financial security, practical partnership investments",
        incomeStreams = listOf(
            "Business partnerships", "Relationship coaching income", "Wedding industry fees",
            "Couples services", "Partnership consulting", "Mediation fees"
        ),
        spendingTendencies = "Spends on quality couple experiences, beautiful shared items, comfortable partnership life",
        wealthBuildingTips = listOf(
            "Build wealth through stable partnerships",
            "Invest jointly wisely",
            "Create partnership businesses",
            "Value long-term collaborative income"
        ),

        learningStyle = "Learns best with stable study partner, practical relationship education, comfortable learning together",
        educationApproach = "Values partnership-focused education, relationship wisdom, practical collaborative learning",
        skillDevelopment = listOf("Relationship mastery", "Commitment skills", "Practical partnering", "Loyal bonding", "Sensual connection"),
        mentalStrengths = listOf("Partnership thinking", "Practical relationship wisdom", "Stable commitment focus", "Loyal understanding"),

        healthFocus = listOf("Kidney health (7th house)", "Lower back issues", "Relationship stress affecting body", "Balance in health"),
        wellnessActivities = listOf(
            "Couples yoga", "Partner massage", "Dancing with partner", "Couples workouts",
            "Cooking healthy meals together", "Nature walks as couple", "Partner wellness"
        ),
        stressManagement = "Quality time with partner, sensual connection, comfortable couple activities, physical affection, relationship security",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Adrenals"),

        hobbySuggestions = listOf(
            "Couples activities", "Dancing together", "Cooking as couple", "Gardening together",
            "Art appreciation dates", "Music events", "Relationship growth workshops",
            "Comfortable shared hobbies", "Partner projects"
        ),
        creativeOutlets = listOf("Creating together", "Couples art", "Shared music", "Partnership creativity"),
        leisureActivities = listOf("Romantic dinners", "Couple spa days", "Beautiful dates", "Comfortable togetherness", "Sensual experiences"),

        lifeThemes = listOf("Loyal partnership", "Stable commitment", "Sensual bonding", "Relationship security"),
        soulPurpose = "To create deeply stable loving partnership and experience loyal committed love",
        karmaLessons = listOf("Non-possessive love", "Flexibility in relationships", "Independence within partnership", "Sharing control"),
        spiritualGifts = listOf("Loyalty capacity", "Stable love creation", "Commitment mastery", "Grounded relating"),

        homeStyle = "Beautiful couple space, comfortable shared environment, sensual bedroom, quality shared items",
        familyRole = "Loyal committed partner, stable relationship creator, sensual spouse, reliable teammate",
        domesticNeeds = listOf("Comfortable couple spaces", "Beautiful shared home", "Sensual bedroom", "Partnership privacy"),

        socialStyle = "Social as stable couple, attracts loyal friends, comfortable in partnerships publicly",
        communicationStrengths = listOf("Calm partner communication", "Practical relationship talk", "Loyal expression", "Sensual verbal connection"),
        networkingApproach = "Partnership-based networking, stable professional relationships, loyal business connections",
        friendshipStyle = "Loyal one-on-one friendships, stable committed bonds, sensual comfortable connections"
    )

    private fun taurus8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 8,

        strengths = listOf("Steady emotional depth", "Practical transformation", "Sensual intimacy", "Financial joint resources mastery", "Grounded intensity"),
        challenges = listOf("Possessive in intimacy", "Stubborn about shared resources", "Resistance to deep change", "Materialistic in shared finances"),
        motivations = listOf("Stable deep bonds", "Financial security through others", "Sensual intimacy", "Practical transformation"),
        talents = listOf("Managing shared resources", "Sensual intimacy creation", "Grounded deep bonding", "Practical crisis management"),
        coreTraits = listOf("Deeply loyal", "Sensually intimate", "Financially stable in sharing", "Steadily transformative"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Deep steady emotions, sensual intimacy focus, practical about shared resources and transformation",

        careerFields = listOf(
            "Financial planning (investments)", "Estate planning", "Trust management", "Insurance",
            "Banking (loans/mortgages)", "Tax consulting", "Sex therapy (sensual approach)",
            "Grief counseling (grounded)", "Inheritance law", "Sustainable death care"
        ),
        businessIdeas = listOf(
            "Investment management firm",
            "Estate planning practice",
            "Sustainable burial services",
            "Financial crisis consulting",
            "Intimacy coaching",
            "Trust fund management",
            "Inheritance organization",
            "Resource transformation"
        ),
        workStyle = "Steady with deep work, practical crisis management, reliable in intense situations",
        idealWorkEnvironment = "Stable but allows depth work, financially secure, comfortable with intensity",
        leadershipStyle = "Leads through calm depth and practical transformation guidance",

        loveStyle = "Deeply sensual intimate connection, loyal sexual bond, stable but intense passion",
        romanticNeeds = listOf("Deep sensual intimacy", "Sexual loyalty", "Financial transparency", "Steady intensity", "Physical connection", "Emotional security in depth"),
        idealPartnerTraits = listOf("Sexually loyal", "Financially honest", "Sensually passionate", "Stable but deep", "Trustworthy", "Intimate"),
        relationshipChallenges = listOf("Sexual possessiveness", "Stubbornness about shared money", "Jealousy", "Resistance to intimate growth"),
        dealbreakers = listOf("Sexual infidelity", "Financial dishonesty", "Betrayal", "Instability in depth", "Lack of intimacy"),

        moneyApproach = "Excellent with shared resources, practical investments, steady wealth building through others",
        incomeStreams = listOf(
            "Inheritance (possible)", "Investment returns", "Joint venture income",
            "Financial consulting fees", "Estate management", "Trust income", "Insurance commissions"
        ),
        spendingTendencies = "Practical with shared money, invests in quality sensual experiences, comfortable depth purchases",
        wealthBuildingTips = listOf(
            "Master shared resource management (natural talent)",
            "Invest conservatively for growth",
            "Build wealth through partnerships",
            "Practical estate planning",
            "Long-term investment focus"
        ),

        learningStyle = "Deep steady learning about psychology/finance/intimacy, practical transformation education",
        educationApproach = "Values depth knowledge in practical subjects, financial education, intimacy studies",
        skillDevelopment = listOf("Financial mastery", "Intimacy skills", "Crisis management", "Resource transformation", "Deep psychology"),
        mentalStrengths = listOf("Practical depth thinking", "Financial intelligence", "Steady crisis clarity", "Grounded intensity"),

        healthFocus = listOf("Reproductive health", "Sexual organs", "Eliminative system", "Throat (stress)", "Pelvic health"),
        wellnessActivities = listOf(
            "Sensual yoga", "Massage therapy", "Sexual health practices", "Pelvic floor work",
            "Detox practices (gentle)", "Walking in nature", "Intimate wellness", "Deep breathing"
        ),
        stressManagement = "Sensual intimacy, financial security actions, nature time, massage, deep rest, practical transformation work",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Sexual organs", "Pelvic area"),

        hobbySuggestions = listOf(
            "Investing/financial study", "Psychology reading", "Sensual arts", "Intimacy enhancement",
            "Estate sales/antiques", "Deep research", "Occult studies (practical)", "Resource transformation projects"
        ),
        creativeOutlets = listOf("Sensual art", "Deep writing", "Transformative creativity", "Intimate expression"),
        leisureActivities = listOf("Intimate time", "Financial planning", "Deep conversations", "Sensual experiences", "Quiet depth"),

        lifeThemes = listOf("Stable depth", "Sensual intimacy", "Financial mastery", "Practical transformation"),
        soulPurpose = "To master shared resources and create stable deep intimate bonds",
        karmaLessons = listOf("Non-possessiveness", "Emotional vulnerability", "Releasing material attachment in depth", "Trusting transformation"),
        spiritualGifts = listOf("Grounded intimacy", "Financial wisdom", "Steady transformation", "Practical depth"),

        homeStyle = "Private sensual sanctuary, comfortable intimate spaces, quality possessions, financially secure environment",
        familyRole = "Manages family resources practically, steady in family crises, private but deeply loyal",
        domesticNeeds = listOf("Privacy for intimacy", "Financial security", "Comfortable sensual spaces", "Stable depth sanctuary"),

        socialStyle = "Privately intense, selective deep connections, financially discreet, loyal intimate circles",
        communicationStrengths = listOf("Calm depth discussion", "Practical financial talk", "Sensual communication", "Steady intimate expression"),
        networkingApproach = "Deep financial networking, stable intense connections, practical resource partnerships",
        friendshipStyle = "Few deep loyal friendships, shares resources practically, stable intimate bonds"
    )

    private fun taurus9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 9,

        strengths = listOf("Practical philosophy", "Steady beliefs", "Sensory travel appreciation", "Grounded higher learning", "Comfortable exploration"),
        challenges = listOf("Stubborn beliefs", "Resistance to philosophical change", "Materialistic travel", "Slow to explore beyond comfort"),
        motivations = listOf("Comfortable adventure", "Practical wisdom", "Beautiful travel", "Steady belief foundation"),
        talents = listOf("Practical teaching", "Grounded philosophy", "Sensory travel planning", "Stable worldview"),
        coreTraits = listOf("Practically philosophical", "Comfort-oriented explorer", "Steadily believing", "Sensually curious"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through practical philosophy and comfortable travel, grounded belief system",

        careerFields = listOf(
            "Agricultural education", "Culinary travel writing", "Sustainable development",
            "Practical philosophy teaching", "Nature tour guiding", "Food anthropology",
            "Eco-tourism", "Practical higher education", "Cultural resource management"
        ),
        businessIdeas = listOf(
            "Comfort travel company",
            "Culinary tour business",
            "Sustainable tourism",
            "Practical philosophy courses",
            "Nature retreat center",
            "Food culture education",
            "Eco-lodge business",
            "Agricultural study programs"
        ),
        workStyle = "Teaches practical wisdom, steady educational approach, values comfortable exploration",
        idealWorkEnvironment = "Educational but comfortable, allows travel with stability, practical focus, beautiful campus",
        leadershipStyle = "Leads through practical wisdom and creating comfortable learning culture",

        loveStyle = "Seeks partner with shared values and comfortable travel style, practical belief alignment",
        romanticNeeds = listOf("Shared philosophy", "Comfortable adventures together", "Practical beliefs alignment", "Beautiful travel", "Cultural appreciation", "Stability in exploration"),
        idealPartnerTraits = listOf("Practical thinker", "Appreciates comfort", "Culturally curious", "Stable beliefs", "Good traveler", "Sensory aware"),
        relationshipChallenges = listOf("Stubbornness about beliefs", "Resistance to adventurous travel", "Materialistic focus abroad", "Comfort zone travel only"),
        dealbreakers = listOf("Extreme beliefs", "Constant instability", "Backpacking discomfort", "No cultural appreciation", "Incompatible values"),

        moneyApproach = "Earns through practical teaching and comfortable tourism, steady educational income",
        incomeStreams = listOf(
            "Teaching income", "Travel business revenue", "Publishing practical wisdom",
            "Cultural consulting", "Education fees", "Tourism income"
        ),
        spendingTendencies = "Spends on comfortable travel, quality education, beautiful cultural experiences, practical books",
        wealthBuildingTips = listOf(
            "Build educational business",
            "Publish practical philosophy",
            "Create sustainable tourism income",
            "Balance travel spending with savings"
        ),

        learningStyle = "Practical higher learning, comfortable study abroad, steady philosophical development",
        educationApproach = "Values practical higher education, comfortable learning environment, grounded studies",
        skillDevelopment = listOf("Teaching mastery", "Cultural awareness", "Practical philosophy", "Travel planning", "Language skills (slowly)"),
        mentalStrengths = listOf("Common sense wisdom", "Practical big-picture thinking", "Steady belief focus", "Grounded vision"),

        healthFocus = listOf("Hip/thigh health", "Liver health", "Sciatic issues", "Travel health maintenance", "Comfort eating abroad"),
        wellnessActivities = listOf(
            "Nature hiking", "Yoga retreats", "Cultural walking tours", "Spa travel",
            "Culinary tourism", "Gentle adventure", "Educational wellness trips"
        ),
        stressManagement = "Comfortable travel, nature time, practical philosophy study, beautiful experiences, grounded learning",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Comfortable travel", "Culinary tourism", "Nature study", "Philosophy reading",
            "Cultural appreciation", "Language learning (practical)", "Sustainable living study",
            "Gardening with cultural plants", "International cooking"
        ),
        creativeOutlets = listOf("Travel writing", "Cultural cooking", "Philosophy expression", "Nature photography"),
        leisureActivities = listOf("Comfortable adventures", "Cultural dining", "Museum visits", "Nature retreats", "Practical reading"),

        lifeThemes = listOf("Practical wisdom", "Comfortable exploration", "Grounded beliefs", "Sensory culture"),
        soulPurpose = "To teach practical philosophy and appreciate world's beauty through comfortable exploration",
        karmaLessons = listOf("Philosophical flexibility", "Adventurous spirit", "Non-materialistic travel", "Belief openness"),
        spiritualGifts = listOf("Grounded wisdom", "Practical teaching", "Cultural appreciation", "Stable faith"),

        homeStyle = "Filled with comfortable cultural items, travel mementos, books, international sensory touches",
        familyRole = "Family philosopher, cultural educator, comfortable adventurer, practical wisdom sharer",
        domesticNeeds = listOf("Study library", "Cultural decor", "Comfortable reading spaces", "International kitchen"),

        socialStyle = "Appreciates diverse cultures comfortably, practical about beliefs, culturally aware socially",
        communicationStrengths = listOf("Practical teaching", "Calm philosophical discussion", "Cultural sensitivity", "Grounded wisdom sharing"),
        networkingApproach = "International but comfortable connections, educational networking, cultural bridges",
        friendshipStyle = "Culturally diverse friendships, shares practical wisdom, comfortable exploration together"
    )

    private fun taurus10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 10,

        strengths = listOf("Stable career foundation", "Reliable professional reputation", "Practical public presence", "Steady success", "Grounded leadership"),
        challenges = listOf("Resistance to career change", "Stubborn professionally", "Slow career advancement", "Materialistic success focus"),
        motivations = listOf("Career security", "Public comfort", "Professional stability", "Material success"),
        talents = listOf("Building stable career", "Practical leadership", "Reliable reputation", "Grounded public presence"),
        coreTraits = listOf("Professionally stable", "Publicly reliable", "Career-grounded", "Materially successful"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through stable career, reliable public reputation, grounded professional identity",

        careerFields = listOf(
            "Banking executive", "Real estate development", "Agricultural business", "Food industry leadership",
            "Financial director", "Property management executive", "Art/music industry", "Luxury brand management",
            "Environmental sustainability", "Comfort industry CEO", "Hospitality executive"
        ),
        businessIdeas = listOf(
            "Real estate empire",
            "Sustainable agriculture business",
            "Luxury comfort brand",
            "Food industry company",
            "Financial firm",
            "Property development",
            "Art/antique business",
            "Wellness industry leadership"
        ),
        workStyle = "Steady professional climb, values career stability, reliable reputation-building, practical leadership",
        idealWorkEnvironment = "Stable company, good compensation, comfortable office, respects loyalty, values reputation",
        leadershipStyle = "Calm reliable leadership, creates stable comfortable professional culture, practical decision-making",

        loveStyle = "Career important but values stable relationship, seeks supportive partner for professional life",
        romanticNeeds = listOf("Support for career", "Understanding of work demands", "Stable home life", "Social partnership", "Professional respect"),
        idealPartnerTraits = listOf("Career-supportive", "Socially appropriate", "Stable", "Understanding", "Comfortable presence", "Reliable"),
        relationshipChallenges = listOf("Work-life balance", "Career focus", "Public image concerns", "Stubbornness about professional choices"),
        dealbreakers = listOf("Career sabotage", "Social embarrassment", "Instability", "Lack of professional respect", "Financial irresponsibility"),

        moneyApproach = "Earns substantial stable income through career, builds professional wealth, practical career investments",
        incomeStreams = listOf(
            "Executive salary", "Business ownership income", "Real estate investments",
            "Professional consulting fees", "Board positions", "Industry leadership compensation"
        ),
        spendingTendencies = "Spends on professional image, quality business items, comfortable office, status symbols wisely",
        wealthBuildingTips = listOf(
            "Leverage stable career for wealth",
            "Build real estate portfolio",
            "Invest professional earnings conservatively",
            "Create business empire steadily",
            "Long-term career wealth focus"
        ),

        learningStyle = "Practical professional development, steady executive education, comfortable learning environment",
        educationApproach = "Values career-advancing education, practical professional certifications, reputation-building learning",
        skillDevelopment = listOf("Leadership mastery", "Professional presence", "Financial management", "Public speaking (calm)", "Industry expertise"),
        mentalStrengths = listOf("Practical strategic thinking", "Steady career focus", "Common sense leadership", "Grounded decision-making"),

        healthFocus = listOf("Knee health", "Bone health", "Skin (stress)", "Career stress management important", "Teeth/jaw"),
        wellnessActivities = listOf(
            "Executive wellness programs", "Golf", "Spa treatments", "Massage therapy",
            "Comfortable exercise", "Nature executive retreats", "Yoga for professionals"
        ),
        stressManagement = "Work-life balance actions, comfortable breaks, nature time, massage, quality rest, professional boundaries",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth", "Skeletal system"),

        hobbySuggestions = listOf(
            "Professional networking events", "Golf", "Art collecting", "Wine appreciation",
            "Gardening", "Comfortable outdoor activities", "Industry conferences",
            "Real estate browsing", "Cultural events"
        ),
        creativeOutlets = listOf("Industry innovation", "Professional writing", "Business art", "Leadership thought pieces"),
        leisureActivities = listOf("Executive retreats", "Comfortable recreation", "Professional socializing", "Quality relaxation"),

        lifeThemes = listOf("Career stability", "Professional reliability", "Material success", "Public comfort"),
        soulPurpose = "To build stable prosperous career and create lasting professional legacy",
        karmaLessons = listOf("Work-life balance", "Career flexibility", "Success beyond material", "Emotional presence despite work"),
        spiritualGifts = listOf("Grounded leadership", "Stable success creation", "Professional wisdom", "Reliable public service"),

        homeStyle = "Comfortable executive home, status but tasteful, quality furnishings, professional entertaining spaces",
        familyRole = "Stable provider, professional success model, reliable family head, materially generous",
        domesticNeeds = listOf("Home office", "Comfortable executive retreat", "Professional entertaining space", "Status appropriate home"),

        socialStyle = "Professional networking focus, comfortable public presence, stable social reputation",
        communicationStrengths = listOf("Calm professional communication", "Reliable public speaking", "Practical leadership voice"),
        networkingApproach = "Steady professional relationship building, industry connections, long-term networking",
        friendshipStyle = "Professional friendships, loyal to fellow successful people, comfortable social bonds"
    )

    private fun taurus11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 11,

        strengths = listOf("Loyal friendships", "Stable group involvement", "Practical goal-setting", "Comfortable community", "Reliable network"),
        challenges = listOf("Stubborn about goals", "Resistance to group changes", "Possessive of friends", "Materialistic community focus"),
        motivations = listOf("Comfortable friendships", "Stable community", "Practical goals", "Sensory social connection"),
        talents = listOf("Building loyal friend groups", "Practical community organizing", "Stable networking", "Comfortable social spaces"),
        coreTraits = listOf("Loyally social", "Practically community-minded", "Steadily goal-oriented", "Comfortably friendly"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through stable friendships and comfortable community, practical group involvement",

        careerFields = listOf(
            "Community gardening", "Sustainable community development", "Social finance", "Comfortable coworking spaces",
            "Food cooperatives", "Community real estate", "Networking facilitation", "Environmental groups",
            "Practical nonprofit work", "Community comfort services"
        ),
        businessIdeas = listOf(
            "Community garden business",
            "Coworking space with comfort focus",
            "Sustainable community projects",
            "Friend group event company",
            "Social investing platform",
            "Community wellness center",
            "Eco-community development",
            "Food cooperative business"
        ),
        workStyle = "Works well in stable teams, values comfortable group environment, practical collaborative goals",
        idealWorkEnvironment = "Team-based but stable, comfortable collaborative spaces, loyal team culture, shared practical goals",
        leadershipStyle = "Leads groups with calm stability and creates comfortable team culture",

        loveStyle = "Needs partner who's loyal friend, values shared friend groups and community, comfortable social life",
        romanticNeeds = listOf("Friendship foundation", "Shared social circles", "Comfortable community involvement", "Loyal friend group", "Practical shared goals"),
        idealPartnerTraits = listOf("Loyal friend", "Socially stable", "Community-minded", "Comfortable socially", "Reliable", "Shares values"),
        relationshipChallenges = listOf("Stubbornness about friends", "Possessiveness in social circles", "Resistance to new friends", "Materialistic social focus"),
        dealbreakers = listOf("Disloyalty to friends", "Unstable social life", "No community values", "Uncomfortable socially", "Friend jealousy"),

        moneyApproach = "Earns through stable networking and community ventures, practical crowdfunding, group investments",
        incomeStreams = listOf(
            "Community business income", "Network-based earnings", "Group ventures",
            "Social enterprise revenue", "Crowdfunding for practical goals", "Cooperative income"
        ),
        spendingTendencies = "Spends on comfortable friend activities, quality group experiences, community investments",
        wealthBuildingTips = listOf(
            "Build network-based income",
            "Invest in community ventures",
            "Create cooperative businesses",
            "Leverage loyal connections for wealth"
        ),

        learningStyle = "Learns comfortably in groups, steady collaborative study, practical shared knowledge",
        educationApproach = "Values community learning, comfortable group education, practical collaborative goals",
        skillDevelopment = listOf("Networking mastery", "Community organizing", "Group facilitation", "Practical collaboration", "Loyal friendship"),
        mentalStrengths = listOf("Practical group thinking", "Steady goal focus", "Community wisdom", "Loyal friend intelligence"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Varicose veins", "Social stress affecting body"),
        wellnessActivities = listOf(
            "Group yoga", "Walking clubs", "Community gardens", "Team sports (gentle)",
            "Group cooking classes", "Social wellness activities", "Nature groups"
        ),
        stressManagement = "Time with loyal friends, comfortable group activities, community involvement, practical goal progress",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Community gardening", "Friend group cooking", "Social investing clubs", "Comfortable group activities",
            "Environmental volunteering", "Book clubs", "Food cooperatives", "Sustainable community projects",
            "Group nature outings", "Social arts"
        ),
        creativeOutlets = listOf("Community art projects", "Group creativity", "Social music", "Cooperative crafts"),
        leisureActivities = listOf("Friend gatherings", "Community events", "Comfortable socializing", "Group dining", "Practical social goals"),

        lifeThemes = listOf("Loyal community", "Stable friendships", "Practical goals", "Comfortable social connection"),
        soulPurpose = "To build stable loyal community and achieve practical shared goals",
        karmaLessons = listOf("Openness to new friends", "Flexibility in groups", "Non-possessive friendships", "Social risk-taking"),
        spiritualGifts = listOf("Loyal friendship capacity", "Community grounding", "Practical vision", "Stable networking"),

        homeStyle = "Comfortable for friend gatherings, community-oriented, quality group spaces, welcoming environment",
        familyRole = "Loyal social connector, community builder, practical goal-setter, comfortable host",
        domesticNeeds = listOf("Friend gathering spaces", "Comfortable social areas", "Quality group amenities", "Community connection"),

        socialStyle = "Loyal stable friend groups, comfortable in community, practical social involvement, reliable networker",
        communicationStrengths = listOf("Calm group communication", "Practical vision sharing", "Loyal friend expression"),
        networkingApproach = "Steady long-term networking, comfortable connections, practical community building",
        friendshipStyle = "DEEPLY loyal friendships, stable bonds, comfortable togetherness, practical shared goals"
    )

    private fun taurus12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Taurus",
        houseNumber = 12,

        strengths = listOf("Grounded spirituality", "Practical meditation", "Sensory inner work", "Stable subconscious", "Comfortable solitude"),
        challenges = listOf("Hidden materialism", "Repressed sensuality", "Stubborn unconscious patterns", "Comfort zone spirituality"),
        motivations = listOf("Comfortable spirituality", "Inner stability", "Sensory meditation", "Grounded healing"),
        talents = listOf("Practical spiritual work", "Sensory meditation", "Grounded compassion", "Comfortable solitude"),
        coreTraits = listOf("Spiritually grounded", "Privately sensual", "Subconsciously stable", "Comfortably introspective"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Hidden emotional stability, private sensuality, grounded spiritual life, comfortable inner world",

        careerFields = listOf(
            "Retreat center work", "Hospice care (comfort-focused)", "Prison gardening programs",
            "Hospital comfort services", "Meditation teaching", "Sensory therapy", "Spiritual counseling (grounded)",
            "Behind-scenes agricultural work", "Sustainable sanctuary management"
        ),
        businessIdeas = listOf(
            "Spiritual retreat center",
            "Comfortable meditation spaces",
            "Sensory healing practice",
            "Grounded spiritual coaching",
            "Sanctuary garden business",
            "Hospice comfort services",
            "Prison rehabilitation programs",
            "Hidden healing sanctuary"
        ),
        workStyle = "Works best behind scenes, comfortable solitary work, practical spiritual service",
        idealWorkEnvironment = "Private comfortable spaces, allows solitude, spiritual atmosphere, grounded healing focus",
        leadershipStyle = "Leads quietly through grounded example and comfortable presence",

        loveStyle = "Hidden sensual depths, private affection, seeks understanding of solitude needs, stable intimate privacy",
        romanticNeeds = listOf("Understanding of alone time", "Private sensuality", "Spiritual connection", "Comfortable solitude together", "Grounded intimacy"),
        idealPartnerTraits = listOf("Spiritually grounded", "Respects privacy", "Comfortable with solitude", "Sensually aware", "Patient", "Stable"),
        relationshipChallenges = listOf("Hidden emotional needs", "Repressed sensuality", "Too much isolation", "Unconscious stubbornness"),
        dealbreakers = listOf("Invading privacy", "Spiritual superficiality", "Constant stimulation demands", "Instability", "No alone time respect"),

        moneyApproach = "Hidden practical earning, behind-scenes income, spiritual money views, comfortable with simple life",
        incomeStreams = listOf(
            "Retreat work income", "Spiritual services fees", "Behind-scenes practical work",
            "Healing practice income", "Comfortable solitary business", "Sanctuary management"
        ),
        spendingTendencies = "Spends on spiritual comfort, quality meditation items, private sensory pleasures, sanctuary creation",
        wealthBuildingTips = listOf(
            "Monetize spiritual grounding skills",
            "Build solitary practical income",
            "Create retreat business",
            "Simple living financial wisdom",
            "Behind-scenes valuable services"
        ),

        learningStyle = "Private practical spiritual learning, comfortable solitary study, sensory meditation practice",
        educationApproach = "Values grounded spiritual education, comfortable contemplative learning, practical inner work",
        skillDevelopment = listOf("Meditation mastery", "Grounded spirituality", "Sensory awareness", "Practical compassion", "Comfortable solitude"),
        mentalStrengths = listOf("Grounded intuition", "Practical spiritual thinking", "Stable inner wisdom", "Comfortable introspection"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Immune system", "Psychosomatic throat issues", "Need for grounding"),
        wellnessActivities = listOf(
            "Grounding meditation", "Nature walks alone", "Gardening meditation", "Gentle yoga",
            "Swimming", "Barefoot walking", "Sensory spiritual practices", "Comfortable solitude"
        ),
        stressManagement = "IMPORTANT - Solitary nature time, comfortable meditation, sensory self-care, grounding practices, private rest",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland"),

        hobbySuggestions = listOf(
            "Meditation practice", "Spiritual gardening", "Nature contemplation", "Private sensory arts",
            "Comfortable solitude", "Grounded spiritual study", "Sanctuary creation",
            "Behind-scenes volunteering", "Practical spiritual practices"
        ),
        creativeOutlets = listOf("Private sensory art", "Spiritual gardening", "Contemplative music", "Grounded expression"),
        leisureActivities = listOf("Solitary retreats", "Nature meditation", "Comfortable privacy", "Spiritual sanctuary time", "Grounded rest"),

        lifeThemes = listOf("Grounded spirituality", "Comfortable solitude", "Practical compassion", "Sensory meditation"),
        soulPurpose = "To find spiritual grounding through comfortable solitude and practical compassion",
        karmaLessons = listOf("Releasing material attachment spiritually", "Emotional vulnerability", "Balancing solitude and connection", "Spiritual flexibility"),
        spiritualGifts = listOf("Grounded intuition", "Practical compassion", "Sensory spiritual awareness", "Comfortable presence"),

        homeStyle = "Private comfortable sanctuary, grounded spiritual atmosphere, sensory-pleasing retreat, quality simplicity",
        familyRole = "Quietly grounding presence, private helper, spiritual anchor behind scenes, comfortable supporter",
        domesticNeeds = listOf("Private meditation space", "Comfortable solitude areas", "Grounded sanctuary", "Sensory spiritual environment"),

        socialStyle = "Privately grounded, selective comfortable connections, spiritually aware, behind-scenes community service",
        communicationStrengths = listOf("Grounded spiritual talk", "Calm compassionate expression", "Practical spiritual wisdom"),
        networkingApproach = "Behind-scenes comfortable connections, spiritual community, grounded service networks",
        friendshipStyle = "Few deep grounded friendships, shares spiritual comfort, stable private bonds"
    )
}
