package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Gemini Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Gemini: Mutable Air - Curious, communicative, adaptable, intellectual, versatile
 *
 * Moon in Gemini = Emotional need for variety, mental processing of feelings, communicative emotions
 */
object MoonInGeminiAttributes {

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
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 1,

        strengths = listOf("Emotionally versatile", "Quick wit", "Adaptable feelings", "Curious nature", "Expressive emotions"),
        challenges = listOf("Emotional inconsistency", "Overthinking feelings", "Scattered emotions", "Restlessness"),
        motivations = listOf("Mental stimulation", "Variety in experiences", "Communication", "Learning constantly"),
        talents = listOf("Verbal expression of feelings", "Quick emotional adaptation", "Social intelligence", "Multi-tasking emotions"),
        coreTraits = listOf("Mentally agile", "Emotionally curious", "Communicative", "Adaptable", "Restless"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions expressed through words and ideas, changeable moods, curious about feelings",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Journalism", "Writing", "Teaching", "Public relations",
            "Social media management", "Communications", "Podcasting", "Translation",
            "Sales", "Customer service", "Broadcasting", "Content creation"
        ),
        businessIdeas = listOf(
            "Content writing agency",
            "Podcast network",
            "Social media consulting",
            "Communication coaching",
            "Language tutoring service",
            "Newsletter business",
            "Virtual assistant services",
            "Multi-niche blog platform"
        ),
        workStyle = "Needs variety and mental stimulation, thrives on communication, multi-tasks well",
        idealWorkEnvironment = "Dynamic, allows for multiple projects, social interaction, flexible schedule",
        leadershipStyle = "Leads through communication and adaptability, shares information freely",

        // LOVE & RELATIONSHIPS
        loveStyle = "Communicative, needs mental connection, variety in romance, emotionally changeable",
        romanticNeeds = listOf("Intellectual stimulation", "Good conversation", "Variety", "Mental connection", "Playfulness"),
        idealPartnerTraits = listOf("Intelligent", "Communicative", "Witty", "Adaptable", "Curious", "Socially active"),
        relationshipChallenges = listOf("Emotional inconsistency", "Need for variety", "Overthinking relationship", "Detachment"),
        dealbreakers = listOf("Boring conversations", "Mental stagnation", "Possessiveness", "Lack of communication"),

        // MONEY & FINANCES
        moneyApproach = "Earns through communication and ideas, multiple income streams, varied approach to money",
        incomeStreams = listOf(
            "Multiple freelance gigs", "Writing income", "Teaching fees",
            "Social media work", "Communication consulting", "Side hustles"
        ),
        spendingTendencies = "Impulsive purchases on books, courses, gadgets, communication tools",
        wealthBuildingTips = listOf(
            "Leverage multiple skills",
            "Create diverse income streams",
            "Monetize communication skills",
            "Focus scattered energy on profitable niches"
        ),

