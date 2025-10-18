package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Leo Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Leo: Fixed Fire - Creative, dramatic, warm, generous, proud, leadership-oriented
 *
 * Moon in Leo = Emotional need for recognition, warm generous feelings, dramatic expression
 */
object MoonInLeoAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> leo1stHouse()
            2 -> leo2ndHouse()
            3 -> leo3rdHouse()
            4 -> leo4thHouse()
            5 -> leo5thHouse()
            6 -> leo6thHouse()
            7 -> leo7thHouse()
            8 -> leo8thHouse()
            9 -> leo9thHouse()
            10 -> leo10thHouse()
            11 -> leo11thHouse()
            12 -> leo12thHouse()
            else -> null
        }
    }

    private fun leo1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 1,

        strengths = listOf("Warm presence", "Natural confidence", "Creative self-expression", "Generous nature", "Charismatic"),
        challenges = listOf("Need for constant validation", "Pride", "Dramatic emotions", "Attention-seeking"),
        motivations = listOf("Recognition", "Creative expression", "Being admired", "Leadership"),
        talents = listOf("Performance", "Creative expression", "Inspiring others", "Natural leadership"),
        coreTraits = listOf("Warm", "Confident", "Dramatic", "Generous", "Creative"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Warm, dramatic, confident emotional presence, needs to be seen and appreciated",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Entertainment", "Performance arts", "Leadership roles", "Creative direction",
            "Public speaking", "Teaching", "Hospitality", "Event planning",
            "Brand ambassador", "Celebrity work", "Creative entrepreneurship"
        ),
        businessIdeas = listOf(
            "Performance coaching",
            "Creative consulting",
            "Personal branding service",
            "Event planning company",
            "Entertainment business",
            "Leadership training",
            "Content creation",
            "Hospitality venture"
        ),
        workStyle = "Needs recognition and creative freedom, thrives in leadership, generous with team",
        idealWorkEnvironment = "Creative, appreciative, allows self-expression, leadership opportunities",
        leadershipStyle = "Leads with warmth and inspiration, generous with praise, confident direction",

        // LOVE & RELATIONSHIPS
        loveStyle = "Romantic, generous, dramatic expressions of love, needs to be adored",
        romanticNeeds = listOf("Admiration", "Romance", "Loyalty", "Appreciation", "Grand gestures"),
        idealPartnerTraits = listOf("Admiring", "Loyal", "Romantic", "Supportive", "Appreciative"),
        relationshipChallenges = listOf("Need for constant attention", "Pride", "Dramatic reactions", "Jealousy of attention"),
        dealbreakers = listOf("Public humiliation", "Lack of appreciation", "Disloyalty", "Being ignored"),

        // MONEY & FINANCES
        moneyApproach = "Generous spender, enjoys luxury, earns through creativity and leadership",
        incomeStreams = listOf(
            "Creative work", "Performance income", "Leadership roles",
            "Entertainment fees", "Brand partnerships", "Teaching income"
        ),
        spendingTendencies = "Generous spending on luxury, appearance, entertainment, gifts for others",
        wealthBuildingTips = listOf(
            "Monetize creative talents",
            "Build personal brand",
            "Leadership premium pricing",
            "Balance generosity with saving"
        ),

        // LEARNING & GROWTH
        learningStyle = "Learns best when appreciated, creative approach, needs encouragement",
        educationApproach = "Enjoys subjects where they can shine, creative learning, leadership roles",
        skillDevelopment = listOf("Creative skills", "Leadership abilities", "Performance mastery", "Public speaking"),
        mentalStrengths = listOf("Creative thinking", "Confident decision-making", "Inspirational ideas"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Heart health", "Back/spine", "Vitality maintenance", "Stress from needing recognition"),
        wellnessActivities = listOf(
            "Dance", "Performance exercise", "Yoga", "Creative movement",
            "Social fitness classes", "Activities that showcase abilities"
        ),
        stressManagement = "Creative expression, recognition, performance, being appreciated, fun activities",
        bodyAreas = listOf("Heart", "Back", "Spine", "Sides"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Performance arts", "Creative hobbies", "Social activities",
            "Leadership roles", "Entertaining", "Creative expression", "Luxury experiences"
        ),
        creativeOutlets = listOf("Theater", "Art", "Performance", "Creative writing", "Entertainment"),
        leisureActivities = listOf("Social events", "Creative pursuits", "Luxury experiences", "Being admired"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Creative expression", "Leadership", "Generosity", "Recognition"),
        soulPurpose = "To shine brightly and inspire others through creative, generous leadership",
        karmaLessons = listOf("Humility", "Inner validation", "Sharing spotlight", "Vulnerability"),
        spiritualGifts = listOf("Warm heart", "Creative inspiration", "Generous spirit", "Natural leadership"),

        // HOME & FAMILY
        homeStyle = "Warm, luxurious, showcases personality, entertaining-friendly, dramatic touches",
        familyRole = "The star, generous provider, warm nurturer, family entertainer",
        domesticNeeds = listOf("Beautiful space", "Room to entertain", "Personal expression", "Comfort"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Warm, generous, center of attention, entertaining, loyal to friends",
        communicationStrengths = listOf("Warm expression", "Dramatic storytelling", "Inspiring speech", "Confident communication"),
        networkingApproach = "Warm and generous, natural connector, builds loyal following",
        friendshipStyle = "Loyal, generous, warm, protective of friends, enjoys being appreciated"
    )

    private fun leo2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 2,

        strengths = listOf("Generous with resources", "Creative earning", "Confident about value", "Luxurious taste"),
        challenges = listOf("Overspending on luxury", "Pride about wealth", "Dramatic financial swings", "Need for expensive things"),
        motivations = listOf("Financial recognition", "Luxury lifestyle", "Generous giving", "Creative wealth"),
        talents = listOf("Creative monetization", "Brand building", "Confident selling", "Value creation"),
        coreTraits = listOf("Generous earner", "Luxury-loving", "Confident about money", "Creative with resources"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions tied to luxury and generosity, confident about self-worth and value",

        careerFields = listOf(
            "Luxury sales", "Creative entrepreneurship", "Brand development",
            "Entertainment finance", "Generous hospitality", "High-end services",
            "Personal shopping", "Luxury consulting", "Creative product development"
        ),
        businessIdeas = listOf(
            "Luxury brand business",
            "Creative product line",
            "High-end service company",
            "Personal branding consulting",
            "Entertainment products",
            "Generous hospitality venture",
            "Luxury lifestyle business",
            "Creative marketplace"
        ),
        workStyle = "Earns through creativity and confidence, generous in business, values quality",
        idealWorkEnvironment = "Luxurious, creative freedom, appreciation for work, generous compensation",
        leadershipStyle = "Leads through generous resource management and confident value creation",

        loveStyle = "Shows love through generous gifts and luxury experiences, proud of providing",
        romanticNeeds = listOf("Appreciation for generosity", "Sharing luxury", "Financial confidence together", "Grand romantic gestures"),
        idealPartnerTraits = listOf("Appreciative", "Enjoys luxury", "Financially confident", "Generous", "Values quality"),
        relationshipChallenges = listOf("Overspending to impress", "Pride about providing", "Financial drama", "Jealousy over resources"),
        dealbreakers = listOf("Stinginess", "Not appreciating gifts", "Cheap behavior", "Taking generosity for granted"),

        moneyApproach = "Generous and confident with money, enjoys luxury, creative earning, dramatic with finances",
        incomeStreams = listOf(
            "Creative businesses", "Luxury sales", "Entertainment products",
            "Brand partnerships", "High-end services", "Performance-based income"
        ),
        spendingTendencies = "Generous luxury spending, dramatic purchases, quality over quantity, gifts for loved ones",
        wealthBuildingTips = listOf(
            "Monetize creative talents",
            "Build luxury brand",
            "Premium pricing confidence",
            "Balance generosity with saving",
            "Invest in quality"
        ),

        learningStyle = "Learns about money through creative approaches, confident financial education",
        educationApproach = "Values education that enhances earning and creative value",
        skillDevelopment = listOf("Creative sales", "Brand building", "Confident negotiation", "Value presentation"),
        mentalStrengths = listOf("Confident value assessment", "Creative financial thinking", "Generous mindset"),

        healthFocus = listOf("Throat/neck tension from financial stress", "Holding pride in body"),
        wellnessActivities = listOf(
            "Luxury spa treatments", "Creative fitness", "Dance",
            "Yoga", "Beautiful workout environments", "Social exercise"
        ),
        stressManagement = "Creative expression, luxury self-care, generous acts, appreciation, beautiful environments",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Shoulders"),

        hobbySuggestions = listOf(
            "Luxury shopping", "Creative collecting", "Generous giving",
            "Building valuable items", "Quality hobbies", "Financial creativity"
        ),
        creativeOutlets = listOf("Creating luxury items", "Artistic value creation", "Generous crafts"),
        leisureActivities = listOf("Luxury experiences", "Creative shopping", "Generous activities", "Quality time"),

        lifeThemes = listOf("Generous wealth", "Creative value", "Luxury living", "Confident earning"),
        soulPurpose = "To create value through creativity and share generously with others",
        karmaLessons = listOf("Humility about wealth", "Saving not just spending", "Inner worth", "Receiving graciously"),
        spiritualGifts = listOf("Generous abundance", "Creative wealth creation", "Confident value"),

        homeStyle = "Invested in luxury possessions, quality over quantity, beautiful valuable items, generous with resources",
        familyRole = "Generous provider, luxury supporter, creative earner, confident financial leader",
        domesticNeeds = listOf("Quality possessions", "Beautiful things", "Room for generous hosting", "Luxury comfort"),

        socialStyle = "Generous with friends, shares luxury, confident about resources, enjoys treating others",
        communicationStrengths = listOf("Confident value talk", "Generous offers", "Creative financial expression"),
        networkingApproach = "Generous networking, builds valuable connections, confident resource sharing",
        friendshipStyle = "Generous gift-giver, shares luxury with friends, confident about helping financially"
    )

    private fun leo3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 3,

        strengths = listOf("Dramatic communication", "Creative expression", "Confident speaking", "Inspiring teacher", "Warm storytelling"),
        challenges = listOf("Need for communication praise", "Dramatic in speech", "Pride in being right", "Dominating conversations"),
        motivations = listOf("Being heard and appreciated", "Creative communication", "Inspiring others", "Recognition for ideas"),
        talents = listOf("Public speaking", "Creative writing", "Dramatic storytelling", "Inspiring teaching"),
        coreTraits = listOf("Dramatically expressive", "Confident speaker", "Creative communicator", "Warm teacher"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions expressed dramatically and creatively through communication, warm engaging speech",

        careerFields = listOf(
            "Public speaking", "Creative writing", "Teaching", "Broadcasting",
            "Entertainment journalism", "Motivational speaking", "Content creation",
            "Drama teaching", "Communications director", "Storytelling"
        ),
        businessIdeas = listOf(
            "Public speaking business",
            "Creative content agency",
            "Teaching platform",
            "Storytelling services",
            "Broadcasting company",
            "Motivational coaching",
            "Drama education",
            "Communication consulting"
        ),
        workStyle = "Communicates with confidence and creativity, needs appreciation for ideas, inspiring speaker",
        idealWorkEnvironment = "Appreciative audience, creative freedom, recognition for communication, leadership opportunities",
        leadershipStyle = "Leads through inspiring communication and creative expression",

        loveStyle = "Needs romantic communication, loves dramatic declarations, warm verbal affection",
        romanticNeeds = listOf("Appreciating communication", "Romantic words", "Being listened to", "Praise for ideas", "Creative conversations"),
        idealPartnerTraits = listOf("Good listener", "Appreciative", "Verbally affectionate", "Intellectually supportive", "Warm communicator"),
        relationshipChallenges = listOf("Dominating conversations", "Need for communication praise", "Dramatic arguments", "Pride in being right"),
        dealbreakers = listOf("Not listening", "Dismissing ideas", "Public criticism of communication", "Cold communication"),

        moneyApproach = "Earns through creative communication and inspiring speaking, confident about ideas",
        incomeStreams = listOf(
            "Speaking fees", "Writing income", "Teaching pay",
            "Creative content", "Broadcasting income", "Communication consulting"
        ),
        spendingTendencies = "Spending on communication tools, creative courses, luxury learning materials, dramatic purchases",
        wealthBuildingTips = listOf(
            "Monetize public speaking",
            "Build creative content brand",
            "Premium communication services",
            "Inspire audiences for income"
        ),

        learningStyle = "Learns through creative engagement, needs praise for learning, dramatic educational experiences",
        educationApproach = "Enjoys being star student, creative learning, subjects where they can shine, inspiring teachers",
        skillDevelopment = listOf("Public speaking mastery", "Creative writing", "Dramatic expression", "Inspiring communication"),
        mentalStrengths = listOf("Creative thinking", "Confident idea generation", "Inspiring communication", "Dramatic storytelling"),

        healthFocus = listOf("Respiratory system", "Shoulders/arms", "Nervous tension from need for recognition"),
        wellnessActivities = listOf(
            "Dance", "Drama classes", "Creative movement", "Yoga",
            "Social exercise", "Performance activities", "Inspiring group fitness"
        ),
        stressManagement = "Creative communication, dramatic expression, being heard, appreciation for ideas, inspiring others",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs"),

        hobbySuggestions = listOf(
            "Creative writing", "Public speaking", "Drama", "Storytelling",
            "Teaching", "Broadcasting hobbies", "Inspiring communication", "Social clubs"
        ),
        creativeOutlets = listOf("Dramatic writing", "Performance art", "Creative storytelling", "Inspiring content"),
        leisureActivities = listOf("Dramatic reading", "Creative conversations", "Inspiring discussions", "Performing"),

        lifeThemes = listOf("Creative communication", "Inspiring expression", "Dramatic storytelling", "Warm teaching"),
        soulPurpose = "To inspire and entertain through dramatic creative communication",
        karmaLessons = listOf("Listening as much as speaking", "Humility in communication", "Sharing conversation space", "Inner validation of ideas"),
        spiritualGifts = listOf("Inspiring communication", "Creative expression", "Warm teaching ability", "Dramatic storytelling"),

        homeStyle = "Warm communicative household, creative conversation spaces, dramatic décor, inspiring atmosphere",
        familyRole = "Family storyteller, inspiring communicator, creative teacher, warm conversationalist",
        domesticNeeds = listOf("Space for creative expression", "Good communication setup", "Inspiring environment", "Warm social areas"),

        socialStyle = "Warm communicator, dramatic storyteller, inspiring speaker, generous with ideas",
        communicationStrengths = listOf("Dramatic expression", "Warm delivery", "Inspiring speech", "Creative communication", "Confident speaking"),
        networkingApproach = "Warm engaging communication, inspiring connections, creative networking, generous idea sharing",
        friendshipStyle = "Warm communicative friend, dramatic storyteller, inspiring conversationalist, generous with ideas"
    )

    private fun leo4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 4,

        strengths = listOf("Warm home environment", "Generous family bonds", "Creative domestic life", "Proud of roots", "Loyal family member"),
        challenges = listOf("Need for family recognition", "Dramatic family dynamics", "Pride about home", "Attention needs from family"),
        motivations = listOf("Creating beautiful home", "Family admiration", "Generous hosting", "Home pride"),
        talents = listOf("Warm nurturing", "Creative homemaking", "Generous hosting", "Building family pride"),
        coreTraits = listOf("Warmly nurturing", "Proud of home", "Generous domestically", "Creative with family"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions strongest at home, warm generous family feelings, proud of roots and heritage",

        careerFields = listOf(
            "Interior design (luxury)", "Event planning at home", "Real estate (high-end)",
            "Home hospitality", "Family entertainment", "Creative domestic services",
            "Home staging", "Luxury home business", "Family counseling"
        ),
        businessIdeas = listOf(
            "Luxury home business",
            "Creative event hosting",
            "Home entertainment company",
            "Interior design service",
            "Family experience planning",
            "Generous hospitality venture",
            "Home-based creative work",
            "Luxury home products"
        ),
        workStyle = "Works well from warm creative home environment, generous with family business",
        idealWorkEnvironment = "Beautiful home office, creative domestic space, warm atmosphere, recognition for home work",
        leadershipStyle = "Leads family with warmth and generosity, creates proud family culture",

        loveStyle = "Warmly nurturing at home, generous domestic partner, proud of family life together",
        romanticNeeds = listOf("Admiration for home", "Warm family life", "Pride in partnership", "Generous domestic sharing", "Beautiful home together"),
        idealPartnerTraits = listOf("Family-oriented", "Appreciates home beauty", "Warm nurturer", "Proud of family", "Generous domestically"),
        relationshipChallenges = listOf("Need for home recognition", "Dramatic family dynamics", "Pride about domestic life", "Attention competition"),
        dealbreakers = listOf("Criticizing home", "Not appreciating family efforts", "Cold domestic atmosphere", "Taking nurturing for granted"),

        moneyApproach = "Earns from home-based creativity, generous with family resources, invests in beautiful home",
        incomeStreams = listOf(
            "Home-based creative work", "Real estate income", "Luxury home business",
            "Hosting events", "Interior design", "Family business"
        ),
        spendingTendencies = "Generous home investments, luxury domestic purchases, beautiful home items, family generosity",
        wealthBuildingTips = listOf(
            "Build home-based creative income",
            "Invest in quality property",
            "Monetize hosting skills",
            "Balance home generosity with saving"
        ),

        learningStyle = "Learns best at home, creative family education, warm nurturing learning environment",
        educationApproach = "Home-based creative learning, family history interest, proud of roots, warm educators",
        skillDevelopment = listOf("Warm nurturing", "Creative homemaking", "Generous hosting", "Family leadership"),
        mentalStrengths = listOf("Emotional family intelligence", "Creative domestic solutions", "Warm protective instincts"),

        healthFocus = listOf("Stomach issues from family stress", "Emotional eating", "Heart health from family emotions"),
        wellnessActivities = listOf(
            "Home yoga", "Creative cooking", "Family fitness",
            "Dance at home", "Generous meal preparation", "Beautiful home wellness"
        ),
        stressManagement = "Creative home projects, family appreciation, warm nurturing, beautiful domestic environment, generous hosting",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Heart"),

        hobbySuggestions = listOf(
            "Home decorating", "Creative cooking", "Hosting events",
            "Family projects", "Genealogy", "Home entertainment", "Luxury homemaking"
        ),
        creativeOutlets = listOf("Home design", "Creative cooking", "Family storytelling", "Domestic arts"),
        leisureActivities = listOf("Entertaining at home", "Family activities", "Beautiful home time", "Generous hosting"),

        lifeThemes = listOf("Warm family bonds", "Creative home", "Generous nurturing", "Proud roots"),
        soulPurpose = "To create warm beautiful home and nurture family with generous love",
        karmaLessons = listOf("Humility about family", "Not needing family recognition constantly", "Sharing domestic spotlight", "Receiving nurturing"),
        spiritualGifts = listOf("Warm nurturing heart", "Generous family love", "Creative homemaking", "Protective loyalty"),

        homeStyle = "Warm luxurious, creative beautiful, showcases personality, entertainment-ready, generous hospitality",
        familyRole = "Warm nurturer, generous provider, family entertainer, proud heritage keeper, creative homemaker",
        domesticNeeds = listOf("Beautiful space", "Room for entertaining", "Creative freedom", "Family recognition", "Warm atmosphere"),

        socialStyle = "Warm home host, generous entertainer, proud of home, family-focused socially",
        communicationStrengths = listOf("Warm family expression", "Generous hosting communication", "Proud heritage sharing"),
        networkingApproach = "Home-based warm connections, family networks, generous hospitality networking",
        friendshipStyle = "Welcomes friends into warm home, generous host, family-like friendships, loyal protective bonds"
    )

    private fun leo5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 5,

        strengths = listOf("Natural performer", "Creative genius", "Romantic warmth", "Generous with joy", "Playful confidence"),
        challenges = listOf("Drama in romance", "Need for creative applause", "Attention-seeking in fun", "Pride in children/creativity"),
        motivations = listOf("Creative recognition", "Romantic admiration", "Performance applause", "Being star"),
        talents = listOf("Performance excellence", "Creative mastery", "Romantic expression", "Entertaining brilliance"),
        coreTraits = listOf("Dramatically creative", "Romantically generous", "Playfully confident", "Entertainingly warm"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through dramatic creative performance and generous romantic expression",

        careerFields = listOf(
            "Entertainment industry", "Performance arts", "Creative arts",
            "Children's entertainment", "Romantic event planning", "Theater",
            "Creative direction", "Hospitality entertainment", "Celebrity coaching"
        ),
        businessIdeas = listOf(
            "Entertainment company",
            "Performance coaching",
            "Creative arts studio",
            "Event entertainment",
            "Children's creative programs",
            "Romantic planning service",
            "Theater production",
            "Creative brand building"
        ),
        workStyle = "Needs creative recognition, thrives performing, generous creative collaboration, playful work",
        idealWorkEnvironment = "Creative freedom, appreciation for work, performance opportunities, fun atmosphere, recognition",
        leadershipStyle = "Leads creatively with warmth and dramatic inspiration, generous with creative team",

        loveStyle = "DRAMATICALLY romantic, generous lover, warm passionate, needs admiration, grand gestures",
        romanticNeeds = listOf("Constant admiration", "Grand romance", "Creative dates", "Being adored", "Playful appreciation", "Dramatic passion", "Loyal devotion"),
        idealPartnerTraits = listOf("Admiring", "Romantic", "Playful", "Appreciative", "Warm", "Loyal", "Fun-loving", "Generous with praise"),
        relationshipChallenges = listOf("Need for constant romantic attention", "Dramatic reactions", "Pride in love", "Jealousy of attention", "Demanding admiration"),
        dealbreakers = listOf("Public romantic humiliation", "Lack of romance", "Not appreciating gestures", "Disloyalty", "Being ignored romantically"),

        moneyApproach = "Earns through creative performance, generous with pleasure spending, dramatic financial creativity",
        incomeStreams = listOf(
            "Performance income", "Creative work pay", "Entertainment fees",
            "Teaching creative arts", "Event income", "Brand creative work"
        ),
        spendingTendencies = "Generous spending on fun, creative materials, romantic experiences, entertainment, luxury leisure",
        wealthBuildingTips = listOf(
            "Monetize performance talents",
            "Build creative brand",
            "Premium creative pricing",
            "Balance fun spending with saving"
        ),

        learningStyle = "Learns through creative play, needs appreciation for learning, fun educational experiences",
        educationApproach = "Creative subjects excel, performance arts, dramatic learning, playful education, recognition motivates",
        skillDevelopment = listOf("Performance mastery", "Creative excellence", "Romantic expression", "Entertainment skills"),
        mentalStrengths = listOf("Creative genius", "Confident artistic vision", "Playful innovation", "Dramatic imagination"),

        healthFocus = listOf("Heart health CRITICAL", "Back/spine from performance", "Joy affecting vitality"),
        wellnessActivities = listOf(
            "Dance", "Performance exercise", "Creative movement", "Playful fitness",
            "Fun workouts", "Social exercise classes", "Dramatic physical activities"
        ),
        stressManagement = "Creative performance, romantic fun, playful activities, being admired, generous joy expression, entertainment",
        bodyAreas = listOf("Heart", "Back", "Spine", "Sides"),

        hobbySuggestions = listOf(
            "Performance arts", "Creative hobbies", "Romantic activities",
            "Entertainment", "Playful pursuits", "Children's activities", "Dramatic fun"
        ),
        creativeOutlets = listOf("Theater", "Performance art", "Creative arts", "Dramatic expression", "Romantic creativity"),
        leisureActivities = listOf("Performing", "Creative play", "Romantic dates", "Entertainment events", "Fun dramatic activities"),

        lifeThemes = listOf("Creative performance", "Romantic drama", "Generous joy", "Entertainment"),
        soulPurpose = "To create joy and entertain through generous warm creative performance",
        karmaLessons = listOf("Sharing creative spotlight", "Humility in performance", "Inner joy validation", "Receiving applause graciously"),
        spiritualGifts = listOf("Creative performance genius", "Generous romantic heart", "Warm playful spirit", "Entertainment mastery"),

        homeStyle = "Playful creative space, performance areas, romantic atmosphere, fun entertainment zones, dramatic décor",
        familyRole = "Family entertainer, creative playful parent, generous with children, warm fun leader",
        domesticNeeds = listOf("Creative performance space", "Fun areas", "Romantic atmosphere", "Entertainment setup", "Playful freedom"),

        socialStyle = "Center of fun attention, warm entertainer, generous playful, dramatic social presence, romantic socially",
        communicationStrengths = listOf("Dramatic creative expression", "Warm romantic talk", "Entertaining communication", "Generous playful speech"),
        networkingApproach = "Warm creative connections, entertaining networking, generous fun relationships, performance-based bonds",
        friendshipStyle = "Generous playful friend, entertaining companion, warm creative bonds, loyal fun relationships, dramatic friendship expression"
    )

    private fun leo6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 6,

        strengths = listOf("Generous service", "Creative work approach", "Confident worker", "Warm helping", "Leadership in service"),
        challenges = listOf("Need for work recognition", "Pride in service", "Dramatic about health", "Attention needs at work"),
        motivations = listOf("Work appreciation", "Creative service", "Being valued", "Health pride"),
        talents = listOf("Creative problem-solving at work", "Generous helping", "Confident service", "Warm teamwork"),
        coreTraits = listOf("Generously serving", "Confidently working", "Creatively helpful", "Warmly dedicated"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through generous creative service and confident warm work dedication",

        careerFields = listOf(
            "Creative services", "Hospitality", "Health entertainment",
            "Luxury service work", "Creative healthcare", "Teaching service",
            "Entertainment support", "Generous helping professions", "Quality service"
        ),
        businessIdeas = listOf(
            "Luxury service business",
            "Creative wellness coaching",
            "Generous hospitality",
            "Entertainment services",
            "Quality care services",
            "Creative healthcare",
            "Warm service company",
            "Confident consulting"
        ),
        workStyle = "Works with confidence and creativity, generous with colleagues, needs appreciation for work, warm service",
        idealWorkEnvironment = "Appreciative workplace, creative service opportunities, recognition for work, warm team culture, quality focus",
        leadershipStyle = "Leads service teams with warmth and generosity, creative work solutions, confident delegation",

        loveStyle = "Shows love through generous service and creative help, warm daily devotion, proud of serving partner",
        romanticNeeds = listOf("Appreciation for service", "Recognition of daily help", "Warm work-life support", "Pride in partnership care"),
        idealPartnerTraits = listOf("Appreciative", "Warm", "Recognizes service", "Health-conscious", "Generous in return"),
        relationshipChallenges = listOf("Need for service recognition", "Pride about helping", "Dramatic about daily life", "Attention needs for work"),
        dealbreakers = listOf("Taking service for granted", "Not appreciating help", "Cold daily interactions", "No recognition of efforts"),

        moneyApproach = "Earns through generous creative service, confident about work value, quality service income",
        incomeStreams = listOf(
            "Service work income", "Creative helping fees", "Hospitality earnings",
            "Quality service pay", "Wellness coaching", "Entertainment service"
        ),
        spendingTendencies = "Generous spending on health, quality service tools, wellness luxury, work appearance",
        wealthBuildingTips = listOf(
            "Premium service pricing",
            "Build creative service brand",
            "Monetize generous help",
            "Confident work value"
        ),

        learningStyle = "Learns service skills creatively, needs appreciation for learning, confident skill development",
        educationApproach = "Creative practical education, service training, quality skills focus, recognition-motivated learning",
        skillDevelopment = listOf("Creative service skills", "Generous helping mastery", "Confident work abilities", "Quality care excellence"),
        mentalStrengths = listOf("Creative problem-solving", "Confident work thinking", "Generous service intelligence"),

        healthFocus = listOf("Heart health from work stress", "Back/spine from service", "Need for healthy recognition"),
        wellnessActivities = listOf(
            "Creative exercise routines", "Generous wellness activities", "Dance fitness",
            "Social health classes", "Quality wellness", "Fun healthy activities"
        ),
        stressManagement = "Creative service expression, work recognition, generous helping, warm appreciation, quality self-care",
        bodyAreas = listOf("Heart", "Digestive system", "Back", "Intestines"),

        hobbySuggestions = listOf(
            "Creative service volunteering", "Quality helping hobbies", "Generous wellness activities",
            "Confident service projects", "Warm helping pursuits", "Health creativity"
        ),
        creativeOutlets = listOf("Service creativity", "Wellness art", "Generous crafts", "Quality helping expression"),
        leisureActivities = listOf("Quality self-care", "Generous helping", "Creative wellness", "Warm service activities"),

        lifeThemes = listOf("Generous service", "Creative work", "Confident helping", "Quality care"),
        soulPurpose = "To serve generously with creative warmth and inspire quality care",
        karmaLessons = listOf("Humility in service", "Inner work validation", "Receiving help graciously", "Balanced service pride"),
        spiritualGifts = listOf("Generous service heart", "Creative helping ability", "Warm care giving", "Confident quality service"),

        homeStyle = "Quality organized, generous service-ready, creative work space, warm efficient, health-focused beauty",
        familyRole = "Generous daily helper, creative service provider, warm worker, confident supporter",
        domesticNeeds = listOf("Quality work space", "Organized beauty", "Service recognition", "Creative efficiency", "Warm environment"),

        socialStyle = "Generous helper socially, warm service to community, confident worker, creative contributing",
        communicationStrengths = listOf("Confident work talk", "Generous service expression", "Warm helping communication", "Creative problem discussion"),
        networkingApproach = "Generous service connections, warm professional relationships, confident quality networks, creative helping bonds",
        friendshipStyle = "Shows friendship through generous service, warm daily help, confident quality support, creative caring"
    )

    private fun leo7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 7,

        strengths = listOf("Loyal committed partnership", "Warm relating", "Generous to partner", "Proud of relationship", "Creative collaboration"),
        challenges = listOf("Need for partner's admiration", "Dramatic in relationships", "Pride in commitment", "Attention needs from partner"),
        motivations = listOf("Partnership recognition", "Being adored by partner", "Relationship pride", "Generous commitment"),
        talents = listOf("Warm partnering", "Generous relating", "Loyal commitment", "Creative collaboration"),
        coreTraits = listOf("Loyally partnered", "Warmly committed", "Generously relating", "Proudly collaborative"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through warm generous partnership, needs admiration in commitment, proud of relating",

        careerFields = listOf(
            "Relationship coaching", "Partnership consulting", "Wedding planning",
            "Couples therapy", "Collaboration coaching", "Marriage counseling",
            "Partnership law", "Relationship entertainment", "Generous mediation"
        ),
        businessIdeas = listOf(
            "Relationship coaching business",
            "Wedding planning company",
            "Partnership consulting",
            "Couples retreat hosting",
            "Marriage entertainment",
            "Collaboration services",
            "Relationship content creation",
            "Partnership brand building"
        ),
        workStyle = "Works warmly with partners, generous collaboration, needs recognition in teamwork, confident partnerships",
        idealWorkEnvironment = "Partnership appreciation, warm collaborative culture, recognition for teamwork, generous relationships",
        leadershipStyle = "Leads partnerships with warmth and generosity, confident collaboration, loyal teamwork",

        loveStyle = "Warm devoted partnership, generous loyal commitment, needs constant partner admiration, dramatic loving",
        romanticNeeds = listOf("Partner's admiration", "Loyalty", "Warm devotion", "Recognition in relationship", "Generous love", "Pride in partnership", "Creative romance"),
        idealPartnerTraits = listOf("Admiring", "Loyal", "Warm", "Appreciative", "Generous", "Proud of relationship", "Romantically expressive"),
        relationshipChallenges = listOf("Need for constant partner attention", "Dramatic relationship reactions", "Pride issues in commitment", "Demanding admiration"),
        dealbreakers = listOf("Public relationship humiliation", "Partner disloyalty", "Lack of admiration", "Taking partnership for granted", "Cold relating"),

        moneyApproach = "Earns through generous partnerships, confident collaboration income, warm relationship business",
        incomeStreams = listOf(
            "Partnership business income", "Relationship coaching fees", "Collaboration consulting",
            "Wedding services", "Couples work income", "Partnership ventures"
        ),
        spendingTendencies = "Generous spending on partner, luxury couple experiences, relationship investments, proud couple purchases",
        wealthBuildingTips = listOf(
            "Build partnership business",
            "Monetize relationship expertise",
            "Generous collaboration ventures",
            "Confident partnership income"
        ),

        learningStyle = "Learns well with admiring partners/mentors, collaborative creative education, warm partnership study",
        educationApproach = "Partnership-focused learning, relationship studies, collaborative creativity, recognition-motivated education",
        skillDevelopment = listOf("Warm partnering skills", "Generous collaboration", "Loyal commitment abilities", "Creative relating"),
        mentalStrengths = listOf("Partnership intelligence", "Collaborative creativity", "Loyal commitment understanding"),

        healthFocus = listOf("Lower back from partnership stress", "Heart health in relationships", "Kidney health"),
        wellnessActivities = listOf(
            "Couples workouts", "Partner dance", "Collaborative fitness",
            "Warm couple yoga", "Generous wellness together", "Creative partner activities"
        ),
        stressManagement = "Partner appreciation, warm collaboration, relationship recognition, generous couple time, creative relating",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Couple creative activities", "Partnership hobbies", "Relationship learning",
            "Collaborative projects", "Warm social activities as couple", "Generous joint pursuits"
        ),
        creativeOutlets = listOf("Partnership creativity", "Relationship expression", "Collaborative art", "Couple content creation"),
        leisureActivities = listOf("Warm couple time", "Generous partnership activities", "Creative collaboration", "Relationship entertainment"),

        lifeThemes = listOf("Loyal partnership", "Warm commitment", "Generous relating", "Proud collaboration"),
        soulPurpose = "To create warm generous partnerships and inspire loyal collaborative relationships",
        karmaLessons = listOf("Partnership humility", "Sharing relationship spotlight", "Inner partnership validation", "Receiving admiration graciously"),
        spiritualGifts = listOf("Loyal partnership heart", "Generous relating ability", "Warm commitment gift", "Creative collaboration"),

        homeStyle = "Warm couple sanctuary, generous partnership space, proud relationship environment, creative collaborative home",
        familyRole = "Warm devoted partner, generous spouse, proud relationship holder, loyal committed family member",
        domesticNeeds = listOf("Beautiful couple space", "Partnership recognition", "Warm relationship environment", "Generous sharing areas"),

        socialStyle = "Warm couple socially, generous as partnership, proud of relationship publicly, loyal social unit",
        communicationStrengths = listOf("Warm partnership talk", "Generous relating expression", "Confident commitment communication", "Creative collaboration discussion"),
        networkingApproach = "Warm partnership networking, generous couple connections, confident collaborative relationships, loyal bonds",
        friendshipStyle = "Partnership-focused friendships, warm loyal bonds, generous couple relationships, confident one-on-one connections"
    )

    private fun leo8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 8,

        strengths = listOf("Dramatic transformation", "Generous in crisis", "Confident with depth", "Loyal in intensity", "Creative healing"),
        challenges = listOf("Pride in crisis", "Dramatic about intimacy", "Need for transformation recognition", "Attention in deep moments"),
        motivations = listOf("Transformation admiration", "Crisis leadership", "Deep loyalty", "Powerful creativity"),
        talents = listOf("Creative healing", "Generous crisis support", "Confident transformation", "Warm deep bonding"),
        coreTraits = listOf("Dramatically transformative", "Generously deep", "Confidently intense", "Warmly healing"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions dramatically deep and transformative, generous with intimacy, confident in crisis",

        careerFields = listOf(
            "Creative therapy", "Crisis leadership", "Transformation coaching",
            "Generous healing arts", "Drama therapy", "Crisis entertainment",
            "Deep psychology", "Transformative teaching", "Creative crisis work"
        ),
        businessIdeas = listOf(
            "Transformation coaching business",
            "Creative healing center",
            "Crisis consulting",
            "Drama therapy practice",
            "Generous crisis services",
            "Deep psychology coaching",
            "Transformative retreats",
            "Creative healing arts"
        ),
        workStyle = "Dramatically focused on transformation, generous in crisis, confident deep work, creative healing approach",
        idealWorkEnvironment = "Transformative culture, crisis appreciation, deep creative work, generous healing atmosphere, recognition for depth",
        leadershipStyle = "Leads transformation with dramatic warmth and generous crisis support",

        loveStyle = "Dramatically intimate, generously vulnerable, loyal deep bonding, warm passionate sexuality",
        romanticNeeds = listOf("Deep admiration", "Intimate loyalty", "Transformation together", "Sexual warmth", "Crisis support", "Generous vulnerability"),
        idealPartnerTraits = listOf("Deeply loyal", "Intimately warm", "Transformation-ready", "Generous in crisis", "Sexually confident"),
        relationshipChallenges = listOf("Dramatic intimacy", "Pride in vulnerability", "Need for deep admiration", "Attention in crisis moments"),
        dealbreakers = listOf("Intimacy betrayal", "Cold sexuality", "Superficial bonding", "Disloyal in crisis", "No deep appreciation"),

        moneyApproach = "Dramatic with shared resources, generous in crisis finance, confident transformation investments, creative wealth",
        incomeStreams = listOf(
            "Transformation coaching income", "Crisis work fees", "Creative healing pay",
            "Deep psychology income", "Generous therapy fees", "Drama therapy earnings"
        ),
        spendingTendencies = "Generous crisis spending, dramatic transformation purchases, luxury deep experiences, creative healing investments",
        wealthBuildingTips = listOf(
            "Monetize transformation skills",
            "Build crisis expertise income",
            "Creative healing premium",
            "Generous deep work value"
        ),

        learningStyle = "Dramatic deep study, transformation education, crisis learning, creative healing training",
        educationApproach = "Deep psychology focus, transformation studies, crisis training, creative healing education, recognition motivates",
        skillDevelopment = listOf("Creative healing mastery", "Transformation expertise", "Crisis confidence", "Deep warmth skills"),
        mentalStrengths = listOf("Deep creative intelligence", "Transformation understanding", "Crisis confident thinking", "Generous healing insight"),

        healthFocus = listOf("Reproductive health", "Sexual wellness", "Heart health in transformation", "Holding crisis emotions"),
        wellnessActivities = listOf(
            "Transformative yoga", "Creative healing practices", "Dramatic movement",
            "Generous wellness", "Deep meditation", "Sexual wellness", "Crisis-release exercise"
        ),
        stressManagement = "Creative transformation work, generous crisis support, dramatic healing, deep recognition, warm intimate time",
        bodyAreas = listOf("Reproductive organs", "Colon", "Heart", "Sexual organs"),

        hobbySuggestions = listOf(
            "Deep psychology study", "Creative healing", "Transformation practices",
            "Crisis volunteering", "Drama therapy", "Generous deep work", "Intimate creative arts"
        ),
        creativeOutlets = listOf("Dramatic healing art", "Transformation creativity", "Deep expressive work", "Generous intimate expression"),
        leisureActivities = listOf("Deep creative time", "Transformation practices", "Generous crisis support", "Intimate warm activities"),

        lifeThemes = listOf("Dramatic transformation", "Generous healing", "Confident depth", "Warm crisis leadership"),
        soulPurpose = "To transform dramatically and heal generously with creative warm depth",
        karmaLessons = listOf("Humility in transformation", "Vulnerability without drama", "Inner healing validation", "Sharing deep spotlight"),
        spiritualGifts = listOf("Creative healing power", "Generous transformation ability", "Warm crisis wisdom", "Dramatic depth gifts"),

        homeStyle = "Dramatically private, generous intimate space, transformative creative sanctuary, warm deep atmosphere",
        familyRole = "Crisis family leader, generous transformer, warm deep supporter, creative healing presence",
        domesticNeeds = listOf("Deep privacy", "Transformation space", "Generous intimate areas", "Creative healing environment", "Warm recognition"),

        socialStyle = "Selectively deep socially, generous in crisis, warm intimate connections, dramatic transformation presence",
        communicationStrengths = listOf("Dramatic deep honesty", "Generous crisis talk", "Warm intimate expression", "Creative healing communication"),
        networkingApproach = "Deep warm connections, generous crisis networks, transformative creative bonds, confident intimate relationships",
        friendshipStyle = "Loyal deep friendships, generous in friend crises, warm intimate bonds, dramatic transformation support"
    )

    private fun leo9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 9,

        strengths = listOf("Inspiring teacher", "Generous wisdom", "Confident beliefs", "Creative philosophy", "Warm exploration"),
        challenges = listOf("Pride in beliefs", "Dramatic about philosophy", "Need for teaching recognition", "Attention in learning"),
        motivations = listOf("Teaching admiration", "Belief recognition", "Adventure appreciation", "Wisdom sharing"),
        talents = listOf("Inspiring teaching", "Creative wisdom", "Generous exploration", "Confident philosophy"),
        coreTraits = listOf("Inspiringly wise", "Generously teaching", "Confidently believing", "Warmly exploring"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through inspiring teaching and generous wisdom sharing, confident philosophical expression",

        careerFields = listOf(
            "Inspirational teaching", "Motivational speaking", "Creative education",
            "Travel entertainment", "Philosophy teaching", "Generous coaching",
            "Cultural entertainment", "Belief leadership", "Adventure hosting"
        ),
        businessIdeas = listOf(
            "Inspirational teaching business",
            "Motivational coaching",
            "Creative education platform",
            "Adventure travel company",
            "Philosophy entertainment",
            "Generous wisdom sharing",
            "Cultural experience hosting",
            "Belief-based coaching"
        ),
        workStyle = "Teaches with inspiration and warmth, generous wisdom sharing, confident philosophical work, creative education",
        idealWorkEnvironment = "Teaching appreciation, wisdom recognition, creative education culture, generous learning atmosphere",
        leadershipStyle = "Leads through inspiring teaching and generous wisdom sharing",

        loveStyle = "Needs adventurous admiring partner, generous philosophy sharing, warm exploration together, inspiring relationship",
        romanticNeeds = listOf("Shared adventures", "Belief appreciation", "Teaching admiration", "Generous exploration", "Warm philosophy together"),
        idealPartnerTraits = listOf("Adventurous", "Appreciative of wisdom", "Open-minded", "Generous", "Warm explorer", "Inspiring"),
        relationshipChallenges = listOf("Pride in beliefs", "Dramatic about philosophy", "Need for teaching recognition", "Attention in adventures"),
        dealbreakers = listOf("Closed-minded", "Not appreciating wisdom", "Cold exploration", "Criticizing beliefs publicly"),

        moneyApproach = "Earns through inspiring teaching and generous wisdom, confident education income, creative philosophy monetization",
        incomeStreams = listOf(
            "Teaching income", "Speaking fees", "Education consulting",
            "Adventure hosting", "Coaching fees", "Publishing income"
        ),
        spendingTendencies = "Generous spending on travel, education, luxury learning, adventure experiences, teaching materials",
        wealthBuildingTips = listOf(
            "Monetize inspiring teaching",
            "Build wisdom brand",
            "Premium education pricing",
            "Generous adventure income"
        ),

        learningStyle = "Inspired creative learning, confident education, generous study, warm philosophical exploration",
        educationApproach = "Higher education enthusiast, inspiring subjects, teaching-focused, creative philosophy, recognition-motivated",
        skillDevelopment = listOf("Inspiring teaching mastery", "Creative wisdom skills", "Generous education abilities", "Confident philosophy"),
        mentalStrengths = listOf("Inspiring intelligence", "Creative philosophical thinking", "Generous wisdom understanding"),

        healthFocus = listOf("Hip/thigh health", "Liver health", "Adventure-related wellness", "Heart health from teaching"),
        wellnessActivities = listOf(
            "Adventure fitness", "Travel wellness", "Creative movement",
            "Generous outdoor activities", "Inspiring exercise", "Warm exploration activities"
        ),
        stressManagement = "Inspiring teaching, adventure travel, generous wisdom sharing, creative philosophy, warm exploration",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Adventurous travel", "Teaching hobbies", "Philosophy study",
            "Cultural exploration", "Generous learning", "Creative education", "Inspiring pursuits"
        ),
        creativeOutlets = listOf("Teaching content creation", "Wisdom writing", "Adventure storytelling", "Philosophical art"),
        leisureActivities = listOf("Travel adventures", "Generous teaching", "Creative learning", "Warm exploration", "Inspiring study"),

        lifeThemes = listOf("Inspiring teaching", "Generous wisdom", "Creative exploration", "Warm philosophy"),
        soulPurpose = "To inspire through generous teaching and share wisdom with creative warmth",
        karmaLessons = listOf("Humility in teaching", "Belief flexibility", "Inner wisdom validation", "Sharing teaching spotlight"),
        spiritualGifts = listOf("Inspiring teaching gift", "Generous wisdom heart", "Creative philosophy ability", "Warm exploration spirit"),

        homeStyle = "Globally inspired, generous cultural items, creative learning space, warm philosophical atmosphere, adventure souvenirs",
        familyRole = "Family teacher, wisdom sharer, adventure leader, generous educator, inspiring philosopher",
        domesticNeeds = listOf("Teaching space", "Cultural beauty", "Learning materials", "Adventure planning area", "Warm inspiration"),

        socialStyle = "Inspiring teacher socially, generous wisdom sharer, warm explorer, confident philosopher, cultural entertainer",
        communicationStrengths = listOf("Inspiring teaching talk", "Generous wisdom expression", "Warm philosophical communication", "Creative education speech"),
        networkingApproach = "Inspiring educational connections, generous teaching networks, warm philosophical bonds, creative learning relationships",
        friendshipStyle = "Teaches friends inspiringly, generous wisdom sharing, warm adventurous bonds, confident philosophical friendships"
    )

    private fun leo10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 10,

        strengths = listOf("Natural leader", "Charismatic authority", "Creative career excellence", "Generous public presence", "Confident achievement"),
        challenges = listOf("Need for career recognition", "Pride in professional image", "Dramatic about success", "Attention-seeking in public"),
        motivations = listOf("Career admiration", "Public recognition", "Professional pride", "Achievement celebration"),
        talents = listOf("Leadership charisma", "Creative professional excellence", "Generous career building", "Confident public presence"),
        coreTraits = listOf("Charismatically leading", "Confidently achieving", "Generously professional", "Dramatically successful"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through career recognition and public admiration, confident dramatic professional presence",

        careerFields = listOf(
            "Entertainment industry", "CEO/Leadership", "Creative direction",
            "Public performance", "Brand leadership", "Hospitality executive",
            "Celebrity work", "Creative entrepreneurship", "Public speaking"
        ),
        businessIdeas = listOf(
            "Entertainment company",
            "Creative leadership consulting",
            "Personal brand empire",
            "Public speaking business",
            "Hospitality venture",
            "Celebrity coaching",
            "Creative agency",
            "Leadership brand building"
        ),
        workStyle = "Confident dramatic leadership, generous professional presence, creative career building, needs public recognition",
        idealWorkEnvironment = "Leadership role, public visibility, creative freedom, generous appreciation culture, career recognition",
        leadershipStyle = "Leads with charismatic warmth and generous inspiration, confident dramatic authority, creative vision",

        loveStyle = "Career-focused but generous in relationships, needs partner proud of achievements, warm professional partnership",
        romanticNeeds = listOf("Career pride support", "Professional admiration", "Public relationship recognition", "Generous achievement celebration", "Warm ambitious partnership"),
        idealPartnerTraits = listOf("Career-supportive", "Proud of achievements", "Ambitious", "Warm", "Publicly admiring", "Generous"),
        relationshipChallenges = listOf("Career consuming relationship", "Need for professional recognition", "Dramatic about success", "Public attention priority"),
        dealbreakers = listOf("Career sabotage", "Public professional humiliation", "Not celebrating achievements", "Career jealousy", "Cold ambition"),

        moneyApproach = "Earns through confident leadership and creative excellence, generous professional income, dramatic wealth building",
        incomeStreams = listOf(
            "Executive leadership salary", "Creative business income", "Public speaking fees",
            "Entertainment earnings", "Brand partnerships", "Professional consulting"
        ),
        spendingTendencies = "Generous career investments, luxury professional image, dramatic achievement celebrations, quality status items",
        wealthBuildingTips = listOf(
            "Build charismatic leadership brand",
            "Monetize creative authority",
            "Premium professional pricing",
            "Generous career networking for wealth"
        ),

        learningStyle = "Confident professional development, creative leadership education, recognition-motivated learning, generous skill sharing",
        educationApproach = "Leadership training focus, executive education, creative mastery, public achievement orientation",
        skillDevelopment = listOf("Leadership charisma mastery", "Creative professional excellence", "Confident public presence", "Generous management"),
        mentalStrengths = listOf("Creative strategic thinking", "Confident decision leadership", "Generous professional vision", "Dramatic career clarity"),

        healthFocus = listOf("Heart health from career stress", "Back/spine from leadership", "Knee health", "Professional burnout prevention"),
        wellnessActivities = listOf(
            "Executive fitness", "Creative movement", "Generous wellness practices",
            "Leadership wellness retreats", "Confident exercise", "Dramatic physical activities"
        ),
        stressManagement = "CRITICAL - Career recognition, creative breaks, generous self-care, public appreciation, warm professional boundaries",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Heart", "Spine"),

        hobbySuggestions = listOf(
            "Leadership development", "Creative professional pursuits", "Public speaking practice",
            "Generous networking", "Career achievement activities", "Confident skill building"
        ),
        creativeOutlets = listOf("Professional creative work", "Leadership content creation", "Public achievement expression"),
        leisureActivities = listOf("Generous professional networking", "Creative career activities", "Recognition celebrations", "Warm achievement sharing"),

        lifeThemes = listOf("Charismatic leadership", "Creative career excellence", "Generous public service", "Confident achievement"),
        soulPurpose = "To lead with charismatic warmth and inspire through generous creative professional excellence",
        karmaLessons = listOf("Work-life balance", "Career humility", "Inner success validation", "Sharing professional spotlight", "Receiving praise graciously"),
        spiritualGifts = listOf("Natural leadership charisma", "Creative professional genius", "Generous authority", "Warm public service"),

        homeStyle = "Professional status showcase, generous executive space, creative career sanctuary, warm achievement display, luxury comfort",
        familyRole = "Charismatic provider, career leader, generous achiever, warm professional example, confident family head",
        domesticNeeds = listOf("Perfect home office", "Professional status space", "Achievement display areas", "Generous entertainment space", "Creative work environment"),

        socialStyle = "Charismatic public presence, generous professional networker, confident career leader, warm authority figure",
        communicationStrengths = listOf("Charismatic leadership speech", "Confident professional talk", "Generous career expression", "Warm authoritative communication"),
        networkingApproach = "Charismatic professional networking, generous leadership connections, confident career bonds, warm influential relationships",
        friendshipStyle = "Professional generous friendships, warm career peers, confident leadership bonds, charismatic influential connections"
    )

    private fun leo11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 11,

        strengths = listOf("Loyal friendships", "Generous community leader", "Creative social vision", "Warm group presence", "Inspiring goals"),
        challenges = listOf("Need for friend admiration", "Dramatic in groups", "Pride in social circle", "Attention needs in community"),
        motivations = listOf("Social recognition", "Friend loyalty", "Community leadership", "Group admiration"),
        talents = listOf("Inspiring friendships", "Creative community building", "Generous group leadership", "Warm social bonding"),
        coreTraits = listOf("Loyally social", "Generously community-focused", "Confidently friendly", "Warmly group-oriented"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through warm generous friendships and creative community leadership",

        careerFields = listOf(
            "Community leadership", "Social entertainment", "Group creative work",
            "Generous activism", "Friendship coaching", "Community organizing",
            "Social media influence", "Group teaching", "Community entertainment"
        ),
        businessIdeas = listOf(
            "Community leadership company",
            "Friendship coaching business",
            "Social creative platform",
            "Group entertainment",
            "Generous activism organization",
            "Community building services",
            "Social influence consulting",
            "Creative group ventures"
        ),
        workStyle = "Generous team leadership, creative group collaboration, warm social work, needs community recognition",
        idealWorkEnvironment = "Collaborative appreciation, creative team culture, generous group atmosphere, social recognition, warm community",
        leadershipStyle = "Leads groups with warmth and generosity, creative community vision, confident social inspiration",

        loveStyle = "Needs partner who's best friend, generous social life together, warm community sharing, proud of relationship socially",
        romanticNeeds = listOf("Friendship foundation", "Social admiration as couple", "Generous community life", "Warm group activities", "Proud social partnership"),
        idealPartnerTraits = listOf("Great friend", "Socially warm", "Community-minded", "Generous", "Group-oriented", "Loyal", "Appreciative"),
        relationshipChallenges = listOf("Need for social recognition as couple", "Dramatic in friend groups", "Pride in social life", "Attention needs from friends"),
        dealbreakers = listOf("Social isolation", "Disloyal friends", "Cold social behavior", "Not appreciating friend generosity", "Anti-community"),

        moneyApproach = "Earns through generous community work and creative social ventures, confident group income",
        incomeStreams = listOf(
            "Community leadership income", "Social creative fees", "Group coaching pay",
            "Friendship consulting", "Community business earnings", "Social influence income"
        ),
        spendingTendencies = "Generous spending on friends, luxury group activities, community causes, social experiences",
        wealthBuildingTips = listOf(
            "Build community leadership income",
            "Monetize social influence",
            "Creative group ventures",
            "Generous friend collaborations"
        ),

        learningStyle = "Learns warmly in groups, creative social education, generous peer learning, confident community study",
        educationApproach = "Group learning preference, social studies interest, community education, friendship-focused learning",
        skillDevelopment = listOf("Community leadership skills", "Creative group work", "Generous friendship abilities", "Warm social mastery"),
        mentalStrengths = listOf("Social creative intelligence", "Community understanding", "Generous group thinking", "Warm friendship insight"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Heart health from friendships", "Social stress"),
        wellnessActivities = listOf(
            "Group fitness classes", "Social creative movement", "Generous community wellness",
            "Team activities", "Warm group exercise", "Friend workout sessions"
        ),
        stressManagement = "Warm friendship time, generous community work, creative group activities, social recognition, inspiring goals pursuit",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Shins"),

        hobbySuggestions = listOf(
            "Group creative activities", "Community volunteering", "Social leadership",
            "Friendship building", "Generous causes", "Creative social hobbies", "Team pursuits"
        ),
        creativeOutlets = listOf("Community creative projects", "Social art", "Group performance", "Friendship content creation"),
        leisureActivities = listOf("Warm friend gatherings", "Generous social events", "Creative group fun", "Community celebrations"),

        lifeThemes = listOf("Loyal friendships", "Generous community", "Creative social goals", "Warm group leadership"),
        soulPurpose = "To build loyal friendships and lead community with generous creative warmth",
        karmaLessons = listOf("Friendship humility", "Sharing social spotlight", "Inner social validation", "Receiving friend admiration graciously"),
        spiritualGifts = listOf("Loyal friendship heart", "Generous community spirit", "Creative social vision", "Warm group leadership"),

        homeStyle = "Warm friend-welcoming, generous group space, creative social areas, community gathering ready, loyal atmosphere",
        familyRole = "Family social connector, generous friend-bringer, warm community leader, loyal group organizer",
        domesticNeeds = listOf("Group gathering space", "Social entertainment areas", "Friend-welcoming atmosphere", "Creative community setup", "Warm hosting capability"),

        socialStyle = "Warm generous friend, creative community leader, loyal social presence, confident group member, inspiring socially",
        communicationStrengths = listOf("Warm friendship expression", "Generous group talk", "Creative community communication", "Loyal social speech"),
        networkingApproach = "Warm generous networking, creative community building, loyal friendship connections, confident social leadership bonds",
        friendshipStyle = "LOYAL devoted friend, generous warm bonds, creative social relationships, confident friendship leadership, inspiring group connections"
    )

    private fun leo12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Leo",
        houseNumber = 12,

        strengths = listOf("Hidden creative gifts", "Generous spiritual service", "Confident inner strength", "Warm compassion", "Secret leadership"),
        challenges = listOf("Hidden need for recognition", "Secret pride", "Unconscious drama", "Suppressed creativity", "Private attention needs"),
        motivations = listOf("Spiritual creative expression", "Hidden generous service", "Inner confidence building", "Secret warm helping"),
        talents = listOf("Hidden creative healing", "Generous spiritual work", "Confident meditation", "Warm compassionate service"),
        coreTraits = listOf("Secretly creative", "Spiritually generous", "Privately confident", "Hidden warm leader"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotions hidden but warm and creative, generous spiritual nature, confident inner life",

        careerFields = listOf(
            "Spiritual creative work", "Hidden healing arts", "Hospice care",
            "Behind-scenes entertainment", "Generous spiritual service", "Creative therapy",
            "Hospital arts programs", "Meditation teaching", "Compassionate care"
        ),
        businessIdeas = listOf(
            "Spiritual creative retreats",
            "Hidden healing practice",
            "Compassionate care services",
            "Behind-scenes creative work",
            "Generous spiritual coaching",
            "Creative meditation center",
            "Hospital arts programs",
            "Warm spiritual consulting"
        ),
        workStyle = "Works generously behind scenes, creative spiritual service, confident private work, warm compassionate helping",
        idealWorkEnvironment = "Private creative space, spiritual atmosphere, generous service culture, hidden recognition, compassionate focus",
        leadershipStyle = "Leads quietly with warm generosity and creative spiritual inspiration",

        loveStyle = "Hidden warm romantic depths, generous private love, confident inner devotion, secret creative romance",
        romanticNeeds = listOf("Understanding of private creative needs", "Spiritual connection", "Generous alone time", "Warm compassionate love", "Inner confidence support"),
        idealPartnerTraits = listOf("Spiritually warm", "Understands privacy", "Compassionate", "Creatively supportive", "Generous", "Confident in quiet"),
        relationshipChallenges = listOf("Hidden need for admiration", "Secret pride issues", "Unconscious drama", "Suppressed creative needs"),
        dealbreakers = listOf("Spiritual coldness", "No compassion", "Criticizing private creativity", "Not understanding hidden warmth"),

        moneyApproach = "Hidden generous earning, spiritual creative income, behind-scenes wealth, confident private finances",
        incomeStreams = listOf(
            "Spiritual service income", "Hidden creative work pay", "Compassionate care fees",
            "Behind-scenes entertainment", "Meditation teaching", "Generous therapy income"
        ),
        spendingTendencies = "Generous spiritual spending, hidden creative purchases, compassionate giving, private luxury self-care",
        wealthBuildingTips = listOf(
            "Monetize hidden creative talents",
            "Build spiritual service income",
            "Behind-scenes creative work",
            "Generous compassionate care fees"
        ),

        learningStyle = "Private creative learning, spiritual study, generous compassionate education, confident inner development",
        educationApproach = "Spiritual creative focus, hidden talent development, compassionate studies, meditation training",
        skillDevelopment = listOf("Hidden creative mastery", "Spiritual generosity", "Compassionate care skills", "Confident meditation"),
        mentalStrengths = listOf("Creative spiritual intelligence", "Compassionate understanding", "Inner confident wisdom", "Generous intuition"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Immune system", "Hidden stress", "Heart health from suppressed creativity"),
        wellnessActivities = listOf(
            "Private creative movement", "Spiritual yoga", "Generous meditation",
            "Compassionate practices", "Hidden dance", "Warm spiritual wellness", "Confident alone time"
        ),
        stressManagement = "CRITICAL - Private creative expression, generous spiritual practice, warm compassionate service, confident meditation, hidden artistic work",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland"),

        hobbySuggestions = listOf(
            "Private creative arts", "Spiritual practices", "Generous volunteering",
            "Hidden performance", "Compassionate service", "Meditation", "Secret creative projects"
        ),
        creativeOutlets = listOf("Private art", "Spiritual creative expression", "Hidden performance", "Compassionate artistic work"),
        leisureActivities = listOf("Spiritual retreat time", "Private creative play", "Generous quiet service", "Warm compassionate activities"),

        lifeThemes = listOf("Hidden creativity", "Spiritual generosity", "Private confidence", "Compassionate service"),
        soulPurpose = "To serve compassionately with hidden creative warmth and inspire through generous spiritual work",
        karmaLessons = listOf("Releasing need for recognition", "Ego transcendence", "Conscious humility", "Receiving spiritual love", "Sharing hidden gifts"),
        spiritualGifts = listOf("Hidden creative healing", "Generous spiritual heart", "Compassionate service power", "Warm inner light"),

        homeStyle = "Private spiritual sanctuary, hidden creative space, generous compassionate atmosphere, warm peaceful environment, secret luxury",
        familyRole = "Hidden family healer, generous spiritual supporter, warm compassionate presence, secret creative strength",
        domesticNeeds = listOf("Complete privacy", "Creative spiritual space", "Generous sanctuary", "Warm compassionate environment", "Hidden beauty"),

        socialStyle = "Selectively social, generous in private, warm compassionate connections, confident spiritual presence",
        communicationStrengths = listOf("Compassionate expression", "Warm spiritual talk", "Generous private communication", "Creative healing words"),
        networkingApproach = "Private spiritual connections, generous compassionate networks, warm hidden relationships, confident spiritual bonds",
        friendshipStyle = "Few warm compassionate friendships, generous spiritual bonds, private creative connections, loyal hidden support"
    )
}
