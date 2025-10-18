package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.service.placements.SunInAriesAttributes
import com.julesmeister.orbitandchill.service.placements.SunInAquariusAttributes
import com.julesmeister.orbitandchill.service.placements.SunInCancerAttributes
import com.julesmeister.orbitandchill.service.placements.SunInCapricornAttributes
import com.julesmeister.orbitandchill.service.placements.SunInGeminiAttributes
import com.julesmeister.orbitandchill.service.placements.SunInLeoAttributes
import com.julesmeister.orbitandchill.service.placements.SunInLibraAttributes
import com.julesmeister.orbitandchill.service.placements.SunInPiscesAttributes
import com.julesmeister.orbitandchill.service.placements.SunInTaurusAttributes
import com.julesmeister.orbitandchill.service.placements.SunInVirgoAttributes

/**
 * Combined Interpretation Service
 *
 * Provides synthesized Planet + Sign + House interpretations with actionable attributes
 * across multiple life areas (career, love, money, health, etc.)
 *
 * This service goes beyond traditional astrology by extracting practical, real-world
 * applications from astrological placements.
 *
 * MODULAR ARCHITECTURE:
 * - Placement data split by planet and sign in placements/ directory
 * - Each file contains all 12 house variations for that planet-sign combo
 * - Keeps files under 300 lines for maintainability
 */
object CombinedInterpretationService {

    /**
     * Get combined attributes for a specific planet placement
     *
     * @param planet Planet name (lowercase: sun, moon, mercury, etc.)
     * @param sign Sign name (lowercase: aries, taurus, etc.)
     * @param house House number (1-12)
     * @return PlacementAttributes with all life area applications, or null if not found
     */
    fun getPlacementAttributes(planet: String, sign: String, house: Int): PlacementAttributes? {
        if (house < 1 || house > 12) return null

        return when (planet.lowercase()) {
            "sun" -> getSunAttributes(sign.lowercase(), house)
            // Future: "moon" -> getMoonAttributes(sign, house)
            // Future: "mercury" -> getMercuryAttributes(sign, house)
            else -> null
        }
    }

    /**
     * Get Sun placement attributes - delegates to modular sign-specific files
     * Sun represents: Core identity, ego, life force, father, authority, creativity
     */
    private fun getSunAttributes(sign: String, house: Int): PlacementAttributes? {
        return when (sign) {
            "aries" -> SunInAriesAttributes.getAttributes(house)
            "aquarius" -> SunInAquariusAttributes.getAttributes(house)
            "cancer" -> SunInCancerAttributes.getAttributes(house)
            "capricorn" -> SunInCapricornAttributes.getAttributes(house)
            "gemini" -> SunInGeminiAttributes.getAttributes(house)
            "leo" -> SunInLeoAttributes.getAttributes(house)
            "libra" -> SunInLibraAttributes.getAttributes(house)
            "pisces" -> SunInPiscesAttributes.getAttributes(house)
            "taurus" -> SunInTaurusAttributes.getAttributes(house)
            "virgo" -> SunInVirgoAttributes.getAttributes(house)
            // TODO: Add remaining signs (Scorpio, Sagittarius)
            else -> null
        }
    }

    /**
     * Get a synthesized summary combining sign and house interpretations
     */
    fun getCombinedSummary(planet: String, sign: String, house: Int): String? {
        val attrs = getPlacementAttributes(planet, sign, house) ?: return null

        return buildString {
            appendLine("🌟 ${attrs.planetName} in ${attrs.signName} in the ${getOrdinal(house)} House")
            appendLine()
            appendLine("${attrs.expressionStyle}")
            appendLine()
            if (attrs.strengths.isNotEmpty()) {
                appendLine("💪 Key Strengths: ${attrs.strengths.take(3).joinToString(", ")}")
            }
            if (attrs.careerFields.isNotEmpty()) {
                appendLine("💼 Career Fit: ${attrs.careerFields.take(3).joinToString(", ")}")
            }
            if (attrs.businessIdeas.isNotEmpty()) {
                appendLine("🚀 Business Ideas: ${attrs.businessIdeas.take(2).joinToString(", ")}")
            }
        }
    }

    private fun getOrdinal(house: Int): String {
        return when (house) {
            1 -> "1st"
            2 -> "2nd"
            3 -> "3rd"
            else -> "${house}th"
        }
    }