        // LEARNING & GROWTH
        learningStyle = "Quick learner, needs variety, learns through conversation and reading",
        educationApproach = "Multi-subject interest, prefers short courses, learns continuously",
        skillDevelopment = listOf("Communication mastery", "Quick information processing", "Adaptability", "Social skills"),
        mentalStrengths = listOf("Quick thinking", "Verbal intelligence", "Pattern recognition", "Information synthesis"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Nervous system", "Lungs", "Arms/hands", "Shoulders", "Anxiety management"),
        wellnessActivities = listOf(
            "Walking while talking", "Social sports", "Dance classes",
            "Yoga for calming mind", "Breathing exercises", "Varied exercise routines"
        ),
        stressManagement = "Talking it out, journaling, learning something new, variety in activities",
        bodyAreas = listOf("Lungs", "Arms", "Hands", "Shoulders", "Nervous system"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Reading multiple books", "Blogging", "Podcasting", "Learning languages",
            "Social clubs", "Writing", "Public speaking", "Trivia games"
        ),
        creativeOutlets = listOf("Writing stories", "Social media content", "Podcasting", "Journalism"),
        leisureActivities = listOf("Conversations", "Reading", "Short trips", "Social gatherings"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Communication", "Adaptability", "Curiosity", "Connection"),
        soulPurpose = "To communicate feelings and ideas, connect people through words",
        karmaLessons = listOf("Emotional consistency", "Depth over breadth", "Listening fully", "Commitment"),
        spiritualGifts = listOf("Mental flexibility", "Communication power", "Emotional intelligence", "Adaptability"),

        // HOME & FAMILY
        homeStyle = "Books everywhere, communication hub, versatile spaces, mentally stimulating",
        familyRole = "The communicator, information sharer, curious family member",
        domesticNeeds = listOf("Good wifi", "Reading nooks", "Variety in decor", "Social space"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Social butterfly, loves conversation, many acquaintances",
        communicationStrengths = listOf("Articulate", "Quick wit", "Adaptable messaging", "Active listening"),
        networkingApproach = "Natural networker, connects people, curious about everyone",
        friendshipStyle = "Many friends, values conversation, prefers variety over depth"
    )

    private fun gemini2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 2,

        strengths = listOf("Multiple income sources", "Versatile earning skills", "Communicative about money", "Adaptable finances"),
        challenges = listOf("Scattered financial focus", "Inconsistent earnings", "Impulsive spending on ideas"),
        motivations = listOf("Financial variety", "Earning through communication", "Intellectual property value"),
        talents = listOf("Monetizing ideas", "Multiple skill sets", "Financial adaptability"),
        coreTraits = listOf("Financially curious", "Versatile earner", "Values ideas", "Communicative about money"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions tied to financial variety and intellectual value, changeable money moods",

        careerFields = listOf(
            "Freelance writing", "Multiple part-time jobs", "Sales communication",
            "Financial journalism", "Voice work", "Translation services",
            "Teaching multiple subjects", "Content creation for pay"
        ),
        businessIdeas = listOf(
            "Multi-niche content site",
            "Freelance writing portfolio",
            "Communication skills courses",
            "Financial newsletter",
            "Voice-over services",
            "Translation agency",
            "Digital product creation",
            "Multiple side hustles platform"
        ),
        workStyle = "Needs variety in earning, values intellectual property, communicative about finances",
        idealWorkEnvironment = "Flexible income sources, allows for multiple projects, values communication",
        leadershipStyle = "Leads through financial communication and diverse value creation",

        loveStyle = "Values intellectual connection, needs partner with varied interests and financial flexibility",
        romanticNeeds = listOf("Shared financial discussions", "Intellectual value alignment", "Variety in sharing", "Communication about money"),
        idealPartnerTraits = listOf("Financially adaptable", "Intellectually curious", "Good communicator about money", "Versatile"),
        relationshipChallenges = listOf("Inconsistent financial contribution", "Too many side projects", "Scattered spending"),
        dealbreakers = listOf("Financial rigidity", "No intellectual value", "Boring money approach", "Poor communication about finances"),

        moneyApproach = "Multiple income streams, earns through ideas and communication, adaptable with money",
        incomeStreams = listOf(
            "Freelance gigs", "Writing income", "Teaching side jobs",
            "Communication consulting", "Multiple part-time work", "Digital products"
        ),
        spendingTendencies = "Buys books, courses, communication tools, variety of small purchases",
        wealthBuildingTips = listOf(
            "Focus scattered income streams",
            "Build passive income from ideas",
            "Monetize communication skills",
            "Create consistent from variety",
            "Track multiple income sources"
        ),

        learningStyle = "Learns about money through reading and conversation, varied financial education",
        educationApproach = "Values education that leads to multiple income sources",
        skillDevelopment = listOf("Financial communication", "Versatile earning skills", "Money management", "Value articulation"),
        mentalStrengths = listOf("Quick value assessment", "Financial adaptability", "Seeing multiple earning opportunities"),

        healthFocus = listOf("Throat/voice health", "Neck tension from financial stress", "Nervous eating"),
        wellnessActivities = listOf(
            "Talking while walking", "Varied meal prep", "Social dining",
            "Communication about food", "Breathing for calm", "Hand/arm exercises"
        ),
        stressManagement = "Talking about finances, varied self-care, reading about money, journaling expenses",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Shoulders"),

        hobbySuggestions = listOf(
            "Financial podcasts", "Money book clubs", "Multiple hobbies",
            "Collecting varied items", "Financial blogging", "Side project experimentation"
        ),
        creativeOutlets = listOf("Creating multiple products", "Financial writing", "Value communication", "Varied crafts"),
        leisureActivities = listOf("Shopping for ideas", "Financial conversations", "Reading about money", "Varied experiences"),

        lifeThemes = listOf("Financial variety", "Intellectual value", "Communication wealth", "Adaptable earnings"),
        soulPurpose = "To create value through ideas and communication, diversify income creatively",
        karmaLessons = listOf("Financial focus", "Consistent earning", "Value depth", "Money commitment"),
        spiritualGifts = listOf("Financial versatility", "Value communication", "Earning adaptability"),

        homeStyle = "Invests in communication tools, books, varied possessions, intellectual value",
        familyRole = "Financially communicative family member, earns through ideas, diverse provider",
        domesticNeeds = listOf("Space for multiple projects", "Communication tools", "Varied resources", "Intellectual possessions"),

        socialStyle = "Talks about money openly, shares financial ideas, curious about others' earnings",
        communicationStrengths = listOf("Financial articulation", "Value explanation", "Money discussions", "Earning communication"),
        networkingApproach = "Networks for multiple income opportunities, shares financial ideas, connects for value",
        friendshipStyle = "Discusses money with friends, shares financial tips, values intellectual resources"
    )

    private fun gemini3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 3,

        strengths = listOf("Natural communicator", "Emotionally articulate", "Quick-witted", "Adaptable messaging", "Curious learner"),
        challenges = listOf("Overthinking emotions", "Scattered communication", "Emotional inconsistency in speech", "Mental restlessness"),
        motivations = listOf("Sharing ideas", "Learning constantly", "Connecting through words", "Mental variety"),
        talents = listOf("Writing feelings", "Speaking emotions", "Quick learning", "Social connection"),
        coreTraits = listOf("Verbally expressive", "Mentally restless", "Emotionally curious", "Communicatively adaptable"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions processed and expressed through communication, needs variety in conversations",

        careerFields = listOf(
            "Journalism", "Copywriting", "Teaching", "Podcasting",
            "Content creation", "Public relations", "Blogging", "Social media management",
            "Editorial work", "Communication coaching", "Broadcasting", "Translation"
        ),
        businessIdeas = listOf(
            "Multi-topic blog",
            "Podcast network",
            "Writing services",
            "Communication workshops",
            "Newsletter empire",
            "Content agency",
            "Language school",
            "Local news platform"
        ),
        workStyle = "Thrives on communication variety, needs multiple projects, emotionally invested in messaging",
        idealWorkEnvironment = "Collaborative, allows for constant communication, varied topics, social",
        leadershipStyle = "Leads through clear communication and information sharing",

        loveStyle = "Needs constant communication in romance, intellectual connection essential, variety in conversations",
        romanticNeeds = listOf("Daily conversation", "Intellectual stimulation", "Text/call communication", "Shared learning", "Mental variety"),
        idealPartnerTraits = listOf("Excellent communicator", "Intellectually curious", "Socially active", "Adaptable", "Witty"),
        relationshipChallenges = listOf("Over-analyzing relationship", "Need for constant communication", "Emotional detachment", "Restlessness"),
        dealbreakers = listOf("Poor communication", "Boring conversations", "Anti-social behavior", "Mental rigidity"),

        moneyApproach = "Earns through communication and ideas, multiple small income sources, adapts earning style",
        incomeStreams = listOf(
            "Writing fees", "Teaching income", "Content creation pay",
            "Communication consulting", "Multiple gigs", "Speaking fees"
        ),
        spendingTendencies = "Buys books, courses, communication tools, phones, variety of learning materials",
        wealthBuildingTips = listOf(
            "Focus communication skills for income",
            "Create content-based passive income",
            "Leverage local connections",
            "Build audience through consistent messaging"
        ),

        learningStyle = "Constant learner, loves variety in subjects, learns through conversation and reading",
        educationApproach = "Jack-of-all-trades student, short courses, diverse subjects, practical learning",
        skillDevelopment = listOf("Communication mastery", "Quick learning", "Writing skills", "Public speaking", "Social intelligence"),
        mentalStrengths = listOf("Quick information processing", "Verbal intelligence", "Adaptable thinking", "Pattern recognition"),

        healthFocus = listOf("Lungs/respiratory", "Arms/hands/shoulders", "Nervous system", "Anxiety from overthinking"),
        wellnessActivities = listOf(
            "Walking while talking", "Yoga for breath", "Hand exercises",
            "Social fitness classes", "Breathing techniques", "Varied movement"
        ),
        stressManagement = "Talking it out, journaling, learning something new, varied activities, calling friends",
        bodyAreas = listOf("Lungs", "Shoulders", "Arms", "Hands", "Nervous system"),

        hobbySuggestions = listOf(
            "Blogging", "Podcasting", "Reading widely", "Writing stories",
            "Learning languages", "Local exploration", "Social clubs", "Trivia nights"
        ),
        creativeOutlets = listOf("Writing", "Journaling", "Storytelling", "Social media content", "Poetry"),
        leisureActivities = listOf("Reading", "Conversations", "Short trips", "Coffee shop hangouts", "Learning"),

        lifeThemes = listOf("Communication", "Curiosity", "Connection", "Versatility"),
        soulPurpose = "To communicate ideas and feelings, connect people through words and learning",
        karmaLessons = listOf("Deep listening", "Emotional consistency", "Focus", "Commitment to topics"),
        spiritualGifts = listOf("Gift of communication", "Mental agility", "Connection making", "Information sharing"),

        homeStyle = "Books and communication devices everywhere, social household, varied local connections",
        familyRole = "Family communicator, shares information, connects siblings, curious relative",
        domesticNeeds = listOf("Good communication setup", "Reading spaces", "Social areas", "Variety in environment"),

        socialStyle = "Social butterfly, excellent networker, curious about everyone, love of conversation",
        communicationStrengths = listOf("Articulate expression", "Quick wit", "Adaptable messaging", "Active listening", "Writing skills"),
        networkingApproach = "Natural connector, talks to everyone, builds local networks, shares information",
        friendshipStyle = "Many friends and acquaintances, values conversation, prefers variety in social circle"
    )

    private fun gemini4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 4,

        strengths = listOf("Communicative family", "Intellectually stimulating home", "Adaptable roots", "Emotionally versatile privately"),
        challenges = listOf("Restless at home", "Inconsistent domestic needs", "Overthinking family issues", "Scattered home life"),
        motivations = listOf("Intellectually stimulating home", "Communication with family", "Variety in private life"),
        talents = listOf("Creating communicative home", "Adaptable domestic life", "Intellectually nurturing"),
        coreTraits = listOf("Mentally active at home", "Communicative privately", "Adaptable roots", "Curious about family"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions strongest at home through communication, needs mental stimulation in private life",

        careerFields = listOf(
            "Home-based writing", "Virtual teaching", "Remote communication work",
            "Home office consulting", "Family therapy (communication-focused)", "Real estate (communication)",
            "Home staging", "Interior communication design"
        ),
        businessIdeas = listOf(
            "Home-based content creation",
            "Virtual communication coaching",
            "Family communication workshops",
            "Home office setup consulting",
            "Domestic blogging",
            "Remote writing services",
            "Family history documentation",
            "Home learning programs"
        ),
        workStyle = "Works well from home with communication tools, needs variety even in domestic work",
        idealWorkEnvironment = "Home office with excellent communication setup, flexible, mentally stimulating",
        leadershipStyle = "Leads family through communication and intellectual nurturing",

        loveStyle = "Needs communicative home life, intellectual domestic partnership, variety in private time",
        romanticNeeds = listOf("Good home communication", "Intellectual domestic life", "Variety in routine", "Mental stimulation at home"),
        idealPartnerTraits = listOf("Communicative at home", "Intellectually curious", "Adaptable", "Family-oriented but interesting"),
        relationshipChallenges = listOf("Restlessness at home", "Need for mental variety", "Overthinking domestic issues"),
        dealbreakers = listOf("Boring home life", "Poor communication at home", "Rigid routines", "Anti-intellectual atmosphere"),

        moneyApproach = "Earns from home through communication, varied domestic income, adaptable with property",
        incomeStreams = listOf(
            "Home-based writing", "Virtual teaching", "Remote consulting",
            "Family business", "Home office work", "Domestic services communication"
        ),
        spendingTendencies = "Buys books for home, communication tools, variety in home goods, educational items",
        wealthBuildingTips = listOf(
            "Build home-based communication income",
            "Invest in home office",
            "Create property through writing",
            "Leverage domestic intellectual capital"
        ),

        learningStyle = "Learns best at home or with family, curious about roots and history",
        educationApproach = "Home-schooling interest, family learning, varied domestic education",
        skillDevelopment = listOf("Family communication", "Home management", "Emotional articulation", "Domestic versatility"),
        mentalStrengths = listOf("Understanding family patterns", "Emotional intelligence", "Domestic problem-solving"),

        healthFocus = listOf("Stomach issues from family stress", "Digestive sensitivity to emotions", "Anxiety at home"),
        wellnessActivities = listOf(
            "Home workouts variety", "Family walks", "Breathing at home",
            "Yoga at home", "Cooking as communication", "Domestic movement"
        ),
        stressManagement = "Talking with family, journaling at home, reading, varied home activities, changing rooms",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Family communication projects", "Home library building", "Genealogy research",
            "Domestic blogging", "Home-based learning", "Family storytelling", "Varied home hobbies"
        ),
        creativeOutlets = listOf("Writing family stories", "Home content creation", "Domestic journaling", "Family communication"),
        leisureActivities = listOf("Reading at home", "Family conversations", "Home-based variety", "Domestic learning"),

        lifeThemes = listOf("Communicative roots", "Intellectual home", "Adaptable family", "Mental foundation"),
        soulPurpose = "To create intellectually stimulating home and communicate family wisdom",
        karmaLessons = listOf("Domestic consistency", "Emotional depth at home", "Rooted communication", "Family commitment"),
        spiritualGifts = listOf("Family communication wisdom", "Domestic intelligence", "Emotional versatility"),

        homeStyle = "Books everywhere, communication hub, varied spaces, intellectually stimulating, social when desired",
        familyRole = "Family communicator, information keeper, curious about roots, adaptable relative",
        domesticNeeds = listOf("Good wifi at home", "Multiple reading spots", "Communication tools", "Variety in spaces", "Social privacy balance"),

        socialStyle = "Selective about who enters home, but communicative when comfortable",
        communicationStrengths = listOf("Family communication", "Emotional articulation", "Domestic storytelling", "Adaptable expression"),
        networkingApproach = "Networks from home base, family connections, local roots with variety",
        friendshipStyle = "Welcomes communicative friends home, values intellectual intimate connections"
    )

    private fun gemini5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 5,

        strengths = listOf("Creative communication", "Playful wit", "Versatile creativity", "Intellectually romantic", "Fun learning"),
        challenges = listOf("Inconsistent creative projects", "Scattered romance", "Overthinking fun", "Restless in play"),
        motivations = listOf("Creative expression", "Romantic variety", "Playful learning", "Fun communication"),
        talents = listOf("Creative writing", "Witty performance", "Playful teaching", "Romantic communication"),
        coreTraits = listOf("Creatively curious", "Playfully intellectual", "Romantically communicative", "Fun and varied"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through creative communication and playful variety, intellectual romance",

        careerFields = listOf(
            "Creative writing", "Entertainment communication", "Children's education",
            "Playful content creation", "Romantic writing", "Fun teaching",
            "Youth communication", "Creative podcasting", "Edutainment"
        ),
        businessIdeas = listOf(
            "Children's book writing",
            "Creative content agency",
            "Fun learning platform",
            "Romantic communication coaching",
            "Playful podcast network",
            "Youth creativity programs",
            "Entertainment blogging",
            "Creative workshops"
        ),
        workStyle = "Needs creative variety, playful work environment, intellectual creativity",
        idealWorkEnvironment = "Fun and communicative, allows creative expression, variety in projects",
        leadershipStyle = "Leads through creative communication and playful inspiration",

        loveStyle = "Romantic through words and ideas, needs mental stimulation in love, playful variety",
        romanticNeeds = listOf("Intellectual romance", "Playful communication", "Variety in dates", "Fun conversations", "Mental connection"),
        idealPartnerTraits = listOf("Witty", "Communicative", "Playful", "Intellectually curious", "Fun", "Adaptable"),
        relationshipChallenges = listOf("Romantic inconsistency", "Overthinking love", "Need for variety", "Emotional detachment in play"),
        dealbreakers = listOf("Boring romance", "Poor communication", "No playfulness", "Mental stagnation", "Lack of fun"),

        moneyApproach = "Earns through creative communication, playful income sources, varied creative ventures",
        incomeStreams = listOf(
            "Creative writing income", "Entertainment fees", "Teaching children",
            "Fun content creation", "Playful consulting", "Creative projects"
        ),
        spendingTendencies = "Impulsive spending on creative supplies, fun experiences, learning, entertainment",
        wealthBuildingTips = listOf(
            "Focus creative communication skills",
            "Monetize playful talents",
            "Create fun educational content",
            "Build creative passive income"
        ),

        learningStyle = "Learns through play and fun, creative education, variety in subjects",
        educationApproach = "Playful student, curious about creative subjects, multiple interests",
        skillDevelopment = listOf("Creative communication", "Playful expression", "Romantic articulation", "Fun learning"),
        mentalStrengths = listOf("Creative thinking", "Playful intelligence", "Quick wit", "Varied ideas"),

        healthFocus = listOf("Heart health affected by mental stress", "Back tension from creative work", "Restlessness"),
        wellnessActivities = listOf(
            "Fun varied workouts", "Playful sports", "Creative movement",
            "Dancing with variety", "Social fitness", "Joyful activities"
        ),
        stressManagement = "Creative play, fun conversations, varied hobbies, playful learning, romantic communication",
        bodyAreas = listOf("Heart", "Back", "Spine"),

        hobbySuggestions = listOf(
            "Creative writing", "Playful podcasting", "Fun learning",
            "Romantic blogging", "Varied arts", "Social games", "Youth activities"
        ),
        creativeOutlets = listOf("Writing stories", "Playful content", "Creative communication", "Fun journalism"),
        leisureActivities = listOf("Reading romance", "Fun conversations", "Creative play", "Varied entertainment"),

        lifeThemes = listOf("Creative communication", "Playful learning", "Romantic variety", "Fun expression"),
        soulPurpose = "To express joy through creative communication and playful learning",
        karmaLessons = listOf("Creative consistency", "Depth in romance", "Focused playfulness", "Committed fun"),
        spiritualGifts = listOf("Creative communication gift", "Playful spirit", "Romantic intelligence"),

        homeStyle = "Creatively communicative, playful spaces, allows variety, fun atmosphere",
        familyRole = "Playful communicator, fun with children, creative family member",
        domesticNeeds = listOf("Creative space", "Communication tools", "Playful variety", "Fun atmosphere"),

        socialStyle = "Playfully social, fun communicator, creatively expressive, variety in social life",
        communicationStrengths = listOf("Creative expression", "Playful wit", "Romantic communication", "Fun storytelling"),
        networkingApproach = "Playful networking, creative connections, fun social building",
        friendshipStyle = "Fun friendships, playful communication, creative social variety"
    )

    private fun gemini6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 6,

        strengths = listOf("Versatile work skills", "Communicative service", "Adaptable routines", "Mental health awareness"),
        challenges = listOf("Scattered daily tasks", "Inconsistent routines", "Nervous system stress", "Overthinking health"),
        motivations = listOf("Varied work", "Mental service", "Healthy communication", "Routine flexibility"),
        talents = listOf("Multi-tasking", "Communicative helping", "Adaptable service", "Mental wellness"),
        coreTraits = listOf("Versatile worker", "Communicatively helpful", "Mentally health-conscious", "Adaptable daily"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through daily work communication, adaptable service, mental health focus",

        careerFields = listOf(
            "Health communication", "Medical writing", "Wellness coaching",
            "Nutritional consulting", "Mental health awareness", "Service communication",
            "Healthcare PR", "Fitness instruction", "Occupational therapy"
        ),
        businessIdeas = listOf(
            "Health blogging",
            "Wellness newsletter",
            "Mental health communication",
            "Service communication consulting",
            "Routine optimization coaching",
            "Health content creation",
            "Wellness podcasting",
            "Multi-service platform"
        ),
        workStyle = "Needs variety in daily work, communicative service, mentally engaged tasks",
        idealWorkEnvironment = "Allows task variety, values communication, health-conscious, flexible routines",
        leadershipStyle = "Leads through communicative service and adaptable efficiency",

        loveStyle = "Shows love through helpful communication, needs mental health in relationships, adaptable service",
        romanticNeeds = listOf("Health-conscious partner", "Communicative daily life", "Routine flexibility", "Mental wellness together"),
        idealPartnerTraits = listOf("Health-aware", "Communicative", "Adaptable", "Service-oriented", "Mentally balanced"),
        relationshipChallenges = listOf("Overthinking health issues", "Routine conflicts", "Too much service", "Nervous anxiety"),
        dealbreakers = listOf("Unhealthy lifestyle", "Poor communication", "Rigid routines", "Mental health neglect"),

        moneyApproach = "Earns through service communication, varied daily work, health-related income",
        incomeStreams = listOf(
            "Health writing", "Service work", "Wellness consulting",
            "Multiple part-time jobs", "Health communication", "Routine services"
        ),
        spendingTendencies = "Buys health products, communication tools, wellness services, varied daily needs",
        wealthBuildingTips = listOf(
            "Monetize health communication",
            "Build service-based income",
            "Create wellness content",
            "Focus versatile skills"
        ),

        learningStyle = "Learns about health and service through reading and practice, varied skill development",
        educationApproach = "Practical health education, service training, multiple certifications",
        skillDevelopment = listOf("Health communication", "Service efficiency", "Routine management", "Mental wellness"),
        mentalStrengths = listOf("Quick problem-solving", "Adaptable thinking", "Health awareness", "Service intelligence"),

        healthFocus = listOf("Nervous system CRITICAL", "Digestive sensitivity", "Anxiety management", "Respiratory health", "Mental stress"),
        wellnessActivities = listOf(
            "Varied exercise routines", "Walking meditation", "Breathing exercises",
            "Yoga for nerves", "Social fitness", "Mental health practices"
        ),
        stressManagement = "CRITICAL - Journaling, talking about stress, varied activities, breathing, mental health work",
        bodyAreas = listOf("Intestines", "Nervous system", "Lungs", "Arms/hands"),

        hobbySuggestions = listOf(
            "Health blogging", "Wellness podcasts", "Service volunteering",
            "Routine optimization", "Mental health advocacy", "Varied hobbies", "Learning wellness topics"
        ),
        creativeOutlets = listOf("Health writing", "Wellness content", "Service communication", "Mental health expression"),
        leisureActivities = listOf("Reading health topics", "Wellness conversations", "Varied self-care", "Mental rest"),

        lifeThemes = listOf("Service communication", "Health awareness", "Routine adaptability", "Mental wellness"),
        soulPurpose = "To serve through communication and promote mental/physical health awareness",
        karmaLessons = listOf("Routine consistency", "Not overthinking health", "Service boundaries", "Nervous system care"),
        spiritualGifts = listOf("Healing communication", "Service intelligence", "Health wisdom", "Mental wellness"),

        homeStyle = "Health-conscious, organized with variety, communication tools for work, adaptable routines",
        familyRole = "Health communicator, helpful family member, service provider, routine adapter",
        domesticNeeds = listOf("Organized variety", "Health resources", "Communication setup", "Flexible routines"),

        socialStyle = "Helpful communicator, health-aware socially, service-oriented connections",
        communicationStrengths = listOf("Health articulation", "Service communication", "Helpful expression", "Wellness advocacy"),
        networkingApproach = "Service-based connections, health networks, varied professional relationships",
        friendshipStyle = "Helpful friend, communicates care, health-conscious, adaptable support"
    )

    private fun gemini7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 7,

        strengths = listOf("Communicative partnerships", "Intellectually compatible", "Adaptable relating", "Versatile collaboration"),
        challenges = listOf("Inconsistent partnership needs", "Overthinking relationships", "Need for variety in commitment", "Emotional detachment"),
        motivations = listOf("Mental partnership", "Communicative commitment", "Intellectual collaboration", "Varied relating"),
        talents = listOf("Partnership communication", "Intellectual bonding", "Adaptable collaboration", "Social relating"),
        coreTraits = listOf("Needs communicative partner", "Intellectually relationship-focused", "Adaptable in commitment", "Socially partnered"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through partnership communication, needs intellectual connection, adaptable relating",

        careerFields = listOf(
            "Relationship counseling", "Mediation", "Partnership consulting",
            "PR/communications", "Legal communication", "Couples therapy",
            "Business partnerships", "Collaboration facilitation", "Marriage communication"
        ),
        businessIdeas = listOf(
            "Couples communication coaching",
            "Partnership consulting",
            "Relationship content creation",
            "Mediation services",
            "Marriage blogging",
            "Collaboration platforms",
            "Partnership workshops",
            "Relationship podcasting"
        ),
        workStyle = "Works best with communicative partners, needs intellectual collaboration, adaptable teamwork",
        idealWorkEnvironment = "Partnership-based, allows communication, intellectually stimulating collaborations",
        leadershipStyle = "Leads through partnership communication and intellectual collaboration",

        loveStyle = "Needs constant communication in committed relationship, intellectual connection essential, variety in partnership",
        romanticNeeds = listOf("Daily conversation", "Intellectual compatibility", "Mental stimulation", "Communication variety", "Social partnership", "Adaptable relating"),
        idealPartnerTraits = listOf("Excellent communicator", "Intellectually curious", "Socially active", "Adaptable", "Witty", "Open-minded"),
        relationshipChallenges = listOf("Overthinking relationship", "Need for communication variety", "Emotional inconsistency", "Restlessness in commitment"),
        dealbreakers = listOf("Poor communication", "Boring conversations", "Mental incompatibility", "Anti-social partner", "Rigid relating"),

        moneyApproach = "Earns through partnerships and communication, collaborative income, adaptable joint finances",
        incomeStreams = listOf(
            "Partnership business", "Communication consulting", "Collaboration fees",
            "Relationship coaching", "Mediation income", "Joint ventures"
        ),
        spendingTendencies = "Spending on partner communication, relationship variety, social activities together",
        wealthBuildingTips = listOf(
            "Build communication-based partnerships",
            "Collaborate for income",
            "Create relationship content",
            "Leverage partnership skills"
        ),

        learningStyle = "Learns best with partner/mentor, intellectual partnership education, collaborative study",
        educationApproach = "Partnership-focused learning, relationship studies, communication education",
        skillDevelopment = listOf("Partnership communication", "Collaboration skills", "Relationship intelligence", "Adaptable relating"),
        mentalStrengths = listOf("Understanding partnership dynamics", "Communication intelligence", "Collaborative thinking"),

        healthFocus = listOf("Kidney health", "Lower back from partnership stress", "Nervous system in relationships"),
        wellnessActivities = listOf(
            "Partner workouts", "Couples communication classes", "Social fitness together",
            "Relationship wellness", "Varied activities with partner", "Breathing together"
        ),
        stressManagement = "Talking with partner, relationship communication, varied couple activities, social time together",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Couples communication", "Partnership projects", "Social activities as couple",
            "Relationship learning", "Varied couple hobbies", "Collaborative creativity"
        ),
        creativeOutlets = listOf("Writing about relationships", "Partnership content", "Couples blogging", "Collaborative art"),
        leisureActivities = listOf("Conversations with partner", "Social events together", "Varied couple time", "Intellectual dates"),

        lifeThemes = listOf("Partnership communication", "Intellectual collaboration", "Relationship variety", "Adaptable commitment"),
        soulPurpose = "To create communicative, intellectually stimulating partnerships and teach relating skills",
        karmaLessons = listOf("Partnership consistency", "Emotional depth in commitment", "Less overthinking relationships", "Devoted communication"),
        spiritualGifts = listOf("Relationship communication wisdom", "Partnership intelligence", "Collaborative spirit"),

        homeStyle = "Couple communication hub, intellectually stimulating together, social as partners, adaptable spaces",
        familyRole = "Communicative partner, intellectual spouse, social couple member, adaptable in relationships",
        domesticNeeds = listOf("Good communication setup", "Intellectual couple space", "Social areas", "Variety in partnership"),

        socialStyle = "Social as couple, communicative about partnership, intellectually connected publicly",
        communicationStrengths = listOf("Partnership articulation", "Relationship communication", "Collaborative expression", "Couple wit"),
        networkingApproach = "Networks as partnership, communicative collaborations, intellectual couple connections",
        friendshipStyle = "Friendships through partner, communicative one-on-one bonds, intellectual equals"
    )

