package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Capricorn Placement Attributes
 * Ambitious, disciplined, achievement-oriented identity
 */
object SunInCapricornAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> capricorn1stHouse()
            2 -> capricorn2ndHouse()
            3 -> capricorn3rdHouse()
            4 -> capricorn4thHouse()
            5 -> capricorn5thHouse()
            6 -> capricorn6thHouse()
            7 -> capricorn7thHouse()
            8 -> capricorn8thHouse()
            9 -> capricorn9thHouse()
            10 -> capricorn10thHouse()
            11 -> capricorn11thHouse()
            12 -> capricorn12thHouse()
            else -> null
        }
    }

    private fun capricorn1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 1,

        strengths = listOf("Discipline", "Responsibility", "Ambition", "Maturity", "Self-control"),
        challenges = listOf("Rigidity", "Pessimism", "Emotional restraint", "Workaholism"),
        motivations = listOf("Achievement", "Recognition", "Legacy building", "Mastery"),
        talents = listOf("Long-term planning", "Strategic thinking", "Perseverance", "Leadership"),
        coreTraits = listOf("Serious", "Responsible", "Ambitious", "Pragmatic", "Dignified"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Reserved, dignified, and goal-oriented presentation",

        careerFields = listOf(
            "Executive management", "Finance", "Government", "Architecture",
            "Engineering", "Law", "Administration", "Real estate development"
        ),
        businessIdeas = listOf(
            "Corporate consulting firm",
            "Financial planning service",
            "Property management company",
            "Project management consulting",
            "Professional certification programs",
            "Executive coaching business",
            "Strategic planning consultancy",
            "Legacy wealth management"
        ),
        workStyle = "Methodical, disciplined, focused on long-term results and mastery",
        idealWorkEnvironment = "Structured, hierarchical, with clear advancement paths and recognition",
        leadershipStyle = "Authoritative and traditional, leads by example through dedication",

        loveStyle = "Serious, committed, values stability over passion",
        romanticNeeds = listOf("Loyalty", "Reliability", "Shared goals", "Respect"),
        idealPartnerTraits = listOf("Responsible", "Mature", "Ambitious", "Loyal", "Practical"),
        relationshipChallenges = listOf("Emotional distance", "Work priority", "Difficulty opening up", "High standards"),
        dealbreakers = listOf("Irresponsibility", "Laziness", "Lack of ambition", "Instability"),

        moneyApproach = "Conservative, focused on building wealth through discipline and planning",
        incomeStreams = listOf(
            "Executive salary", "Real estate investments", "Business ownership",
            "Consulting fees", "Long-term investments", "Professional services"
        ),
        spendingTendencies = "Cautious, values quality and longevity over trends",
        wealthBuildingTips = listOf(
            "Invest in tangible assets like real estate",
            "Build multiple income streams systematically",
            "Network with established professionals",
            "Focus on long-term appreciation over quick gains"
        ),

        learningStyle = "Traditional, structured, prefers proven methods",
        educationApproach = "Values credentials, degrees, and formal education",
        skillDevelopment = listOf("Professional certifications", "Industry expertise", "Management training", "Financial literacy"),
        mentalStrengths = listOf("Strategic planning", "Analytical thinking", "Problem-solving", "Patience"),

        healthFocus = listOf("Bones", "Joints", "Knees", "Teeth", "Skin"),
        wellnessActivities = listOf(
            "Weight training", "Hiking", "Rock climbing", "Yoga",
            "Golf", "Structured exercise programs", "Martial arts"
        ),
        stressManagement = "Work, achievement, and structured physical activity",
        bodyAreas = listOf("Knees", "Bones", "Teeth", "Skin", "Joints"),

        hobbySuggestions = listOf(
            "Mountain climbing", "Chess", "Golf", "Antiquing",
            "Genealogy research", "Building collections", "Strategy games"
        ),
        creativeOutlets = listOf("Architecture", "Sculpture", "Classical music", "Woodworking"),
        leisureActivities = listOf("Networking events", "Professional development", "Historical sites", "Museums"),

        lifeThemes = listOf("Achievement", "Mastery", "Legacy", "Responsibility"),
        soulPurpose = "To build lasting structures and achieve mastery through discipline",
        karmaLessons = listOf("Emotional expression", "Work-life balance", "Flexibility", "Self-compassion"),
        spiritualGifts = listOf("Endurance", "Wisdom through experience", "Patience"),

        homeStyle = "Classic, traditional, quality furnishings, organized",
        familyRole = "The provider, responsible parent, family backbone",
        domesticNeeds = listOf("Structure", "Quality", "Status address", "Home office"),

        socialStyle = "Reserved, professional, selective with friendships",
        communicationStrengths = listOf("Clarity", "Professionalism", "Credibility", "Authority"),
        networkingApproach = "Strategic, focused on mutually beneficial professional connections",
        friendshipStyle = "Loyal to few, values quality over quantity in relationships"
    )

    private fun capricorn2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 2,

        strengths = listOf("Financial discipline", "Long-term wealth building", "Conservative investing", "Asset accumulation"),
        challenges = listOf("Money anxiety", "Scarcity mindset", "Difficulty spending on self"),
        motivations = listOf("Financial security", "Building wealth", "Material legacy"),
        talents = listOf("Budgeting", "Investment planning", "Resource management", "Value assessment"),
        coreTraits = listOf("Financially cautious", "Value-conscious", "Security-oriented", "Patient investor"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through financial achievement and material security",

        careerFields = listOf(
            "Investment banking", "Financial planning", "Real estate investing",
            "Wealth management", "Accounting", "Portfolio management", "Asset management"
        ),
        businessIdeas = listOf(
            "Real estate investment firm",
            "Financial advisory service",
            "Property development company",
            "Estate planning business",
            "Investment education platform",
            "Asset protection consulting",
            "Retirement planning service",
            "Tangible asset brokerage"
        ),
        workStyle = "Focused on financial outcomes, conservative, long-term oriented",
        idealWorkEnvironment = "Financial sector, established institutions, stability-focused",
        leadershipStyle = "Fiscally responsible, leads through financial prudence",

        loveStyle = "Values financial compatibility, seeks stable provider/partner",
        romanticNeeds = listOf("Financial security", "Shared values", "Long-term planning", "Stability"),
        idealPartnerTraits = listOf("Financially responsible", "Hardworking", "Practical", "Ambitious"),
        relationshipChallenges = listOf("Money stress", "Difficulty with generosity", "Material focus"),
        dealbreakers = listOf("Financial irresponsibility", "Excessive spending", "Debt problems"),

        moneyApproach = "Conservative, focused on security and long-term accumulation",
        incomeStreams = listOf(
            "Real estate rental income", "Investment dividends", "Business equity",
            "Consulting fees", "Asset appreciation", "Professional services"
        ),
        spendingTendencies = "Very cautious, prefers quality investments over consumption",
        wealthBuildingTips = listOf(
            "Invest in real estate and tangible assets",
            "Build diversified income streams",
            "Focus on long-term appreciation",
            "Avoid get-rich-quick schemes"
        ),

        learningStyle = "Values financial education, practical money management",
        educationApproach = "Finance degrees, investment certifications, real estate courses",
        skillDevelopment = listOf("Financial analysis", "Investment strategy", "Real estate knowledge", "Tax planning"),
        mentalStrengths = listOf("Financial planning", "Risk assessment", "Long-term thinking"),

        healthFocus = listOf("Stress from money worries", "Tension in jaw/teeth", "Digestive issues from anxiety"),
        wellnessActivities = listOf(
            "Walking in nature", "Yoga for grounding", "Gardening",
            "Structured exercise", "Stress management techniques"
        ),
        stressManagement = "Financial planning, organized budgeting, building security",
        bodyAreas = listOf("Throat", "Neck", "Thyroid (2nd house)", "Jaw", "Teeth"),

        hobbySuggestions = listOf(
            "Coin collecting", "Antique hunting", "Real estate touring",
            "Investment clubs", "Financial podcasts", "Building collections"
        ),
        creativeOutlets = listOf("Craftsmanship", "Restoration projects", "Building tangible items"),
        leisureActivities = listOf("Property viewing", "Financial seminars", "Estate sales", "Auctions"),

        lifeThemes = listOf("Financial security", "Material mastery", "Wealth building", "Resource management"),
        soulPurpose = "To build lasting material security through disciplined financial management",
        karmaLessons = listOf("Generosity", "Non-attachment to money", "Self-worth beyond wealth", "Enjoyment of resources"),
        spiritualGifts = listOf("Financial wisdom", "Resource stewardship", "Patient accumulation"),

        homeStyle = "Quality furnishings, investment pieces, organized and structured",
        familyRole = "Financial provider, teaches money management, builds family wealth",
        domesticNeeds = listOf("Financial security", "Quality possessions", "Organized finances"),

        socialStyle = "Selective, values financially stable connections",
        communicationStrengths = listOf("Financial clarity", "Practical advice", "Value assessment"),
        networkingApproach = "Strategic financial connections, professional wealth networks",
        friendshipStyle = "Values financially responsible friends, mentors in wealth building"
    )

    private fun capricorn10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 10,

        strengths = listOf("Natural authority", "Career mastery", "Professional discipline", "Legacy building", "Public respect"),
        challenges = listOf("Workaholism", "Excessive ambition", "Emotional unavailability", "Burnout"),
        motivations = listOf("Professional excellence", "Public recognition", "Building empire", "Lasting legacy"),
        talents = listOf("Executive leadership", "Strategic planning", "Professional networking", "Authority"),
        coreTraits = listOf("Highly ambitious", "Professionally focused", "Authoritative", "Status-conscious", "Masterful"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through career achievement and public status",

        careerFields = listOf(
            "CEO/President", "Government official", "Institutional leadership",
            "Corporate law", "Finance executive", "University administration",
            "Established business owner", "Industry authority", "Political office"
        ),
        businessIdeas = listOf(
            "Multi-generational family business",
            "Established professional firm",
            "Government contracting company",
            "Executive search firm",
            "Institutional consulting",
            "Professional association leadership",
            "Corporate training institute",
            "Legacy brand development"
        ),
        workStyle = "Extremely disciplined, focused on climbing to the top, patient strategist",
        idealWorkEnvironment = "Corner office, established institution, clear hierarchy, public recognition",
        leadershipStyle = "Authoritative, traditional, commands respect through competence and discipline",

        loveStyle = "Career often dominates, seeks partner who understands professional demands",
        romanticNeeds = listOf("Respect for ambition", "Independence", "Shared status goals", "Patience"),
        idealPartnerTraits = listOf("Understanding", "Ambitious", "Socially appropriate", "Supportive", "Mature"),
        relationshipChallenges = listOf("Work-life imbalance", "Emotional distance", "Career priority", "Time scarcity"),
        dealbreakers = listOf("Damaged public image", "Career sabotage", "Lack of ambition", "Social embarrassment"),

        moneyApproach = "Earns through executive positions, established businesses, institutional leadership",
        incomeStreams = listOf(
            "Executive compensation", "Business ownership", "Board positions",
            "Consulting fees", "Speaking engagements", "Professional authority"
        ),
        spendingTendencies = "Invests in status symbols, professional image, quality and legacy items",
        wealthBuildingTips = listOf(
            "Build equity in established business",
            "Leverage professional reputation",
            "Invest in real estate and tangible assets",
            "Create multiple professional income streams"
        ),

        learningStyle = "Traditional education, values credentials and formal degrees",
        educationApproach = "Advanced degrees, executive education, professional certifications",
        skillDevelopment = listOf("Executive presence", "Strategic leadership", "Industry mastery", "Public speaking"),
        mentalStrengths = listOf("Long-term strategy", "Organizational thinking", "Authority", "Patience"),

        healthFocus = listOf("Stress-related issues", "Joint problems from overwork", "Bone health", "Burnout prevention"),
        wellnessActivities = listOf(
            "Executive fitness programs", "Golf", "Strategic sports",
            "Structured workouts", "Massage therapy", "Professional retreats"
        ),
        stressManagement = "Achievement, structure, professional accomplishment",
        bodyAreas = listOf("Knees", "Bones", "Joints", "Skin", "Teeth"),

        hobbySuggestions = listOf(
            "Executive golf", "Board memberships", "Professional associations",
            "Historical research", "Legacy projects", "Mentoring programs"
        ),
        creativeOutlets = listOf("Professional writing", "Industry innovation", "Institutional building"),
        leisureActivities = listOf("Professional networking", "Industry conferences", "Executive retreats", "Legacy planning"),

        lifeThemes = listOf("Professional mastery", "Public authority", "Legacy building", "Institutional leadership"),
        soulPurpose = "To achieve mastery and build lasting professional legacy",
        karmaLessons = listOf("Work-life balance", "Emotional availability", "Humility", "Self-worth beyond status"),
        spiritualGifts = listOf("Natural authority", "Enduring leadership", "Professional wisdom"),

        homeStyle = "Status address, traditional elegance, quality furnishings, professional entertaining space",
        familyRole = "The achiever, professional role model, family legacy builder",
        domesticNeeds = listOf("Executive home office", "Professional entertaining space", "Status location"),

        socialStyle = "Professional networking, selective social circle, status-conscious",
        communicationStrengths = listOf("Executive presence", "Professional authority", "Credibility", "Gravitas"),
        networkingApproach = "Strategic professional connections, institutional relationships",
        friendshipStyle = "Respects fellow achievers, values professional relationships, quality over quantity"
    )

    private fun capricorn3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 3,

        strengths = listOf("Serious communication", "Structured thinking", "Practical learning", "Professional writing"),
        challenges = listOf("Communication rigidity", "Mental pessimism", "Sibling distance", "Overly formal speech"),
        motivations = listOf("Intellectual mastery", "Professional communication", "Practical knowledge"),
        talents = listOf("Structured writing", "Practical teaching", "Strategic thinking", "Professional speaking"),
        coreTraits = listOf("Serious communicator", "Practical thinker", "Structured learner", "Professional speaker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through serious communication and practical knowledge",

        careerFields = listOf(
            "Technical writing", "Professional education", "Business communication",
            "Journalism", "Publishing", "Research", "Academic writing", "Professional speaking"
        ),
        businessIdeas = listOf(
            "Professional writing service",
            "Business communication consulting",
            "Technical documentation company",
            "Professional education platform",
            "Research consulting",
            "Strategic communication firm",
            "Corporate training programs",
            "Professional publishing house"
        ),
        workStyle = "Methodical communication, structured learning, professional approach",
        idealWorkEnvironment = "Professional settings, structured communication, clear hierarchies",
        leadershipStyle = "Leads through expertise, communicates with authority",

        loveStyle = "Communicates seriously, values intellectual compatibility and maturity",
        romanticNeeds = listOf("Intellectual respect", "Serious conversation", "Mental stability", "Mature communication"),
        idealPartnerTraits = listOf("Intelligent", "Mature", "Well-spoken", "Educated", "Thoughtful"),
        relationshipChallenges = listOf("Emotional communication", "Over-seriousness", "Difficulty with small talk"),
        dealbreakers = listOf("Intellectual immaturity", "Poor communication", "Frivolousness", "Unreliability"),

        moneyApproach = "Earns through professional communication, writing, teaching, expertise",
        incomeStreams = listOf(
            "Professional writing", "Consulting fees", "Teaching income", "Speaking fees",
            "Publishing royalties", "Research grants", "Communication services"
        ),
        spendingTendencies = "Spends on education, books, professional development, quality communication tools",
        wealthBuildingTips = listOf(
            "Build expertise and monetize knowledge",
            "Develop professional writing income",
            "Create structured educational products",
            "Leverage communication skills professionally"
        ),

        learningStyle = "Structured, methodical, prefers traditional education",
        educationApproach = "Formal education, professional certifications, structured learning",
        skillDevelopment = listOf("Professional writing", "Public speaking", "Research methods", "Strategic thinking"),
        mentalStrengths = listOf("Practical thinking", "Structured analysis", "Professional communication"),

        healthFocus = listOf("Shoulders", "Arms", "Hands", "Nervous system", "Respiratory health"),
        wellnessActivities = listOf(
            "Walking", "Cycling", "Structured exercise", "Yoga for flexibility",
            "Swimming", "Tai chi", "Hand exercises"
        ),
        stressManagement = "Structured learning, professional development, organized communication",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Professional writing", "Reading serious literature", "Educational courses",
            "Chess", "Strategic games", "Research projects", "Professional networking"
        ),
        creativeOutlets = listOf("Professional writing", "Educational content", "Technical art", "Structured creativity"),
        leisureActivities = listOf("Reading", "Educational travel", "Professional conferences", "Intellectual discussions"),

        lifeThemes = listOf("Intellectual mastery", "Professional communication", "Structured learning", "Practical knowledge"),
        soulPurpose = "To communicate professionally and master practical knowledge",
        karmaLessons = listOf("Lightness in communication", "Emotional expression", "Flexibility", "Playfulness"),
        spiritualGifts = listOf("Wisdom", "Teaching ability", "Practical intelligence"),

        homeStyle = "Library, organized workspace, professional environment, structured",
        familyRole = "The educator, serious communicator, knowledge keeper",
        domesticNeeds = listOf("Home office", "Library space", "Organized communication tools"),

        socialStyle = "Serious, professional, values intelligent conversation",
        communicationStrengths = listOf("Clarity", "Professionalism", "Expertise", "Structured thinking"),
        networkingApproach = "Professional connections, intellectual circles, structured networking",
        friendshipStyle = "Values intelligent friends, serious conversations, professional relationships"
    )

    private fun capricorn4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 4,

        strengths = listOf("Family responsibility", "Home structure", "Emotional discipline", "Ancestral legacy"),
        challenges = listOf("Emotional distance", "Strict parenting", "Family burdens", "Home rigidity"),
        motivations = listOf("Family security", "Building legacy", "Emotional maturity", "Home achievement"),
        talents = listOf("Family leadership", "Home building", "Emotional strength", "Legacy creation"),
        coreTraits = listOf("Responsible at core", "Family oriented", "Emotionally disciplined", "Legacy builder"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through family responsibility and home achievement",

        careerFields = listOf(
            "Real estate development", "Property management", "Family business",
            "Home construction", "Interior design", "Estate planning", "Genealogy", "Family law"
        ),
        businessIdeas = listOf(
            "Multi-generational family business",
            "Real estate investment company",
            "Property development firm",
            "Estate planning service",
            "Home construction business",
            "Family legacy consulting",
            "Ancestral research service",
            "Traditional home goods"
        ),
        workStyle = "May work from home, builds family business, traditional approach",
        idealWorkEnvironment = "Home office, family business, traditional settings, structured",
        leadershipStyle = "Patriarchal/matriarchal, traditional family authority",

        loveStyle = "Serious about family, seeks traditional partner, long-term commitment",
        romanticNeeds = listOf("Family values", "Stability", "Commitment", "Emotional maturity"),
        idealPartnerTraits = listOf("Family-oriented", "Responsible", "Mature", "Traditional", "Stable"),
        relationshipChallenges = listOf("Emotional walls", "Family pressure", "Traditional expectations", "Rigidity"),
        dealbreakers = listOf("Irresponsibility", "Family disrespect", "Instability", "Immaturity"),

        moneyApproach = "Invests in real estate, family business, legacy building",
        incomeStreams = listOf(
            "Real estate income", "Family business", "Property investments",
            "Estate management", "Home-based business", "Legacy assets"
        ),
        spendingTendencies = "Spends on home, family, quality furnishings, legacy items",
        wealthBuildingTips = listOf(
            "Invest heavily in real estate",
            "Build family business empire",
            "Create generational wealth",
            "Focus on tangible home assets"
        ),

        learningStyle = "Learns family traditions, real estate knowledge, emotional maturity",
        educationApproach = "Traditional education, family wisdom, practical home skills",
        skillDevelopment = listOf("Real estate expertise", "Family leadership", "Home management", "Emotional maturity"),
        mentalStrengths = listOf("Emotional discipline", "Family strategy", "Long-term home planning"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health", "Digestive system"),
        wellnessActivities = listOf(
            "Home workouts", "Family activities", "Gardening", "Structured exercise",
            "Walking", "Yoga", "Traditional wellness practices"
        ),
        stressManagement = "Home retreat, family time, structured relaxation, achievement",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home improvement", "Genealogy research", "Family history", "Gardening",
            "Traditional crafts", "Real estate investing", "Ancestral studies"
        ),
        creativeOutlets = listOf("Traditional crafts", "Home design", "Family documentation", "Legacy projects"),
        leisureActivities = listOf("Home relaxation", "Family gatherings", "Property visits", "Traditional activities"),

        lifeThemes = listOf("Family legacy", "Home mastery", "Emotional maturity", "Ancestral responsibility"),
        soulPurpose = "To build lasting family legacy and emotional foundation",
        karmaLessons = listOf("Emotional openness", "Flexibility at home", "Nurturing warmth", "Family forgiveness"),
        spiritualGifts = listOf("Emotional strength", "Family wisdom", "Ancestral connection"),

        homeStyle = "Traditional, quality furnishings, structured, status-conscious",
        familyRole = "The family leader, responsible provider, legacy builder",
        domesticNeeds = listOf("Structure", "Quality", "Traditional elements", "Status address"),

        socialStyle = "Private about family, selective, traditional values",
        communicationStrengths = listOf("Family authority", "Emotional maturity", "Traditional wisdom"),
        networkingApproach = "Family connections, traditional networks, professional home circles",
        friendshipStyle = "Family-like friendships, loyal bonds, traditional relationships"
    )

    private fun capricorn5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 5,

        strengths = listOf("Serious creativity", "Disciplined hobbies", "Mature romance", "Structured fun"),
        challenges = listOf("Difficulty playing", "Serious dating", "Creative rigidity", "Fun feels like work"),
        motivations = listOf("Creative mastery", "Serious romance", "Achievement in hobbies", "Disciplined joy"),
        talents = listOf("Professional creativity", "Structured art", "Mature leadership", "Serious performance"),
        coreTraits = listOf("Seriously creative", "Maturely romantic", "Disciplined in play", "Professional performer"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through serious creativity and mature self-expression",

        careerFields = listOf(
            "Professional arts", "Creative direction", "Art administration", "Museum curation",
            "Professional gaming", "Entertainment management", "Arts education", "Professional performance"
        ),
        businessIdeas = listOf(
            "Professional art studio",
            "Creative agency",
            "Arts administration firm",
            "Entertainment production company",
            "Professional coaching business",
            "Serious gaming organization",
            "Arts education academy",
            "Creative project management"
        ),
        workStyle = "Serious about creativity, structured approach to fun, professional play",
        idealWorkEnvironment = "Creative but structured, professional arts, established entertainment",
        leadershipStyle = "Leads creative teams professionally, structures artistic projects",

        loveStyle = "Serious about romance, traditional dating, long-term commitment minded",
        romanticNeeds = listOf("Maturity", "Commitment", "Seriousness", "Long-term potential"),
        idealPartnerTraits = listOf("Mature", "Responsible", "Committed", "Serious", "Stable"),
        relationshipChallenges = listOf("Difficulty with lightness", "Dating feels like work", "High standards", "Seriousness"),
        dealbreakers = listOf("Immaturity", "Frivolousness", "Non-commitment", "Irresponsibility"),

        moneyApproach = "Earns through professional creativity, structured entertainment, serious hobbies",
        incomeStreams = listOf(
            "Professional art sales", "Creative consulting", "Entertainment management",
            "Coaching fees", "Creative projects", "Professional performance"
        ),
        spendingTendencies = "Spends on quality hobbies, professional creative tools, serious entertainment",
        wealthBuildingTips = listOf(
            "Turn hobbies into professional ventures",
            "Build creative business systematically",
            "Invest in quality creative tools",
            "Monetize serious passions"
        ),

        learningStyle = "Serious creative learning, structured artistic development",
        educationApproach = "Professional arts education, formal creative training, certifications",
        skillDevelopment = listOf("Professional creativity", "Artistic mastery", "Performance discipline", "Creative management"),
        mentalStrengths = listOf("Structured creativity", "Serious focus", "Professional artistic thinking"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy"),
        wellnessActivities = listOf(
            "Structured fitness", "Professional sports", "Yoga", "Golf",
            "Martial arts", "Disciplined exercise", "Traditional wellness"
        ),
        stressManagement = "Structured hobbies, professional creativity, serious play, achievement",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Professional-level hobbies", "Serious gaming", "Quality crafts", "Golf",
            "Classical arts", "Strategic games", "Building collections"
        ),
        creativeOutlets = listOf("Professional art", "Structured creativity", "Classical performance", "Serious writing"),
        leisureActivities = listOf("Quality entertainment", "Professional events", "Serious hobbies", "Cultural activities"),

        lifeThemes = listOf("Creative mastery", "Serious joy", "Mature romance", "Professional play"),
        soulPurpose = "To achieve creative mastery and model mature self-expression",
        karmaLessons = listOf("Playfulness", "Spontaneity", "Lightness", "Childlike joy"),
        spiritualGifts = listOf("Disciplined creativity", "Mature heart", "Professional artistry"),

        homeStyle = "Quality entertainment space, creative studio, traditional elegance",
        familyRole = "The serious one, creative leader, responsible parent",
        domesticNeeds = listOf("Creative workspace", "Quality entertainment", "Structured play areas"),

        socialStyle = "Serious about fun, professional creative circles, mature entertainment",
        communicationStrengths = listOf("Professional creativity", "Mature expression", "Serious playfulness"),
        networkingApproach = "Professional creative networks, serious hobby groups, quality circles",
        friendshipStyle = "Mature friendships, professional creative connections, quality relationships"
    )

    private fun capricorn6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 6,

        strengths = listOf("Work discipline", "Health responsibility", "Service excellence", "Routine mastery"),
        challenges = listOf("Workaholic tendencies", "Rigidity in health", "Service burnout", "Routine obsession"),
        motivations = listOf("Work mastery", "Health optimization", "Service excellence", "Productivity achievement"),
        talents = listOf("Work organization", "Health discipline", "Service leadership", "Routine building"),
        coreTraits = listOf("Hardworking", "Health-conscious", "Service-oriented", "Disciplined", "Efficient"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through work excellence and health discipline",

        careerFields = listOf(
            "Healthcare administration", "Professional services", "Quality control",
            "Operations management", "Health coaching", "Professional organizing", "Efficiency consulting"
        ),
        businessIdeas = listOf(
            "Professional organizing business",
            "Health coaching service",
            "Efficiency consulting firm",
            "Quality control company",
            "Professional service business",
            "Wellness management",
            "Operations consulting",
            "Professional productivity coaching"
        ),
        workStyle = "Extremely disciplined, methodical, focused on quality and efficiency",
        idealWorkEnvironment = "Structured, professional, quality-focused, clear expectations",
        leadershipStyle = "Leads through work ethic, sets high standards for service",

        loveStyle = "Attracts through competence, values hardworking partners",
        romanticNeeds = listOf("Work ethic compatibility", "Health consciousness", "Reliability", "Discipline"),
        idealPartnerTraits = listOf("Hardworking", "Healthy", "Responsible", "Organized", "Disciplined"),
        relationshipChallenges = listOf("Work-life balance", "Health obsession", "Perfectionism", "Routine rigidity"),
        dealbreakers = listOf("Laziness", "Unhealthy habits", "Irresponsibility", "Disorganization"),

        moneyApproach = "Earns through hard work, professional services, quality work",
        incomeStreams = listOf(
            "Professional salary", "Service fees", "Consulting income", "Health coaching",
            "Efficiency services", "Quality work", "Operations management"
        ),
        spendingTendencies = "Spends on health, work tools, quality services, productivity aids",
        wealthBuildingTips = listOf(
            "Build professional service business",
            "Invest in health and efficiency",
            "Create systematic income streams",
            "Monetize work expertise"
        ),

        learningStyle = "Practical, methodical, hands-on learning with structure",
        educationApproach = "Professional certifications, health education, vocational training",
        skillDevelopment = listOf("Work expertise", "Health knowledge", "Service excellence", "Efficiency methods"),
        mentalStrengths = listOf("Practical thinking", "Systematic analysis", "Quality focus"),

        healthFocus = listOf("Digestive system", "Overall health", "Preventive care", "Chronic conditions"),
        wellnessActivities = listOf(
            "Structured exercise routines", "Yoga", "Walking", "Weight training",
            "Health tracking", "Preventive care", "Traditional wellness"
        ),
        stressManagement = "Structured routines, work achievement, health optimization",
        bodyAreas = listOf("Intestines", "Digestive system", "Abdomen"),

        hobbySuggestions = listOf(
            "Health optimization", "Professional development", "Organizing projects",
            "Quality crafts", "Structured hobbies", "Service volunteering"
        ),
        creativeOutlets = listOf("Professional crafts", "Health content", "Organized art", "Quality projects"),
        leisureActivities = listOf("Health activities", "Professional development", "Organized relaxation", "Service work"),

        lifeThemes = listOf("Work mastery", "Health discipline", "Service excellence", "Routine perfection"),
        soulPurpose = "To achieve work mastery and model disciplined service",
        karmaLessons = listOf("Rest", "Flexibility", "Self-care", "Work-life balance"),
        spiritualGifts = listOf("Healing discipline", "Service dedication", "Work wisdom"),

        homeStyle = "Organized, clean, functional, health-conscious, structured",
        familyRole = "The responsible worker, health leader, service provider",
        domesticNeeds = listOf("Home office", "Organized systems", "Health equipment", "Structure"),

        socialStyle = "Professional connections, health networks, service circles",
        communicationStrengths = listOf("Professional clarity", "Health knowledge", "Service focus"),
        networkingApproach = "Professional service networks, health communities, quality circles",
        friendshipStyle = "Work friends, health-conscious connections, professional relationships"
    )

    private fun capricorn7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 7,

        strengths = listOf("Committed partnerships", "Serious relationships", "Professional partnerships", "Loyal bonding"),
        challenges = listOf("Attracts older/serious partners", "Relationship rigidity", "Emotional distance", "Traditional expectations"),
        motivations = listOf("Serious commitment", "Professional partnerships", "Legacy relationships", "Stable bonds"),
        talents = listOf("Partnership building", "Professional connections", "Committed relating", "Serious bonding"),
        coreTraits = listOf("Seriously partnered", "Professionally connected", "Committed", "Traditional in relationships"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through serious partnerships and professional relationships",

        careerFields = listOf(
            "Business partnerships", "Professional consulting", "Contract law",
            "Marriage counseling", "Business mediation", "Professional services", "Partnership consulting"
        ),
        businessIdeas = listOf(
            "Professional partnership firm",
            "Business consulting partnership",
            "Serious relationship coaching",
            "Contract services",
            "Professional mediation",
            "Partnership development consulting",
            "Business matchmaking",
            "Executive partnership services"
        ),
        workStyle = "Professional partnerships, serious collaborations, traditional approach",
        idealWorkEnvironment = "Professional partnerships, established firms, traditional business",
        leadershipStyle = "Leads through partnerships, builds professional alliances",

        loveStyle = "Very serious about relationships, traditional commitment, seeks stability",
        romanticNeeds = listOf("Commitment", "Stability", "Maturity", "Seriousness", "Long-term vision"),
        idealPartnerTraits = listOf("Mature", "Responsible", "Ambitious", "Committed", "Stable", "Professional"),
        relationshipChallenges = listOf("Emotional walls", "Work-relationship balance", "Traditional expectations", "Rigidity"),
        dealbreakers = listOf("Immaturity", "Non-commitment", "Irresponsibility", "Instability"),

        moneyApproach = "Earns through professional partnerships, serious consulting, traditional business",
        incomeStreams = listOf(
            "Partnership profits", "Professional consulting", "Business services",
            "Partnership fees", "Professional relationships", "Traditional business"
        ),
        spendingTendencies = "Spends on quality partnerships, professional image, traditional items",
        wealthBuildingTips = listOf(
            "Build professional partnerships",
            "Create traditional business alliances",
            "Invest in partnership ventures",
            "Leverage professional relationships"
        ),

        learningStyle = "Learns through professional partnerships, serious relationships",
        educationApproach = "Partnership education, professional relationship training, traditional learning",
        skillDevelopment = listOf("Partnership skills", "Professional relating", "Business connections", "Commitment"),
        mentalStrengths = listOf("Partnership strategy", "Professional thinking", "Commitment intelligence"),

        healthFocus = listOf("Kidneys", "Lower back", "Partnership stress", "Balance"),
        wellnessActivities = listOf(
            "Partner workouts", "Golf", "Structured exercise", "Couples wellness",
            "Traditional fitness", "Balanced activities"
        ),
        stressManagement = "Professional partnerships, serious relationships, structured bonding",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Skin"),

        hobbySuggestions = listOf(
            "Professional networking", "Partnership activities", "Traditional couples hobbies",
            "Business associations", "Serious relationship building"
        ),
        creativeOutlets = listOf("Partnership projects", "Professional collaboration", "Traditional arts"),
        leisureActivities = listOf("Professional events", "Partnership time", "Traditional dating", "Business networking"),

        lifeThemes = listOf("Serious commitment", "Professional partnerships", "Traditional relationships", "Loyal bonding"),
        soulPurpose = "To build lasting partnerships and model committed relationships",
        karmaLessons = listOf("Emotional openness", "Flexibility in relating", "Spontaneity", "Warmth"),
        spiritualGifts = listOf("Commitment power", "Partnership wisdom", "Loyal heart"),

        homeStyle = "Traditional, partner-focused, professional entertaining, quality",
        familyRole = "The committed partner, relationship model, traditional spouse",
        domesticNeeds = listOf("Partner space", "Professional entertaining", "Traditional elegance"),

        socialStyle = "Professional partnerships, serious relationships, traditional social circles",
        communicationStrengths = listOf("Professional relating", "Serious communication", "Commitment clarity"),
        networkingApproach = "Professional partnerships, traditional networking, serious connections",
        friendshipStyle = "Professional friendships, serious bonds, committed relationships"
    )

    private fun capricorn8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 8,

        strengths = listOf("Financial mastery", "Transformational discipline", "Resource management", "Crisis control"),
        challenges = listOf("Control issues", "Fear of vulnerability", "Power rigidity", "Emotional walls"),
        motivations = listOf("Financial power", "Resource control", "Transformation mastery", "Deep achievement"),
        talents = listOf("Investment expertise", "Crisis management", "Resource building", "Power strategy"),
        coreTraits = listOf("Financially powerful", "Transformationally disciplined", "Resource master", "Crisis leader"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through financial power and transformational achievement",

        careerFields = listOf(
            "Investment banking", "Estate planning", "Tax law", "Insurance",
            "Financial planning", "Crisis management", "Wealth management", "Corporate restructuring"
        ),
        businessIdeas = listOf(
            "Investment management firm",
            "Estate planning service",
            "Financial restructuring consulting",
            "Wealth preservation company",
            "Crisis management consulting",
            "Tax optimization service",
            "Legacy financial planning",
            "Corporate transformation consulting"
        ),
        workStyle = "Strategic with resources, disciplined transformation, power-focused",
        idealWorkEnvironment = "Financial institutions, established firms, power positions",
        leadershipStyle = "Leads through financial expertise, manages crises with discipline",

        loveStyle = "Serious about intimacy, traditional about shared resources, committed deeply",
        romanticNeeds = listOf("Deep commitment", "Financial compatibility", "Emotional maturity", "Power balance"),
        idealPartnerTraits = listOf("Financially responsible", "Emotionally mature", "Committed", "Stable", "Deep"),
        relationshipChallenges = listOf("Control issues", "Emotional walls", "Power struggles", "Vulnerability fear"),
        dealbreakers = listOf("Financial irresponsibility", "Emotional immaturity", "Instability", "Superficiality"),

        moneyApproach = "Strategic investments, other people's money management, wealth building",
        incomeStreams = listOf(
            "Investment returns", "Estate management", "Financial consulting",
            "Tax services", "Wealth management fees", "Corporate finance"
        ),
        spendingTendencies = "Invests strategically, spends on power symbols, quality legacy items",
        wealthBuildingTips = listOf(
            "Master investment and wealth management",
            "Build expertise in estate and tax planning",
            "Create legacy financial structures",
            "Leverage other people's resources professionally"
        ),

        learningStyle = "Deep financial learning, transformational education, strategic study",
        educationApproach = "Finance degrees, investment certifications, tax law, estate planning",
        skillDevelopment = listOf("Financial mastery", "Investment strategy", "Crisis management", "Power intelligence"),
        mentalStrengths = listOf("Strategic depth", "Financial analysis", "Crisis clarity"),

        healthFocus = listOf("Reproductive health", "Elimination system", "Chronic conditions", "Deep health"),
        wellnessActivities = listOf(
            "Structured exercise", "Yoga", "Meditation", "Traditional wellness",
            "Preventive care", "Deep healing practices"
        ),
        stressManagement = "Financial planning, strategic achievement, structured transformation",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Investment studying", "Financial planning", "Estate research",
            "Strategic games", "Power dynamics study", "Legacy building"
        ),
        creativeOutlets = listOf("Financial writing", "Strategic planning", "Transformation documentation"),
        leisureActivities = listOf("Financial research", "Investment analysis", "Estate planning", "Strategic thinking"),

        lifeThemes = listOf("Financial power", "Resource mastery", "Transformation discipline", "Legacy wealth"),
        soulPurpose = "To achieve financial mastery and build lasting resource legacy",
        karmaLessons = listOf("Surrender", "Vulnerability", "Sharing power", "Emotional openness"),
        spiritualGifts = listOf("Financial wisdom", "Transformation endurance", "Resource stewardship"),

        homeStyle = "Private, quality, traditional, financially sound, structured",
        familyRole = "The financial leader, resource manager, legacy builder",
        domesticNeeds = listOf("Privacy", "Financial security", "Quality", "Control"),

        socialStyle = "Private, selective, financially focused, power-conscious",
        communicationStrengths = listOf("Financial authority", "Strategic depth", "Crisis clarity"),
        networkingApproach = "Professional financial networks, power circles, strategic connections",
        friendshipStyle = "Deep bonds, financially aligned friends, power relationships"
    )

    private fun capricorn9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 9,

        strengths = listOf("Philosophical discipline", "Structured learning", "Traditional beliefs", "Academic achievement"),
        challenges = listOf("Dogmatic beliefs", "Rigid philosophy", "Traditional limitations", "Serious about fun"),
        motivations = listOf("Higher education", "Philosophical mastery", "Traditional wisdom", "Academic recognition"),
        talents = listOf("Academic excellence", "Traditional teaching", "Structured philosophy", "Professional education"),
        coreTraits = listOf("Philosophically serious", "Academically ambitious", "Traditionally wise", "Structured believer"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through academic achievement and traditional wisdom",

        careerFields = listOf(
            "University professor", "Academic administration", "Traditional education",
            "Law", "Publishing", "Philosophy", "Professional teaching", "Academic research"
        ),
        businessIdeas = listOf(
            "Academic consulting firm",
            "Professional education company",
            "Traditional publishing house",
            "Educational institution",
            "Professional certification programs",
            "Academic coaching service",
            "Structured learning platform",
            "Traditional wisdom school"
        ),
        workStyle = "Academic excellence, structured learning, traditional approach, professional teaching",
        idealWorkEnvironment = "Universities, traditional institutions, established education, hierarchical",
        leadershipStyle = "Academic authority, traditional teaching, professional education leadership",

        loveStyle = "Seeks educated partners, values shared beliefs, traditional relationships",
        romanticNeeds = listOf("Intellectual compatibility", "Shared values", "Educational respect", "Traditional commitment"),
        idealPartnerTraits = listOf("Educated", "Wise", "Traditional", "Ambitious", "Cultured"),
        relationshipChallenges = listOf("Philosophical rigidity", "Over-seriousness", "Traditional expectations", "Judgment"),
        dealbreakers = listOf("Lack of education", "Conflicting core beliefs", "Frivolousness", "Anti-traditional"),

        moneyApproach = "Earns through education, traditional professions, professional teaching",
        incomeStreams = listOf(
            "Academic salary", "Publishing royalties", "Professional teaching",
            "Consulting fees", "Educational services", "Traditional professions"
        ),
        spendingTendencies = "Spends on education, books, traditional travel, quality learning",
        wealthBuildingTips = listOf(
            "Build academic career systematically",
            "Create educational products and services",
            "Leverage professional credentials",
            "Develop traditional expertise income"
        ),

        learningStyle = "Traditional education, structured learning, academic excellence",
        educationApproach = "Advanced degrees, traditional universities, professional certifications",
        skillDevelopment = listOf("Academic expertise", "Professional teaching", "Traditional wisdom", "Philosophical depth"),
        mentalStrengths = listOf("Philosophical structure", "Academic thinking", "Traditional wisdom"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),
        wellnessActivities = listOf(
            "Walking", "Hiking", "Golf", "Yoga", "Structured fitness",
            "Traditional wellness", "Academic sports"
        ),
        stressManagement = "Structured learning, academic achievement, traditional practices",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Academic study", "Traditional travel", "Philosophy reading",
            "Cultural education", "Language learning", "Historical research"
        ),
        creativeOutlets = listOf("Academic writing", "Traditional arts", "Philosophical expression", "Educational content"),
        leisureActivities = listOf("Educational travel", "Academic conferences", "Traditional culture", "Philosophical discussion"),

        lifeThemes = listOf("Academic mastery", "Traditional wisdom", "Philosophical structure", "Higher learning"),
        soulPurpose = "To achieve academic excellence and teach traditional wisdom",
        karmaLessons = listOf("Open-mindedness", "Flexibility in beliefs", "Playful learning", "Non-judgment"),
        spiritualGifts = listOf("Traditional wisdom", "Academic intelligence", "Philosophical depth"),

        homeStyle = "Library, traditional, cultural items, quality, academic environment",
        familyRole = "The educator, wise one, traditional teacher, academic achiever",
        domesticNeeds = listOf("Library space", "Study area", "Traditional decor", "Academic resources"),

        socialStyle = "Academic circles, traditional networks, professional education groups",
        communicationStrengths = listOf("Academic authority", "Traditional wisdom", "Philosophical clarity"),
        networkingApproach = "Academic networks, professional education circles, traditional connections",
        friendshipStyle = "Academic friends, traditional relationships, educated circles"
    )

    private fun capricorn11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 11,

        strengths = listOf("Professional networking", "Goal achievement", "Organized groups", "Strategic friendships"),
        challenges = listOf("Selective friendships", "Serious social life", "Goal obsession", "Status-focused groups"),
        motivations = listOf("Professional goals", "Status achievement", "Network building", "Organized success"),
        talents = listOf("Professional networking", "Goal setting", "Group organization", "Strategic connections"),
        coreTraits = listOf("Professionally networked", "Goal-oriented", "Strategically social", "Status-conscious"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through professional networks and goal achievement",

        careerFields = listOf(
            "Professional associations", "Network management", "Goal coaching",
            "Community leadership", "Professional organizing", "Strategic consulting", "Association management"
        ),
        businessIdeas = listOf(
            "Professional networking platform",
            "Goal achievement coaching",
            "Business association management",
            "Strategic networking consulting",
            "Professional community building",
            "Executive networking service",
            "Goal-setting programs",
            "Professional organization consulting"
        ),
        workStyle = "Professional networking, goal-focused, organized approach, strategic connections",
        idealWorkEnvironment = "Professional associations, established organizations, networked settings",
        leadershipStyle = "Leads professional groups, organizes networks strategically",

        loveStyle = "Meets partners through professional networks, values shared goals",
        romanticNeeds = listOf("Shared goals", "Professional compatibility", "Friendship foundation", "Ambition"),
        idealPartnerTraits = listOf("Ambitious", "Professional", "Goal-oriented", "Socially appropriate", "Connected"),
        relationshipChallenges = listOf("Work-social-romance balance", "Status focus", "Friendship vs romance"),
        dealbreakers = listOf("Lack of ambition", "Poor social image", "No goals", "Irresponsibility"),

        moneyApproach = "Earns through professional networks, goal achievement, organized ventures",
        incomeStreams = listOf(
            "Network income", "Professional associations", "Goal coaching",
            "Consulting fees", "Professional services", "Strategic connections"
        ),
        spendingTendencies = "Spends on professional networking, goal tools, status items, quality groups",
        wealthBuildingTips = listOf(
            "Leverage professional networks systematically",
            "Set and achieve financial goals",
            "Build professional association income",
            "Create network-based ventures"
        ),

        learningStyle = "Professional group learning, goal-oriented education, network study",
        educationApproach = "Professional development, networking education, goal-setting courses",
        skillDevelopment = listOf("Professional networking", "Goal achievement", "Group leadership", "Strategic thinking"),
        mentalStrengths = listOf("Strategic networking", "Goal clarity", "Organizational thinking"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Bone health"),
        wellnessActivities = listOf(
            "Group fitness", "Professional sports leagues", "Walking", "Structured exercise",
            "Professional wellness programs", "Golf"
        ),
        stressManagement = "Professional networking, goal achievement, organized activities",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Professional associations", "Goal-oriented hobbies", "Business networking",
            "Strategic games", "Professional clubs", "Achievement tracking"
        ),
        creativeOutlets = listOf("Professional projects", "Goal documentation", "Network building", "Strategic planning"),
        leisureActivities = listOf("Professional networking events", "Goal planning", "Association activities", "Strategic socializing"),

        lifeThemes = listOf("Professional networking", "Goal mastery", "Strategic friendships", "Organized achievement"),
        soulPurpose = "To achieve goals through professional networks and strategic connections",
        karmaLessons = listOf("Casual friendships", "Spontaneity", "Non-status socializing", "Playful connections"),
        spiritualGifts = listOf("Goal manifestation", "Network wisdom", "Strategic intelligence"),

        homeStyle = "Professional entertaining space, goal-focused, organized, quality networking area",
        familyRole = "The networker, goal setter, professional connector, achievement model",
        domesticNeeds = listOf("Entertaining space", "Home office", "Professional environment", "Organization"),

        socialStyle = "Professional networking, selective friendships, goal-oriented social life",
        communicationStrengths = listOf("Professional networking", "Goal articulation", "Strategic communication"),
        networkingApproach = "Systematic professional networking, strategic connections, quality over quantity",
        friendshipStyle = "Professional friendships, goal-aligned friends, quality connections"
    )

    private fun capricorn12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Capricorn",
        houseNumber = 12,

        strengths = listOf("Hidden discipline", "Spiritual structure", "Behind-scenes leadership", "Private achievement"),
        challenges = listOf("Hidden fears", "Unconscious rigidity", "Self-sabotage", "Isolation"),
        motivations = listOf("Spiritual mastery", "Hidden achievement", "Private discipline", "Unconscious control"),
        talents = listOf("Behind-scenes work", "Spiritual discipline", "Hidden leadership", "Private strength"),
        coreTraits = listOf("Privately disciplined", "Spiritually structured", "Hidden achiever", "Secretly ambitious"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden discipline and spiritual achievement",

        careerFields = listOf(
            "Behind-scenes management", "Spiritual counseling", "Hospital administration",
            "Research", "Private consulting", "Retreat management", "Institutional chaplaincy"
        ),
        businessIdeas = listOf(
            "Behind-scenes consulting",
            "Spiritual retreat center",
            "Private coaching practice",
            "Research consulting",
            "Institutional support services",
            "Anonymous charity work",
            "Spiritual structure programs",
            "Hidden leadership consulting"
        ),
        workStyle = "Behind-scenes leadership, private discipline, spiritual approach, hidden work",
        idealWorkEnvironment = "Private, institutional, behind-scenes, spiritual, structured solitude",
        leadershipStyle = "Leads from behind, hidden strength, spiritual authority",

        loveStyle = "Private about love, traditional spirituality, serious about soul connections",
        romanticNeeds = listOf("Privacy", "Spiritual depth", "Emotional maturity", "Hidden understanding"),
        idealPartnerTraits = listOf("Spiritually mature", "Private", "Understanding", "Deep", "Patient"),
        relationshipChallenges = listOf("Hidden walls", "Fear of vulnerability", "Unconscious patterns", "Isolation"),
        dealbreakers = listOf("Spiritual immaturity", "Invasion of privacy", "Superficiality", "Drama"),

        moneyApproach = "Earns through behind-scenes work, spiritual services, private consulting",
        incomeStreams = listOf(
            "Private consulting", "Spiritual services", "Research income",
            "Behind-scenes work", "Institutional positions", "Anonymous ventures"
        ),
        spendingTendencies = "Spends on spiritual growth, private retreats, quality solitude, hidden investments",
        wealthBuildingTips = listOf(
            "Build behind-scenes expertise",
            "Create private consulting practice",
            "Invest in spiritual and institutional ventures",
            "Develop hidden income streams"
        ),

        learningStyle = "Private study, spiritual discipline, behind-scenes learning, structured meditation",
        educationApproach = "Spiritual studies, psychology, behind-scenes training, institutional learning",
        skillDevelopment = listOf("Spiritual discipline", "Private expertise", "Hidden strength", "Institutional knowledge"),
        mentalStrengths = listOf("Deep wisdom", "Spiritual structure", "Hidden clarity"),

        healthFocus = listOf("Feet", "Immune system", "Chronic conditions", "Spiritual health"),
        wellnessActivities = listOf(
            "Yoga", "Meditation", "Walking", "Spiritual practices",
            "Private exercise", "Structured wellness", "Traditional healing"
        ),
        stressManagement = "Solitude, spiritual practice, structured meditation, private achievement",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Meditation", "Spiritual study", "Private research", "Solitude activities",
            "Traditional practices", "Behind-scenes hobbies", "Institutional volunteering"
        ),
        creativeOutlets = listOf("Spiritual art", "Private writing", "Hidden creativity", "Meditative expression"),
        leisureActivities = listOf("Retreats", "Meditation", "Private study", "Spiritual practices", "Solitude"),

        lifeThemes = listOf("Hidden discipline", "Spiritual mastery", "Private achievement", "Unconscious structure"),
        soulPurpose = "To achieve spiritual mastery through hidden discipline and behind-scenes service",
        karmaLessons = listOf("Surrender", "Vulnerability", "Release control", "Emotional flow"),
        spiritualGifts = listOf("Spiritual endurance", "Hidden wisdom", "Disciplined soul"),

        homeStyle = "Private sanctuary, spiritual space, traditional meditation area, structured retreat",
        familyRole = "The hidden strength, spiritual guide, private provider, behind-scenes support",
        domesticNeeds = listOf("Privacy", "Meditation space", "Spiritual environment", "Structured solitude"),

        socialStyle = "Very private, spiritual circles only, behind-scenes presence",
        communicationStrengths = listOf("Spiritual wisdom", "Hidden authority", "Structured depth"),
        networkingApproach = "Private connections, spiritual networks, institutional relationships",
        friendshipStyle = "Few deep spiritual friends, private bonds, serious connections"
    )
}