    // OLD DATA BELOW - TODO: REMOVE after verifying modular files work
    /**
     * Sun Placement Attributes
     * Key format: "sign_house" (e.g., "aries_1", "leo_10")
     *
     * Each entry combines:
     * - Sign characteristics (how you express your identity)
     * - House areas (where you shine in life)
     * - Practical applications across all life areas
     */
    @Deprecated("Use modular placement files instead")
    private val sunAttributes = mapOf(
        // SUN IN ARIES - Dynamic, pioneering, assertive identity
        "aries_1" to PlacementAttributes(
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

            // CAREER & BUSINESS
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

            // LOVE & RELATIONSHIPS
            loveStyle = "Passionate, direct, takes initiative in romance",
            romanticNeeds = listOf("Excitement", "Independence", "Physical attraction", "Respect for strength"),
            idealPartnerTraits = listOf("Confident", "Independent", "Adventurous", "Direct", "Athletic"),
            relationshipChallenges = listOf("Need for space", "Competitive tendencies", "Impatience", "Dominance"),
            dealbreakers = listOf("Passivity", "Neediness", "Lack of ambition", "Weakness"),

            // MONEY & FINANCES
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

            // LEARNING & GROWTH
            learningStyle = "Hands-on, competitive, learns by doing",
            educationApproach = "Prefers active learning, challenges, and immediate application",
            skillDevelopment = listOf("Leadership training", "Physical skills", "Quick decision-making", "Competitive strategy"),
            mentalStrengths = listOf("Quick thinking", "Strategic planning", "Problem-solving under pressure"),

            // HEALTH & WELLNESS
            healthFocus = listOf("Head", "Face", "Brain", "Adrenal glands"),
            wellnessActivities = listOf(
                "High-intensity workouts", "Competitive sports", "Martial arts",
                "Boxing", "Running", "Adventure racing"
            ),
            stressManagement = "Physical activity, competition, and taking action",
            bodyAreas = listOf("Head", "Face", "Eyes", "Muscles"),

            // HOBBIES & INTERESTS
            hobbySuggestions = listOf(
                "Rock climbing", "Motorsports", "Martial arts", "Competitive gaming",
                "Extreme sports", "Adventure travel", "Solo hiking"
            ),
            creativeOutlets = listOf("Action photography", "Dynamic art", "Performance", "Stunt work"),
            leisureActivities = listOf("Sports", "Competitions", "Adventure activities", "Physical challenges"),

            // LIFE PATH & PURPOSE
            lifeThemes = listOf("Pioneering", "Leadership", "Independence", "Courage"),
            soulPurpose = "To lead, initiate, and courageously blaze new trails",
            karmaLessons = listOf("Patience", "Collaboration", "Thinking before acting", "Empathy"),
            spiritualGifts = listOf("Warrior spirit", "Raw courage", "Pioneering energy"),

            // HOME & FAMILY
            homeStyle = "Active, energetic, minimal clutter, gym equipment",
            familyRole = "The leader, protector, initiator of family activities",
            domesticNeeds = listOf("Space for activity", "Independence", "Modern amenities"),

            // SOCIAL & COMMUNICATION
            socialStyle = "Direct, assertive, takes social initiative",
            communicationStrengths = listOf("Directness", "Clarity", "Enthusiasm", "Confidence"),
            networkingApproach = "Bold, direct introductions, takes charge of conversations",
            friendshipStyle = "Loyal to those who keep up, enjoys friendly competition"
        ),

        "aries_10" to PlacementAttributes(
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

            // CAREER & BUSINESS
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

            // LOVE & RELATIONSHIPS
            loveStyle = "Career often comes first, seeks partner who respects ambition",
            romanticNeeds = listOf("Understanding of career focus", "Independence", "Shared ambition"),
            idealPartnerTraits = listOf("Ambitious", "Self-sufficient", "Supportive of career", "Strong"),
            relationshipChallenges = listOf("Work-life balance", "Career priority", "Time management"),
            dealbreakers = listOf("Jealousy of success", "Career sabotage", "Lack of ambition"),

            // MONEY & FINANCES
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

            // LEARNING & GROWTH
            learningStyle = "Executive education, industry leadership programs",
            educationApproach = "MBA, leadership training, industry certifications",
            skillDevelopment = listOf("Executive presence", "Strategic leadership", "Industry expertise", "Public speaking"),
            mentalStrengths = listOf("Strategic vision", "Quick executive decisions", "Competitive analysis"),

            // HEALTH & WELLNESS
            healthFocus = listOf("Stress management", "Executive burnout prevention", "Joint health from ambition"),
            wellnessActivities = listOf(
                "Executive fitness training", "Competitive sports", "Golf",
                "Tennis", "Power yoga", "Marathon running"
            ),
            stressManagement = "Competitive physical activity, achievement-focused exercise",
            bodyAreas = listOf("Knees", "Bones", "Skin (10th house areas)", "Head (Aries)"),

            // HOBBIES & INTERESTS
            hobbySuggestions = listOf(
                "Competitive golf", "Executive sports leagues", "Mountain climbing",
                "Motorsports", "Adventure racing", "Strategic board games"
            ),
            creativeOutlets = listOf("Industry innovation", "Professional writing", "Public speaking"),
            leisureActivities = listOf("Networking events", "Industry conferences", "Competitive recreation"),

            // LIFE PATH & PURPOSE
            lifeThemes = listOf("Professional leadership", "Public pioneering", "Career achievement", "Industry innovation"),
            soulPurpose = "To lead and innovate in the public/professional sphere",
            karmaLessons = listOf("Work-life balance", "Humility in success", "Delegation", "Patience with subordinates"),
            spiritualGifts = listOf("Natural authority", "Professional courage", "Career intuition"),

            // HOME & FAMILY
            homeStyle = "Status-conscious, professional, located for career convenience",
            familyRole = "The provider, ambitious parent, career role model",
            domesticNeeds = listOf("Home office", "Professional entertaining space", "Status address"),

            // SOCIAL & COMMUNICATION
            socialStyle = "Professional networking, industry leadership presence",
            communicationStrengths = listOf("Executive presence", "Industry authority", "Professional directness"),
            networkingApproach = "Bold professional connections, industry leadership",
            friendshipStyle = "Professional relationships, respects fellow achievers"
        ),

        // SUN IN AQUARIUS - Innovative, humanitarian, independent identity
        "aquarius_1" to PlacementAttributes(
            planetName = "Sun",
            signName = "Aquarius",
            houseNumber = 1,

            strengths = listOf("Innovation", "Humanitarian vision", "Independence", "Original thinking", "Social consciousness"),
            challenges = listOf("Detachment", "Rebelliousness", "Stubbornness", "Unpredictability"),
            motivations = listOf("Social change", "Innovation", "Freedom", "Authenticity"),
            talents = listOf("Technology", "Social reform", "Networking", "Future thinking"),
            coreTraits = listOf("Unique", "Progressive", "Intellectual", "Humanitarian", "Independent"),

            energyType = EnergyType.DYNAMIC,
            expressionStyle = "Unique, progressive, visibly unconventional and forward-thinking",

            careerFields = listOf(
                "Technology", "Social activism", "Science", "Innovation consulting",
                "Renewable energy", "AI/Machine learning", "NGO leadership", "Social entrepreneurship"
            ),
            businessIdeas = listOf(
                "Tech startup (AI, blockchain, Web3)",
                "Social impact company",
                "Innovation lab or think tank",
                "Sustainability consulting",
                "Community platform building",
                "Future-focused education tech",
                "Humanitarian app development",
                "Alternative lifestyle brand"
            ),
            workStyle = "Independent, innovative, needs freedom and progressive environment",
            idealWorkEnvironment = "Tech-forward, flexible, collaborative but autonomous, mission-driven",
            leadershipStyle = "Visionary, egalitarian, inspires through innovation and ideals",

            loveStyle = "Independent, values friendship in romance, needs intellectual connection",
            romanticNeeds = listOf("Intellectual stimulation", "Freedom", "Shared ideals", "Authenticity"),
            idealPartnerTraits = listOf("Open-minded", "Intelligent", "Independent", "Progressive", "Unconventional"),
            relationshipChallenges = listOf("Emotional detachment", "Need for space", "Unconventionality"),
            dealbreakers = listOf("Narrow-mindedness", "Possessiveness", "Traditionalism", "Conformity"),

            moneyApproach = "Earns through innovation, technology, social impact ventures",
            incomeStreams = listOf(
                "Tech ventures", "Consulting", "Social enterprises",
                "Speaking on innovation", "Crowdfunding campaigns"
            ),
            spendingTendencies = "Spends on tech gadgets, causes, experiences, and community",
            wealthBuildingTips = listOf(
                "Invest in emerging tech",
                "Leverage network for opportunities",
                "Start innovative ventures",
                "Monetize unique ideas"
            ),

            learningStyle = "Experimental, collaborative, learns through networks and technology",
            educationApproach = "Self-directed, online learning, unconventional paths",
            skillDevelopment = listOf("Tech skills", "Systems thinking", "Networking", "Innovation methods"),
            mentalStrengths = listOf("Abstract thinking", "Pattern recognition", "Future visioning"),

            healthFocus = listOf("Ankles", "Circulatory system", "Nervous system"),
            wellnessActivities = listOf(
                "Group fitness", "Dance", "Cycling", "Tech-assisted wellness",
                "Community sports", "Experimental workouts"
            ),
            stressManagement = "Social connection, innovation projects, technology breaks",
            bodyAreas = listOf("Ankles", "Calves", "Circulatory system"),

            hobbySuggestions = listOf(
                "Tech tinkering", "Social activism", "Futurism studies", "Group activities",
                "Experimental arts", "Online communities", "Cause volunteering"
            ),
            creativeOutlets = listOf("Digital art", "Tech innovation", "Social media creation", "Community organizing"),
            leisureActivities = listOf("Meetups", "Tech conferences", "Group adventures", "Online forums"),

            lifeThemes = listOf("Innovation", "Social change", "Authenticity", "Progress"),
            soulPurpose = "To innovate, revolutionize, and advance humanity forward",
            karmaLessons = listOf("Emotional connection", "Tradition appreciation", "Patience", "Groundedness"),
            spiritualGifts = listOf("Visionary insight", "Humanitarian heart", "Revolutionary spirit"),

            homeStyle = "Modern, minimalist, tech-integrated, communal spaces",
            familyRole = "The progressive thinker, community connector, change agent",
            domesticNeeds = listOf("Tech amenities", "Open space", "Community access"),

            socialStyle = "Network builder, values diverse friendships, group-oriented",
            communicationStrengths = listOf("Innovative ideas", "Networking", "Group facilitation"),
            networkingApproach = "Community-focused, values authentic connections over status",
            friendshipStyle = "Loyal to tribe, values intellectual equals and fellow rebels"
        ),

        "aquarius_10" to PlacementAttributes(
            planetName = "Sun",
            signName = "Aquarius",
            houseNumber = 10,

            strengths = listOf("Innovative leadership", "Social impact career", "Progressive reputation", "Tech-forward professional"),
            challenges = listOf("Unconventional path conflicts", "Authority resistance", "Career unpredictability"),
            motivations = listOf("Social change through work", "Innovation leadership", "Making unique mark"),
            talents = listOf("Tech leadership", "Social entrepreneurship", "Progressive management"),
            coreTraits = listOf("Visionary leader", "Change agent", "Tech-forward", "Humanitarian professional"),

            energyType = EnergyType.DYNAMIC,
            expressionStyle = "Identity through innovative, humanitarian, progressive career achievements",

            careerFields = listOf(
                "Tech CEO/CTO", "Social impact executive", "Innovation director",
                "Sustainability leader", "AI ethics officer", "Progressive politician",
                "NGO director", "Future-focused consultant", "EdTech founder"
            ),
            businessIdeas = listOf(
                "Tech company with social mission",
                "Sustainability innovation firm",
                "Progressive think tank",
                "Community tech platform",
                "Alternative education system",
                "Humanitarian tech solutions",
                "Future-of-work consulting",
                "Impact investment fund"
            ),
            workStyle = "Visionary leader, progressive change agent in public sphere",
            idealWorkEnvironment = "High-level innovation role with social impact and public influence",
            leadershipStyle = "Egalitarian, visionary, leads through innovation and ideals",

            loveStyle = "Career and causes often prioritized, seeks partner who respects mission",
            romanticNeeds = listOf("Understanding of calling", "Intellectual partnership", "Shared values"),
            idealPartnerTraits = listOf("Progressive", "Independent", "Supportive of unconventional path", "Intellectually curious"),
            relationshipChallenges = listOf("Work obsession", "Detachment", "Unconventional priorities"),
            dealbreakers = listOf("Traditional expectations", "Career sabotage", "Close-mindedness"),

            moneyApproach = "Earns through innovative leadership, tech ventures, social impact",
            incomeStreams = listOf(
                "Executive compensation", "Tech equity", "Consulting",
                "Speaking on innovation", "Board positions in progressive orgs"
            ),
            spendingTendencies = "Invests in tech, causes, professional image, future trends",
            wealthBuildingTips = listOf(
                "Leverage tech equity",
                "Build public innovation brand",
                "Start mission-driven ventures",
                "Early adoption investments"
            ),

            learningStyle = "Cutting-edge, networked, learns from global thought leaders",
            educationApproach = "Executive programs in innovation, unconventional credentials",
            skillDevelopment = listOf("Innovation leadership", "Tech trends", "Social impact", "Public speaking"),
            mentalStrengths = listOf("Visionary strategy", "Systems disruption", "Future forecasting"),

            healthFocus = listOf("Career stress from being ahead of time", "Need for grounding"),
            wellnessActivities = listOf(
                "Executive fitness", "Group sports", "Tech wellness",
                "Community activities", "Innovative workout methods"
            ),
            stressManagement = "Social connection, innovation work, community engagement",
            bodyAreas = listOf("Ankles", "Circulatory system", "Knees (10th house)"),

            hobbySuggestions = listOf(
                "Tech innovation", "Social activism leadership", "Futurism",
                "Professional networking", "Cause boards", "Mentoring"
            ),
            creativeOutlets = listOf("Tech innovation", "Thought leadership", "Social media influence"),
            leisureActivities = listOf("Industry conferences", "Innovation summits", "Cause events"),

            lifeThemes = listOf("Innovation leadership", "Social transformation", "Progressive change", "Tech advancement"),
            soulPurpose = "To lead innovative change and advance humanity through career",
            karmaLessons = listOf("Work-life balance", "Emotional presence", "Traditional wisdom", "Patience with systems"),
            spiritualGifts = listOf("Visionary leadership", "Change agent energy", "Innovation intuition"),

            homeStyle = "Modern, status but unique, tech-forward, community-oriented",
            familyRole = "The change-maker, progressive provider, community leader",
            domesticNeeds = listOf("Home office", "Tech infrastructure", "Space for gatherings"),

            socialStyle = "Industry networking, thought leadership, community building",
            communicationStrengths = listOf("Innovation advocacy", "Visionary communication", "Network influence"),
            networkingApproach = "Progressive professional circles, values authentic connection",
            friendshipStyle = "Fellow visionaries, change-makers, intellectual equals"
        ),

        "aquarius_11" to PlacementAttributes(
            planetName = "Sun",
            signName = "Aquarius",
            houseNumber = 11,

            strengths = listOf("Community building", "Visionary friendships", "Social networking", "Collective innovation", "Group leadership"),
            challenges = listOf("Over-commitment to causes", "Friend vs romantic partner confusion", "Detachment from intimacy"),
            motivations = listOf("Community impact", "Collective goals", "Friendship networks", "Social movements"),
            talents = listOf("Network building", "Group facilitation", "Social vision", "Community organizing"),
            coreTraits = listOf("Community-focused", "Networker", "Visionary friend", "Group-oriented", "Socially conscious"),

            energyType = EnergyType.DYNAMIC,
            expressionStyle = "Identity through community, friendships, and collective visions",

            careerFields = listOf(
                "Community management", "Social media strategy", "Network building", "Nonprofit leadership",
                "Event organizing", "Online community platforms", "Social movements", "Collaborative tech",
                "Crowdsourcing ventures", "Community development", "Grassroots organizing"
            ),
            businessIdeas = listOf(
                "Community platform or app",
                "Social network for causes",
                "Collaborative workspace",
                "Group buying/co-op ventures",
                "Community event company",
                "Meetup/networking business",
                "Crowdfunding platform",
                "Social change organization",
                "Friend-matching service",
                "Community-supported anything"
            ),
            workStyle = "Thrives in collaborative, community-oriented environments with shared vision",
            idealWorkEnvironment = "Team-based, mission-driven, with diverse networks and social impact",
            leadershipStyle = "Facilitator of groups, builds consensus, leads through vision and community",

            loveStyle = "Needs friendship foundation, intellectual connection, and shared social values",
            romanticNeeds = listOf("Friendship first", "Intellectual bond", "Shared social circles", "Common causes", "Independence"),
            idealPartnerTraits = listOf("Best friend quality", "Socially conscious", "Intellectual", "Community-minded", "Progressive"),
            relationshipChallenges = listOf("Friend vs lover boundaries", "Need for social time", "Emotional availability"),
            dealbreakers = listOf("Social isolation", "Narrow social circles", "Anti-social tendencies", "Possessiveness over friendships"),

            moneyApproach = "Earns through networks, community ventures, group projects, crowdfunding",
            incomeStreams = listOf(
                "Community-based businesses", "Network marketing (ethical)", "Group ventures",
                "Social enterprise", "Crowdfunding", "Membership platforms", "Community events"
            ),
            spendingTendencies = "Spends on friends, community causes, group activities, tech for connection",
            wealthBuildingTips = listOf(
                "Leverage your network",
                "Start community-based ventures",
                "Collective investment opportunities",
                "Build platforms that connect people"
            ),

            learningStyle = "Peer learning, group study, online communities, collaborative projects",
            educationApproach = "Learns best in groups, online forums, study circles, workshops",
            skillDevelopment = listOf("Networking", "Community organizing", "Social media", "Group facilitation", "Collective intelligence"),
            mentalStrengths = listOf("Systems thinking", "Network theory", "Collective visioning", "Social trends"),

            healthFocus = listOf("Ankles", "Circulation", "Nervous system from social overstimulation"),
            wellnessActivities = listOf(
                "Group fitness", "Team sports", "Dance classes", "Community yoga",
                "Group hiking", "Social wellness activities", "Community gardens"
            ),
            stressManagement = "Social connection (but also learning solitude), group activities, online communities",
            bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Shins"),

            hobbySuggestions = listOf(
                "Group hobbies", "Social clubs", "Community volunteering", "Meetup organizing",
                "Online communities", "Group travel", "Team activities", "Social causes", "Friend gatherings"
            ),
            creativeOutlets = listOf("Community art", "Collaborative projects", "Social media creation", "Group performances"),
            leisureActivities = listOf("Friend hangouts", "Group outings", "Meetups", "Social events", "Community festivals"),

            lifeThemes = listOf("Community", "Friendship", "Collective vision", "Social progress", "Belonging"),
            soulPurpose = "To build community, foster friendships, and advance collective human progress",
            karmaLessons = listOf("Intimacy depth", "One-on-one connection", "Personal needs vs group needs", "Boundaries with friends"),
            spiritualGifts = listOf("Community builder", "Friendship magic", "Collective consciousness", "Social intuition"),

            homeStyle = "Community-oriented, open for gatherings, tech-connected, shared spaces",
            familyRole = "The connector, community builder, brings diverse people together",
            domesticNeeds = listOf("Space for gatherings", "Good wifi/tech", "Community access", "Guest rooms"),

            socialStyle = "Natural networker, community hub, connects diverse groups",
            communicationStrengths = listOf("Group facilitation", "Networking", "Community building", "Social organizing"),
            networkingApproach = "Natural connector, builds diverse friend networks, community-first",
            friendshipStyle = "Friendship is EVERYTHING - values tribe, intellectual equals, diverse social circles"
        )

        // TODO: Add remaining Sun combinations
        // Added: 5 total (2 Aries + 3 Aquarius)
        // Remaining: 139 combinations (10 more signs × 12 houses each, + remaining Aries & Aquarius houses)
    )

    /**
     * Get a synthesized summary combining sign and house interpretations
     */
    fun getCombinedSummary(planet: String, sign: String, house: Int): String? {
        val attrs = getPlacementAttributes(planet, sign, house) ?: return null

        return buildString {
            appendLine("🌟 ${attrs.planetName} in ${attrs.signName} in the ${getOrdinal(house)} House")
            appendLine()
            appendLine("${attrs.expressionStyle}")
            appendLine()
            if (attrs.strengths.isNotEmpty()) {
                appendLine("💪 Key Strengths: ${attrs.strengths.take(3).joinToString(", ")}")
            }
            if (attrs.careerFields.isNotEmpty()) {
                appendLine("💼 Career Fit: ${attrs.careerFields.take(3).joinToString(", ")}")
            }
            if (attrs.businessIdeas.isNotEmpty()) {
                appendLine("🚀 Business Ideas: ${attrs.businessIdeas.take(2).joinToString(", ")}")
            }
        }
    }

    private fun getOrdinal(house: Int): String {
        return when (house) {
            1 -> "1st"
            2 -> "2nd"
            3 -> "3rd"
            else -> "${house}th"
        }
    }
}