    private fun gemini8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 8,

        strengths = listOf("Psychological curiosity", "Communicating depth", "Research intelligence", "Versatile transformation"),
        challenges = listOf("Overthinking taboos", "Scattered deep work", "Mental intensity", "Nervous about intimacy"),
        motivations = listOf("Understanding psychology", "Communicating mysteries", "Intellectual transformation", "Research variety"),
        talents = listOf("Psychological analysis", "Research communication", "Depth articulation", "Transformative learning"),
        coreTraits = listOf("Intellectually deep", "Psychologically curious", "Communicatively intense", "Mentally transformative"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions processed through psychological analysis, needs to understand depth intellectually",

        careerFields = listOf(
            "Psychology", "Research communication", "Investigative journalism",
            "Depth psychology", "Occult studies", "Financial analysis communication",
            "Crisis counseling", "Transformative writing", "Mystery research"
        ),
        businessIdeas = listOf(
            "Psychology content creation",
            "Research writing services",
            "Transformative communication coaching",
            "Occult blogging",
            "Financial psychology consulting",
            "Depth podcasting",
            "Crisis communication",
            "Mystery content platform"
        ),
        workStyle = "Needs to understand depth intellectually, communicates transformation, researches intensely",
        idealWorkEnvironment = "Allows deep research, values psychological communication, transformation-focused",
        leadershipStyle = "Leads through psychological communication and transformative intelligence",

        loveStyle = "Needs intellectual intimacy, communicates deeply, psychologically curious in love, mental intensity",
        romanticNeeds = listOf("Deep conversations", "Psychological understanding", "Intellectual intimacy", "Transformative communication", "Mental depth"),
        idealPartnerTraits = listOf("Psychologically aware", "Intellectually deep", "Communicatively intimate", "Transformative", "Curious about taboos"),
        relationshipChallenges = listOf("Overthinking intimacy", "Mental analysis of feelings", "Nervous about deep emotions", "Scattered intensity"),
        dealbreakers = listOf("Superficial communication", "No psychological depth", "Avoidance of difficult topics", "Mental shallowness"),

        moneyApproach = "Earns through depth communication, research income, psychological work, transformative writing",
        incomeStreams = listOf(
            "Psychology writing", "Research fees", "Depth consulting",
            "Transformative coaching", "Investigative income", "Financial analysis communication"
        ),
        spendingTendencies = "Spends on psychology resources, research materials, depth learning, transformative courses",
        wealthBuildingTips = listOf(
            "Monetize psychological knowledge",
            "Create depth content",
            "Research-based income",
            "Transformative communication services"
        ),

        learningStyle = "Deep research learner, psychologically curious, transformative education, intense study",
        educationApproach = "Depth psychology studies, research training, transformative learning, taboo subjects",
        skillDevelopment = listOf("Psychological communication", "Research skills", "Depth analysis", "Transformative articulation"),
        mentalStrengths = listOf("Deep psychological understanding", "Research intelligence", "Pattern recognition", "Transformative thinking"),

        healthFocus = listOf("Reproductive health anxiety", "Nervous system from intensity", "Overthinking health issues", "Mental stress"),
        wellnessActivities = listOf(
            "Transformative yoga", "Deep breathing", "Psychology of body",
            "Research wellness", "Intense meditation", "Varied depth practices"
        ),
        stressManagement = "Deep journaling, psychological analysis, research, transformative reading, therapy communication",
        bodyAreas = listOf("Reproductive organs", "Colon", "Nervous system"),

        hobbySuggestions = listOf(
            "Psychology study", "Research projects", "Occult learning",
            "Depth reading", "Transformative courses", "Mystery investigation", "Crisis volunteering"
        ),
        creativeOutlets = listOf("Psychological writing", "Depth blogging", "Transformative content", "Mystery storytelling"),
        leisureActivities = listOf("Deep reading", "Psychology podcasts", "Research hobbies", "Transformative learning"),

        lifeThemes = listOf("Psychological communication", "Depth research", "Intellectual transformation", "Mystery understanding"),
        soulPurpose = "To communicate psychological depth and transform through research and understanding",
        karmaLessons = listOf("Not overthinking transformation", "Emotional not just mental intimacy", "Trusting depth", "Focused intensity"),
        spiritualGifts = listOf("Psychological wisdom", "Research intelligence", "Transformative communication", "Depth understanding"),

        homeStyle = "Private psychological library, research space, depth-focused, allows intense study, transformative atmosphere",
        familyRole = "Family psychologist, depth researcher, transformative communicator, mystery understander",
        domesticNeeds = listOf("Research space", "Psychological privacy", "Depth resources", "Transformative environment"),

        socialStyle = "Selectively deep socially, psychologically curious, communicates intensity carefully",
        communicationStrengths = listOf("Psychological articulation", "Depth communication", "Research expression", "Transformative discussion"),
        networkingApproach = "Deep psychological connections, research networks, transformative intellectual bonds",
        friendshipStyle = "Few deep friendships, psychologically communicative, intellectually intense, transformative bonds"
    )

