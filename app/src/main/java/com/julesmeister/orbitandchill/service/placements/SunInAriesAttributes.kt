package com.julesmeister.orbitandchill.service.placements

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Aries Placement Attributes
 * Dynamic, pioneering, assertive identity
 */
object SunInAriesAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> aries1stHouse()
            10 -> aries10thHouse()
            // TODO: Add remaining houses 2-9, 11-12
            else -> null
        }
    }

    private fun aries1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 1,

        strengths = listOf("Natural leadership", "Courage", "Initiative", "Independence", "Pioneering spirit"),
        challenges = listOf("Impatience", "Impulsiveness", "Self-centeredness", "Competitiveness"),
        motivations = listOf("Being first", "Personal achievement", "Independence", "Challenges"),
        talents = listOf("Starting things", "Taking charge", "Quick decisions", "Physical energy"),
        coreTraits = listOf("Bold", "Direct", "Energetic", "Competitive", "Self-reliant"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Direct, assertive, and immediately visible to others",

        careerFields = listOf(
            "Entrepreneurship", "Sports", "Military", "Emergency services",
            "Sales", "Personal training", "Startup founder", "Competitive fields"
        ),
        businessIdeas = listOf(
            "Fitness coaching business",
            "Adventure tourism company",
            "Sports equipment store",
            "Emergency preparedness consulting",
            "Motivational speaking",
            "Athletic performance training",
            "Outdoor adventure guide service",
            "Competitive gaming coach"
        ),
        workStyle = "Independent, fast-paced, needs autonomy and immediate results",
        idealWorkEnvironment = "Dynamic, competitive, with room for leadership and individual achievement",
        leadershipStyle = "Direct and action-oriented, leads by example, inspires through courage",

        loveStyle = "Passionate, direct, takes initiative in romance",
        romanticNeeds = listOf("Excitement", "Independence", "Physical attraction", "Respect for strength"),
        idealPartnerTraits = listOf("Confident", "Independent", "Adventurous", "Direct", "Athletic"),
        relationshipChallenges = listOf("Need for space", "Competitive tendencies", "Impatience", "Dominance"),
        dealbreakers = listOf("Passivity", "Neediness", "Lack of ambition", "Weakness"),

        moneyApproach = "Earns through leadership, independence, and pioneering ventures",
        incomeStreams = listOf(
            "Own business", "Commission-based sales", "Athletic performance",
            "Competitive prizes", "Leadership bonuses"
        ),
        spendingTendencies = "Impulsive purchases on exciting experiences and status symbols",
        wealthBuildingTips = listOf(
            "Channel competitive energy into income goals",
            "Start your own business early",
            "Avoid impulsive spending",
            "Invest in high-energy sectors"
        ),

        learningStyle = "Hands-on, competitive, learns by doing",
        educationApproach = "Prefers active learning, challenges, and immediate application",
        skillDevelopment = listOf("Leadership training", "Physical skills", "Quick decision-making", "Competitive strategy"),
        mentalStrengths = listOf("Quick thinking", "Strategic planning", "Problem-solving under pressure"),

        healthFocus = listOf("Head", "Face", "Brain", "Adrenal glands"),
        wellnessActivities = listOf(
            "High-intensity workouts", "Competitive sports", "Martial arts",
            "Boxing", "Running", "Adventure racing"
        ),
        stressManagement = "Physical activity, competition, and taking action",
        bodyAreas = listOf("Head", "Face", "Eyes", "Muscles"),

        hobbySuggestions = listOf(
            "Rock climbing", "Motorsports", "Martial arts", "Competitive gaming",
            "Extreme sports", "Adventure travel", "Solo hiking"
        ),
        creativeOutlets = listOf("Action photography", "Dynamic art", "Performance", "Stunt work"),
        leisureActivities = listOf("Sports", "Competitions", "Adventure activities", "Physical challenges"),

        lifeThemes = listOf("Pioneering", "Leadership", "Independence", "Courage"),
        soulPurpose = "To lead, initiate, and courageously blaze new trails",
        karmaLessons = listOf("Patience", "Collaboration", "Thinking before acting", "Empathy"),
        spiritualGifts = listOf("Warrior spirit", "Raw courage", "Pioneering energy"),

        homeStyle = "Active, energetic, minimal clutter, gym equipment",
        familyRole = "The leader, protector, initiator of family activities",
        domesticNeeds = listOf("Space for activity", "Independence", "Modern amenities"),

        socialStyle = "Direct, assertive, takes social initiative",
        communicationStrengths = listOf("Directness", "Clarity", "Enthusiasm", "Confidence"),
        networkingApproach = "Bold, direct introductions, takes charge of conversations",
        friendshipStyle = "Loyal to those who keep up, enjoys friendly competition"
    )

    private fun aries10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 10,

        strengths = listOf("Career ambition", "Leadership in public", "Pioneering professional", "Bold reputation"),
        challenges = listOf("Workplace conflicts", "Impatient with authority", "Career impulsiveness"),
        motivations = listOf("Professional success", "Public recognition", "Being #1 in field"),
        talents = listOf("Professional leadership", "Career innovation", "Public courage"),
        coreTraits = listOf("Ambitious", "Pioneering professionally", "Bold leader", "Career-focused"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through career achievement and public leadership",

        careerFields = listOf(
            "CEO/Executive", "Military officer", "Professional athlete",
            "Entrepreneur", "Emergency services chief", "Sales director",
            "Startup founder", "Industry pioneer", "Political leader"
        ),
        businessIdeas = listOf(
            "Tech startup disrupting industry",
            "Executive coaching firm",
            "Sports management agency",
            "Innovation consulting",
            "Professional racing team",
            "Competitive training academy",
            "Leadership development company",
            "Industry-leading product launch"
        ),
        workStyle = "Aggressive career climber, takes initiative, natural executive",
        idealWorkEnvironment = "High-level leadership role with public visibility and autonomy",
        leadershipStyle = "Bold, decisive, pioneering - natural CEO energy",

        loveStyle = "Career often comes first, seeks partner who respects ambition",
        romanticNeeds = listOf("Understanding of career focus", "Independence", "Shared ambition"),
        idealPartnerTraits = listOf("Ambitious", "Self-sufficient", "Supportive of career", "Strong"),
        relationshipChallenges = listOf("Work-life balance", "Career priority", "Time management"),
        dealbreakers = listOf("Jealousy of success", "Career sabotage", "Lack of ambition"),

        moneyApproach = "Earns through leadership positions, public ventures, executive roles",
        incomeStreams = listOf(
            "Executive salary", "Business ownership", "Public speaking",
            "Industry leadership", "Board positions", "Professional fees"
        ),
        spendingTendencies = "Invests in career image, status symbols, professional development",
        wealthBuildingTips = listOf(
            "Leverage leadership position for equity",
            "Build personal brand in industry",
            "Start business in pioneering field",
            "Negotiate aggressively for compensation"
        ),

        learningStyle = "Executive education, industry leadership programs",
        educationApproach = "MBA, leadership training, industry certifications",
        skillDevelopment = listOf("Executive presence", "Strategic leadership", "Industry expertise", "Public speaking"),
        mentalStrengths = listOf("Strategic vision", "Quick executive decisions", "Competitive analysis"),

        healthFocus = listOf("Stress management", "Executive burnout prevention", "Joint health from ambition"),
        wellnessActivities = listOf(
            "Executive fitness training", "Competitive sports", "Golf",
            "Tennis", "Power yoga", "Marathon running"
        ),
        stressManagement = "Competitive physical activity, achievement-focused exercise",
        bodyAreas = listOf("Knees", "Bones", "Skin (10th house areas)", "Head (Aries)"),

        hobbySuggestions = listOf(
            "Competitive golf", "Executive sports leagues", "Mountain climbing",
            "Motorsports", "Adventure racing", "Strategic board games"
        ),
        creativeOutlets = listOf("Industry innovation", "Professional writing", "Public speaking"),
        leisureActivities = listOf("Networking events", "Industry conferences", "Competitive recreation"),

        lifeThemes = listOf("Professional leadership", "Public pioneering", "Career achievement", "Industry innovation"),
        soulPurpose = "To lead and innovate in the public/professional sphere",
        karmaLessons = listOf("Work-life balance", "Humility in success", "Delegation", "Patience with subordinates"),
        spiritualGifts = listOf("Natural authority", "Professional courage", "Career intuition"),

        homeStyle = "Status-conscious, professional, located for career convenience",
        familyRole = "The provider, ambitious parent, career role model",
        domesticNeeds = listOf("Home office", "Professional entertaining space", "Status address"),

        socialStyle = "Professional networking, industry leadership presence",
        communicationStrengths = listOf("Executive presence", "Industry authority", "Professional directness"),
        networkingApproach = "Bold professional connections, industry leadership",
        friendshipStyle = "Professional relationships, respects fellow achievers"
    )
}