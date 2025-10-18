package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Gemini Placement Attributes
 * Curious, communicative, versatile identity
 */
object SunInGeminiAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> gemini1stHouse()
            2 -> gemini2ndHouse()
            3 -> gemini3rdHouse()
            4 -> gemini4thHouse()
            5 -> gemini5thHouse()
            6 -> gemini6thHouse()
            7 -> gemini7thHouse()
            8 -> gemini8thHouse()
            9 -> gemini9thHouse()
            10 -> gemini10thHouse()
            11 -> gemini11thHouse()
            12 -> gemini12thHouse()
            else -> null
        }
    }

    private fun gemini1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 1,

        strengths = listOf("Quick wit", "Adaptability", "Communication skills", "Curiosity", "Versatility"),
        challenges = listOf("Scattered energy", "Restlessness", "Superficiality", "Inconsistency"),
        motivations = listOf("Learning", "Communication", "Variety", "Mental stimulation"),
        talents = listOf("Writing", "Speaking", "Networking", "Multi-tasking", "Quick learning"),
        coreTraits = listOf("Curious", "Talkative", "Intelligent", "Adaptable", "Youthful"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Communicative, curious, appears youthful and intellectually vibrant",

        careerFields = listOf(
            "Journalism", "Writing", "Teaching", "Sales", "Marketing",
            "Public relations", "Social media", "Broadcasting", "Translation"
        ),
        businessIdeas = listOf(
            "Content creation agency",
            "Copywriting services",
            "Podcast network",
            "Social media consulting",
            "Language tutoring platform",
            "Newsletter business",
            "Communication coaching",
            "Multi-platform media company"
        ),
        workStyle = "Multitasking, variety-seeking, needs mental stimulation and communication",
        idealWorkEnvironment = "Dynamic, communicative, variety of tasks, networking opportunities",
        leadershipStyle = "Communicative, adaptable, leads through information sharing and networking",

        loveStyle = "Intellectual connection first, playful, needs mental stimulation",
        romanticNeeds = listOf("Conversation", "Mental stimulation", "Variety", "Freedom to communicate"),
        idealPartnerTraits = listOf("Intelligent", "Communicative", "Curious", "Witty", "Adaptable"),
        relationshipChallenges = listOf("Emotional superficiality", "Need for variety", "Restlessness"),
        dealbreakers = listOf("Boring conversations", "Closed-mindedness", "Communication barriers", "Routine"),

        moneyApproach = "Earns through communication, writing, teaching, multiple income streams",
        incomeStreams = listOf(
            "Writing", "Speaking", "Teaching", "Consulting", "Sales",
            "Social media", "Multiple side hustles"
        ),
        spendingTendencies = "Spends on books, courses, gadgets, communication tools, variety",
        wealthBuildingTips = listOf(
            "Monetize communication skills",
            "Build multiple income streams",
            "Network for opportunities",
            "Leverage versatility"
        ),

        learningStyle = "Quick, varied, learns through reading and conversation",
        educationApproach = "Multiple subjects, short courses, self-directed, conversational",
        skillDevelopment = listOf("Communication", "Writing", "Languages", "Networking", "Technology"),
        mentalStrengths = listOf("Quick thinking", "Adaptability", "Information processing", "Wit"),

        healthFocus = listOf("Nervous system", "Lungs", "Arms", "Hands", "Shoulders"),
        wellnessActivities = listOf(
            "Walking", "Cycling", "Dance", "Yoga", "Breathing exercises",
            "Varied workouts", "Sports with coordination"
        ),
        stressManagement = "Talking it out, journaling, learning new things, variety of activities",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Reading", "Writing", "Podcasting", "Learning languages", "Social activities",
            "Short trips", "Puzzles", "Communication games"
        ),
        creativeOutlets = listOf("Writing", "Blogging", "Vlogging", "Storytelling", "Social media content"),
        leisureActivities = listOf("Conversations", "Short trips", "Reading", "Social events", "Learning"),

        lifeThemes = listOf("Communication", "Learning", "Versatility", "Connection", "Curiosity"),
        soulPurpose = "To communicate, connect, and share information with the world",
        karmaLessons = listOf("Depth over breadth", "Emotional depth", "Commitment", "Follow-through"),
        spiritualGifts = listOf("Communication ability", "Intellectual curiosity", "Adaptability"),

        homeStyle = "Light, airy, books everywhere, communication friendly",
        familyRole = "The communicator, storyteller, connector, information hub",
        domesticNeeds = listOf("Reading space", "Good lighting", "Communication tools", "Variety"),

        socialStyle = "Chatty, friendly, connector, social butterfly",
        communicationStrengths = listOf("Articulation", "Wit", "Storytelling", "Active listening"),
        networkingApproach = "Natural networker, connects people, conversational approach",
        friendshipStyle = "Many friends, variety of social circles, intellectual connections"
    )

    private fun gemini2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 2,

        strengths = listOf("Multiple income sources", "Financial versatility", "Communication income", "Quick money moves"),
        challenges = listOf("Financial inconsistency", "Scattered resources", "Too many ventures"),
        motivations = listOf("Financial variety", "Intellectual value", "Income flexibility"),
        talents = listOf("Sales", "Negotiation", "Multiple hustles", "Financial communication"),
        coreTraits = listOf("Financially versatile", "Multiple earner", "Communication valued", "Resourceful"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through versatile earning and communication value",

        careerFields = listOf(
            "Sales", "Copywriting", "Marketing", "Financial writing", "Trading",
            "Consulting", "Teaching", "Communication services", "Multiple ventures"
        ),
        businessIdeas = listOf(
            "Copywriting business",
            "Multiple side hustles",
            "Sales consulting",
            "Financial blogging",
            "Communication courses",
            "Marketing agency",
            "Trading education",
            "Freelance writing portfolio"
        ),
        workStyle = "Multiple income streams, flexible, communication-based earning",
        idealWorkEnvironment = "Varied income opportunities, communication-focused, flexible",
        leadershipStyle = "Leads through financial communication and versatile thinking",

        loveStyle = "Values shared intellectual interests and financial discussions",
        romanticNeeds = listOf("Intellectual values", "Financial flexibility", "Communicative partnership"),
        idealPartnerTraits = listOf("Financially savvy", "Communicative", "Versatile", "Intellectually curious"),
        relationshipChallenges = listOf("Financial inconsistency", "Too scattered with money", "Value instability"),
        dealbreakers = listOf("Financial rigidity", "Poor communication about money", "Boring financial approach"),

        moneyApproach = "Multiple income streams, earns through communication, flexible approach",
        incomeStreams = listOf(
            "Writing income", "Sales commissions", "Teaching", "Consulting",
            "Multiple side projects", "Communication services", "Trading"
        ),
        spendingTendencies = "Spends on books, courses, gadgets, communication tools, variety",
        wealthBuildingTips = listOf(
            "Diversify income sources",
            "Leverage communication skills",
            "Stay flexible with opportunities",
            "Network for income leads"
        ),

        learningStyle = "Learns about money through reading, courses, and conversations",
        educationApproach = "Financial education, sales training, multiple learning sources",
        skillDevelopment = listOf("Sales skills", "Financial communication", "Negotiation", "Versatility"),
        mentalStrengths = listOf("Quick financial thinking", "Versatile money ideas", "Communication value"),

        healthFocus = listOf("Neck", "Throat", "Shoulders", "Money stress on nervous system"),
        wellnessActivities = listOf(
            "Walking while thinking about money", "Varied exercises", "Breathing work",
            "Shoulder exercises", "Communication about stress"
        ),
        stressManagement = "Talking about finances, learning about money, diversifying income",
        bodyAreas = listOf("Neck", "Throat", "Shoulders", "Vocal cords"),

        hobbySuggestions = listOf(
            "Financial podcasts", "Money books", "Sales games", "Trading simulations",
            "Value research", "Financial conversations", "Multiple hobbies"
        ),
        creativeOutlets = listOf("Financial writing", "Money blogging", "Value communication", "Sales content"),
        leisureActivities = listOf("Financial learning", "Money discussions", "Value exploration", "Income research"),

        lifeThemes = listOf("Financial versatility", "Communication value", "Income variety", "Resource flexibility"),
        soulPurpose = "To earn through communication and model financial versatility",
        karmaLessons = listOf("Financial focus", "Value consistency", "Money depth", "Resource commitment"),
        spiritualGifts = listOf("Financial communication", "Income versatility", "Value articulation"),

        homeStyle = "Comfortable variety, books on finance, communication friendly",
        familyRole = "The financial communicator, earner, resourceful one",
        domesticNeeds = listOf("Work variety", "Communication space", "Financial flexibility"),

        socialStyle = "Values diverse connections, attracts through wit and communication",
        communicationStrengths = listOf("Financial articulation", "Value communication", "Sales ability"),
        networkingApproach = "Multiple networks for income, conversational value exchange",
        friendshipStyle = "Values intellectual and financially curious friends"
    )

    private fun gemini3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 3,

        strengths = listOf("Natural communicator", "Quick mind", "Writing ability", "Versatile thinking", "Networking"),
        challenges = listOf("Mental restlessness", "Scattered thinking", "Superficial knowledge", "Inconsistent communication"),
        motivations = listOf("Learning everything", "Communication mastery", "Mental stimulation", "Connection"),
        talents = listOf("Writing", "Speaking", "Quick learning", "Multitasking", "Information gathering"),
        coreTraits = listOf("Intellectually curious", "Communicative", "Quick-witted", "Versatile thinker", "Connector"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through communication excellence and intellectual versatility",

        careerFields = listOf(
            "Professional writing", "Journalism", "Teaching", "Publishing", "Broadcasting",
            "Social media", "Content creation", "Communications", "Translation"
        ),
        businessIdeas = listOf(
            "Content creation empire",
            "Writing services",
            "Communication coaching",
            "Publishing company",
            "Podcast network",
            "Social media agency",
            "Newsletter platform",
            "Language services"
        ),
        workStyle = "Multiple projects, communication-focused, varied tasks, networking",
        idealWorkEnvironment = "Dynamic, communication-rich, varied, networking opportunities",
        leadershipStyle = "Leads through communication, information sharing, networking",

        loveStyle = "Mental connection paramount, needs conversation and intellectual play",
        romanticNeeds = listOf("Constant communication", "Intellectual stimulation", "Variety in conversation", "Mental connection"),
        idealPartnerTraits = listOf("Articulate", "Intelligent", "Curious", "Communicative", "Versatile"),
        relationshipChallenges = listOf("Over-talking", "Mental restlessness", "Need for variety", "Emotional superficiality"),
        dealbreakers = listOf("Poor communication", "Intellectual dullness", "Conversation barriers", "Mental incompatibility"),

        moneyApproach = "Earns through communication, writing, teaching, networking",
        incomeStreams = listOf(
            "Writing fees", "Speaking engagements", "Teaching income", "Content creation",
            "Communication consulting", "Publishing", "Social media"
        ),
        spendingTendencies = "Spends on books, courses, tech, communication tools, variety of interests",
        wealthBuildingTips = listOf(
            "Build communication brand",
            "Multiple writing income streams",
            "Leverage networking",
            "Create content assets"
        ),

        learningStyle = "Quick, varied, reads everything, learns through conversation",
        educationApproach = "Multiple subjects, short courses, self-directed, conversational learning",
        skillDevelopment = listOf("Advanced writing", "Public speaking", "Multiple languages", "Communication tech"),
        mentalStrengths = listOf("Quick processing", "Versatile thinking", "Information synthesis", "Wit"),

        healthFocus = listOf("Nervous system", "Lungs", "Shoulders", "Arms", "Hands", "Mental health"),
        wellnessActivities = listOf(
            "Walking", "Cycling", "Breathing exercises", "Yoga", "Varied activities",
            "Communication about health", "Mental wellness practices"
        ),
        stressManagement = "Talking, writing, learning, varied activities, mental breaks",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Writing", "Reading everything", "Podcasting", "Blogging", "Learning languages",
            "Social media", "Short trips", "Conversation clubs"
        ),
        creativeOutlets = listOf("Writing in multiple forms", "Blogging", "Vlogging", "Storytelling", "Content creation"),
        leisureActivities = listOf("Reading", "Conversations", "Short trips", "Learning", "Social activities"),

        lifeThemes = listOf("Communication mastery", "Intellectual curiosity", "Versatile learning", "Connection"),
        soulPurpose = "To master communication and connect people through information",
        karmaLessons = listOf("Depth of knowledge", "Focused communication", "Emotional expression", "Follow-through"),
        spiritualGifts = listOf("Communication genius", "Intellectual versatility", "Connection ability"),

        homeStyle = "Library-like, communication central, light and airy, books everywhere",
        familyRole = "The communicator, storyteller, information hub, connector",
        domesticNeeds = listOf("Library space", "Communication tech", "Good lighting", "Variety"),

        socialStyle = "Social butterfly, connector, conversationalist, network hub",
        communicationStrengths = listOf("Articulation", "Wit", "Storytelling", "Information sharing", "Versatility"),
        networkingApproach = "Natural networker, connects everyone, conversation-based",
        friendshipStyle = "Many friends, diverse circles, intellectual connections, sibling-like bonds"
    )

    private fun gemini4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 4,

        strengths = listOf("Communicative home", "Intellectual family", "Versatile roots", "Youthful family energy"),
        challenges = listOf("Scattered home energy", "Emotional superficiality", "Restless roots", "Communication conflicts"),
        motivations = listOf("Intellectual home base", "Communicative family", "Varied domestic life"),
        talents = listOf("Family communication", "Home networking", "Domestic versatility", "Family storytelling"),
        coreTraits = listOf("Intellectually rooted", "Communicative core", "Versatile foundation", "Youthful spirit"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through communicative home and intellectual roots",

        careerFields = listOf(
            "Home-based writing", "Family business", "Real estate communication", "Home education",
            "Domestic consulting", "Family therapy", "Home publishing", "Genealogy research"
        ),
        businessIdeas = listOf(
            "Home-based content creation",
            "Family communication coaching",
            "Real estate writing",
            "Home education platform",
            "Domestic blog",
            "Family history services",
            "Home office consulting",
            "Domestic variety business"
        ),
        workStyle = "Works from home, family business, communicative base, varied domestic projects",
        idealWorkEnvironment = "Home office, family involvement, communication-friendly, flexible",
        leadershipStyle = "Leads family through communication and intellectual guidance",

        loveStyle = "Needs intellectually stimulating partner for family life",
        romanticNeeds = listOf("Home communication", "Family intellectual connection", "Domestic variety"),
        idealPartnerTraits = listOf("Family communicative", "Intellectually curious", "Domestically flexible", "Conversational"),
        relationshipChallenges = listOf("Home restlessness", "Emotional communication gaps", "Domestic inconsistency"),
        dealbreakers = listOf("Silent home", "Family communication barriers", "Domestic rigidity", "Emotional unavailability"),

        moneyApproach = "Earns through home-based communication, family business, domestic versatility",
        incomeStreams = listOf(
            "Home-based writing", "Family business", "Domestic consulting", "Home education",
            "Real estate communication", "Family services", "Home office work"
        ),
        spendingTendencies = "Spends on home library, communication tech, family education, domestic variety",
        wealthBuildingTips = listOf(
            "Build home-based income",
            "Family communication business",
            "Domestic versatility ventures",
            "Home office optimization"
        ),

        learningStyle = "Learns about family, emotions, home through reading and communication",
        educationApproach = "Home education, family learning, emotional intelligence through books",
        skillDevelopment = listOf("Family communication", "Emotional articulation", "Domestic skills", "Home business"),
        mentalStrengths = listOf("Family intelligence", "Emotional communication", "Domestic versatility"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health through communication", "Home environment"),
        wellnessActivities = listOf(
            "Home workouts", "Family activities", "Communicative wellness",
            "Varied domestic routines", "Home yoga"
        ),
        stressManagement = "Talking with family, home journaling, domestic variety, emotional expression",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home reading", "Family communication projects", "Genealogy research",
            "Domestic blogging", "Home library curation", "Family storytelling"
        ),
        creativeOutlets = listOf("Family writing", "Home blogging", "Domestic storytelling", "Genealogy projects"),
        leisureActivities = listOf("Home reading", "Family conversations", "Domestic variety", "Home learning"),

        lifeThemes = listOf("Communicative home", "Intellectual roots", "Family connection", "Domestic versatility"),
        soulPurpose = "To create communicative family foundation and intellectual home base",
        karmaLessons = listOf("Emotional depth", "Family commitment", "Home stability", "Deep roots"),
        spiritualGifts = listOf("Family communication", "Emotional articulation", "Domestic intelligence"),

        homeStyle = "Library-like, communication-friendly, light and varied, intellectual atmosphere",
        familyRole = "The family communicator, storyteller, information keeper, connector",
        domesticNeeds = listOf("Home library", "Communication space", "Variety in home", "Family gathering areas"),

        socialStyle = "Home is communication hub, family-oriented social life",
        communicationStrengths = listOf("Family communication", "Emotional articulation", "Domestic intelligence"),
        networkingApproach = "Through family, home gatherings, domestic circles",
        friendshipStyle = "Friends as family, communicative home welcome"
    )

    private fun gemini5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 5,

        strengths = listOf("Creative communication", "Playful wit", "Versatile creativity", "Intellectual romance"),
        challenges = listOf("Romantic restlessness", "Creative scattered energy", "Playful superficiality"),
        motivations = listOf("Creative expression", "Romantic variety", "Intellectual play", "Expressive freedom"),
        talents = listOf("Creative writing", "Witty performance", "Playful communication", "Versatile arts"),
        coreTraits = listOf("Creatively communicative", "Playfully intellectual", "Romantically curious", "Expressively versatile"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through creative communication and intellectual play",

        careerFields = listOf(
            "Creative writing", "Entertainment", "Arts communication", "Performance", "Children's education",
            "Creative content", "Playful media", "Romance writing", "Games industry"
        ),
        businessIdeas = listOf(
            "Creative writing services",
            "Entertainment blog",
            "Playful content creation",
            "Children's books",
            "Romance writing",
            "Creative communication coaching",
            "Entertainment journalism",
            "Game writing"
        ),
        workStyle = "Creative variety, playful communication, expressive freedom, multiple projects",
        idealWorkEnvironment = "Creative, communicative, playful, varied, expressive",
        leadershipStyle = "Inspires through creative communication and playful intelligence",

        loveStyle = "Intellectual romance, playful communication, needs variety and conversation",
        romanticNeeds = listOf("Constant conversation", "Intellectual stimulation", "Playful banter", "Romantic variety"),
        idealPartnerTraits = listOf("Witty", "Communicative", "Playful", "Intellectually stimulating", "Versatile"),
        relationshipChallenges = listOf("Romantic restlessness", "Need for variety", "Emotional superficiality", "Flirtatiousness"),
        dealbreakers = listOf("Boring conversations", "No playfulness", "Intellectual dullness", "Communication barriers"),

        moneyApproach = "Earns through creative communication, entertainment, playful content",
        incomeStreams = listOf(
            "Creative writing", "Entertainment income", "Content creation", "Performance",
            "Children's education", "Playful media", "Romance writing"
        ),
        spendingTendencies = "Spends on creative tools, entertainment, dates, hobbies, variety of fun",
        wealthBuildingTips = listOf(
            "Monetize creative communication",
            "Build entertainment brand",
            "Multiple creative income streams",
            "Leverage playful content"
        ),

        learningStyle = "Playful learning, creative exploration, learns through fun and games",
        educationApproach = "Creative education, playful courses, varied artistic learning",
        skillDevelopment = listOf("Creative writing", "Performance", "Playful communication", "Artistic versatility"),
        mentalStrengths = listOf("Creative thinking", "Playful wit", "Intellectual romance", "Expressive intelligence"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy", "Playful vitality"),
        wellnessActivities = listOf(
            "Dance", "Playful sports", "Creative movement", "Varied activities",
            "Intellectual games", "Communicative wellness"
        ),
        stressManagement = "Creative expression, playful communication, romantic conversation, variety",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Creative writing", "Playful hobbies", "Romance novels", "Entertainment",
            "Communication games", "Varied arts", "Dating adventures"
        ),
        creativeOutlets = listOf("Writing in many forms", "Playful content", "Creative communication", "Expressive arts"),
        leisureActivities = listOf("Creative dates", "Entertainment", "Playful conversations", "Romantic variety"),

        lifeThemes = listOf("Creative communication", "Playful expression", "Intellectual romance", "Versatile creativity"),
        soulPurpose = "To express creativity through communication and inspire playful intelligence",
        karmaLessons = listOf("Creative depth", "Romantic commitment", "Emotional expression", "Focused play"),
        spiritualGifts = listOf("Creative communication", "Playful spirit", "Intellectual romance"),

        homeStyle = "Creative spaces, books and art, playful atmosphere, communication-friendly",
        familyRole = "The creative one, playful spirit, entertainer, storyteller",
        domesticNeeds = listOf("Creative space", "Communication tools", "Playful environment", "Variety"),

        socialStyle = "Playfully social, creative conversations, entertaining presence",
        communicationStrengths = listOf("Creative expression", "Playful wit", "Romantic communication", "Entertaining"),
        networkingApproach = "Through creative circles, playful connections, entertainment networks",
        friendshipStyle = "Playful friendships, creative collaborations, intellectual fun"
    )

    private fun gemini6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 6,

        strengths = listOf("Versatile work skills", "Communication service", "Quick learning at work", "Multi-tasking ability"),
        challenges = listOf("Work scattered energy", "Routine boredom", "Nervous health issues", "Job hopping"),
        motivations = listOf("Work variety", "Service communication", "Skill versatility", "Mental work"),
        talents = listOf("Multiple skills", "Work communication", "Quick adaptation", "Service versatility"),
        coreTraits = listOf("Versatile worker", "Communicative service", "Quick learner", "Multi-talented"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through versatile work and communication service",

        careerFields = listOf(
            "Administrative work", "Communications", "Customer service", "Teaching", "Healthcare communication",
            "Service writing", "Multiple roles", "Work coordination", "Office management"
        ),
        businessIdeas = listOf(
            "Service communication business",
            "Virtual assistant services",
            "Multi-skilled consulting",
            "Work efficiency coaching",
            "Health communication",
            "Service writing",
            "Multiple service offerings",
            "Work variety business"
        ),
        workStyle = "Variety of tasks, communication-based, multi-tasking, quick learning",
        idealWorkEnvironment = "Varied tasks, communication-rich, mental stimulation, flexibility",
        leadershipStyle = "Leads through communication and versatile service example",

        loveStyle = "Attracts through work wit and communication skills",
        romanticNeeds = listOf("Intellectual partnership", "Communication about routines", "Work understanding"),
        idealPartnerTraits = listOf("Hardworking", "Communicative", "Health-conscious", "Versatile"),
        relationshipChallenges = listOf("Work obsession with variety", "Nervous stress", "Routine restlessness"),
        dealbreakers = listOf("Poor work ethic", "No communication", "Rigid routines", "Mental dullness"),

        moneyApproach = "Earns through varied services, communication work, multiple skills",
        incomeStreams = listOf(
            "Service work", "Communication services", "Multiple jobs", "Consulting",
            "Teaching", "Administrative work", "Varied skills income"
        ),
        spendingTendencies = "Spends on health info, work tools, communication tech, variety of services",
        wealthBuildingTips = listOf(
            "Leverage multiple skills",
            "Build service communication business",
            "Create efficiency products",
            "Monetize work knowledge"
        ),

        learningStyle = "Learns about work, health, service through reading and variety",
        educationApproach = "Multiple certifications, varied training, communication courses",
        skillDevelopment = listOf("Multiple work skills", "Health knowledge", "Service communication", "Efficiency methods"),
        mentalStrengths = listOf("Work versatility", "Quick adaptation", "Service intelligence", "Multi-tasking"),

        healthFocus = listOf("Nervous system", "Lungs", "Intestines", "Mental health", "Stress from variety"),
        wellnessActivities = listOf(
            "Varied exercises", "Walking", "Breathing work", "Yoga", "Mental health practices",
            "Communication about health", "Multiple wellness approaches"
        ),
        stressManagement = "Talking about stress, variety of relaxation, mental breaks, journaling",
        bodyAreas = listOf("Intestines", "Digestive system", "Nervous system", "Shoulders"),

        hobbySuggestions = listOf(
            "Learning about health", "Work skill development", "Service hobbies",
            "Communication projects", "Multiple interests", "Efficiency research"
        ),
        creativeOutlets = listOf("Work writing", "Service communication", "Health blogging", "Efficiency content"),
        leisureActivities = listOf("Learning about work", "Health reading", "Service volunteering", "Variety of activities"),

        lifeThemes = listOf("Work versatility", "Service communication", "Health learning", "Skill variety"),
        soulPurpose = "To serve through versatile communication and inspire work efficiency",
        karmaLessons = listOf("Work focus", "Routine appreciation", "Health consistency", "Service depth"),
        spiritualGifts = listOf("Service communication", "Work versatility", "Health intelligence"),

        homeStyle = "Organized variety, health info, work-friendly, communication space",
        familyRole = "The multi-tasker, service provider, health communicator, work example",
        domesticNeeds = listOf("Home office variety", "Health space", "Communication tools", "Organized flexibility"),

        socialStyle = "Connects through work, service networks, health communities",
        communicationStrengths = listOf("Work communication", "Service articulation", "Health information", "Efficiency talk"),
        networkingApproach = "Professional variety networks, service circles, work connections",
        friendshipStyle = "Work friends, service buddies, health-conscious connections"
    )

    private fun gemini7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 7,

        strengths = listOf("Communicative partnerships", "Intellectual connections", "Versatile relationships", "Partnership flexibility"),
        challenges = listOf("Restless in partnerships", "Multiple relationships", "Superficial connections", "Commitment inconsistency"),
        motivations = listOf("Intellectual partnership", "Communication connection", "Relationship variety", "Mental companionship"),
        talents = listOf("Partnership communication", "Relationship networking", "Intellectual bonding", "Versatile relating"),
        coreTraits = listOf("Partnership communicator", "Intellectually connected", "Versatile partner", "Relationship curious"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through communicative partnerships and intellectual connections",

        careerFields = listOf(
            "Partnership communication", "Relationship consulting", "Mediation", "Public relations",
            "Sales partnerships", "Communication coaching", "Networking services", "Partnership writing"
        ),
        businessIdeas = listOf(
            "Partnership communication business",
            "Relationship coaching",
            "Communication mediation",
            "Networking consulting",
            "Partnership writing",
            "Relationship blogging",
            "Communication couples therapy",
            "Partnership variety ventures"
        ),
        workStyle = "Partnership-based, communicative collaborations, versatile connections",
        idealWorkEnvironment = "Partnership-oriented, communication-rich, networking, flexible",
        leadershipStyle = "Leads partnerships through communication and intellectual connection",

        loveStyle = "Intellectual connection paramount, needs conversation and mental stimulation",
        romanticNeeds = listOf("Constant communication", "Intellectual stimulation", "Variety in relating", "Mental partnership"),
        idealPartnerTraits = listOf("Communicative", "Intelligent", "Curious", "Versatile", "Articulate"),
        relationshipChallenges = listOf("Restlessness", "Need for variety", "Emotional superficiality", "Commitment inconsistency"),
        dealbreakers = listOf("Poor communication", "Intellectual dullness", "Rigid partnership", "Boring conversations"),

        moneyApproach = "Earns through partnerships, communication services, networking, consulting",
        incomeStreams = listOf(
            "Partnership profits", "Communication consulting", "Networking services", "Relationship coaching",
            "Sales partnerships", "Mediation fees", "Partnership writing"
        ),
        spendingTendencies = "Spends on partner, relationship variety, communication tools, social activities",
        wealthBuildingTips = listOf(
            "Create communication partnerships",
            "Build networking business",
            "Leverage relationship skills",
            "Multiple partnership ventures"
        ),

        learningStyle = "Learns through partnerships, collaborative study, intellectual exchange",
        educationApproach = "Partnership learning, communication courses, relationship studies",
        skillDevelopment = listOf("Partnership communication", "Networking", "Mediation", "Intellectual bonding"),
        mentalStrengths = listOf("Partnership intelligence", "Communication thinking", "Relationship versatility"),

        healthFocus = listOf("Kidneys", "Lower back", "Partnership stress", "Communication health"),
        wellnessActivities = listOf(
            "Partner workouts", "Communicative wellness", "Varied couple activities",
            "Social fitness", "Partner yoga"
        ),
        stressManagement = "Partner communication, relationship talks, intellectual connection, variety",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner activities", "Communication hobbies", "Intellectual partnerships",
            "Social variety", "Relationship reading", "Networking events"
        ),
        creativeOutlets = listOf("Partnership writing", "Relationship blogging", "Communication projects", "Collaborative art"),
        leisureActivities = listOf("Partner conversations", "Social events", "Intellectual dates", "Networking"),

        lifeThemes = listOf("Communicative partnerships", "Intellectual connections", "Relationship variety", "Mental companionship"),
        soulPurpose = "To create communicative partnerships and inspire intellectual connections",
        karmaLessons = listOf("Partnership depth", "Commitment", "Emotional connection", "Relationship focus"),
        spiritualGifts = listOf("Partnership communication", "Intellectual bonding", "Relationship versatility"),

        homeStyle = "Partnership communication spaces, social areas, intellectual atmosphere",
        familyRole = "The partnership communicator, relationship connector, social coordinator",
        domesticNeeds = listOf("Communication space", "Social areas", "Partnership flexibility", "Intellectual environment"),

        socialStyle = "Partnership-oriented, communicative connections, social butterfly couple",
        communicationStrengths = listOf("Partnership communication", "Intellectual dialogue", "Relationship articulation"),
        networkingApproach = "Through partnerships, intellectual circles, communication networks",
        friendshipStyle = "Partner is best friend, intellectual equals, communicative connections"
    )

    private fun gemini8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 8,

        strengths = listOf("Psychological communication", "Financial versatility", "Transformation learning", "Deep curiosity"),
        challenges = listOf("Superficial depth", "Scattered transformation", "Nervous intensity", "Information overwhelm"),
        motivations = listOf("Deep learning", "Psychological understanding", "Financial communication", "Transformative knowledge"),
        talents = listOf("Psychological writing", "Financial communication", "Research versatility", "Transformation teaching"),
        coreTraits = listOf("Psychologically curious", "Financially communicative", "Transformatively intellectual", "Deeply versatile"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through psychological communication and intellectual transformation",

        careerFields = listOf(
            "Psychology writing", "Financial journalism", "Research", "Investigative journalism",
            "Death education", "Transformation coaching", "Tax communication", "Deep research"
        ),
        businessIdeas = listOf(
            "Psychology blog",
            "Financial education",
            "Research services",
            "Transformation writing",
            "Investigation consulting",
            "Death communication",
            "Tax writing",
            "Deep knowledge business"
        ),
        workStyle = "Deep research, psychological communication, financial versatility, intense learning",
        idealWorkEnvironment = "Research-based, psychological, financially communicative, transformative",
        leadershipStyle = "Leads through psychological knowledge and transformative communication",

        loveStyle = "Intellectually intimate, psychologically curious, needs deep conversation",
        romanticNeeds = listOf("Deep communication", "Psychological understanding", "Intimate conversation", "Transformative dialogue"),
        idealPartnerTraits = listOf("Psychologically aware", "Communicative", "Financially open", "Intellectually deep"),
        relationshipChallenges = listOf("Superficial depth", "Too much analysis", "Communication about intimacy", "Nervous intensity"),
        dealbreakers = listOf("Psychological closedness", "Communication avoidance", "Superficial intimacy", "Financial secrecy"),

        moneyApproach = "Earns through research, psychology writing, financial communication, deep knowledge",
        incomeStreams = listOf(
            "Research income", "Psychology writing", "Financial education", "Investigation fees",
            "Transformation coaching", "Deep knowledge teaching", "Tax communication"
        ),
        spendingTendencies = "Spends on research materials, psychology courses, financial education, deep learning",
        wealthBuildingTips = listOf(
            "Monetize deep knowledge",
            "Build research business",
            "Financial communication income",
            "Transformation teaching"
        ),

        learningStyle = "Deep research, psychological study, learns through investigation and communication",
        educationApproach = "Psychology education, financial courses, research training, transformation studies",
        skillDevelopment = listOf("Psychology knowledge", "Research skills", "Financial communication", "Deep analysis"),
        mentalStrengths = listOf("Deep thinking", "Psychological understanding", "Research ability", "Transformative intelligence"),

        healthFocus = listOf("Reproductive organs", "Nervous intensity", "Psychological health", "Stress from depth"),
        wellnessActivities = listOf(
            "Deep breathing", "Psychological practices", "Transformative wellness",
            "Research relaxation", "Nervous system care"
        ),
        stressManagement = "Deep communication, psychological understanding, research, transformative learning",
        bodyAreas = listOf("Reproductive organs", "Colon", "Nervous system"),

        hobbySuggestions = listOf(
            "Psychology research", "Financial learning", "Investigation hobbies",
            "Deep reading", "Transformation study", "Intimate communication"
        ),
        creativeOutlets = listOf("Psychology writing", "Financial blogging", "Research communication", "Transformation content"),
        leisureActivities = listOf("Deep research", "Psychology reading", "Financial study", "Transformative learning"),

        lifeThemes = listOf("Psychological communication", "Deep learning", "Financial understanding", "Transformative knowledge"),
        soulPurpose = "To communicate deep truths and transform through psychological understanding",
        karmaLessons = listOf("Depth commitment", "Emotional depth", "Psychological grounding", "Transformation focus"),
        spiritualGifts = listOf("Psychological communication", "Deep curiosity", "Transformative intelligence"),

        homeStyle = "Research library, psychological space, deep privacy, communication sanctuary",
        familyRole = "The psychologist, researcher, deep thinker, transformation guide",
        domesticNeeds = listOf("Research space", "Privacy", "Deep communication areas", "Psychological library"),

        socialStyle = "Selective depth connections, psychological circles, research networks",
        communicationStrengths = listOf("Psychological articulation", "Deep communication", "Research clarity", "Transformation talk"),
        networkingApproach = "Deep connections, psychology circles, research networks, transformation communities",
        friendshipStyle = "Few deep connections, psychological bonds, research friendships"
    )

    private fun gemini9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 9,

        strengths = listOf("Philosophical communication", "Teaching ability", "Learning versatility", "Travel writing"),
        challenges = listOf("Scattered beliefs", "Superficial philosophy", "Restless exploration", "Too many interests"),
        motivations = listOf("Learning everything", "Teaching variety", "Philosophical exploration", "Global communication"),
        talents = listOf("Teaching multiple subjects", "Travel writing", "Philosophical communication", "Language learning"),
        coreTraits = listOf("Philosophically curious", "Teaching versatile", "Globally communicative", "Intellectually expansive"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through philosophical communication and expansive learning",

        careerFields = listOf(
            "Teaching", "Travel writing", "Publishing", "Philosophy communication", "Language teaching",
            "Global journalism", "Education", "Cultural communication", "International media"
        ),
        businessIdeas = listOf(
            "Educational platform",
            "Travel blog",
            "Philosophy courses",
            "Language teaching",
            "Publishing company",
            "Global communication",
            "Cultural education",
            "Teaching multiple subjects"
        ),
        workStyle = "Teaching variety, global communication, philosophical exploration, expansive learning",
        idealWorkEnvironment = "Educational, global, communicative, philosophical, varied",
        leadershipStyle = "Teaches through versatile communication and philosophical exploration",

        loveStyle = "Seeks intellectually expansive partners, needs philosophical conversation",
        romanticNeeds = listOf("Philosophical dialogue", "Learning together", "Travel communication", "Intellectual expansion"),
        idealPartnerTraits = listOf("Philosophically curious", "Communicative", "Globally minded", "Intellectually expansive", "Teaching spirit"),
        relationshipChallenges = listOf("Philosophical restlessness", "Too many interests", "Travel inconsistency", "Belief scattered"),
        dealbreakers = listOf("Narrow-mindedness", "Poor communication", "Intellectual rigidity", "No curiosity"),

        moneyApproach = "Earns through teaching, writing, publishing, global communication",
        incomeStreams = listOf(
            "Teaching income", "Writing fees", "Publishing", "Travel writing",
            "Language teaching", "Philosophy courses", "Global communication"
        ),
        spendingTendencies = "Spends on books, travel, courses, global experiences, communication tools",
        wealthBuildingTips = listOf(
            "Build teaching business",
            "Create educational content",
            "Publish books",
            "Global communication income"
        ),

        learningStyle = "Expansive, varied, learns through travel and global communication",
        educationApproach = "Multiple subjects, global education, philosophical studies, language learning",
        skillDevelopment = listOf("Teaching skills", "Languages", "Philosophical communication", "Global understanding"),
        mentalStrengths = listOf("Expansive thinking", "Philosophical versatility", "Global perspective", "Teaching ability"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Nervous system from too much learning"),
        wellnessActivities = listOf(
            "Walking", "Travel fitness", "Varied exercises", "Global wellness",
            "Philosophical practices", "Communication wellness"
        ),
        stressManagement = "Learning, teaching, travel planning, philosophical conversation, variety",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Reading philosophy", "Travel planning", "Learning languages", "Teaching",
            "Global communication", "Cultural exploration", "Publishing hobbies"
        ),
        creativeOutlets = listOf("Travel writing", "Philosophy blogging", "Teaching content", "Cultural communication"),
        leisureActivities = listOf("Reading", "Travel", "Learning", "Teaching", "Philosophical conversations"),

        lifeThemes = listOf("Philosophical communication", "Expansive learning", "Global teaching", "Cultural versatility"),
        soulPurpose = "To teach and communicate philosophical truths through global exploration",
        karmaLessons = listOf("Philosophical depth", "Belief commitment", "Learning focus", "Grounded wisdom"),
        spiritualGifts = listOf("Teaching ability", "Philosophical communication", "Global perspective"),

        homeStyle = "Global library, books from everywhere, philosophical atmosphere, communication central",
        familyRole = "The teacher, philosopher, traveler, global communicator",
        domesticNeeds = listOf("Library space", "Global decor", "Communication tools", "Travel planning area"),

        socialStyle = "Global friendships, philosophical circles, teaching networks",
        communicationStrengths = listOf("Teaching", "Philosophical articulation", "Global communication", "Cultural understanding"),
        networkingApproach = "Global networks, philosophical circles, teaching communities, cultural connections",
        friendshipStyle = "Global friends, intellectual equals, philosophical companions, teaching buddies"
    )

    private fun gemini10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 10,

        strengths = listOf("Communication career", "Versatile professional", "Public speaking", "Media presence"),
        challenges = listOf("Career restlessness", "Multiple career paths", "Professional scattered energy", "Job hopping"),
        motivations = listOf("Communication success", "Versatile achievement", "Public voice", "Career variety"),
        talents = listOf("Professional communication", "Media skills", "Public versatility", "Career networking"),
        coreTraits = listOf("Professionally communicative", "Career versatile", "Publicly articulate", "Reputation flexible"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through communication career and public versatility",

        careerFields = listOf(
            "Media", "Journalism", "Public relations", "Broadcasting", "Marketing executive",
            "Communications director", "Publishing executive", "Social media executive", "Content strategy"
        ),
        businessIdeas = listOf(
            "Media company",
            "Communication agency",
            "Publishing house",
            "PR firm",
            "Content strategy business",
            "Broadcasting network",
            "Marketing consulting",
            "Multiple media ventures"
        ),
        workStyle = "Public communication, versatile career, media presence, networking executive",
        idealWorkEnvironment = "High-level communication role, media presence, public visibility, versatile",
        leadershipStyle = "Leads through communication and public versatility",

        loveStyle = "Career communication focus, seeks partner who respects professional variety",
        romanticNeeds = listOf("Career understanding", "Communication partnership", "Professional flexibility", "Intellectual support"),
        idealPartnerTraits = listOf("Career supportive", "Communicative", "Professionally versatile", "Intellectually curious"),
        relationshipChallenges = listOf("Work communication obsession", "Career restlessness", "Public priority", "Professional variety"),
        dealbreakers = listOf("Career sabotage", "Poor communication", "Professional rigidity", "Intellectual dullness"),

        moneyApproach = "Earns through public communication, media, versatile professional services",
        incomeStreams = listOf(
            "Executive salary", "Media fees", "Speaking engagements", "Consulting",
            "Publishing income", "Communication services", "Multiple ventures"
        ),
        spendingTendencies = "Spends on professional image, communication tools, media presence, career variety",
        wealthBuildingTips = listOf(
            "Build communication brand",
            "Leverage public presence",
            "Create media empire",
            "Multiple professional income streams"
        ),

        learningStyle = "Professional education, communication training, public learning",
        educationApproach = "Communication degrees, media training, public speaking, professional development",
        skillDevelopment = listOf("Public speaking", "Media skills", "Professional communication", "Career networking"),
        mentalStrengths = listOf("Public thinking", "Career versatility", "Communication strategy", "Professional intelligence"),

        healthFocus = listOf("Knees", "Bones", "Skin", "Career stress on nervous system"),
        wellnessActivities = listOf(
            "Professional fitness", "Communication wellness", "Public health practices",
            "Career stress management", "Versatile wellness"
        ),
        stressManagement = "Public communication, career variety, professional networking, media engagement",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Nervous system"),

        hobbySuggestions = listOf(
            "Professional communication", "Media hobbies", "Public speaking",
            "Career networking", "Industry learning", "Publishing projects"
        ),
        creativeOutlets = listOf("Professional writing", "Media content", "Public communication", "Industry blogging"),
        leisureActivities = listOf("Industry events", "Professional networking", "Media engagement", "Career learning"),

        lifeThemes = listOf("Communication career", "Public versatility", "Professional networking", "Media presence"),
        soulPurpose = "To achieve through communication and inspire through public versatility",
        karmaLessons = listOf("Career focus", "Professional depth", "Work-life balance", "Reputation consistency"),
        spiritualGifts = listOf("Public communication", "Professional versatility", "Career intelligence"),

        homeStyle = "Professional communication space, media-friendly, status versatile, public-ready",
        familyRole = "The communicator, professional success, public figure, career example",
        domesticNeeds = listOf("Home office", "Media space", "Professional tools", "Communication central"),

        socialStyle = "Professional networking, public presence, industry communication",
        communicationStrengths = listOf("Public speaking", "Professional articulation", "Media communication", "Industry networking"),
        networkingApproach = "Professional circles, media networks, public communication, industry connections",
        friendshipStyle = "Professional relationships, media friends, industry connections"
    )

    private fun gemini11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 11,

        strengths = listOf("Social networking", "Friend communication", "Group versatility", "Collective intelligence"),
        challenges = listOf("Scattered friendships", "Too many social circles", "Superficial group bonds", "Social restlessness"),
        motivations = listOf("Social connection", "Friend variety", "Group communication", "Network building"),
        talents = listOf("Social media", "Networking", "Group communication", "Friend connecting"),
        coreTraits = listOf("Social butterfly", "Friend connector", "Group communicator", "Network versatile"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through social networking and friend communication",

        careerFields = listOf(
            "Social media", "Community management", "Networking services", "Group communication",
            "Event coordination", "Online communities", "Social innovation", "Network marketing"
        ),
        businessIdeas = listOf(
            "Social media agency",
            "Networking platform",
            "Community communication",
            "Group events business",
            "Friend-matching service",
            "Social innovation company",
            "Network consulting",
            "Community content"
        ),
        workStyle = "Social networking, group communication, community building, versatile connections",
        idealWorkEnvironment = "Social, communicative, networked, group-oriented, varied",
        leadershipStyle = "Leads groups through communication and social networking",

        loveStyle = "Friends first, social connection important, intellectual group romance",
        romanticNeeds = listOf("Friendship foundation", "Social compatibility", "Group acceptance", "Communication variety"),
        idealPartnerTraits = listOf("Socially communicative", "Friend-like", "Intellectually curious", "Network-minded", "Group friendly"),
        relationshipChallenges = listOf("Friend vs lover confusion", "Social priority", "Group distraction", "Friendship restlessness"),
        dealbreakers = listOf("Social isolation", "Poor communication", "Friend dislike", "Group incompatibility"),

        moneyApproach = "Earns through networks, social media, community ventures, group communication",
        incomeStreams = listOf(
            "Social media income", "Networking services", "Community management", "Group consulting",
            "Event coordination", "Network marketing", "Social innovation"
        ),
        spendingTendencies = "Spends on friends, social activities, communication tools, group events",
        wealthBuildingTips = listOf(
            "Leverage network",
            "Build social media business",
            "Create community ventures",
            "Monetize friendships ethically"
        ),

        learningStyle = "Social learning, group study, peer communication, network education",
        educationApproach = "Group courses, social learning, online communities, friend study",
        skillDevelopment = listOf("Social media", "Networking", "Group communication", "Community building"),
        mentalStrengths = listOf("Social intelligence", "Network thinking", "Group versatility", "Friend communication"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Nervous system from social overstimulation"),
        wellnessActivities = listOf(
            "Group fitness", "Social sports", "Friend activities", "Community wellness",
            "Network health", "Varied group exercises"
        ),
        stressManagement = "Friend communication, social connection, group activities, network engagement",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Nervous system"),

        hobbySuggestions = listOf(
            "Social media", "Group hobbies", "Friend activities", "Networking events",
            "Community volunteering", "Social clubs", "Group learning"
        ),
        creativeOutlets = listOf("Social media content", "Group projects", "Friend collaborations", "Community communication"),
        leisureActivities = listOf("Friend hangouts", "Social events", "Group outings", "Network gatherings"),

        lifeThemes = listOf("Social networking", "Friend communication", "Group versatility", "Community connection"),
        soulPurpose = "To connect people through communication and build diverse social networks",
        karmaLessons = listOf("Friendship depth", "Group commitment", "Social focus", "One-on-one intimacy"),
        spiritualGifts = listOf("Social communication", "Network building", "Friend connection"),

        homeStyle = "Social gathering space, communication-friendly, group-ready, network central",
        familyRole = "The social connector, friend bringer, communication hub, network builder",
        domesticNeeds = listOf("Gathering space", "Communication tech", "Social areas", "Friend accommodation"),

        socialStyle = "Natural networker, social butterfly, group communicator, friend connector",
        communicationStrengths = listOf("Social articulation", "Group communication", "Network building", "Friend connecting"),
        networkingApproach = "Natural networking, diverse circles, communicative connections, group building",
        friendshipStyle = "Many friends, diverse circles, intellectual connections, communicative bonds"
    )

    private fun gemini12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Gemini",
        houseNumber = 12,

        strengths = listOf("Hidden communication", "Spiritual learning", "Psychic curiosity", "Unconscious knowledge"),
        challenges = listOf("Scattered spirituality", "Hidden anxiety", "Unconscious restlessness", "Spiritual superficiality"),
        motivations = listOf("Spiritual understanding", "Hidden knowledge", "Unconscious communication", "Psychic learning"),
        talents = listOf("Dream interpretation", "Spiritual writing", "Psychic communication", "Hidden research"),
        coreTraits = listOf("Spiritually curious", "Hidden intellectual", "Psychically communicative", "Unconsciously versatile"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden communication and spiritual curiosity",

        careerFields = listOf(
            "Spiritual writing", "Dream interpretation", "Psychology", "Hidden research",
            "Spiritual education", "Behind-scenes communication", "Meditation teaching", "Psychic services"
        ),
        businessIdeas = listOf(
            "Spiritual blog",
            "Dream interpretation services",
            "Hidden knowledge courses",
            "Spiritual writing",
            "Psychology communication",
            "Behind-scenes consulting",
            "Meditation content",
            "Psychic communication"
        ),
        workStyle = "Behind-scenes communication, spiritual learning, hidden research, quiet versatility",
        idealWorkEnvironment = "Private, spiritual, research-based, quiet communication, solitude",
        leadershipStyle = "Leads from behind through spiritual communication and hidden knowledge",

        loveStyle = "Hidden communication, spiritual connection, psychic understanding",
        romanticNeeds = listOf("Spiritual dialogue", "Hidden understanding", "Psychic communication", "Quiet connection"),
        idealPartnerTraits = listOf("Spiritually curious", "Communicative", "Psychically sensitive", "Understanding", "Patient"),
        relationshipChallenges = listOf("Hidden anxiety", "Unconscious communication", "Spiritual restlessness", "Secret scattered energy"),
        dealbreakers = listOf("Spiritual closedness", "Communication avoidance", "Psychic insensitivity", "No privacy"),

        moneyApproach = "Earns through spiritual writing, hidden services, behind-scenes communication",
        incomeStreams = listOf(
            "Spiritual writing", "Dream services", "Psychology communication", "Hidden research",
            "Spiritual education", "Behind-scenes work", "Meditation teaching"
        ),
        spendingTendencies = "Spends on spiritual learning, retreats, books, hidden knowledge, quiet tools",
        wealthBuildingTips = listOf(
            "Monetize spiritual communication",
            "Build hidden knowledge business",
            "Spiritual writing income",
            "Behind-scenes consulting"
        ),

        learningStyle = "Intuitive, spiritual, learns through meditation and dreams",
        educationApproach = "Spiritual studies, psychology, dream work, hidden knowledge, quiet learning",
        skillDevelopment = listOf("Spiritual communication", "Dream interpretation", "Psychic skills", "Hidden research"),
        mentalStrengths = listOf("Intuitive thinking", "Spiritual understanding", "Psychic curiosity", "Unconscious knowledge"),

        healthFocus = listOf("Feet", "Immune system", "Nervous anxiety", "Spiritual health"),
        wellnessActivities = listOf(
            "Meditation", "Gentle yoga", "Spiritual practices", "Dream work",
            "Quiet walks", "Breathing exercises", "Solitude wellness"
        ),
        stressManagement = "Meditation, spiritual learning, quiet communication, dream journaling, solitude",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Nervous system"),

        hobbySuggestions = listOf(
            "Spiritual reading", "Dream journaling", "Meditation", "Hidden learning",
            "Psychic development", "Quiet hobbies", "Spiritual writing"
        ),
        creativeOutlets = listOf("Spiritual writing", "Dream art", "Psychic communication", "Hidden creativity"),
        leisureActivities = listOf("Spiritual retreats", "Meditation", "Dream work", "Quiet learning", "Solitude"),

        lifeThemes = listOf("Hidden communication", "Spiritual learning", "Psychic curiosity", "Unconscious knowledge"),
        soulPurpose = "To communicate spiritual truths and explore hidden knowledge",
        karmaLessons = listOf("Conscious awareness", "Grounded communication", "Spiritual focus", "Anxiety release"),
        spiritualGifts = listOf("Psychic communication", "Spiritual curiosity", "Hidden knowledge", "Dream wisdom"),

        homeStyle = "Spiritual library, quiet sanctuary, meditation space, private communication",
        familyRole = "The spiritual guide, hidden thinker, quiet communicator, dream interpreter",
        domesticNeeds = listOf("Meditation space", "Spiritual library", "Privacy", "Quiet communication areas"),

        socialStyle = "Private, spiritual circles, hidden connections, quiet networking",
        communicationStrengths = listOf("Spiritual articulation", "Psychic communication", "Dream interpretation", "Hidden wisdom"),
        networkingApproach = "Spiritual networks, hidden circles, quiet connections, private communities",
        friendshipStyle = "Few spiritual friends, psychic bonds, hidden connections, quiet understanding"
    )
}