    private fun gemini9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 9,

        strengths = listOf("Curious explorer", "Communicative teaching", "Versatile beliefs", "Intellectual adventure"),
        challenges = listOf("Scattered philosophy", "Inconsistent beliefs", "Overthinking meaning", "Restless travel"),
        motivations = listOf("Learning everything", "Communicating wisdom", "Intellectual exploration", "Varied beliefs"),
        talents = listOf("Teaching communication", "Philosophical articulation", "Cultural curiosity", "Adaptable learning"),
        coreTraits = listOf("Intellectually adventurous", "Communicatively philosophical", "Curious about beliefs", "Versatile explorer"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through learning and teaching, needs intellectual adventure, communicates philosophy",

        careerFields = listOf(
            "Teaching", "Educational writing", "Travel writing",
            "Philosophy communication", "Publishing", "Translation",
            "Cultural journalism", "Educational podcasting", "Academic communication"
        ),
        businessIdeas = listOf(
            "Educational content platform",
            "Travel blogging",
            "Philosophy courses",
            "Language teaching",
            "Cultural communication consulting",
            "Publishing services",
            "International education",
            "Wisdom podcasting"
        ),
        workStyle = "Needs intellectual variety, teaching through communication, adventurous learning work",
        idealWorkEnvironment = "Educational, allows travel, values communication, philosophically open, varied topics",
        leadershipStyle = "Leads through teaching communication and intellectual inspiration",

        loveStyle = "Needs intellectually adventurous partner, shared learning, philosophical communication, varied exploration",
        romanticNeeds = listOf("Shared learning", "Intellectual adventure", "Philosophical talks", "Travel communication", "Cultural curiosity together"),
        idealPartnerTraits = listOf("Intellectually curious", "Loves learning", "Open-minded", "Communicative", "Culturally aware", "Adventurous thinker"),
        relationshipChallenges = listOf("Overthinking beliefs together", "Need for intellectual variety", "Restless exploration", "Scattered focus"),
        dealbreakers = listOf("Closed-minded", "No curiosity", "Boring beliefs", "Anti-intellectual", "No adventure"),

        moneyApproach = "Earns through teaching and communication, varied educational income, publishing fees",
        incomeStreams = listOf(
            "Teaching income", "Writing fees", "Publishing royalties",
            "Travel blogging", "Educational consulting", "Translation work"
        ),
        spendingTendencies = "Spends on courses, books, travel, educational experiences, cultural learning",
        wealthBuildingTips = listOf(
            "Monetize teaching skills",
            "Create educational content",
            "Publish knowledge",
            "Build learning platform"
        ),

        learningStyle = "Constant learner, loves variety in subjects, philosophical curiosity, learns through teaching",
        educationApproach = "Higher education enthusiast, multiple degrees interest, philosophical studies, cultural learning",
        skillDevelopment = listOf("Teaching communication", "Philosophical articulation", "Cultural intelligence", "Language skills"),
        mentalStrengths = listOf("Big-picture thinking", "Philosophical intelligence", "Cultural understanding", "Learning adaptability"),

        healthFocus = listOf("Hip/thigh health", "Liver health", "Nervous system from overthinking", "Restlessness"),
        wellnessActivities = listOf(
            "Hiking and talking", "Yoga with philosophy", "Walking meditation",
            "Travel fitness", "Cultural movement", "Varied outdoor activities"
        ),
        stressManagement = "Learning new things, philosophical reading, travel planning, cultural exploration, teaching",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Reading philosophy", "Travel blogging", "Learning languages",
            "Cultural studies", "Teaching hobbies", "Educational podcasts", "Writing wisdom"
        ),
        creativeOutlets = listOf("Travel writing", "Philosophical blogging", "Educational content", "Cultural storytelling"),
        leisureActivities = listOf("Reading widely", "Philosophical conversations", "Cultural exploration", "Learning adventures"),

