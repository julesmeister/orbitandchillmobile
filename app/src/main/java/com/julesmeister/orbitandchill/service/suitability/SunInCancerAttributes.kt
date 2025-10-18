package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Cancer Placement Attributes
 * Nurturing, emotional, protective identity
 */
object SunInCancerAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> cancer1stHouse()
            2 -> cancer2ndHouse()
            3 -> cancer3rdHouse()
            4 -> cancer4thHouse()
            5 -> cancer5thHouse()
            6 -> cancer6thHouse()
            7 -> cancer7thHouse()
            8 -> cancer8thHouse()
            9 -> cancer9thHouse()
            10 -> cancer10thHouse()
            11 -> cancer11thHouse()
            12 -> cancer12thHouse()
            else -> null
        }
    }

    private fun cancer1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 1,

        strengths = listOf("Emotional intelligence", "Nurturing presence", "Protective nature", "Intuition", "Empathy"),
        challenges = listOf("Over-sensitivity", "Moodiness", "Defensiveness", "Clingy tendencies"),
        motivations = listOf("Security", "Family", "Emotional connection", "Nurturing others"),
        talents = listOf("Caregiving", "Emotional support", "Creating safe spaces", "Intuitive understanding"),
        coreTraits = listOf("Nurturing", "Sensitive", "Protective", "Intuitive", "Family-oriented"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Nurturing, protective, emotionally sensitive and caring presence",

        careerFields = listOf(
            "Nursing", "Counseling", "Early childhood education", "Social work",
            "Home care", "Hospitality", "Food services", "Family therapy"
        ),
        businessIdeas = listOf(
            "Home-based childcare",
            "Meal prep service",
            "Emotional wellness coaching",
            "Family counseling practice",
            "Hospitality business",
            "Comfort food catering",
            "Senior care services",
            "Nurturing retreat center"
        ),
        workStyle = "Nurturing, protective of team, needs emotional safety and family-friendly",
        idealWorkEnvironment = "Supportive, family-like, emotionally safe, caring culture",
        leadershipStyle = "Nurturing, protective, creates family atmosphere, leads with empathy",

        loveStyle = "Deeply nurturing, protective, seeks emotional security and family",
        romanticNeeds = listOf("Emotional security", "Commitment", "Family potential", "Nurturing exchange"),
        idealPartnerTraits = listOf("Family-oriented", "Emotionally available", "Protective", "Nurturing", "Loyal"),
        relationshipChallenges = listOf("Clinginess", "Moodiness", "Over-protection", "Fear of abandonment"),
        dealbreakers = listOf("Emotional unavailability", "Disloyalty", "Anti-family", "Coldness"),

        moneyApproach = "Saves for security, family-focused, emotional spending on home and loved ones",
        incomeStreams = listOf(
            "Caregiving", "Counseling", "Home-based business", "Family services",
            "Hospitality", "Food services", "Nurturing professions"
        ),
        spendingTendencies = "Spends on family, home, security, emotional comfort, nostalgia",
        wealthBuildingTips = listOf(
            "Build security through savings",
            "Invest in real estate/home",
            "Family business ventures",
            "Create nurturing service business"
        ),

        learningStyle = "Emotional, intuitive, learns through feeling and experience",
        educationApproach = "Nurturing environment needed, emotional subjects, family studies",
        skillDevelopment = listOf("Emotional intelligence", "Caregiving", "Empathy", "Protective instincts"),
        mentalStrengths = listOf("Emotional intelligence", "Intuition", "Memory", "Empathy"),

        healthFocus = listOf("Stomach", "Breasts", "Digestive system", "Emotional health"),
        wellnessActivities = listOf(
            "Swimming", "Water activities", "Gentle yoga", "Home workouts",
            "Comfort-based wellness", "Emotional release practices"
        ),
        stressManagement = "Home retreat, family time, water activities, emotional processing",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Cooking", "Home decorating", "Genealogy", "Swimming",
            "Collecting nostalgic items", "Family photography", "Gardening"
        ),
        creativeOutlets = listOf("Cooking", "Home crafts", "Family scrapbooking", "Emotional art"),
        leisureActivities = listOf("Family time", "Home relaxation", "Water activities", "Nostalgic pursuits"),

        lifeThemes = listOf("Nurturing", "Family", "Emotional security", "Protection", "Home"),
        soulPurpose = "To nurture, protect, and create emotional safety for others",
        karmaLessons = listOf("Letting go", "Emotional boundaries", "Independence", "Non-attachment"),
        spiritualGifts = listOf("Nurturing energy", "Emotional healing", "Protective instincts"),

        homeStyle = "Cozy, comfortable, family photos, nostalgic items, nurturing atmosphere",
        familyRole = "The nurturer, caregiver, emotional center, family protector",
        domesticNeeds = listOf("Comfort", "Safety", "Family space", "Emotional sanctuary"),

        socialStyle = "Protective of inner circle, nurturing to close friends, family-focused",
        communicationStrengths = listOf("Emotional expression", "Empathy", "Nurturing words", "Intuitive understanding"),
        networkingApproach = "Through family connections, nurturing relationships, emotional bonds",
        friendshipStyle = "Friends become family, deeply loyal, protective, nurturing"
    )

    private fun cancer2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 2,

        strengths = listOf("Financial security focus", "Emotional value", "Nurturing income", "Family wealth"),
        challenges = listOf("Emotional spending", "Financial moodiness", "Over-saving from fear", "Family financial drama"),
        motivations = listOf("Financial security", "Family provision", "Emotional stability through money"),
        talents = listOf("Nurturing businesses", "Family financial management", "Emotional value creation"),
        coreTraits = listOf("Security-focused", "Family provider", "Emotionally attached to money", "Protective of resources"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through financial security and family provision",

        careerFields = listOf(
            "Family business", "Real estate", "Food industry", "Home economics",
            "Financial planning for families", "Childcare", "Elder care", "Hospitality"
        ),
        businessIdeas = listOf(
            "Family restaurant",
            "Home-based food business",
            "Real estate for families",
            "Childcare center",
            "Elder care services",
            "Family financial coaching",
            "Comfort product sales",
            "Nostalgic goods store"
        ),
        workStyle = "Earns to provide for family, emotionally invested in income security",
        idealWorkEnvironment = "Family-friendly income, security-focused, nurturing financial culture",
        leadershipStyle = "Provides financially, protects team's economic security",

        loveStyle = "Shows love through financial provision and security creation",
        romanticNeeds = listOf("Financial stability", "Family planning", "Security together", "Shared values about money"),
        idealPartnerTraits = listOf("Financially responsible", "Family-oriented", "Security-minded", "Stable provider"),
        relationshipChallenges = listOf("Financial worry together", "Emotional spending conflicts", "Money moodiness"),
        dealbreakers = listOf("Financial irresponsibility", "No family planning", "Money instability", "Wasteful spending"),

        moneyApproach = "Saves for family security, emotional attachment to money, protective of resources",
        incomeStreams = listOf(
            "Family business", "Real estate", "Food services", "Caregiving",
            "Home-based income", "Family financial services", "Nurturing professions"
        ),
        spendingTendencies = "Spends on family needs, home comfort, security, emotional purchases",
        wealthBuildingTips = listOf(
            "Build family nest egg",
            "Invest in home/real estate",
            "Create family business",
            "Security-first investing"
        ),

        learningStyle = "Learns about money through family, emotional financial education",
        educationApproach = "Family financial wisdom, emotional money courses, security training",
        skillDevelopment = listOf("Family financial planning", "Security investing", "Nurturing income creation"),
        mentalStrengths = listOf("Financial intuition", "Family provision planning", "Security focus"),

        healthFocus = listOf("Neck", "Throat", "Emotional eating", "Stress from money worry"),
        wellnessActivities = listOf(
            "Comfort-based wellness", "Emotional eating awareness", "Financial stress relief",
            "Family wellness activities", "Security-building exercises"
        ),
        stressManagement = "Financial planning, family support, comfort activities, saving money",
        bodyAreas = listOf("Neck", "Throat", "Thyroid", "Jaw"),

        hobbySuggestions = listOf(
            "Family financial planning", "Real estate research", "Cooking for profit",
            "Collecting valuables", "Family business projects", "Security planning"
        ),
        creativeOutlets = listOf("Food business", "Home value creation", "Family wealth building"),
        leisureActivities = listOf("Family financial planning", "Security research", "Home improvement for value"),

        lifeThemes = listOf("Financial security", "Family provision", "Emotional value", "Resource protection"),
        soulPurpose = "To provide financial security and build family wealth",
        karmaLessons = listOf("Money detachment", "Generous spending", "Financial confidence", "Letting go of fear"),
        spiritualGifts = listOf("Financial intuition", "Family provision instinct", "Security creation"),

        homeStyle = "Comfortable and valuable, family investment, security-focused",
        familyRole = "The provider, financial protector, security builder",
        domesticNeeds = listOf("Financial stability", "Home value", "Family security", "Comfort investment"),

        socialStyle = "Values family financial networks, security-minded connections",
        communicationStrengths = listOf("Financial empathy", "Family money talks", "Security communication"),
        networkingApproach = "Family financial circles, security-focused networking",
        friendshipStyle = "Friends who value security, family-minded financial connections"
    )

    private fun cancer3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 3,

        strengths = listOf("Emotional communication", "Nurturing words", "Intuitive understanding", "Protective speech"),
        challenges = listOf("Emotional communication", "Moody expression", "Defensive words", "Sensitive to criticism"),
        motivations = listOf("Emotional connection", "Nurturing through words", "Family communication"),
        talents = listOf("Empathetic listening", "Emotional writing", "Nurturing teaching", "Protective communication"),
        coreTraits = listOf("Emotionally expressive", "Nurturing communicator", "Sensitive listener", "Protective speaker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through emotional and nurturing communication",

        careerFields = listOf(
            "Counseling", "Emotional writing", "Family therapy", "Teaching young children",
            "Empathetic journalism", "Nurturing communication", "Family mediation", "Emotional education"
        ),
        businessIdeas = listOf(
            "Emotional wellness blog",
            "Family communication coaching",
            "Empathetic writing services",
            "Children's education",
            "Nurturing podcast",
            "Family newsletter",
            "Emotional content creation",
            "Counseling practice"
        ),
        workStyle = "Communicates with empathy, nurturing team communication, emotionally supportive",
        idealWorkEnvironment = "Emotionally safe communication, family-like team, nurturing culture",
        leadershipStyle = "Communicates protectively, creates emotional safety, nurturing guidance",

        loveStyle = "Communicates love emotionally, needs heartfelt conversations, nurturing words",
        romanticNeeds = listOf("Emotional communication", "Heartfelt talks", "Nurturing words", "Empathetic listening"),
        idealPartnerTraits = listOf("Emotionally articulate", "Empathetic listener", "Nurturing communicator", "Sensitive"),
        relationshipChallenges = listOf("Moody communication", "Defensive reactions", "Over-sensitivity", "Emotional words"),
        dealbreakers = listOf("Harsh communication", "Emotional invalidation", "Cold words", "Lack of empathy"),

        moneyApproach = "Earns through emotional communication, nurturing writing, empathetic teaching",
        incomeStreams = listOf(
            "Counseling", "Emotional writing", "Teaching", "Family services",
            "Empathetic communication", "Nurturing content", "Therapy"
        ),
        spendingTendencies = "Spends on books, communication tools, family connection, emotional learning",
        wealthBuildingTips = listOf(
            "Monetize emotional intelligence",
            "Build nurturing communication brand",
            "Create empathetic content",
            "Family communication services"
        ),

        learningStyle = "Emotional, intuitive, learns through feeling and empathy",
        educationApproach = "Nurturing learning environment, emotional subjects, empathetic teaching",
        skillDevelopment = listOf("Emotional communication", "Empathetic listening", "Nurturing writing", "Family mediation"),
        mentalStrengths = listOf("Emotional intelligence", "Intuitive understanding", "Empathetic thinking", "Memory"),

        healthFocus = listOf("Nervous system", "Shoulders", "Arms", "Hands", "Emotional stress"),
        wellnessActivities = listOf(
            "Gentle communication exercises", "Emotional expression", "Journaling",
            "Swimming", "Water activities", "Nurturing self-talk"
        ),
        stressManagement = "Emotional journaling, talking with family, empathetic conversations, water activities",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Emotional journaling", "Family correspondence", "Empathetic reading",
            "Nurturing writing", "Family communication", "Emotional podcasts"
        ),
        creativeOutlets = listOf("Emotional writing", "Family storytelling", "Nurturing content", "Empathetic blogging"),
        leisureActivities = listOf("Family conversations", "Emotional reading", "Heartfelt communication", "Empathetic learning"),

        lifeThemes = listOf("Emotional communication", "Nurturing words", "Empathetic connection", "Family communication"),
        soulPurpose = "To communicate with empathy and nurture through words",
        karmaLessons = listOf("Emotional boundaries in communication", "Objectivity", "Detachment", "Thick skin"),
        spiritualGifts = listOf("Empathetic communication", "Emotional healing through words", "Nurturing expression"),

        homeStyle = "Communication-friendly, family conversation space, emotionally safe",
        familyRole = "The family communicator, emotional mediator, heartfelt connector",
        domesticNeeds = listOf("Safe communication space", "Family connection areas", "Emotional expression freedom"),

        socialStyle = "Nurturing communicator, empathetic listener, protective of emotional safety",
        communicationStrengths = listOf("Empathy", "Emotional articulation", "Nurturing words", "Intuitive listening"),
        networkingApproach = "Emotional connections, family circles, empathetic communication",
        friendshipStyle = "Heartfelt communication, nurturing words, empathetic listening"
    )

    private fun cancer4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 4,

        strengths = listOf("Deep family roots", "Emotional foundation", "Nurturing home", "Protective family energy", "Strong ancestry connection"),
        challenges = listOf("Family enmeshment", "Home-bound", "Ancestral patterns", "Over-attachment to past"),
        motivations = listOf("Family security", "Ancestral honor", "Home creation", "Emotional roots"),
        talents = listOf("Homemaking", "Family nurturing", "Ancestral wisdom", "Emotional foundation building"),
        coreTraits = listOf("Family-centered", "Home-loving", "Ancestrally connected", "Emotionally rooted", "Deeply nurturing"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through family, home, and emotional roots (Cancer in natural house)",

        careerFields = listOf(
            "Real estate", "Family business", "Home design", "Genealogy", "Family therapy",
            "Historic preservation", "Home care", "Family services", "Ancestral research"
        ),
        businessIdeas = listOf(
            "Family real estate business",
            "Home staging company",
            "Genealogy services",
            "Family therapy practice",
            "Home-based family business",
            "Ancestral healing work",
            "Family history preservation",
            "Home care services"
        ),
        workStyle = "Works from home, family business, roots in work, emotionally invested",
        idealWorkEnvironment = "Home-based, family business, emotionally safe, nurturing culture",
        leadershipStyle = "Leads like family elder, creates family atmosphere, protective leadership",

        loveStyle = "Family creation paramount, seeks deep roots, home-building partnership",
        romanticNeeds = listOf("Family potential", "Home creation", "Deep roots", "Emotional foundation"),
        idealPartnerTraits = listOf("Family-oriented", "Home-loving", "Emotionally deep", "Nurturing", "Ancestry-respectful"),
        relationshipChallenges = listOf("Family enmeshment", "Home-bound together", "Ancestral baggage", "Over-attachment"),
        dealbreakers = listOf("Anti-family", "Homeless spirit", "Emotionally shallow", "Disrespectful of family"),

        moneyApproach = "Invests in home, family real estate, generational wealth, ancestral property",
        incomeStreams = listOf(
            "Family business", "Real estate", "Home-based income", "Family services",
            "Genealogy", "Home care", "Family therapy"
        ),
        spendingTendencies = "Spends on home, family, ancestral connection, emotional security, nostalgia",
        wealthBuildingTips = listOf(
            "Invest in family real estate",
            "Build generational wealth",
            "Create family business legacy",
            "Home value appreciation"
        ),

        learningStyle = "Learns from family, ancestral wisdom, emotional foundation, home education",
        educationApproach = "Family learning, home education, emotional roots, ancestral studies",
        skillDevelopment = listOf("Homemaking", "Family management", "Ancestral connection", "Emotional foundation"),
        mentalStrengths = listOf("Family wisdom", "Emotional intelligence", "Ancestral memory", "Intuitive knowing"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health", "Family health patterns", "Ancestral health"),
        wellnessActivities = listOf(
            "Home workouts", "Family activities", "Swimming", "Water therapy",
            "Emotional healing", "Ancestral healing practices"
        ),
        stressManagement = "Home retreat, family support, ancestral connection, emotional processing, water",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Genealogy", "Home improvement", "Family history", "Cooking family recipes",
            "Home decorating", "Family photography", "Ancestral research"
        ),
        creativeOutlets = listOf("Home crafts", "Family scrapbooks", "Ancestral art", "Emotional home expression"),
        leisureActivities = listOf("Family time", "Home relaxation", "Ancestral exploration", "Family gatherings"),

        lifeThemes = listOf("Family", "Home", "Emotional roots", "Ancestry", "Deep nurturing"),
        soulPurpose = "To create deep family roots and nurture emotional foundation for generations",
        karmaLessons = listOf("Leaving home", "Independence from family", "New roots", "Letting go of past"),
        spiritualGifts = listOf("Ancestral wisdom", "Family healing", "Emotional foundation", "Home creation"),

        homeStyle = "Deeply nurturing, family photos everywhere, ancestral items, emotional sanctuary",
        familyRole = "The family anchor, emotional center, ancestral keeper, nurturing heart",
        domesticNeeds = listOf("Deep security", "Family gathering space", "Ancestral connection", "Emotional safety"),

        socialStyle = "Family-focused, home entertaining, roots in relationships",
        communicationStrengths = listOf("Family storytelling", "Emotional depth", "Ancestral wisdom", "Nurturing guidance"),
        networkingApproach = "Through family, home connections, emotional depth, ancestral circles",
        friendshipStyle = "Friends are family, deep emotional bonds, home-based friendships"
    )

    private fun cancer5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 5,

        strengths = listOf("Nurturing creativity", "Protective of children", "Emotional expression", "Family joy"),
        challenges = listOf("Over-protective parenting", "Emotional creative blocks", "Moody romance", "Clingy in love"),
        motivations = listOf("Creating family", "Nurturing children", "Emotional creativity", "Protective love"),
        talents = listOf("Parenting", "Nurturing creativity", "Emotional arts", "Protective playfulness"),
        coreTraits = listOf("Nurturing creative", "Protective parent", "Emotionally expressive", "Family-focused fun"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through nurturing creativity and protective parenting",

        careerFields = listOf(
            "Early childhood education", "Children's arts", "Family entertainment", "Parenting coaching",
            "Children's counseling", "Nurturing creative work", "Family recreation", "Emotional arts"
        ),
        businessIdeas = listOf(
            "Children's care center",
            "Family entertainment business",
            "Parenting coaching",
            "Children's arts programs",
            "Emotional creative services",
            "Family activity center",
            "Nurturing creative business",
            "Children's emotional education"
        ),
        workStyle = "Nurturing creative environment, protective of creative team, emotionally invested",
        idealWorkEnvironment = "Family-friendly, creative safety, nurturing culture, children-focused",
        leadershipStyle = "Nurtures creativity, protects creative expression, parental leadership",

        loveStyle = "Nurturing, protective, seeks family creation, emotionally devoted",
        romanticNeeds = listOf("Family potential", "Emotional devotion", "Nurturing exchange", "Children together"),
        idealPartnerTraits = listOf("Family-oriented", "Good parent potential", "Nurturing", "Emotionally expressive", "Protective"),
        relationshipChallenges = listOf("Clingy romance", "Over-protective", "Moody love", "Family obsession"),
        dealbreakers = listOf("Anti-children", "Emotionally cold", "Non-nurturing", "Commitment-phobic"),

        moneyApproach = "Earns through children, creative nurturing, family entertainment, emotional arts",
        incomeStreams = listOf(
            "Childcare", "Children's education", "Family entertainment", "Parenting services",
            "Emotional creative work", "Family activities", "Nurturing arts"
        ),
        spendingTendencies = "Spends on children, family fun, creative supplies, emotional experiences",
        wealthBuildingTips = listOf(
            "Build children-focused business",
            "Create nurturing services",
            "Family entertainment ventures",
            "Emotional creative income"
        ),

        learningStyle = "Learns about parenting, creativity, emotional expression, family joy",
        educationApproach = "Nurturing creative education, parenting courses, emotional arts",
        skillDevelopment = listOf("Parenting skills", "Nurturing creativity", "Emotional arts", "Protective instincts"),
        mentalStrengths = listOf("Parenting intuition", "Creative empathy", "Emotional expression", "Family wisdom"),

        healthFocus = listOf("Heart", "Back", "Spine", "Emotional well-being", "Parenting stress"),
        wellnessActivities = listOf(
            "Family activities", "Swimming with children", "Creative expression",
            "Nurturing self-care", "Emotional release", "Water play"
        ),
        stressManagement = "Time with children, creative nurturing, family fun, emotional expression, water",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Parenting", "Children's activities", "Creative family projects",
            "Emotional arts", "Family fun", "Nurturing hobbies"
        ),
        creativeOutlets = listOf("Emotional arts", "Children's crafts", "Family creativity", "Nurturing expression"),
        leisureActivities = listOf("Family time", "Children's play", "Creative nurturing", "Emotional fun"),

        lifeThemes = listOf("Nurturing creativity", "Protective parenting", "Family joy", "Emotional expression"),
        soulPurpose = "To nurture children and create through emotional expression",
        karmaLessons = listOf("Letting children go", "Creative independence", "Emotional boundaries in love", "Non-attachment"),
        spiritualGifts = listOf("Nurturing creativity", "Parenting instinct", "Emotional expression", "Protective love"),

        homeStyle = "Child-friendly, creative spaces, family fun areas, nurturing atmosphere",
        familyRole = "The nurturing parent, creative spirit, family fun creator",
        domesticNeeds = listOf("Child-safe space", "Creative areas", "Family fun zones", "Emotional expression freedom"),

        socialStyle = "Family-focused social life, children-centered activities, nurturing fun",
        communicationStrengths = listOf("Emotional expression", "Nurturing creativity", "Parenting wisdom", "Family joy"),
        networkingApproach = "Through children, family activities, creative nurturing, parenting circles",
        friendshipStyle = "Parent friends, family-focused fun, nurturing creative connections"
    )

    private fun cancer6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 6,

        strengths = listOf("Nurturing work ethic", "Caring service", "Protective of health", "Emotional wellness"),
        challenges = listOf("Work-family conflict", "Emotional work stress", "Over-caring burnout", "Moody at work"),
        motivations = listOf("Nurturing service", "Family-friendly work", "Emotional wellness", "Caring for others"),
        talents = listOf("Caregiving", "Nurturing service", "Emotional support work", "Protective health care"),
        coreTraits = listOf("Nurturing worker", "Caring service provider", "Emotionally invested", "Protective of wellness"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through nurturing work and caring service",

        careerFields = listOf(
            "Nursing", "Caregiving", "Social work", "Counseling", "Nutrition",
            "Family medicine", "Home health", "Emotional wellness", "Protective services"
        ),
        businessIdeas = listOf(
            "Caregiving agency",
            "Emotional wellness coaching",
            "Home health services",
            "Nurturing meal prep",
            "Family counseling practice",
            "Comfort care services",
            "Emotional support business",
            "Protective wellness center"
        ),
        workStyle = "Nurturing to coworkers, protective of team, emotionally supportive, family-focused",
        idealWorkEnvironment = "Family-friendly, emotionally safe, caring culture, nurturing atmosphere",
        leadershipStyle = "Nurtures team, protects wellness, creates emotional safety, caring management",

        loveStyle = "Attracts through caregiving, seeks partner who values service, nurturing relationship",
        romanticNeeds = listOf("Emotional support", "Caring exchange", "Health consciousness together", "Nurturing partnership"),
        idealPartnerTraits = listOf("Caring", "Health-conscious", "Emotionally supportive", "Service-oriented", "Nurturing"),
        relationshipChallenges = listOf("Over-caregiving", "Work-life balance", "Emotional work stress", "Caretaker burnout"),
        dealbreakers = listOf("Uncaring", "Unhealthy lifestyle", "Emotional unavailability", "Non-nurturing"),

        moneyApproach = "Earns through caregiving, nurturing service, emotional support work, family care",
        incomeStreams = listOf(
            "Nursing", "Caregiving", "Counseling", "Social work", "Nutrition services",
            "Home health", "Emotional wellness", "Family care"
        ),
        spendingTendencies = "Spends on health, wellness, family care, emotional comfort, nurturing supplies",
        wealthBuildingTips = listOf(
            "Build caregiving business",
            "Create nurturing service income",
            "Emotional wellness ventures",
            "Family care services"
        ),

        learningStyle = "Learns about caregiving, health, emotional wellness, nurturing service",
        educationApproach = "Nursing education, counseling training, emotional wellness courses, care certification",
        skillDevelopment = listOf("Caregiving skills", "Emotional support", "Nurturing service", "Health knowledge"),
        mentalStrengths = listOf("Caring intelligence", "Emotional wellness wisdom", "Protective instincts", "Service intuition"),

        healthFocus = listOf("Digestive system", "Stomach", "Emotional eating", "Stress from caregiving", "Self-care"),
        wellnessActivities = listOf(
            "Nurturing self-care", "Swimming", "Water therapy", "Emotional wellness",
            "Gentle exercise", "Family wellness activities"
        ),
        stressManagement = "Self-care routines, family support, water activities, emotional processing, nurturing self",
        bodyAreas = listOf("Intestines", "Digestive system", "Stomach"),

        hobbySuggestions = listOf(
            "Caregiving hobbies", "Emotional wellness", "Nurturing service",
            "Family health projects", "Comfort cooking", "Self-care practices"
        ),
        creativeOutlets = listOf("Nurturing service", "Emotional wellness content", "Caring creativity", "Health education"),
        leisureActivities = listOf("Self-care time", "Family wellness", "Emotional rest", "Nurturing activities"),

        lifeThemes = listOf("Nurturing service", "Caring work", "Emotional wellness", "Protective caregiving"),
        soulPurpose = "To serve through nurturing care and protect emotional wellness",
        karmaLessons = listOf("Self-care first", "Boundaries in caregiving", "Work-life balance", "Detachment"),
        spiritualGifts = listOf("Healing nurture", "Caring service", "Emotional wellness wisdom", "Protective care"),

        homeStyle = "Wellness-focused, comfortable, family health-oriented, nurturing atmosphere",
        familyRole = "The caregiver, health protector, emotional wellness keeper",
        domesticNeeds = listOf("Self-care space", "Family wellness areas", "Emotional comfort", "Nurturing environment"),

        socialStyle = "Caregiving connections, service-oriented relationships, emotional wellness circles",
        communicationStrengths = listOf("Caring communication", "Emotional support", "Nurturing guidance", "Health empathy"),
        networkingApproach = "Through caregiving, service circles, wellness communities, nurturing networks",
        friendshipStyle = "Caregiving friendships, emotional support bonds, nurturing connections"
    )

    private fun cancer7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 7,

        strengths = listOf("Nurturing partnerships", "Emotional commitment", "Protective relating", "Family-building relationships"),
        challenges = listOf("Clingy partnerships", "Emotional dependency", "Over-protective of partner", "Moody relating"),
        motivations = listOf("Family creation", "Emotional bonding", "Nurturing partnership", "Security in relationships"),
        talents = listOf("Emotional intimacy", "Nurturing partner", "Family building", "Protective relating"),
        coreTraits = listOf("Deeply committed", "Nurturing partner", "Emotionally devoted", "Family-focused in relationships"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through nurturing partnerships and emotional commitment",

        careerFields = listOf(
            "Marriage counseling", "Family therapy", "Relationship coaching", "Wedding planning",
            "Partnership mediation", "Family law", "Emotional relationship work", "Couples therapy"
        ),
        businessIdeas = listOf(
            "Marriage counseling practice",
            "Family therapy business",
            "Wedding planning service",
            "Relationship coaching",
            "Couples retreat center",
            "Partnership mediation",
            "Family-building services",
            "Emotional relationship content"
        ),
        workStyle = "Partnership-oriented, emotionally collaborative, nurturing to business partners",
        idealWorkEnvironment = "Partnership-based, emotionally safe, family-friendly, nurturing collaboration",
        leadershipStyle = "Leads partnerships with empathy, creates emotional safety, nurturing collaboration",

        loveStyle = "Deeply nurturing, emotionally committed, seeks family creation, devoted partner",
        romanticNeeds = listOf("Emotional security", "Family potential", "Deep commitment", "Nurturing exchange"),
        idealPartnerTraits = listOf("Family-oriented", "Emotionally available", "Committed", "Nurturing", "Protective"),
        relationshipChallenges = listOf("Clinginess", "Emotional dependency", "Over-protection", "Moodiness in partnership"),
        dealbreakers = listOf("Commitment-phobic", "Emotionally unavailable", "Anti-family", "Cold-hearted"),

        moneyApproach = "Earns through partnerships, relationship services, family counseling, emotional work",
        incomeStreams = listOf(
            "Marriage counseling", "Family therapy", "Relationship coaching", "Partnership ventures",
            "Wedding services", "Couples work", "Family mediation"
        ),
        spendingTendencies = "Spends on partner, family creation, relationship building, emotional partnership",
        wealthBuildingTips = listOf(
            "Build relationship business",
            "Create partnership ventures",
            "Family counseling income",
            "Emotional relationship services"
        ),

        learningStyle = "Learns through partnerships, emotional relationships, family building, commitment",
        educationApproach = "Relationship education, marriage courses, family therapy training, partnership studies",
        skillDevelopment = listOf("Emotional intimacy", "Partnership skills", "Family building", "Commitment depth"),
        mentalStrengths = listOf("Relationship wisdom", "Emotional bonding", "Partnership intuition", "Family vision"),

        healthFocus = listOf("Kidneys", "Lower back", "Partnership stress", "Emotional relationship health"),
        wellnessActivities = listOf(
            "Partner workouts", "Couples swimming", "Emotional wellness together",
            "Family activities", "Nurturing couple time", "Water activities with partner"
        ),
        stressManagement = "Partner support, family time, emotional processing with partner, couple activities",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner activities", "Family building", "Relationship nurturing",
            "Couples hobbies", "Emotional bonding", "Home creation together"
        ),
        creativeOutlets = listOf("Relationship arts", "Family creation", "Emotional partnership expression", "Couple creativity"),
        leisureActivities = listOf("Partner time", "Family activities", "Emotional dates", "Nurturing couple experiences"),

        lifeThemes = listOf("Nurturing partnerships", "Family creation", "Emotional commitment", "Protective relating"),
        soulPurpose = "To create nurturing partnerships and build emotional family bonds",
        karmaLessons = listOf("Independence in partnership", "Emotional boundaries", "Non-clinginess", "Partner freedom"),
        spiritualGifts = listOf("Relationship nurturing", "Family building", "Emotional bonding", "Partnership devotion"),

        homeStyle = "Partnership-focused, family creation ready, emotionally nurturing, couple sanctuary",
        familyRole = "The relationship nurturer, family creator, partnership center",
        domesticNeeds = listOf("Couple space", "Family creation areas", "Emotional intimacy zones", "Partnership comfort"),

        socialStyle = "Couple-oriented social life, family-focused relating, partnership connections",
        communicationStrengths = listOf("Emotional partnership talk", "Nurturing relating", "Family communication", "Commitment expression"),
        networkingApproach = "Through partnerships, family circles, relationship networks, couple connections",
        friendshipStyle = "Couple friendships, family-based connections, nurturing partnership bonds"
    )

    private fun cancer8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 8,

        strengths = listOf("Emotional depth", "Protective of shared resources", "Nurturing transformation", "Family legacy"),
        challenges = listOf("Emotional intensity", "Family financial drama", "Inheritance issues", "Fear of loss"),
        motivations = listOf("Family legacy", "Emotional transformation", "Protective of shared resources", "Ancestral wealth"),
        talents = listOf("Family financial wisdom", "Emotional depth work", "Legacy protection", "Transformative nurturing"),
        coreTraits = listOf("Emotionally deep", "Legacy-focused", "Protective of resources", "Transformatively nurturing"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through emotional depth and family legacy",

        careerFields = listOf(
            "Family estate planning", "Inheritance law", "Psychology", "Family therapy",
            "Grief counseling", "Family legacy work", "Emotional transformation coaching", "Ancestral healing"
        ),
        businessIdeas = listOf(
            "Estate planning for families",
            "Family legacy preservation",
            "Grief counseling practice",
            "Emotional transformation coaching",
            "Ancestral healing work",
            "Family therapy practice",
            "Legacy protection services",
            "Family psychology business"
        ),
        workStyle = "Emotionally deep work, protective of shared resources, transformative nurturing",
        idealWorkEnvironment = "Emotionally intense work, legacy-focused, family resource management, transformative",
        leadershipStyle = "Leads through emotional depth, protects shared resources, transformative nurturing",

        loveStyle = "Deeply emotional, intensely devoted, protective of intimacy, transformative partnership",
        romanticNeeds = listOf("Emotional depth", "Intimate bonding", "Resource sharing", "Transformative love"),
        idealPartnerTraits = listOf("Emotionally deep", "Financially trustworthy", "Family-oriented", "Transformation-ready"),
        relationshipChallenges = listOf("Emotional intensity", "Resource control", "Inheritance drama", "Fear of loss"),
        dealbreakers = listOf("Emotional superficiality", "Financial betrayal", "Family disrespect", "Transformation avoidance"),

        moneyApproach = "Family inheritance, shared resources, emotional investment, legacy building",
        incomeStreams = listOf(
            "Family estate", "Inheritance", "Shared resources", "Psychology work",
            "Family therapy", "Legacy services", "Emotional transformation"
        ),
        spendingTendencies = "Invests in family legacy, emotional transformation, shared family resources",
        wealthBuildingTips = listOf(
            "Build family legacy",
            "Protect inheritance",
            "Emotional transformation business",
            "Family estate planning"
        ),

        learningStyle = "Learns about family psychology, emotional depth, legacy, transformation",
        educationApproach = "Psychology education, family therapy training, legacy studies, emotional depth work",
        skillDevelopment = listOf("Emotional depth", "Family psychology", "Legacy protection", "Transformation skills"),
        mentalStrengths = listOf("Emotional depth intelligence", "Family wisdom", "Legacy vision", "Transformative thinking"),

        healthFocus = listOf("Reproductive organs", "Emotional intensity health", "Ancestral health patterns", "Transformation stress"),
        wellnessActivities = listOf(
            "Deep emotional work", "Water therapy", "Transformative practices",
            "Ancestral healing", "Family health awareness", "Emotional release"
        ),
        stressManagement = "Emotional depth work, family support, transformation practices, water therapy",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Genealogy", "Family psychology", "Emotional transformation",
            "Legacy research", "Ancestral healing", "Deep emotional work"
        ),
        creativeOutlets = listOf("Emotional depth art", "Family legacy projects", "Transformation expression", "Ancestral creativity"),
        leisureActivities = listOf("Deep family connection", "Emotional exploration", "Legacy research", "Transformation practices"),

        lifeThemes = listOf("Emotional depth", "Family legacy", "Transformation", "Shared resources", "Ancestral healing"),
        soulPurpose = "To transform through emotional depth and protect family legacy",
        karmaLessons = listOf("Letting go", "Emotional detachment", "Trust", "Transformation acceptance"),
        spiritualGifts = listOf("Emotional depth wisdom", "Family healing", "Legacy protection", "Transformative nurturing"),

        homeStyle = "Emotionally deep sanctuary, family legacy items, transformative space, protective",
        familyRole = "The emotional depth keeper, legacy protector, family transformer",
        domesticNeeds = listOf("Emotional privacy", "Legacy protection", "Transformation space", "Family security"),

        socialStyle = "Deep emotional connections, family legacy circles, transformative relationships",
        communicationStrengths = listOf("Emotional depth", "Family wisdom", "Legacy communication", "Transformative guidance"),
        networkingApproach = "Through family, deep emotional bonds, legacy circles, transformation communities",
        friendshipStyle = "Few deep emotional bonds, family-like intimacy, transformative friendships"
    )

    private fun cancer9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 9,

        strengths = listOf("Emotional wisdom", "Nurturing teaching", "Family philosophy", "Protective beliefs"),
        challenges = listOf("Emotional dogma", "Family belief conflicts", "Homesick when traveling", "Protective of beliefs"),
        motivations = listOf("Family wisdom", "Emotional truth", "Nurturing education", "Ancestral philosophy"),
        talents = listOf("Nurturing teaching", "Emotional wisdom sharing", "Family education", "Protective guidance"),
        coreTraits = listOf("Emotionally wise", "Nurturing teacher", "Family philosopher", "Protective believer"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through emotional wisdom and nurturing teaching",

        careerFields = listOf(
            "Early childhood education", "Family counseling", "Emotional education", "Nurturing teaching",
            "Family therapy education", "Emotional philosophy", "Home education", "Family values coaching"
        ),
        businessIdeas = listOf(
            "Emotional education platform",
            "Family wisdom courses",
            "Nurturing teaching business",
            "Home education services",
            "Family philosophy coaching",
            "Emotional wisdom content",
            "Ancestral wisdom sharing",
            "Family values education"
        ),
        workStyle = "Nurturing teaching style, emotionally wise, family-focused education, protective guidance",
        idealWorkEnvironment = "Teaching families, emotionally safe education, nurturing learning, family-friendly",
        leadershipStyle = "Teaches with empathy, shares emotional wisdom, nurtures learning, protective guidance",

        loveStyle = "Seeks partner who shares family values, emotional wisdom, nurturing philosophy",
        romanticNeeds = listOf("Shared family values", "Emotional wisdom", "Nurturing beliefs", "Home-loving"),
        idealPartnerTraits = listOf("Family-valued", "Emotionally wise", "Home-loving", "Nurturing", "Philosophically aligned"),
        relationshipChallenges = listOf("Belief conflicts", "Family value differences", "Homesickness", "Emotional dogma"),
        dealbreakers = listOf("Anti-family values", "Emotionally unwise", "Wanderlust incompatibility", "Belief disrespect"),

        moneyApproach = "Earns through nurturing education, family teaching, emotional wisdom sharing",
        incomeStreams = listOf(
            "Teaching", "Family education", "Emotional coaching", "Nurturing courses",
            "Family counseling", "Wisdom sharing", "Home education"
        ),
        spendingTendencies = "Spends on family education, emotional learning, home-based courses, nurturing wisdom",
        wealthBuildingTips = listOf(
            "Build nurturing education business",
            "Create family wisdom courses",
            "Emotional teaching income",
            "Home education services"
        ),

        learningStyle = "Emotional, intuitive, learns from family wisdom, nurturing education",
        educationApproach = "Family-focused learning, emotional education, home-based courses, nurturing teaching",
        skillDevelopment = listOf("Nurturing teaching", "Emotional wisdom", "Family education", "Protective guidance"),
        mentalStrengths = listOf("Emotional intelligence", "Family wisdom", "Intuitive teaching", "Nurturing philosophy"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Emotional expansion health"),
        wellnessActivities = listOf(
            "Gentle travel fitness", "Family activities", "Swimming", "Water-based wellness",
            "Nurturing movement", "Emotional wellness practices"
        ),
        stressManagement = "Family wisdom, emotional learning, home retreat, nurturing education, water activities",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Family education", "Emotional learning", "Nurturing teaching",
            "Home-based courses", "Family wisdom", "Ancestral philosophy"
        ),
        creativeOutlets = listOf("Emotional teaching content", "Family wisdom sharing", "Nurturing education", "Home learning"),
        leisureActivities = listOf("Family learning", "Emotional education", "Home-based courses", "Nurturing wisdom"),

        lifeThemes = listOf("Emotional wisdom", "Family education", "Nurturing teaching", "Ancestral philosophy"),
        soulPurpose = "To teach emotional wisdom and nurture through family education",
        karmaLessons = listOf("Open-mindedness", "Travel beyond comfort", "Belief flexibility", "Expansion beyond family"),
        spiritualGifts = listOf("Emotional wisdom", "Nurturing teaching", "Family philosophy", "Protective guidance"),

        homeStyle = "Educational, family wisdom atmosphere, nurturing learning space, emotionally wise",
        familyRole = "The family teacher, wisdom keeper, emotional educator",
        domesticNeeds = listOf("Learning space", "Family education areas", "Emotional wisdom atmosphere", "Nurturing environment"),

        socialStyle = "Family-focused circles, educational connections, nurturing teaching relationships",
        communicationStrengths = listOf("Emotional wisdom sharing", "Nurturing teaching", "Family philosophy", "Protective guidance"),
        networkingApproach = "Through family education, teaching circles, emotional wisdom communities",
        friendshipStyle = "Teacher-student bonds, family wisdom connections, nurturing educational friendships"
    )

    private fun cancer10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 10,

        strengths = listOf("Nurturing leadership", "Public caring", "Family business success", "Protective professional"),
        challenges = listOf("Work-family balance", "Emotional professional life", "Public vulnerability", "Career moodiness"),
        motivations = listOf("Family legacy career", "Nurturing public image", "Protective leadership", "Emotional success"),
        talents = listOf("Nurturing management", "Family business", "Public caregiving", "Protective leadership"),
        coreTraits = listOf("Publicly nurturing", "Family-focused professional", "Emotionally invested leader", "Protective boss"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through nurturing career and family business legacy",

        careerFields = listOf(
            "Family business executive", "Healthcare administration", "Social work director", "Food industry CEO",
            "Real estate executive", "Family services director", "Hospitality management", "Childcare administration"
        ),
        businessIdeas = listOf(
            "Family business empire",
            "Healthcare company",
            "Restaurant chain",
            "Real estate firm",
            "Childcare franchise",
            "Hospitality business",
            "Social services organization",
            "Family legacy company"
        ),
        workStyle = "Nurturing boss, family-like workplace, emotionally invested, protective of employees",
        idealWorkEnvironment = "Family business, public caring role, nurturing leadership, emotionally supportive",
        leadershipStyle = "Nurturing, protective, creates family atmosphere, emotional leadership",

        loveStyle = "Career and family integrated, seeks partner who supports family business, nurturing partnership",
        romanticNeeds = listOf("Career understanding", "Family support", "Emotional stability", "Legacy building together"),
        idealPartnerTraits = listOf("Family-business oriented", "Emotionally supportive", "Career understanding", "Nurturing"),
        relationshipChallenges = listOf("Work-family conflict", "Career emotional stress", "Public-private balance", "Business moodiness"),
        dealbreakers = listOf("Career sabotage", "Anti-family business", "Emotional coldness", "Unsupportive of legacy"),

        moneyApproach = "Builds family business, earns through nurturing leadership, public caring income",
        incomeStreams = listOf(
            "Family business", "Executive compensation", "Real estate", "Healthcare",
            "Food industry", "Hospitality", "Social services", "Childcare"
        ),
        spendingTendencies = "Invests in family business, professional image, legacy building, family security",
        wealthBuildingTips = listOf(
            "Build family business legacy",
            "Nurturing industry leadership",
            "Real estate investment",
            "Family-focused ventures"
        ),

        learningStyle = "Learns about leadership, family business, public nurturing, professional caring",
        educationApproach = "Business education, family enterprise training, leadership development, caring management",
        skillDevelopment = listOf("Nurturing leadership", "Family business", "Public relations", "Emotional management"),
        mentalStrengths = listOf("Business intuition", "Family wisdom", "Nurturing strategy", "Protective planning"),

        healthFocus = listOf("Knees", "Bones", "Skin", "Career stress", "Work-family burnout"),
        wellnessActivities = listOf(
            "Executive self-care", "Family wellness", "Swimming", "Water therapy",
            "Stress management", "Nurturing self-time"
        ),
        stressManagement = "Family support, work-life balance, water activities, emotional processing, self-care",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Stomach"),

        hobbySuggestions = listOf(
            "Family business projects", "Nurturing leadership", "Public service",
            "Legacy building", "Professional caring", "Family enterprise"
        ),
        creativeOutlets = listOf("Family business innovation", "Nurturing leadership", "Public caring", "Legacy creation"),
        leisureActivities = listOf("Family business time", "Professional networking", "Legacy planning", "Family activities"),

        lifeThemes = listOf("Nurturing career", "Family business", "Public caring", "Protective leadership", "Legacy building"),
        soulPurpose = "To lead with nurturing care and build family business legacy",
        karmaLessons = listOf("Work-life balance", "Emotional professional boundaries", "Public vulnerability", "Letting go of control"),
        spiritualGifts = listOf("Nurturing leadership", "Family business wisdom", "Public caring", "Protective management"),

        homeStyle = "Professional yet nurturing, family business center, legacy-focused, emotionally comfortable",
        familyRole = "The family business leader, professional provider, legacy builder",
        domesticNeeds = listOf("Home office", "Family business space", "Professional comfort", "Legacy atmosphere"),

        socialStyle = "Professional family networks, public caring presence, nurturing industry connections",
        communicationStrengths = listOf("Nurturing leadership", "Public empathy", "Family business wisdom", "Protective guidance"),
        networkingApproach = "Family business circles, caring industry, professional nurturing, legacy networks",
        friendshipStyle = "Professional family-like bonds, caring industry connections, nurturing leadership circles"
    )

    private fun cancer11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 11,

        strengths = listOf("Nurturing friendships", "Emotional community", "Protective of groups", "Family-like social circles"),
        challenges = listOf("Clingy friendships", "Emotional group drama", "Over-protective of friends", "Social moodiness"),
        motivations = listOf("Community family", "Emotional friendships", "Nurturing social causes", "Group security"),
        talents = listOf("Creating family-like groups", "Nurturing communities", "Emotional social bonding", "Protective networking"),
        coreTraits = listOf("Socially nurturing", "Community family creator", "Emotionally connected", "Protective friend"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through nurturing friendships and emotional community",

        careerFields = listOf(
            "Community social work", "Group counseling", "Social services", "Community organizing",
            "Family support groups", "Emotional community building", "Friend services", "Group therapy"
        ),
        businessIdeas = listOf(
            "Community support center",
            "Group therapy practice",
            "Social services organization",
            "Friend-matching business",
            "Emotional community platform",
            "Family-like networking",
            "Support group facilitation",
            "Community nurturing business"
        ),
        workStyle = "Creates family-like teams, nurtures group dynamics, emotionally invested in community",
        idealWorkEnvironment = "Community-focused, emotionally safe groups, family-like teams, nurturing social culture",
        leadershipStyle = "Nurtures groups, creates community family, protects social circles, emotional facilitation",

        loveStyle = "Friends first, seeks partner who becomes family, emotional friendship romance",
        romanticNeeds = listOf("Friendship foundation", "Social circle integration", "Emotional community", "Family-like friends"),
        idealPartnerTraits = listOf("Friend-like", "Socially nurturing", "Community-minded", "Emotionally available", "Group-friendly"),
        relationshipChallenges = listOf("Friend vs lover boundaries", "Social clinginess", "Group emotional drama", "Community dependency"),
        dealbreakers = listOf("Anti-social", "Emotionally unavailable to friends", "Group disrespect", "Social coldness"),

        moneyApproach = "Earns through community work, group services, social nurturing, emotional networking",
        incomeStreams = listOf(
            "Community services", "Group therapy", "Social work", "Friend services",
            "Emotional community", "Support groups", "Social organizing"
        ),
        spendingTendencies = "Spends on friends, community causes, social gatherings, group activities",
        wealthBuildingTips = listOf(
            "Build community business",
            "Create social services",
            "Group therapy practice",
            "Emotional networking ventures"
        ),

        learningStyle = "Learns in groups, peer emotional learning, community education, friend study",
        educationApproach = "Group learning, community education, emotional peer study, family-like classes",
        skillDevelopment = listOf("Community building", "Group facilitation", "Social nurturing", "Emotional networking"),
        mentalStrengths = listOf("Social emotional intelligence", "Community wisdom", "Group intuition", "Friend empathy"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Social stress", "Emotional group health"),
        wellnessActivities = listOf(
            "Group swimming", "Community fitness", "Friend activities", "Social wellness",
            "Group water activities", "Emotional social exercise"
        ),
        stressManagement = "Friend support, community connection, group activities, emotional social time, water with friends",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Shins"),

        hobbySuggestions = listOf(
            "Group activities", "Community service", "Friend gatherings", "Social nurturing",
            "Emotional communities", "Family-like groups", "Support circles"
        ),
        creativeOutlets = listOf("Community art", "Group projects", "Social nurturing", "Emotional community expression"),
        leisureActivities = listOf("Friend time", "Group gatherings", "Community events", "Social nurturing", "Family-like activities"),

        lifeThemes = listOf("Nurturing friendships", "Emotional community", "Family-like groups", "Social protection"),
        soulPurpose = "To create emotional community and nurture family-like friendships",
        karmaLessons = listOf("Friend boundaries", "Social independence", "Group detachment", "Emotional social balance"),
        spiritualGifts = listOf("Community nurturing", "Friend family creation", "Social emotional healing", "Group protection"),

        homeStyle = "Social gathering space, friend-friendly, community hub, family-like atmosphere",
        familyRole = "The social nurturer, friend family creator, community builder",
        domesticNeeds = listOf("Gathering space", "Friend areas", "Community room", "Social comfort"),

        socialStyle = "Creates family-like friendships, nurtures social circles, emotionally connects groups",
        communicationStrengths = listOf("Social nurturing", "Emotional group communication", "Friend empathy", "Community building"),
        networkingApproach = "Family-like networking, emotional social bonds, community nurturing, friend circles",
        friendshipStyle = "Friends are family, deeply nurturing, emotionally devoted, protective of social circle"
    )

    private fun cancer12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Cancer",
        houseNumber = 12,

        strengths = listOf("Deep emotional healing", "Spiritual nurturing", "Ancestral connection", "Hidden empathy"),
        challenges = listOf("Hidden emotional pain", "Unconscious neediness", "Secret family issues", "Spiritual clinginess"),
        motivations = listOf("Spiritual healing", "Ancestral wisdom", "Hidden nurturing", "Emotional transcendence"),
        talents = listOf("Psychic nurturing", "Ancestral healing", "Spiritual empathy", "Hidden caregiving"),
        coreTraits = listOf("Spiritually nurturing", "Ancestrally connected", "Hidden empath", "Psychically protective"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden emotional healing and spiritual nurturing",

        careerFields = listOf(
            "Spiritual counseling", "Ancestral healing", "Hospital chaplaincy", "Retreat work",
            "Hidden caregiving", "Spiritual family therapy", "Psychic healing", "Emotional sanctuary work"
        ),
        businessIdeas = listOf(
            "Spiritual healing center",
            "Ancestral healing practice",
            "Emotional retreat business",
            "Hidden caregiving services",
            "Spiritual family therapy",
            "Psychic nurturing work",
            "Emotional sanctuary creation",
            "Ancestral wisdom sharing"
        ),
        workStyle = "Behind-scenes nurturing, spiritual caregiving, hidden emotional support, ancestral work",
        idealWorkEnvironment = "Spiritual, private, emotionally safe, healing-focused, ancestral connection",
        leadershipStyle = "Spiritual nurturing, hidden healing, ancestral wisdom, emotional sanctuary creation",

        loveStyle = "Hidden emotional depth, spiritual connection, psychic bonding, ancestral partnership",
        romanticNeeds = listOf("Spiritual depth", "Emotional healing", "Psychic connection", "Ancestral understanding"),
        idealPartnerTraits = listOf("Spiritually aware", "Emotionally healing", "Psychically sensitive", "Ancestrally respectful"),
        relationshipChallenges = listOf("Hidden emotional needs", "Unconscious patterns", "Secret neediness", "Spiritual clinginess"),
        dealbreakers = listOf("Spiritual coldness", "Emotional insensitivity", "Ancestral disrespect", "Healing avoidance"),

        moneyApproach = "Earns through spiritual healing, ancestral work, hidden nurturing, emotional sanctuary",
        incomeStreams = listOf(
            "Spiritual counseling", "Ancestral healing", "Retreat work", "Hidden caregiving",
            "Emotional sanctuary", "Psychic services", "Spiritual family therapy"
        ),
        spendingTendencies = "Spends on spiritual healing, ancestral connection, emotional sanctuary, hidden nurturing",
        wealthBuildingTips = listOf(
            "Build spiritual healing business",
            "Create emotional sanctuary",
            "Ancestral healing practice",
            "Hidden nurturing services"
        ),

        learningStyle = "Intuitive, spiritual, learns through dreams and ancestral wisdom",
        educationApproach = "Spiritual studies, ancestral healing courses, emotional transcendence, hidden wisdom",
        skillDevelopment = listOf("Spiritual nurturing", "Ancestral healing", "Psychic empathy", "Emotional transcendence"),
        mentalStrengths = listOf("Psychic intuition", "Ancestral wisdom", "Spiritual empathy", "Hidden emotional intelligence"),

        healthFocus = listOf("Feet", "Immune system", "Hidden illness", "Emotional spiritual health", "Ancestral patterns"),
        wellnessActivities = listOf(
            "Spiritual practices", "Water meditation", "Ancestral healing", "Hidden self-care",
            "Emotional release", "Psychic cleansing", "Spiritual swimming"
        ),
        stressManagement = "Spiritual retreat, ancestral connection, water therapy, emotional solitude, hidden healing",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Spiritual healing", "Ancestral research", "Emotional retreat", "Hidden nurturing",
            "Psychic development", "Water meditation", "Spiritual family work"
        ),
        creativeOutlets = listOf("Spiritual art", "Ancestral expression", "Emotional healing creation", "Hidden nurturing"),
        leisureActivities = listOf("Spiritual retreat", "Ancestral exploration", "Emotional solitude", "Hidden healing"),

        lifeThemes = listOf("Spiritual nurturing", "Ancestral healing", "Emotional transcendence", "Hidden empathy"),
        soulPurpose = "To heal through spiritual nurturing and honor ancestral wisdom",
        karmaLessons = listOf("Conscious emotional awareness", "Healthy boundaries", "Self-nurturing", "Letting go of past"),
        spiritualGifts = listOf("Ancestral healing", "Psychic nurturing", "Spiritual empathy", "Hidden emotional wisdom"),

        homeStyle = "Spiritual sanctuary, ancestral items, emotionally safe, hidden nurturing space",
        familyRole = "The spiritual healer, ancestral keeper, hidden nurturer, emotional sanctuary",
        domesticNeeds = listOf("Spiritual space", "Ancestral altar", "Emotional privacy", "Hidden healing areas"),

        socialStyle = "Few deep spiritual connections, ancestral circles, hidden emotional bonds",
        communicationStrengths = listOf("Psychic empathy", "Spiritual nurturing", "Ancestral wisdom", "Hidden emotional healing"),
        networkingApproach = "Spiritual circles, ancestral communities, hidden healing networks, emotional sanctuaries",
        friendshipStyle = "Few deep spiritual bonds, ancestral connections, hidden emotional friendships"
    )
}