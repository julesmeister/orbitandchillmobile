package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Sagittarius Placement Attributes
 * Adventurous, philosophical, optimistic identity
 */
object SunInSagittariusAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> sagittarius1stHouse()
            2 -> sagittarius2ndHouse()
            3 -> sagittarius3rdHouse()
            4 -> sagittarius4thHouse()
            5 -> sagittarius5thHouse()
            6 -> sagittarius6thHouse()
            7 -> sagittarius7thHouse()
            8 -> sagittarius8thHouse()
            9 -> sagittarius9thHouse()
            10 -> sagittarius10thHouse()
            11 -> sagittarius11thHouse()
            12 -> sagittarius12thHouse()
            else -> null
        }
    }

    private fun sagittarius1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 1,

        strengths = listOf("Optimism", "Adventure", "Philosophical wisdom", "Humor", "Honesty"),
        challenges = listOf("Tactlessness", "Restlessness", "Over-promising", "Preachy tendencies"),
        motivations = listOf("Freedom", "Truth seeking", "Adventure", "Growth", "Expansion"),
        talents = listOf("Teaching", "Inspiring others", "Travel", "Philosophy", "Sports"),
        coreTraits = listOf("Optimistic", "Adventurous", "Honest", "Philosophical", "Free-spirited"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Enthusiastic, expansive, and optimistically visible to others",

        careerFields = listOf(
            "Education", "Travel industry", "Philosophy", "Sports", "Publishing",
            "International business", "Adventure tourism", "Motivational speaking", "Coaching"
        ),
        businessIdeas = listOf(
            "Travel company",
            "Adventure tours business",
            "International coaching",
            "Philosophy courses",
            "Sports coaching academy",
            "Publishing house",
            "Motivational speaking",
            "Educational travel programs"
        ),
        workStyle = "Independent, needs freedom, big-picture focused, optimistic approach",
        idealWorkEnvironment = "Freedom-oriented, international opportunities, growth-focused, philosophical",
        leadershipStyle = "Inspirational and visionary, leads through optimism and big ideas",

        loveStyle = "Adventurous, needs freedom, honest and direct in romance",
        romanticNeeds = listOf("Freedom", "Adventure together", "Intellectual connection", "Honesty"),
        idealPartnerTraits = listOf("Adventurous", "Independent", "Open-minded", "Humorous", "Honest"),
        relationshipChallenges = listOf("Commitment fears", "Need for space", "Tactlessness", "Restlessness"),
        dealbreakers = listOf("Clinginess", "Dishonesty", "Narrow-mindedness", "Boring routine"),

        moneyApproach = "Earns through teaching, travel, international ventures, optimistic risks",
        incomeStreams = listOf(
            "Teaching income", "Travel business", "International work",
            "Publishing", "Sports coaching", "Speaking fees", "Adventure tours"
        ),
        spendingTendencies = "Spends on travel, education, experiences, adventures, generous to others",
        wealthBuildingTips = listOf(
            "Leverage international opportunities",
            "Build education business",
            "Invest in growth sectors",
            "Create travel-based income"
        ),

        learningStyle = "Big-picture, experiential, learns through travel and adventure",
        educationApproach = "Higher education, travel learning, philosophy, diverse subjects",
        skillDevelopment = listOf("Teaching skills", "International knowledge", "Sports", "Philosophy", "Languages"),
        mentalStrengths = listOf("Optimism", "Big-picture thinking", "Philosophical wisdom", "Quick learning"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),
        wellnessActivities = listOf(
            "Running", "Hiking", "Outdoor sports", "Horseback riding",
            "Yoga", "Adventure activities", "International sports"
        ),
        stressManagement = "Travel, outdoor activities, learning, teaching, adventure",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Travel", "Hiking", "Sports", "Philosophy study",
            "Language learning", "Cultural exploration", "Outdoor adventures"
        ),
        creativeOutlets = listOf("Travel writing", "Photography", "Teaching content", "Adventure blogs"),
        leisureActivities = listOf("Travel", "Outdoor adventures", "Learning", "Sports", "Cultural experiences"),

        lifeThemes = listOf("Freedom", "Adventure", "Truth", "Growth", "Expansion"),
        soulPurpose = "To explore, learn, and share wisdom through adventurous living",
        karmaLessons = listOf("Commitment", "Tact", "Follow-through", "Listening to others' truths"),
        spiritualGifts = listOf("Natural optimism", "Philosophical wisdom", "Inspiring presence"),

        homeStyle = "Spacious, international decor, travel souvenirs, outdoor access",
        familyRole = "The adventurer, optimist, teacher, free spirit",
        domesticNeeds = listOf("Space", "Freedom", "Outdoor access", "International touches"),

        socialStyle = "Friendly, outgoing, connects easily with diverse people",
        communicationStrengths = listOf("Honesty", "Humor", "Inspiration", "Storytelling"),
        networkingApproach = "Through travel, education, sports, international connections",
        friendshipStyle = "Many diverse friends, loyal but needs independence"
    )

    private fun sagittarius2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 2,

        strengths = listOf("Abundant mindset", "Generous values", "Earning through teaching", "Financial optimism"),
        challenges = listOf("Overspending", "Financial overconfidence", "Risk-taking with money", "Lack of budgeting"),
        motivations = listOf("Financial freedom", "Generous wealth", "Earning through knowledge"),
        talents = listOf("Teaching for money", "International income", "Optimistic investing"),
        coreTraits = listOf("Financially optimistic", "Generous spender", "Values freedom", "Abundant mindset"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through generous values and optimistic abundance",

        careerFields = listOf(
            "Education sales", "International business", "Travel industry income",
            "Publishing", "Sports industry", "Coaching fees", "Teaching income"
        ),
        businessIdeas = listOf(
            "International trade",
            "Education products",
            "Travel business",
            "Coaching practice",
            "Publishing ventures",
            "Sports products",
            "Online courses",
            "Adventure equipment"
        ),
        workStyle = "Values-driven, needs earning freedom, big financial goals",
        idealWorkEnvironment = "High earning potential through teaching/travel, freedom in finances",
        leadershipStyle = "Leads through generous values and abundant thinking",

        loveStyle = "Generous in relationships, values shared adventures over material",
        romanticNeeds = listOf("Financial freedom together", "Shared values", "Generosity"),
        idealPartnerTraits = listOf("Financially independent", "Generous", "Adventurous values", "Growth-minded"),
        relationshipChallenges = listOf("Overspending together", "Financial restlessness", "Different spending values"),
        dealbreakers = listOf("Stinginess", "Materialistic values", "Financial control", "No generosity"),

        moneyApproach = "Optimistic, generous, takes risks, earns through knowledge and travel",
        incomeStreams = listOf(
            "Teaching income", "International business", "Travel income",
            "Publishing royalties", "Coaching fees", "Sports income", "Educational products"
        ),
        spendingTendencies = "Overspends on travel, education, experiences, generous to excess",
        wealthBuildingTips = listOf(
            "Budget for adventures",
            "Invest in education business",
            "International income streams",
            "Balance generosity with saving"
        ),

        learningStyle = "Learns about money through experience and philosophy",
        educationApproach = "Financial education through travel and teaching",
        skillDevelopment = listOf("Financial literacy", "International finance", "Value alignment", "Generous giving"),
        mentalStrengths = listOf("Abundant mindset", "Optimistic investing", "Big-picture finances"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Money stress affects health"),
        wellnessActivities = listOf(
            "Outdoor exercise", "Adventure sports", "Travel fitness",
            "Generous wellness spending", "International health practices"
        ),
        stressManagement = "Travel spending, adventure purchases, educational investments",
        bodyAreas = listOf("Neck", "Throat", "Jaw", "Thyroid"),

        hobbySuggestions = listOf(
            "Collecting travel items", "Adventure gear", "Educational purchases",
            "International investments", "Sports equipment", "Books"
        ),
        creativeOutlets = listOf("Value-based content", "Financial teaching", "Abundance art"),
        leisureActivities = listOf("Shopping adventures", "Travel planning", "Financial learning"),

        lifeThemes = listOf("Financial freedom", "Generous wealth", "Abundant values", "Growth through resources"),
        soulPurpose = "To embody abundant values and teach financial freedom",
        karmaLessons = listOf("Financial discipline", "Budgeting", "Saving", "Practical wealth management"),
        spiritualGifts = listOf("Abundant manifestation", "Generous spirit", "Optimistic values"),

        homeStyle = "Comfortable, spacious, travel-themed, generous hospitality",
        familyRole = "The generous provider, optimistic about money, teaches abundance",
        domesticNeeds = listOf("Financial freedom", "Space", "Quality for adventures", "International items"),

        socialStyle = "Generous with friends, values freedom and honesty",
        communicationStrengths = listOf("Honest about money", "Generous expression", "Abundant talk"),
        networkingApproach = "Through shared values, educational circles, international business",
        friendshipStyle = "Generous friend, values honesty and freedom"
    )

    private fun sagittarius3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 3,

        strengths = listOf("Philosophical communication", "Enthusiastic learning", "Honest speech", "Teaching ability"),
        challenges = listOf("Tactless communication", "Exaggeration", "Preaching", "Scattered thinking"),
        motivations = listOf("Sharing truth", "Teaching others", "Learning broadly", "Intellectual freedom"),
        talents = listOf("Teaching", "Storytelling", "Languages", "Philosophical writing"),
        coreTraits = listOf("Honest communicator", "Enthusiastic learner", "Philosophical thinker", "Truth-teller"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through honest communication and philosophical ideas",

        careerFields = listOf(
            "Teaching", "Publishing", "Journalism", "Broadcasting",
            "Languages", "Philosophy writing", "Educational content", "Travel writing"
        ),
        businessIdeas = listOf(
            "Educational blog",
            "Philosophy courses",
            "Language teaching",
            "Travel writing",
            "Publishing company",
            "Podcast network",
            "International communication",
            "Truth-telling platform"
        ),
        workStyle = "Communicative, needs intellectual freedom, big-picture focused",
        idealWorkEnvironment = "Educational, diverse subjects, freedom in expression, international",
        leadershipStyle = "Leads through teaching and inspiring with big ideas",

        loveStyle = "Intellectual attraction first, honest and direct communication",
        romanticNeeds = listOf("Intellectual stimulation", "Honest talk", "Philosophical discussions", "Freedom to speak"),
        idealPartnerTraits = listOf("Intellectually curious", "Honest", "Open-minded", "Well-traveled", "Educated"),
        relationshipChallenges = listOf("Tactlessness", "Know-it-all tendency", "Need for intellectual freedom"),
        dealbreakers = listOf("Dishonesty", "Close-mindedness", "Intellectual limitation", "No curiosity"),

        moneyApproach = "Earns through teaching, writing, speaking, communication",
        incomeStreams = listOf(
            "Teaching fees", "Publishing income", "Speaking engagements",
            "Writing income", "Language teaching", "Educational content", "Podcasts"
        ),
        spendingTendencies = "Spends on books, courses, travel for learning, educational tech",
        wealthBuildingTips = listOf(
            "Build teaching brand",
            "Create educational products",
            "International writing income",
            "Multiple communication streams"
        ),

        learningStyle = "Broad, philosophical, learns many subjects enthusiastically",
        educationApproach = "Higher education, diverse subjects, international study, self-taught",
        skillDevelopment = listOf("Teaching", "Languages", "Writing", "Public speaking", "Philosophy"),
        mentalStrengths = listOf("Big-picture thinking", "Philosophical wisdom", "Quick comprehension", "Enthusiasm"),

        healthFocus = listOf("Lungs", "Nervous system", "Arms", "Hands", "Mental health"),
        wellnessActivities = listOf(
            "Outdoor activities", "Sports", "Active learning", "Travel",
            "Yoga", "Breath work", "Movement"
        ),
        stressManagement = "Learning new things, teaching, writing, travel, outdoor activities",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Language learning", "Philosophy study", "Travel blogging", "Podcasting",
            "Teaching hobbies", "Writing", "Public speaking", "Cultural study"
        ),
        creativeOutlets = listOf("Writing", "Teaching content", "Travel blogs", "Philosophical podcasts"),
        leisureActivities = listOf("Reading widely", "Learning", "Teaching", "Short trips", "Conversations"),

        lifeThemes = listOf("Truth-telling", "Teaching", "Intellectual freedom", "Philosophical communication"),
        soulPurpose = "To communicate truth and inspire learning through honest expression",
        karmaLessons = listOf("Tact", "Listening", "Depth over breadth", "Humility in knowledge"),
        spiritualGifts = listOf("Truth-speaking", "Teaching wisdom", "Inspiring communication"),

        homeStyle = "Books everywhere, educational setup, international decor, learning spaces",
        familyRole = "The teacher, storyteller, truth-teller, intellectual guide",
        domesticNeeds = listOf("Library space", "Good internet", "Learning areas", "Travel planning space"),

        socialStyle = "Friendly, honest, loves diverse conversations and debates",
        communicationStrengths = listOf("Honesty", "Enthusiasm", "Teaching", "Philosophical depth", "Humor"),
        networkingApproach = "Through education, travel, diverse circles, intellectual groups",
        friendshipStyle = "Many friends from different backgrounds, honest connections"
    )

    private fun sagittarius4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 4,

        strengths = listOf("Spacious home", "International roots", "Philosophical family", "Optimistic foundation"),
        challenges = listOf("Restless at home", "Family bluntness", "Avoiding domestic routine", "Outgrowing roots"),
        motivations = listOf("Freedom at home", "Philosophical roots", "International family", "Spacious living"),
        talents = listOf("Creating inspiring home", "Teaching family", "International hospitality"),
        coreTraits = listOf("Free-spirited at home", "Philosophically rooted", "Internationally minded", "Optimistic core"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through expansive home and philosophical roots",

        careerFields = listOf(
            "Home-based education", "International real estate", "Family business (travel/education)",
            "Property investment abroad", "Home publishing", "Retreat center"
        ),
        businessIdeas = listOf(
            "Home teaching studio",
            "International property rental",
            "Family travel business",
            "Home-based coaching",
            "Educational retreat center",
            "Publishing from home",
            "International homestay",
            "Philosophy teaching at home"
        ),
        workStyle = "May work from spacious home, needs freedom at base",
        idealWorkEnvironment = "Home office with space, international connections, philosophical",
        leadershipStyle = "Leads family with optimism and philosophical guidance",

        loveStyle = "Wants adventurous partner for family life, needs space at home",
        romanticNeeds = listOf("Freedom at home", "Philosophical family values", "Space", "Honesty"),
        idealPartnerTraits = listOf("Independent", "Philosophical", "Adventurous", "Optimistic", "Honest"),
        relationshipChallenges = listOf("Restlessness at home", "Need for space", "Family tactlessness"),
        dealbreakers = listOf("Confining home", "Dishonest family", "Narrow roots", "No freedom"),

        moneyApproach = "Invests in spacious property, international real estate, home education",
        incomeStreams = listOf(
            "Home business", "Property income", "International real estate",
            "Home teaching", "Family ventures", "Retreat income"
        ),
        spendingTendencies = "Spends on spacious home, international decor, family travel, education",
        wealthBuildingTips = listOf(
            "International property investment",
            "Home education business",
            "Rental properties abroad",
            "Family business expansion"
        ),

        learningStyle = "Learns from family wisdom, philosophical roots, international heritage",
        educationApproach = "Family teaching, home education, philosophical foundations",
        skillDevelopment = listOf("Family wisdom", "Home management", "Philosophical foundation", "International roots"),
        mentalStrengths = listOf("Optimistic core", "Philosophical grounding", "Family wisdom"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health", "Digestive system"),
        wellnessActivities = listOf(
            "Home yoga", "Outdoor family activities", "Backyard sports",
            "Family hikes", "Home gym", "Garden work"
        ),
        stressManagement = "Home retreat, family time, outdoor home space, philosophical reflection",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home improvement", "Family genealogy (international)", "Gardening", "Home sports",
            "Family philosophy", "International home decor", "Backyard adventures"
        ),
        creativeOutlets = listOf("Home design", "Family storytelling", "Philosophical home projects"),
        leisureActivities = listOf("Home relaxation", "Family gatherings", "Backyard activities", "Home learning"),

        lifeThemes = listOf("Spacious home", "Philosophical roots", "International family", "Freedom at home"),
        soulPurpose = "To create expansive home and pass on philosophical family wisdom",
        karmaLessons = listOf("Domestic commitment", "Family tact", "Home routine", "Root stability"),
        spiritualGifts = listOf("Optimistic foundation", "Family wisdom", "Home inspiration"),

        homeStyle = "Spacious, international decor, books, travel photos, outdoor access",
        familyRole = "The adventurer, family philosopher, optimist, truth-teller",
        domesticNeeds = listOf("Space", "Freedom", "Outdoor access", "International touches", "Library"),

        socialStyle = "Open home, international hospitality, honest family sharing",
        communicationStrengths = listOf("Family honesty", "Philosophical home talk", "Inspiring stories"),
        networkingApproach = "Through family connections, international contacts, home hospitality",
        friendshipStyle = "Friends welcome at spacious home, honest family integration"
    )

    private fun sagittarius5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 5,

        strengths = listOf("Adventurous creativity", "Playful optimism", "Romantic freedom", "Sports excellence"),
        challenges = listOf("Commitment-phobic in romance", "Restless in play", "Overpromising fun", "Tactless flirting"),
        motivations = listOf("Adventurous fun", "Creative freedom", "Romantic exploration", "Playful growth"),
        talents = listOf("Sports", "Adventure activities", "Teaching through play", "Travel creativity"),
        coreTraits = listOf("Playfully adventurous", "Romantically free", "Optimistically creative", "Sporting"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through adventurous play and romantic freedom",

        careerFields = listOf(
            "Sports", "Adventure entertainment", "Travel entertainment", "Teaching (fun)",
            "Children's education", "Outdoor recreation", "Creative coaching", "Adventure sports"
        ),
        businessIdeas = listOf(
            "Adventure sports company",
            "Travel entertainment",
            "Children's education adventures",
            "Sports coaching business",
            "Outdoor recreation company",
            "Creative travel content",
            "Adventure dating service",
            "International kids' programs"
        ),
        workStyle = "Playful, adventurous, needs fun in work, freedom in creativity",
        idealWorkEnvironment = "Fun, adventurous, sports-oriented, creative freedom, international",
        leadershipStyle = "Inspires through playful optimism and adventurous example",

        loveStyle = "Adventurous romance, needs freedom, honest and playful",
        romanticNeeds = listOf("Freedom", "Adventure", "Honesty", "Playfulness", "Growth together"),
        idealPartnerTraits = listOf("Adventurous", "Independent", "Playful", "Honest", "Optimistic", "Sporty"),
        relationshipChallenges = listOf("Commitment fears", "Need for freedom", "Tactless honesty", "Restlessness"),
        dealbreakers = listOf("Clinginess", "Boring dates", "No adventure", "Dishonesty", "Jealousy"),

        moneyApproach = "Earns through sports, adventure, creative play, teaching fun",
        incomeStreams = listOf(
            "Sports income", "Adventure business", "Creative entertainment",
            "Teaching fees", "Travel content", "Outdoor recreation", "Coaching"
        ),
        spendingTendencies = "Spends on adventures, sports, dates, entertainment, travel fun",
        wealthBuildingTips = listOf(
            "Monetize adventure hobbies",
            "Build sports brand",
            "Create adventure content",
            "Teaching through fun"
        ),

        learningStyle = "Learns through play, sports, adventure, hands-on fun",
        educationApproach = "Creative learning, sports education, adventure-based, experiential",
        skillDevelopment = listOf("Sports mastery", "Adventure skills", "Creative teaching", "Play leadership"),
        mentalStrengths = listOf("Optimistic creativity", "Playful strategy", "Adventure planning"),

        healthFocus = listOf("Heart", "Back", "Spine", "Sports injuries"),
        wellnessActivities = listOf(
            "Outdoor sports", "Adventure activities", "Hiking", "Running",
            "Team sports", "Travel fitness", "Active play", "Horseback riding"
        ),
        stressManagement = "Adventure, sports, creative play, outdoor activities, romantic fun",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Adventure sports", "Travel for fun", "Outdoor hobbies", "Sports",
            "Creative adventures", "Dating exploration", "International entertainment"
        ),
        creativeOutlets = listOf("Adventure content", "Sports art", "Travel creativity", "Playful teaching"),
        leisureActivities = listOf("Sports", "Adventures", "Dating", "Entertainment", "Travel play"),

        lifeThemes = listOf("Adventurous play", "Romantic freedom", "Creative exploration", "Joyful growth"),
        soulPurpose = "To inspire joy through adventurous creativity and playful wisdom",
        karmaLessons = listOf("Romantic commitment", "Follow-through in fun", "Tact in play", "Depth in creativity"),
        spiritualGifts = listOf("Joyful optimism", "Playful wisdom", "Adventurous spirit"),

        homeStyle = "Playful spaces, sports equipment, adventure decor, outdoor play areas",
        familyRole = "The playful adventurer, sports enthusiast, creative optimist",
        domesticNeeds = listOf("Play space", "Sports area", "Outdoor access", "Entertainment room"),

        socialStyle = "Playful, adventurous, entertaining, honest in fun",
        communicationStrengths = listOf("Playful banter", "Honest flirting", "Inspiring stories", "Humorous"),
        networkingApproach = "Through sports, adventures, entertainment, playful circles",
        friendshipStyle = "Fun friendships, adventure buddies, playful connections"
    )

    private fun sagittarius6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 6,

        strengths = listOf("Optimistic work ethic", "Teaching service", "Health philosophy", "Big-picture productivity"),
        challenges = listOf("Restless routine", "Over-promising at work", "Scattered tasks", "Preaching to coworkers"),
        motivations = listOf("Meaningful work", "Health freedom", "Service through teaching", "Growth at work"),
        talents = listOf("Teaching", "Health coaching", "International service", "Optimistic productivity"),
        coreTraits = listOf("Optimistic worker", "Teaching service", "Health-conscious", "Growth-oriented"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through meaningful service and optimistic work",

        careerFields = listOf(
            "Education", "Health coaching", "International service", "Sports medicine",
            "Wellness teaching", "Holistic health", "Veterinary work (large animals)", "Travel healthcare"
        ),
        businessIdeas = listOf(
            "Health coaching practice",
            "Wellness education",
            "International health services",
            "Sports wellness business",
            "Teaching wellness",
            "Holistic health education",
            "Travel health consulting",
            "Fitness philosophy courses"
        ),
        workStyle = "Needs meaningful work, freedom in routine, big-picture service",
        idealWorkEnvironment = "Educational, health-focused, freedom in daily work, international",
        leadershipStyle = "Leads through optimistic service example and teaching",

        loveStyle = "Attracts through work ethic, values healthy lifestyle together",
        romanticNeeds = listOf("Healthy partnership", "Work freedom", "Active lifestyle", "Honesty"),
        idealPartnerTraits = listOf("Health-conscious", "Independent", "Active", "Optimistic", "Growth-minded"),
        relationshipChallenges = listOf("Work restlessness", "Routine boredom", "Preaching about health"),
        dealbreakers = listOf("Unhealthy lifestyle", "Work control", "No growth mindset", "Pessimism"),

        moneyApproach = "Earns through teaching, health services, meaningful daily work",
        incomeStreams = listOf(
            "Teaching income", "Health coaching", "Wellness services",
            "International work", "Service fees", "Education", "Consulting"
        ),
        spendingTendencies = "Spends on health, education, work tools, wellness, travel for work",
        wealthBuildingTips = listOf(
            "Build teaching practice",
            "Health coaching business",
            "Educational products",
            "International service income"
        ),

        learningStyle = "Practical learning with big-picture understanding, health education",
        educationApproach = "Health education, vocational learning, teaching training, holistic studies",
        skillDevelopment = listOf("Teaching skills", "Health knowledge", "Service excellence", "Productivity wisdom"),
        mentalStrengths = listOf("Optimistic problem-solving", "Big-picture efficiency", "Health philosophy"),

        healthFocus = listOf("Digestive system", "Liver", "Hips", "Thighs", "Overall vitality"),
        wellnessActivities = listOf(
            "Outdoor exercise", "Running", "Hiking", "Yoga", "Sports",
            "Active routines", "Health adventures", "International wellness"
        ),
        stressManagement = "Exercise, outdoor activities, learning, teaching, health practices",
        bodyAreas = listOf("Intestines", "Digestive system", "Hips", "Thighs", "Liver"),

        hobbySuggestions = listOf(
            "Health study", "Wellness practices", "Outdoor fitness", "Teaching hobbies",
            "Sports", "International health travel", "Service volunteering"
        ),
        creativeOutlets = listOf("Health content", "Teaching materials", "Wellness blogs", "Service innovation"),
        leisureActivities = listOf("Active rest", "Health learning", "Outdoor activities", "Teaching"),

        lifeThemes = listOf("Meaningful work", "Health wisdom", "Teaching service", "Optimistic productivity"),
        soulPurpose = "To serve through teaching and inspire healthy, meaningful living",
        karmaLessons = listOf("Routine acceptance", "Detailed work", "Humility in service", "Patience with tasks"),
        spiritualGifts = listOf("Healing optimism", "Teaching service", "Health wisdom"),

        homeStyle = "Health-focused, organized for efficiency, workout space, outdoor access",
        familyRole = "The health teacher, optimistic worker, service example",
        domesticNeeds = listOf("Workout space", "Healthy kitchen", "Organized systems", "Outdoor access"),

        socialStyle = "Connects through work, health communities, teaching circles",
        communicationStrengths = listOf("Health teaching", "Optimistic work talk", "Service inspiration"),
        networkingApproach = "Through work, health circles, teaching communities, international service",
        friendshipStyle = "Active friends, workout buddies, teaching connections"
    )

    private fun sagittarius7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 7,

        strengths = listOf("Adventurous partnerships", "Honest relationships", "Growth-oriented connections", "Freedom in union"),
        challenges = listOf("Commitment fears", "Tactless with partner", "Need for independence", "Restless in relationship"),
        motivations = listOf("Growth together", "Adventurous partnership", "Honest relating", "Freedom in commitment"),
        talents = listOf("Inspiring partner", "Teaching in relationships", "Adventure together"),
        coreTraits = listOf("Adventurous partner", "Honest in relating", "Freedom-loving", "Growth-focused"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through adventurous partnerships and honest relating",

        careerFields = listOf(
            "International partnerships", "Education partnerships", "Travel business partnerships",
            "Teaching partnerships", "Philosophy consulting", "Adventure business partnerships"
        ),
        businessIdeas = listOf(
            "International joint ventures",
            "Education partnerships",
            "Travel business collaboration",
            "Teaching partnerships",
            "Adventure company co-founding",
            "Publishing partnerships",
            "Coaching partnerships",
            "International consulting"
        ),
        workStyle = "Works well with adventurous partners, needs freedom in collaboration",
        idealWorkEnvironment = "Partnership-based with freedom, international, growth-focused",
        leadershipStyle = "Leads partnerships with optimism and big vision",

        loveStyle = "Seeks adventurous partner, needs freedom and honesty in relationship",
        romanticNeeds = listOf("Adventure together", "Freedom", "Honesty", "Growth", "Independence"),
        idealPartnerTraits = listOf("Adventurous", "Independent", "Honest", "Optimistic", "Educated", "Open-minded"),
        relationshipChallenges = listOf("Commitment fears", "Need for space", "Tactlessness", "Restlessness"),
        dealbreakers = listOf("Clinginess", "Dishonesty", "Narrow-mindedness", "No adventure", "Pessimism"),

        moneyApproach = "Earns through partnerships, international ventures, teaching together",
        incomeStreams = listOf(
            "Partnership income", "International business", "Teaching partnerships",
            "Travel ventures", "Consulting together", "Publishing partnerships"
        ),
        spendingTendencies = "Spends on adventures together, education, travel with partner",
        wealthBuildingTips = listOf(
            "International partnerships",
            "Education business together",
            "Travel ventures",
            "Teaching collaborations"
        ),

        learningStyle = "Learns through relationships, partner teaching, growth together",
        educationApproach = "Partnership learning, international education, teaching together",
        skillDevelopment = listOf("Partnership skills", "Honest communication", "Growth relating", "Adventure together"),
        mentalStrengths = listOf("Partnership vision", "Honest relating", "Growth mindset"),

        healthFocus = listOf("Kidneys", "Lower back", "Bladder", "Partnership stress"),
        wellnessActivities = listOf(
            "Partner sports", "Adventure together", "Hiking with partner",
            "Travel fitness", "Yoga together", "Outdoor activities"
        ),
        stressManagement = "Adventures with partner, outdoor time together, honest talks, travel",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner adventures", "Travel together", "Sports with partner",
            "Learning together", "Outdoor hobbies", "International exploration"
        ),
        creativeOutlets = listOf("Partnership projects", "Travel content together", "Teaching collaborations"),
        leisureActivities = listOf("Adventures", "Travel", "Learning together", "Sports", "Cultural experiences"),

        lifeThemes = listOf("Adventurous partnership", "Growth together", "Honest relating", "Freedom in union"),
        soulPurpose = "To grow through adventurous partnerships and inspire honest relating",
        karmaLessons = listOf("Commitment", "Partnership tact", "Balance freedom and togetherness", "Listening"),
        spiritualGifts = listOf("Inspiring partnership", "Growth relating", "Honest connection"),

        homeStyle = "Shared adventures, travel decor, spacious for both, international touches",
        familyRole = "The adventurous partner, growth catalyst, honest spouse",
        domesticNeeds = listOf("Space for both", "Travel planning area", "Freedom zones", "Shared adventures"),

        socialStyle = "Partnership-oriented but independent, honest in relating",
        communicationStrengths = listOf("Honest partnership talk", "Inspiring relating", "Growth communication"),
        networkingApproach = "Through partnerships, international connections, education circles",
        friendshipStyle = "Partnership friendships, adventure couples, honest connections"
    )

    private fun sagittarius8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 8,

        strengths = listOf("Philosophical transformation", "Optimistic crisis handling", "Teaching depth", "Honest intimacy"),
        challenges = listOf("Avoiding deep emotions", "Over-philosophical about crisis", "Restless in depth", "Tactless intimacy"),
        motivations = listOf("Growth through crisis", "Deep truth seeking", "Transformational teaching", "Philosophical power"),
        talents = listOf("Crisis wisdom", "Teaching transformation", "Optimistic rebirth", "Deep honesty"),
        coreTraits = listOf("Philosophically deep", "Optimistically transformative", "Honest about crisis", "Growth through depth"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through philosophical transformation and optimistic depth",

        careerFields = listOf(
            "Psychology", "Philosophy of death", "Crisis counseling", "Transformational teaching",
            "International finance", "Deep research", "Investigative work", "Spiritual teaching"
        ),
        businessIdeas = listOf(
            "Crisis coaching practice",
            "Transformational teaching",
            "Philosophy counseling",
            "International investing",
            "Deep research consulting",
            "Truth investigation",
            "Spiritual transformation courses",
            "Honest therapy practice"
        ),
        workStyle = "Seeks deep meaningful work, philosophical about intensity, optimistic in crisis",
        idealWorkEnvironment = "Transformational, deep work with meaning, philosophical freedom, honest",
        leadershipStyle = "Leads through crisis with optimism and philosophical wisdom",

        loveStyle = "Seeks deep honest intimacy with freedom, philosophical about sexuality",
        romanticNeeds = listOf("Deep honesty", "Freedom in intimacy", "Philosophical connection", "Growth through depth"),
        idealPartnerTraits = listOf("Honest", "Deep", "Optimistic", "Growth-oriented", "Philosophical", "Open"),
        relationshipChallenges = listOf("Avoiding heavy emotions", "Need for freedom in depth", "Tactless honesty", "Restlessness"),
        dealbreakers = listOf("Dishonesty", "Shallow intimacy", "Pessimistic crisis handling", "No growth"),

        moneyApproach = "Optimistic investing, international finance, philosophical about shared resources",
        incomeStreams = listOf(
            "Investments", "International finance", "Crisis work", "Transformational teaching",
            "Deep research", "Psychology income", "Spiritual teaching", "Inheritance"
        ),
        spendingTendencies = "Invests optimistically, spends on transformation, education, spiritual growth",
        wealthBuildingTips = listOf(
            "International investing",
            "Transformational business",
            "Crisis opportunities",
            "Deep knowledge monetization"
        ),

        learningStyle = "Deep philosophical learning, growth through crisis, transformational education",
        educationApproach = "Psychology, philosophy, crisis wisdom, transformational studies, deep truth",
        skillDevelopment = listOf("Deep wisdom", "Crisis management", "Transformation teaching", "Philosophical insight"),
        mentalStrengths = listOf("Optimistic depth", "Philosophical crisis handling", "Growth mindset in transformation"),

        healthFocus = listOf("Reproductive system", "Elimination", "Hips", "Thighs", "Transformational health"),
        wellnessActivities = listOf(
            "Transformational yoga", "Outdoor healing", "Adventure therapy",
            "Deep movement", "Honest body work", "Travel for healing"
        ),
        stressManagement = "Philosophical reflection, outdoor crisis processing, adventure, teaching depth",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Hips", "Thighs"),

        hobbySuggestions = listOf(
            "Deep philosophy study", "Transformation learning", "Investigative hobbies",
            "International finance", "Crisis volunteering", "Spiritual depth exploration"
        ),
        creativeOutlets = listOf("Deep philosophical writing", "Transformation art", "Crisis teaching", "Honest expression"),
        leisureActivities = listOf("Deep study", "Philosophical exploration", "Transformational retreats", "International research"),

        lifeThemes = listOf("Philosophical transformation", "Growth through crisis", "Deep truth", "Optimistic rebirth"),
        soulPurpose = "To teach transformation wisdom and inspire growth through honest depth",
        karmaLessons = listOf("Emotional depth", "Staying through crisis", "Tact in intimacy", "Patience with darkness"),
        spiritualGifts = listOf("Crisis optimism", "Philosophical depth", "Transformational wisdom"),

        homeStyle = "Private but open, philosophical depth, travel items, transformational space",
        familyRole = "The philosophical guide, crisis optimist, transformation teacher",
        domesticNeeds = listOf("Privacy with space", "Deep study area", "Transformational space", "Freedom"),

        socialStyle = "Honest deep connections, philosophical circles, transformational communities",
        communicationStrengths = listOf("Deep honesty", "Philosophical insight", "Crisis wisdom", "Transformational teaching"),
        networkingApproach = "Through deep work, philosophical groups, transformational communities, international circles",
        friendshipStyle = "Deep honest friendships, philosophical bonds, growth through connection"
    )

    private fun sagittarius9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 9,

        strengths = listOf("Natural philosopher", "Love of travel", "Teaching mastery", "Optimistic wisdom"),
        challenges = listOf("Know-it-all", "Preachiness", "Over-promising", "Dogmatic beliefs"),
        motivations = listOf("Truth seeking", "Adventure", "Teaching", "Expansion", "Freedom"),
        talents = listOf("Teaching excellence", "Travel mastery", "Philosophical wisdom", "Languages"),
        coreTraits = listOf("Natural teacher", "Adventurer", "Philosopher", "Truth-seeker", "Explorer"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through teaching, travel, and philosophical wisdom (natural placement)",

        careerFields = listOf(
            "Higher education", "International business", "Travel industry", "Publishing",
            "Philosophy", "Religion", "Law", "Foreign languages", "Adventure tourism"
        ),
        businessIdeas = listOf(
            "International education company",
            "Travel business",
            "Publishing house",
            "Philosophy courses",
            "Adventure tourism",
            "Language school",
            "Study abroad programs",
            "Spiritual teaching"
        ),
        workStyle = "Freedom-loving, international focus, teaching-oriented, big-picture",
        idealWorkEnvironment = "International travel opportunities, higher education, freedom to explore",
        leadershipStyle = "Visionary and inspirational, leads through wisdom and adventure",

        loveStyle = "Seeks adventurous partner for life-long learning and travel",
        romanticNeeds = listOf("Shared adventure", "Intellectual growth", "Freedom", "Honest communication", "Exploration"),
        idealPartnerTraits = listOf("Adventurous", "Educated", "Open-minded", "Independent", "Philosophical", "Honest"),
        relationshipChallenges = listOf("Commitment to adventure over stability", "Preachiness", "Need for freedom"),
        dealbreakers = listOf("Close-mindedness", "No interest in growth", "Dishonesty", "Boring routine"),

        moneyApproach = "Earns through teaching, travel, international work, publishing",
        incomeStreams = listOf(
            "Teaching income", "Travel business", "International work",
            "Publishing royalties", "Speaking fees", "Consulting", "Education programs"
        ),
        spendingTendencies = "Spends on travel, education, books, experiences, adventures",
        wealthBuildingTips = listOf(
            "Build international business",
            "Create educational products",
            "Teaching empire",
            "Travel-based income streams"
        ),

        learningStyle = "Love of learning, big-picture understanding, experiential education",
        educationApproach = "Higher education enthusiast, multiple degrees, international study, self-taught",
        skillDevelopment = listOf("Teaching mastery", "Languages", "Philosophy", "Travel skills", "Cultural knowledge"),
        mentalStrengths = listOf("Wisdom", "Big-picture thinking", "Optimism", "Philosophical insight"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Sciatic nerve", "Travel health"),
        wellnessActivities = listOf(
            "Outdoor adventures", "Running", "Hiking", "Yoga", "Horseback riding",
            "Sports", "International wellness practices", "Active travel"
        ),
        stressManagement = "Travel, learning, teaching, outdoor adventures, philosophical study",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Travel", "Philosophy study", "Language learning", "Teaching",
            "Adventure sports", "Cultural exploration", "Reading", "Writing"
        ),
        creativeOutlets = listOf("Travel writing", "Teaching content", "Philosophy blogs", "Adventure photography"),
        leisureActivities = listOf("Travel", "Learning", "Teaching", "Outdoor adventures", "Cultural experiences"),

        lifeThemes = listOf("Truth", "Adventure", "Teaching", "Freedom", "Expansion", "Wisdom"),
        soulPurpose = "To seek truth, explore the world, and teach wisdom to others",
        karmaLessons = listOf("Humility", "Listening to other perspectives", "Commitment", "Depth over breadth"),
        spiritualGifts = listOf("Natural wisdom", "Teaching ability", "Optimistic faith", "Adventurous spirit"),

        homeStyle = "Travel souvenirs everywhere, books, maps, international decor, spacious",
        familyRole = "The teacher, adventurer, philosopher, optimist, truth-teller",
        domesticNeeds = listOf("Library", "Travel planning space", "Outdoor access", "International items"),

        socialStyle = "Friendly, outgoing, connects with people from all cultures",
        communicationStrengths = listOf("Teaching", "Storytelling", "Honesty", "Humor", "Inspiration", "Wisdom"),
        networkingApproach = "Through travel, education, international connections, teaching circles",
        friendshipStyle = "Friends from around the world, diverse connections, honest relationships"
    )

    private fun sagittarius10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 10,

        strengths = listOf("Inspirational career", "Teaching reputation", "International success", "Optimistic leadership"),
        challenges = listOf("Over-promising professionally", "Career restlessness", "Tactless at work", "Avoiding routine"),
        motivations = listOf("Meaningful career", "International recognition", "Teaching impact", "Freedom in profession"),
        talents = listOf("Professional teaching", "International business", "Inspiring leadership", "Career philosophy"),
        coreTraits = listOf("Inspirational professional", "Teaching leader", "Internationally successful", "Optimistic reputation"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through inspirational career and teaching leadership",

        careerFields = listOf(
            "Higher education leadership", "International business executive", "Publishing CEO",
            "Travel industry leader", "Sports management", "Philosophy professor", "Motivational speaking"
        ),
        businessIdeas = listOf(
            "International business empire",
            "Education company leadership",
            "Travel industry CEO",
            "Publishing house founder",
            "Coaching empire",
            "Sports management company",
            "Philosophy institute",
            "Global consulting firm"
        ),
        workStyle = "Visionary career path, needs freedom professionally, big-picture leadership",
        idealWorkEnvironment = "International opportunities, leadership with freedom, meaningful impact, travel",
        leadershipStyle = "Inspirational visionary, leads with optimism and big ideas",

        loveStyle = "Career important but seeks partner who shares vision and values",
        romanticNeeds = listOf("Support for career freedom", "Shared philosophy", "Independence", "Growth"),
        idealPartnerTraits = listOf("Supportive", "Independent", "Optimistic", "Growth-minded", "Honest"),
        relationshipChallenges = listOf("Career restlessness", "Work travel", "Professional freedom needs"),
        dealbreakers = listOf("Career jealousy", "No support", "Small thinking", "Dishonesty"),

        moneyApproach = "Earns through teaching, international leadership, inspiring work",
        incomeStreams = listOf(
            "Executive salary", "International business", "Teaching income",
            "Speaking fees", "Publishing", "Consulting", "Board positions"
        ),
        spendingTendencies = "Invests in career growth, travel, education, professional image",
        wealthBuildingTips = listOf(
            "Build international business",
            "Teaching empire",
            "Multiple ventures",
            "Leverage reputation"
        ),

        learningStyle = "Career-focused education, leadership development, international business",
        educationApproach = "Higher education, MBA, international study, teaching credentials",
        skillDevelopment = listOf("Leadership", "International business", "Teaching", "Public speaking", "Vision"),
        mentalStrengths = listOf("Visionary thinking", "Optimistic strategy", "Big-picture planning"),

        healthFocus = listOf("Knees", "Bones", "Skin", "Career stress", "Travel health"),
        wellnessActivities = listOf(
            "Outdoor exercise", "Sports", "Travel fitness", "Yoga",
            "Running", "Hiking", "Active leisure"
        ),
        stressManagement = "Travel, outdoor activities, teaching, adventure, philosophical reflection",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth"),

        hobbySuggestions = listOf(
            "Professional travel", "Industry conferences", "Sports",
            "International networking", "Teaching hobbies", "Adventure"
        ),
        creativeOutlets = listOf("Professional writing", "Teaching content", "Industry innovation", "Speaking"),
        leisureActivities = listOf("Travel", "Professional events", "Outdoor activities", "International culture"),

        lifeThemes = listOf("Inspirational career", "International success", "Teaching leadership", "Meaningful impact"),
        soulPurpose = "To inspire through career and teach wisdom on a large scale",
        karmaLessons = listOf("Professional commitment", "Follow-through", "Tact in leadership", "Routine acceptance"),
        spiritualGifts = listOf("Inspirational authority", "Teaching leadership", "Visionary career"),

        homeStyle = "Status through spaciousness, international decor, travel office, books",
        familyRole = "The inspirational provider, teaching parent, career role model, optimist",
        domesticNeeds = listOf("Home office", "Travel planning space", "Library", "Professional space"),

        socialStyle = "Professional networking, international circles, inspirational presence",
        communicationStrengths = listOf("Inspirational speaking", "Professional honesty", "Teaching authority", "Visionary talk"),
        networkingApproach = "Through international business, teaching circles, professional travel",
        friendshipStyle = "Professional friendships, international connections, inspirational relationships"
    )

    private fun sagittarius11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 11,

        strengths = listOf("Diverse friendships", "Inspirational goals", "International community", "Optimistic networking"),
        challenges = listOf("Restless in groups", "Over-promising to friends", "Preachy in community", "Scattered goals"),
        motivations = listOf("Freedom in community", "Inspiring goals", "International friendships", "Group growth"),
        talents = listOf("Networking internationally", "Inspiring groups", "Teaching community", "Goal vision"),
        coreTraits = listOf("Socially adventurous", "Optimistic friend", "International networker", "Visionary goals"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through diverse friendships and inspirational goals",

        careerFields = listOf(
            "International NGOs", "Social movements", "Community education", "Global networking",
            "Social media (travel/education)", "Group coaching", "International activism"
        ),
        businessIdeas = listOf(
            "International community platform",
            "Global networking app",
            "Education social venture",
            "Travel community",
            "Teaching collective",
            "International activism",
            "Global innovation consulting",
            "Friendship travel company"
        ),
        workStyle = "Community-focused with freedom, international networking, inspiring groups",
        idealWorkEnvironment = "International community, diverse teams, freedom in collaboration, growth-focused",
        leadershipStyle = "Inspires communities with optimism and big vision",

        loveStyle = "Friends first, seeks partner who shares social values and goals",
        romanticNeeds = listOf("Shared goals", "Social freedom", "International friendships", "Growth together"),
        idealPartnerTraits = listOf("Socially open", "Adventurous", "Goal-oriented", "Optimistic", "International minded"),
        relationshipChallenges = listOf("Friends priority", "Social restlessness", "Need for diverse connections"),
        dealbreakers = listOf("Social jealousy", "Close-mindedness", "Small goals", "No friends"),

        moneyApproach = "Earns through international networks, community ventures, inspiring groups",
        incomeStreams = listOf(
            "Network income", "International ventures", "Community business",
            "Group teaching", "Social innovation", "Global consulting"
        ),
        spendingTendencies = "Spends on friends, group adventures, international causes, social experiences",
        wealthBuildingTips = listOf(
            "Leverage international network",
            "Build community business",
            "Group ventures",
            "Social innovation income"
        ),

        learningStyle = "Social learning, group education, international study, peer learning",
        educationApproach = "Community education, international groups, collaborative learning, diverse subjects",
        skillDevelopment = listOf("Networking", "International relations", "Group leadership", "Social innovation"),
        mentalStrengths = listOf("Visionary goals", "Social optimism", "Big-picture networking"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Social stress"),
        wellnessActivities = listOf(
            "Group sports", "Social fitness", "Community activities",
            "International sports", "Team adventures", "Friend activities"
        ),
        stressManagement = "Social time, travel with friends, group adventures, community activities",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "International friend groups", "Social travel", "Community sports",
            "Group learning", "Global causes", "Friend adventures", "Social clubs"
        ),
        creativeOutlets = listOf("Social content", "Group projects", "International collaboration", "Community innovation"),
        leisureActivities = listOf("Friend gatherings", "Social events", "International experiences", "Group adventures"),

        lifeThemes = listOf("International community", "Diverse friendships", "Inspirational goals", "Social freedom"),
        soulPurpose = "To inspire communities and connect people through optimistic vision",
        karmaLessons = listOf("Group commitment", "Following through for friends", "Listening in groups", "Focused goals"),
        spiritualGifts = listOf("Social optimism", "Community inspiration", "International connection"),

        homeStyle = "Social spaces, international friends welcome, diverse decor, party ready",
        familyRole = "The social connector, international friend bringer, community builder, optimist",
        domesticNeeds = listOf("Social space", "International hosting area", "Friend accommodations", "Adventure planning"),

        socialStyle = "Diverse friend groups, international connections, optimistic social presence",
        communicationStrengths = listOf("Social inspiration", "Honest friendship", "Group motivation", "International talk"),
        networkingApproach = "Through travel, education, international circles, diverse communities",
        friendshipStyle = "Many friends from different cultures, adventurous connections, honest relationships"
    )

    private fun sagittarius12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Sagittarius",
        houseNumber = 12,

        strengths = listOf("Spiritual wisdom", "Private teaching", "Hidden optimism", "Philosophical solitude"),
        challenges = listOf("Escapist wandering", "Avoiding reality", "Hidden restlessness", "Spiritual bypassing"),
        motivations = listOf("Spiritual truth", "Hidden wisdom", "Private growth", "Solitary exploration"),
        talents = listOf("Spiritual teaching", "Private philosophy", "Hidden optimism", "Meditative wisdom"),
        coreTraits = listOf("Spiritually philosophical", "Privately optimistic", "Hidden teacher", "Solitary seeker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through spiritual wisdom and private teaching",

        careerFields = listOf(
            "Spiritual teaching", "Retreat leadership", "Hospital/prison teaching", "Behind-scenes education",
            "Research", "Writing (solitary)", "Philosophy writing", "Meditation teaching"
        ),
        businessIdeas = listOf(
            "Spiritual retreat center",
            "Private teaching practice",
            "Philosophy writing",
            "Meditation courses",
            "Behind-scenes consulting",
            "Research services",
            "Spiritual publishing",
            "Private wisdom teaching"
        ),
        workStyle = "Behind-scenes teaching, private work, solitary research, spiritual service",
        idealWorkEnvironment = "Private space, spiritual freedom, solitary work, teaching from behind",
        leadershipStyle = "Teaches from behind, spiritual guide, hidden wisdom",

        loveStyle = "Seeks spiritual connection, needs private space, philosophical intimacy",
        romanticNeeds = listOf("Spiritual depth", "Privacy", "Philosophical connection", "Understanding of solitude"),
        idealPartnerTraits = listOf("Spiritually aware", "Understanding", "Philosophical", "Respectful of space"),
        relationshipChallenges = listOf("Escapist tendencies", "Need for solitude", "Spiritual bypassing", "Hidden restlessness"),
        dealbreakers = listOf("No spiritual depth", "Invasion of privacy", "Materialism", "Close-mindedness"),

        moneyApproach = "Earns through spiritual work, private teaching, behind-scenes education",
        incomeStreams = listOf(
            "Spiritual teaching", "Retreat income", "Writing", "Private coaching",
            "Research grants", "Behind-scenes work", "Meditation teaching"
        ),
        spendingTendencies = "Spends on spiritual growth, retreats, books, solitude, private experiences",
        wealthBuildingTips = listOf(
            "Build spiritual teaching business",
            "Private coaching practice",
            "Philosophy writing income",
            "Retreat center development"
        ),

        learningStyle = "Spiritual study, solitary learning, meditative wisdom, private philosophy",
        educationApproach = "Spiritual education, private study, philosophy, behind-scenes learning",
        skillDevelopment = listOf("Spiritual teaching", "Meditation", "Philosophy", "Private wisdom", "Research"),
        mentalStrengths = listOf("Spiritual wisdom", "Philosophical depth", "Hidden optimism", "Meditative insight"),

        healthFocus = listOf("Feet", "Immune system", "Spiritual health", "Hidden health issues"),
        wellnessActivities = listOf(
            "Private yoga", "Meditation", "Solitary walks", "Spiritual practices",
            "Retreat activities", "Private exercise", "Contemplative movement"
        ),
        stressManagement = "Solitude, spiritual practice, meditation, private reflection, nature walks",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Meditation", "Spiritual study", "Philosophy reading", "Private writing",
            "Solitary travel", "Retreat attending", "Dream study", "Contemplation"
        ),
        creativeOutlets = listOf("Spiritual writing", "Philosophy art", "Private teaching", "Meditative creativity"),
        leisureActivities = listOf("Spiritual retreats", "Solitude", "Meditation", "Private study", "Nature walks"),

        lifeThemes = listOf("Spiritual wisdom", "Hidden teaching", "Private philosophy", "Solitary truth-seeking"),
        soulPurpose = "To discover and teach spiritual truth through private wisdom",
        karmaLessons = listOf("Facing reality", "Grounding spirituality", "Avoiding escapism", "Present-moment awareness"),
        spiritualGifts = listOf("Spiritual wisdom", "Hidden teaching", "Philosophical insight", "Meditative clarity"),

        homeStyle = "Spiritual sanctuary, private library, meditation space, contemplative retreat",
        familyRole = "The spiritual guide, private teacher, hidden wisdom keeper, philosophical support",
        domesticNeeds = listOf("Privacy", "Meditation space", "Library", "Spiritual environment", "Solitude areas"),

        socialStyle = "Few close spiritual friends, private connections, philosophical circles",
        communicationStrengths = listOf("Spiritual teaching", "Philosophical wisdom", "Private guidance", "Meditative talk"),
        networkingApproach = "Through spiritual communities, retreat centers, private teaching, philosophy circles",
        friendshipStyle = "Few deep spiritual friendships, philosophical bonds, private connections"
    )
}