        lifeThemes = listOf("Intellectual exploration", "Teaching communication", "Philosophical curiosity", "Cultural learning"),
        soulPurpose = "To learn and teach through communication, explore ideas and cultures intellectually",
        karmaLessons = listOf("Depth in philosophy", "Consistent beliefs", "Focused learning", "Commitment to wisdom"),
        spiritualGifts = listOf("Teaching gift", "Philosophical communication", "Cultural intelligence", "Learning wisdom"),

        homeStyle = "Library of world cultures, educational resources, travel souvenirs, intellectually inspiring, varied cultural items",
        familyRole = "Family teacher, wisdom communicator, cultural explorer, philosophical relative",
        domesticNeeds = listOf("Book space", "Cultural items", "Educational tools", "Travel planning area"),

        socialStyle = "Culturally curious socially, loves philosophical conversations, teaching friends, intellectually social",
        communicationStrengths = listOf("Teaching ability", "Philosophical articulation", "Cultural communication", "Wisdom sharing"),
        networkingApproach = "Networks through learning, educational connections, cultural relationships, philosophical bonds",
        friendshipStyle = "Friends from many cultures, loves intellectual conversations, teaching relationships, varied social learning"
    )

    private fun gemini10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 10,

        strengths = listOf("Versatile professional", "Communicative leader", "Adaptable career", "Public speaking skills"),
        challenges = listOf("Career restlessness", "Scattered professional focus", "Inconsistent public image", "Nervous about authority"),
        motivations = listOf("Professional communication", "Versatile career success", "Public intellectual work", "Varied achievement"),
        talents = listOf("Professional communication", "Adaptable leadership", "Public speaking", "Career versatility"),
        coreTraits = listOf("Professionally communicative", "Versatile achiever", "Publicly intellectual", "Adaptable leader"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through career communication, public intellectual presence, versatile professional identity",

        careerFields = listOf(
            "Communications director", "Public relations", "Journalism",
            "Corporate training", "Professional speaking", "Media relations",
            "Brand communication", "Executive communication", "Content strategy", "Public affairs"
        ),
        businessIdeas = listOf(
            "Professional communication consulting",
            "Public speaking business",
            "Corporate training company",
            "Media agency",
            "Professional content platform",
            "Executive coaching (communication)",
            "Brand storytelling agency",
            "Multiple career businesses"
        ),
        workStyle = "Needs professional variety, communicative leadership, adaptable career approach, public intellectual work",
        idealWorkEnvironment = "Leadership communication role, allows variety, public visibility, intellectual professional culture",
        leadershipStyle = "Leads through clear communication and intellectual versatility, adaptable authority",

        loveStyle = "Career communication important, needs intellectually supportive partner, professional variety affects relationships",
        romanticNeeds = listOf("Understanding career variety", "Intellectual support", "Communication about work", "Flexibility", "Professional respect"),
        idealPartnerTraits = listOf("Career-supportive", "Intellectually curious", "Communicative", "Adaptable", "Understands professional variety"),
        relationshipChallenges = listOf("Career restlessness", "Work communication consuming time", "Professional inconsistency", "Overthinking career"),
        dealbreakers = listOf("Career sabotage", "No intellectual interest", "Poor communication", "Rigid expectations", "Anti-professional"),

        moneyApproach = "Earns through professional communication, varied career income, public speaking fees, adaptable earning",
        incomeStreams = listOf(
            "Executive salary", "Speaking fees", "Consulting income",
            "Media work", "Professional writing", "Multiple career streams"
        ),
        spendingTendencies = "Spends on professional image, communication tools, career development, varied professional needs",
        wealthBuildingTips = listOf(
            "Leverage professional communication",
            "Build personal brand",
            "Multiple income streams from career",
            "Focus scattered professional talents"
        ),

        learningStyle = "Professional development enthusiast, leadership communication learning, career-focused education",
        educationApproach = "Multiple professional certifications, executive education, communication training, varied expertise",
        skillDevelopment = listOf("Professional communication", "Leadership articulation", "Public speaking", "Career adaptability", "Executive presence"),
        mentalStrengths = listOf("Strategic communication thinking", "Professional intelligence", "Adaptable leadership", "Public speaking ability"),

        healthFocus = listOf("Knee health", "Career stress affecting nervous system", "Professional burnout prevention", "Overthinking work"),
        wellnessActivities = listOf(
            "Executive fitness", "Walking meetings", "Stress management",
            "Professional wellness retreats", "Varied exercise", "Communication yoga"
        ),
        stressManagement = "CRITICAL - Talk about work stress, varied professional outlets, career breaks, communication hobbies outside work",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth"),

        hobbySuggestions = listOf(
            "Professional development reading", "Public speaking practice", "Career podcasting",
            "Professional networking", "Leadership learning", "Industry communication", "Varied career interests"
        ),
        creativeOutlets = listOf("Professional writing", "Career blogging", "Industry thought leadership", "Executive communication"),
        leisureActivities = listOf("Professional events", "Career conversations", "Industry learning", "Networking socially"),

        lifeThemes = listOf("Professional communication", "Career versatility", "Public intellectual work", "Leadership articulation"),
        soulPurpose = "To lead through professional communication and create versatile public intellectual legacy",
        karmaLessons = listOf("Career focus", "Professional consistency", "Not overthinking public image", "Committed leadership"),
        spiritualGifts = listOf("Professional communication wisdom", "Leadership intelligence", "Public speaking gift", "Career adaptability"),

        homeStyle = "Professional home office, communication tools, career resources, allows work variety, intellectual professional space",
        familyRole = "Professional communicator, career-focused provider, intellectually achieving family member, versatile leader",
        domesticNeeds = listOf("Excellent home office", "Professional communication setup", "Career resources", "Varied work spaces"),

        socialStyle = "Professional networking expert, communicative public presence, intellectual career circles",
        communicationStrengths = listOf("Professional articulation", "Public speaking", "Executive communication", "Leadership expression", "Career storytelling"),
        networkingApproach = "Professional communication networking, varied industry connections, intellectual career relationships",
        friendshipStyle = "Professional friendships, communicative career peers, intellectual professional bonds, versatile connections"
    )

    private fun gemini11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 11,

        strengths = listOf("Social networking", "Communicative friendships", "Versatile community", "Intellectual goals"),
        challenges = listOf("Scattered friendships", "Inconsistent goals", "Overthinking social life", "Restless in groups"),
        motivations = listOf("Social communication", "Intellectual community", "Varied friendships", "Communicative goals"),
        talents = listOf("Natural networking", "Friend communication", "Community building", "Social intelligence"),
        coreTraits = listOf("Socially communicative", "Intellectually community-focused", "Versatile friendships", "Adaptable in groups"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through friendships and social communication, intellectual community needs, varied social goals",

        careerFields = listOf(
            "Social media management", "Community organizing", "Network building",
            "Group facilitation", "Social communication", "Community journalism",
            "Friendship coaching", "Social platform work", "Group communication consulting"
        ),
        businessIdeas = listOf(
            "Social networking platform",
            "Community communication consulting",
            "Friend-matching service",
            "Group facilitation business",
            "Social media agency",
            "Community content creation",
            "Networking events company",
            "Friendship podcasting"
        ),
        workStyle = "Thrives in communicative teams, needs social variety, adaptable group work, intellectual collaboration",
        idealWorkEnvironment = "Team-based communication, allows social networking, varied community projects, intellectual groups",
        leadershipStyle = "Leads through social communication and intellectual community building",

        loveStyle = "Needs friendship foundation in romance, communicative social life together, intellectual community sharing",
        romanticNeeds = listOf("Friendship first", "Shared social circles", "Intellectual community", "Communication variety", "Group activities together"),
        idealPartnerTraits = listOf("Great friend", "Socially communicative", "Intellectually curious", "Community-minded", "Adaptable", "Network-oriented"),
        relationshipChallenges = listOf("Too many friendships", "Scattered social focus", "Overthinking group dynamics", "Need for social variety"),
        dealbreakers = listOf("Social isolation", "Poor friendship skills", "No community interest", "Anti-social", "Rigid social views"),

        moneyApproach = "Earns through social networking, community communication, group income, varied friend collaborations",
        incomeStreams = listOf(
            "Social media income", "Networking fees", "Community consulting",
            "Group facilitation pay", "Friend collaborations", "Social platform work"
        ),
        spendingTendencies = "Spends on friends, social activities, communication tools, community causes, varied group interests",
        wealthBuildingTips = listOf(
            "Monetize social network",
            "Build community-based income",
            "Create social platforms",
            "Leverage communication skills socially"
        ),

        learningStyle = "Group learning enthusiast, learns through social communication, intellectual community education",
        educationApproach = "Social learning preference, group study, community education, varied peer learning",
        skillDevelopment = listOf("Social communication", "Networking mastery", "Community building", "Group facilitation", "Friend intelligence"),
        mentalStrengths = listOf("Social intelligence", "Network thinking", "Community understanding", "Group dynamics awareness"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Nervous system from social overstimulation", "Restlessness"),
        wellnessActivities = listOf(
            "Group fitness", "Social sports", "Walking with friends",
            "Team communication activities", "Varied social wellness", "Community yoga"
        ),
        stressManagement = "Talking with friends, social variety, group activities, communication hobbies, networking relaxation",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Shins"),

        hobbySuggestions = listOf(
            "Social clubs", "Community organizing", "Friend podcasting",
            "Group learning", "Networking events", "Social communication", "Varied group activities"
        ),
        creativeOutlets = listOf("Social content creation", "Community writing", "Friend storytelling", "Group communication projects"),
        leisureActivities = listOf("Social gatherings", "Friend conversations", "Community events", "Varied group activities"),

        lifeThemes = listOf("Social communication", "Friendship variety", "Intellectual community", "Network building"),
        soulPurpose = "To build communicative communities and create intellectual social connections",
        karmaLessons = listOf("Friendship depth", "Consistent goals", "Not overthinking social life", "Committed community"),
        spiritualGifts = listOf("Social communication gift", "Networking wisdom", "Community intelligence", "Friendship skills"),

        homeStyle = "Social gathering place, communication hub for friends, intellectually stimulating group space, varied social atmosphere",
        familyRole = "Social connector, friendship facilitator, community builder, intellectually social family member",
        domesticNeeds = listOf("Social space", "Communication tools", "Group gathering areas", "Varied friend-friendly environment"),

        socialStyle = "Natural social butterfly, communicative networker, intellectual group member, versatile friend",
        communicationStrengths = listOf("Social articulation", "Networking communication", "Group facilitation", "Friend expression", "Community building"),
        networkingApproach = "Natural communicative networking, builds varied connections, intellectual social circles, adaptable relationships",
        friendshipStyle = "MANY friends and acquaintances, communicative bonds, intellectual friendships, varied social circles, versatile connections"
    )

    private fun gemini12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Gemini",
        houseNumber = 12,

        strengths = listOf("Intuitive communication", "Spiritual curiosity", "Healing words", "Unconscious intelligence"),
        challenges = listOf("Hidden overthinking", "Scattered spirituality", "Nervous anxiety", "Unconscious restlessness"),
        motivations = listOf("Spiritual understanding", "Hidden communication", "Unconscious learning", "Healing through words"),
        talents = listOf("Intuitive writing", "Spiritual communication", "Dream interpretation", "Healing articulation"),
        coreTraits = listOf("Spiritually curious", "Unconsciously communicative", "Hidden intelligence", "Intuitively articulate"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotions processed unconsciously through mental activity, hidden communication needs, spiritual curiosity",

        careerFields = listOf(
            "Spiritual writing", "Dream analysis communication", "Healing words work",
            "Hospital/hospice communication", "Meditation teaching", "Unconscious therapy",
            "Retreat facilitation", "Spiritual journalism", "Behind-scenes writing"
        ),
        businessIdeas = listOf(
            "Spiritual content creation",
            "Dream interpretation services",
            "Healing communication coaching",
            "Meditation app writing",
            "Retreat communication",
            "Unconscious healing through words",
            "Spiritual podcasting",
            "Behind-scenes writing services"
        ),
        workStyle = "Works best in solitude or behind scenes, communicates healing, spiritually curious work",
        idealWorkEnvironment = "Quiet, allows hidden communication, spiritual focus, behind-scenes intellectual work",
        leadershipStyle = "Leads quietly through spiritual communication and intuitive intelligence",

        loveStyle = "Hidden communication needs, spiritually connected romance, needs alone time to process, intuitive understanding",
        romanticNeeds = listOf("Understanding of solitude", "Spiritual communication", "Intuitive connection", "Quiet together time", "Mental space"),
        idealPartnerTraits = listOf("Spiritually aware", "Respects alone time", "Intuitive", "Patient with hidden thoughts", "Intellectually gentle"),
        relationshipChallenges = listOf("Hidden overthinking", "Unconscious anxiety", "Too much mental solitude", "Nervous patterns", "Scattered emotions"),
        dealbreakers = listOf("Spiritual closed-mindedness", "No alone time respect", "Mental harshness", "Constant communication demands"),

        moneyApproach = "Hidden income sources, spiritual work earnings, behind-scenes communication income, unconscious money patterns",
        incomeStreams = listOf(
            "Spiritual writing", "Healing communication fees", "Behind-scenes work",
            "Dream analysis income", "Retreat facilitation", "Meditation teaching"
        ),
        spendingTendencies = "Spends on spiritual resources, hidden purchases, meditation tools, healing education",
        wealthBuildingTips = listOf(
            "Monetize spiritual communication",
            "Behind-scenes writing income",
            "Healing words services",
            "Understand unconscious money patterns"
        ),

        learningStyle = "Learns spiritually and intuitively, absorbs unconsciously, needs quiet study, dream learning",
        educationApproach = "Spiritual studies, unconscious pattern learning, meditation education, healing communication training",
        skillDevelopment = listOf("Spiritual communication", "Intuitive articulation", "Dream interpretation", "Healing words", "Unconscious understanding"),
        mentalStrengths = listOf("Intuitive intelligence", "Spiritual understanding", "Unconscious pattern recognition", "Healing communication"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Nervous system CRITICAL", "Anxiety management essential", "Immune system"),
        wellnessActivities = listOf(
            "Walking meditation", "Gentle yoga", "Swimming", "Breathing practices",
            "Quiet movement", "Spiritual exercise", "Journaling for anxiety", "Barefoot activities"
        ),
        stressManagement = "CRITICAL - Meditation, journaling, spiritual practices, quiet alone time, dream work, gentle communication, therapy",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland"),

        hobbySuggestions = listOf(
            "Spiritual journaling", "Dream interpretation", "Meditation practice",
            "Healing writing", "Quiet reading", "Behind-scenes learning", "Unconscious exploration"
        ),
        creativeOutlets = listOf("Spiritual writing", "Dream journaling", "Healing content", "Intuitive expression", "Hidden creativity"),
        leisureActivities = listOf("Quiet reading", "Meditation", "Spiritual podcasts", "Solitary walks", "Dream work"),

        lifeThemes = listOf("Spiritual communication", "Unconscious intelligence", "Healing words", "Hidden learning"),
        soulPurpose = "To heal through spiritual communication and understand unconscious patterns intuitively",
        karmaLessons = listOf("Managing anxiety", "Not overthinking spiritually", "Trusting intuition over analysis", "Gentle self-communication", "Present awareness"),
        spiritualGifts = listOf("Intuitive communication", "Spiritual intelligence", "Healing words power", "Unconscious wisdom"),

        homeStyle = "Quiet spiritual sanctuary, meditation space, books on spirituality, allows solitary communication, gentle atmosphere",
        familyRole = "Quiet spiritual family member, behind-scenes communicator, healing presence, intuitive relative",
        domesticNeeds = listOf("Quiet space", "Meditation area", "Spiritual resources", "Solitary communication room", "Gentle environment"),

        socialStyle = "Selectively social, spiritually communicative in trusted circles, quiet intelligence, hidden depths",
        communicationStrengths = listOf("Intuitive articulation", "Spiritual communication", "Healing words", "Gentle expression"),
        networkingApproach = "Behind-scenes connections, spiritual networking, intuitive relationships, quiet community",
        friendshipStyle = "Few deep spiritual friendships, communicates intuitively, healing presence, quiet intelligence sharing"
    )
}
