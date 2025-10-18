package com.julesmeister.orbitandchill.service.suitability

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
            2 -> aries2ndHouse()
            3 -> aries3rdHouse()
            4 -> aries4thHouse()
            5 -> aries5thHouse()
            6 -> aries6thHouse()
            7 -> aries7thHouse()
            8 -> aries8thHouse()
            9 -> aries9thHouse()
            10 -> aries10thHouse()
            11 -> aries11thHouse()
            12 -> aries12thHouse()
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

    private fun aries2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 2,

        strengths = listOf("Financial independence", "Earning drive", "Money-making initiative", "Resourcefulness"),
        challenges = listOf("Impulsive spending", "Financial risk-taking", "Money conflicts"),
        motivations = listOf("Financial freedom", "Self-made wealth", "Resource control"),
        talents = listOf("Fast money moves", "Entrepreneurial finance", "Value creation"),
        coreTraits = listOf("Self-reliant earner", "Bold with money", "Value-driven", "Financially ambitious"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through financial independence and earning power",

        careerFields = listOf(
            "Sales", "Commission-based roles", "Financial trading", "Real estate",
            "Personal finance coaching", "Value investing", "Competitive sales", "Property flipping"
        ),
        businessIdeas = listOf(
            "Performance-based consulting",
            "High-ticket sales coaching",
            "Day trading business",
            "Real estate investment",
            "Commission-based agency",
            "Financial independence coaching",
            "Value arbitrage ventures",
            "Quick-flip businesses"
        ),
        workStyle = "Motivated by earning potential, prefers commission over salary",
        idealWorkEnvironment = "High earning potential, performance-based rewards, financial autonomy",
        leadershipStyle = "Leads through financial success, inspires others to earn",

        loveStyle = "Values independence in relationships, may attract through success",
        romanticNeeds = listOf("Financial partnership", "Respect for earning drive", "Shared values"),
        idealPartnerTraits = listOf("Financially independent", "Self-sufficient", "Values-aligned", "Ambitious"),
        relationshipChallenges = listOf("Money conflicts", "Independence vs partnership", "Spending differences"),
        dealbreakers = listOf("Financial dependency", "Gold-digging", "Money manipulation"),

        moneyApproach = "Aggressive earner, takes financial risks, self-made mindset",
        incomeStreams = listOf(
            "Commission sales", "Trading profits", "Real estate", "Entrepreneurship",
            "Performance bonuses", "Quick-turn investments"
        ),
        spendingTendencies = "Impulsive on wants, invests in self and experiences",
        wealthBuildingTips = listOf(
            "Channel competitive energy into earning",
            "Take calculated financial risks",
            "Build multiple income streams",
            "Invest in yourself first"
        ),

        learningStyle = "Learns about money through doing, trial and error",
        educationApproach = "Financial education, entrepreneurship courses, real-world experience",
        skillDevelopment = listOf("Sales skills", "Financial literacy", "Negotiation", "Value assessment"),
        mentalStrengths = listOf("Quick financial decisions", "Risk assessment", "Value recognition"),

        healthFocus = listOf("Neck", "Throat", "Thyroid", "Money stress affects health"),
        wellnessActivities = listOf(
            "Expensive fitness classes", "Personal training", "Outdoor activities",
            "Physical rewards for goals", "Adventure spending"
        ),
        stressManagement = "Spending on experiences, physical activity, making money moves",
        bodyAreas = listOf("Neck", "Throat", "Jaw", "Vocal cords"),

        hobbySuggestions = listOf(
            "Investing games", "Financial podcasts", "Competitive earning challenges",
            "Value hunting", "Auction bidding", "Collecting valuables"
        ),
        creativeOutlets = listOf("Money-making crafts", "Value creation", "Financial content"),
        leisureActivities = listOf("Shopping adventures", "Investment research", "Financial networking"),

        lifeThemes = listOf("Financial independence", "Self-worth", "Resource mastery", "Earning power"),
        soulPurpose = "To achieve financial independence and model self-made success",
        karmaLessons = listOf("Patience with wealth building", "Sharing resources", "Non-material values"),
        spiritualGifts = listOf("Manifestation power", "Earning ability", "Self-worth confidence"),

        homeStyle = "Comfortable but active, invests in home, functional luxury",
        familyRole = "The provider, financial leader, teaches earning",
        domesticNeeds = listOf("Financial security", "Personal space", "Quality possessions"),

        socialStyle = "Values-driven connections, attracts through success",
        communicationStrengths = listOf("Direct about money", "Value articulation", "Sales ability"),
        networkingApproach = "Transactional clarity, mutual value focus",
        friendshipStyle = "Values independence, respects earners"
    )

    private fun aries3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 3,

        strengths = listOf("Bold communication", "Quick thinking", "Mental courage", "Debate skills"),
        challenges = listOf("Argumentative", "Impulsive speech", "Mental impatience", "Sibling rivalry"),
        motivations = listOf("Intellectual conquest", "Being first to speak", "Mental dominance"),
        talents = listOf("Fast talking", "Assertive writing", "Quick learning", "Debate"),
        coreTraits = listOf("Direct communicator", "Mentally bold", "Fast thinker", "Competitive learner"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through bold communication and mental leadership",

        careerFields = listOf(
            "Journalism", "Debate", "Sales", "Teaching", "Broadcasting",
            "Writing", "Public speaking", "Communications", "Marketing"
        ),
        businessIdeas = listOf(
            "Bold content creation",
            "Debate coaching",
            "Sales training",
            "Assertive communication courses",
            "Fast-paced podcasting",
            "Competitive writing services",
            "Direct marketing agency",
            "Persuasion consulting"
        ),
        workStyle = "Fast-paced communication, needs mental stimulation, debates ideas",
        idealWorkEnvironment = "Dynamic, communication-focused, intellectually competitive",
        leadershipStyle = "Leads through ideas, inspires through bold messaging",

        loveStyle = "Mental attraction first, communicates desires directly",
        romanticNeeds = listOf("Intellectual stimulation", "Direct communication", "Mental challenges"),
        idealPartnerTraits = listOf("Quick-witted", "Direct", "Intellectually confident", "Debate-ready"),
        relationshipChallenges = listOf("Arguments", "Communication clashes", "Mental dominance"),
        dealbreakers = listOf("Passive communication", "Intellectual weakness", "Avoiding debate"),

        moneyApproach = "Earns through communication, writing, speaking, teaching",
        incomeStreams = listOf(
            "Speaking fees", "Writing", "Teaching", "Sales commissions",
            "Content creation", "Consulting"
        ),
        spendingTendencies = "Spends on books, courses, tech, communication tools",
        wealthBuildingTips = listOf(
            "Monetize your voice",
            "Build communication brand",
            "Create bold content",
            "Teach what you know"
        ),

        learningStyle = "Fast, competitive, learns through debate and discussion",
        educationApproach = "Short courses, debates, hands-on learning, competitive environments",
        skillDevelopment = listOf("Public speaking", "Writing", "Debate", "Quick thinking"),
        mentalStrengths = listOf("Fast processing", "Assertive ideas", "Competitive thinking"),

        healthFocus = listOf("Nervous system", "Shoulders", "Arms", "Hands", "Mental stress"),
        wellnessActivities = listOf(
            "Active hobbies", "Sports involving coordination", "Debate clubs",
            "Fast-paced activities", "Mental challenges"
        ),
        stressManagement = "Talking it out, writing, mental challenges, learning new things",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Debate clubs", "Fast writing", "Competitive learning", "Public speaking",
            "Blogging", "Podcasting", "Quick travel", "Communication games"
        ),
        creativeOutlets = listOf("Bold writing", "Assertive art", "Persuasive content", "Debate performance"),
        leisureActivities = listOf("Reading quickly", "Short trips", "Sibling activities", "Local exploration"),

        lifeThemes = listOf("Bold communication", "Mental courage", "Intellectual leadership", "Quick thinking"),
        soulPurpose = "To communicate boldly and inspire through assertive ideas",
        karmaLessons = listOf("Listening", "Mental patience", "Gentle communication", "Sibling harmony"),
        spiritualGifts = listOf("Truth-speaking", "Mental courage", "Idea leadership"),

        homeStyle = "Communicative household, books and tech, mentally stimulating",
        familyRole = "The communicator, teaches boldness, mental leader",
        domesticNeeds = listOf("Good internet", "Communication tools", "Learning space"),

        socialStyle = "Direct and bold, initiates conversations, mental connector",
        communicationStrengths = listOf("Directness", "Assertiveness", "Quick wit", "Debate skill"),
        networkingApproach = "Bold introductions, direct messaging, competitive banter",
        friendshipStyle = "Values intellectual equals, enjoys debate, competitive banter"
    )

    private fun aries4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 4,

        strengths = listOf("Independent home life", "Family leadership", "Emotional courage", "Self-reliant foundation"),
        challenges = listOf("Family conflicts", "Dominant parent energy", "Home stress", "Independence vs roots"),
        motivations = listOf("Family independence", "Personal sanctuary", "Emotional autonomy"),
        talents = listOf("Family leadership", "Home initiative", "Emotional boldness"),
        coreTraits = listOf("Independent at core", "Family pioneer", "Emotionally direct", "Self-made roots"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through family leadership and emotional independence",

        careerFields = listOf(
            "Real estate", "Home business", "Family enterprise", "Property development",
            "Interior design", "Home services", "Construction", "Relocation services"
        ),
        businessIdeas = listOf(
            "Home-based startup",
            "Family business leadership",
            "Real estate investment",
            "Property flipping",
            "Home renovation business",
            "Family coaching",
            "Emotional independence coaching",
            "Ancestral healing practice"
        ),
        workStyle = "May work from home, entrepreneurial family ventures, independent base",
        idealWorkEnvironment = "Home office, family business, independent operations",
        leadershipStyle = "Patriarchal/matriarchal, leads family boldly, protective leadership",

        loveStyle = "Wants partner to be family-oriented but independent",
        romanticNeeds = listOf("Emotional courage", "Family respect", "Home independence"),
        idealPartnerTraits = listOf("Family-oriented", "Emotionally strong", "Independent", "Protective"),
        relationshipChallenges = listOf("Family conflicts", "Dominance at home", "Independence vs intimacy"),
        dealbreakers = listOf("Emotional weakness", "Family disrespect", "Neediness at home"),

        moneyApproach = "Invests in property, real estate, family business ventures",
        incomeStreams = listOf(
            "Real estate", "Home business", "Property income", "Family ventures",
            "Home services", "Renovation profits"
        ),
        spendingTendencies = "Spends on home, family, property improvements",
        wealthBuildingTips = listOf(
            "Invest in real estate early",
            "Build home-based income",
            "Start family business",
            "Property development"
        ),

        learningStyle = "Learns about roots, family patterns, emotional independence",
        educationApproach = "Self-taught emotional intelligence, family systems, property knowledge",
        skillDevelopment = listOf("Emotional courage", "Family leadership", "Property management", "Independence"),
        mentalStrengths = listOf("Emotional clarity", "Family strategy", "Home planning"),

        healthFocus = listOf("Stomach", "Chest", "Emotional stress affects digestion"),
        wellnessActivities = listOf(
            "Home workouts", "Family activities", "Emotional release exercises",
            "Private fitness", "Protective practices"
        ),
        stressManagement = "Home retreat, family time, emotional expression, physical release",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home improvement", "Family projects", "Genealogy research",
            "Home fitness", "Private hobbies", "Family history"
        ),
        creativeOutlets = listOf("Home design", "Family storytelling", "Emotional art", "Ancestral crafts"),
        leisureActivities = listOf("Home relaxation", "Family gatherings", "Private retreats", "Property visits"),

        lifeThemes = listOf("Emotional independence", "Family leadership", "Home mastery", "Roots pioneering"),
        soulPurpose = "To lead family boldly and create independent emotional foundation",
        karmaLessons = listOf("Emotional vulnerability", "Family cooperation", "Patience at home", "Gentleness"),
        spiritualGifts = listOf("Emotional courage", "Family protection", "Home healing"),

        homeStyle = "Active, independent, personal gym/space, bold decor",
        familyRole = "The leader, protector, family pioneer, independent spirit",
        domesticNeeds = listOf("Personal space", "Activity room", "Independence within home"),

        socialStyle = "Private about home life, selective with family matters",
        communicationStrengths = listOf("Emotional directness", "Family advocacy", "Protection communication"),
        networkingApproach = "Protective of private life, family connections matter",
        friendshipStyle = "Friends become family, protective of inner circle"
    )

    private fun aries5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 5,

        strengths = listOf("Creative courage", "Romantic boldness", "Playful energy", "Competitive spirit in fun"),
        challenges = listOf("Romantic impulsiveness", "Risky creativity", "Drama in love", "Competitive play"),
        motivations = listOf("Creative expression", "Romantic conquest", "Winning at play"),
        talents = listOf("Bold creativity", "Romantic initiative", "Sports", "Performance courage"),
        coreTraits = listOf("Playfully bold", "Creatively pioneering", "Romantically direct", "Competitive joy"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through bold creativity, romance, and playful competition",

        careerFields = listOf(
            "Entertainment", "Sports", "Arts", "Performance", "Gaming",
            "Recreation", "Children's coaching", "Creative direction", "Event entertainment"
        ),
        businessIdeas = listOf(
            "Sports coaching business",
            "Creative performance company",
            "Children's activity center",
            "Competitive gaming ventures",
            "Entertainment startup",
            "Bold art business",
            "Romance coaching",
            "Adventure recreation company"
        ),
        workStyle = "Playful, creative, competitive, needs fun in work",
        idealWorkEnvironment = "Creative, playful, competitive, expressive freedom",
        leadershipStyle = "Inspiring through play, leads creative teams boldly",

        loveStyle = "Bold, direct, passionate pursuit, romantic initiative",
        romanticNeeds = listOf("Excitement", "Passion", "Playfulness", "Romantic adventure"),
        idealPartnerTraits = listOf("Adventurous", "Passionate", "Playful", "Bold", "Fun-loving"),
        relationshipChallenges = listOf("Impulsive romance", "Drama", "Competitive dynamics", "Boredom quickly"),
        dealbreakers = listOf("Boring partners", "Passive romance", "No excitement", "Low energy"),

        moneyApproach = "Earns through creativity, performance, sports, entertainment",
        incomeStreams = listOf(
            "Creative work", "Performance fees", "Sports income", "Entertainment",
            "Coaching", "Event revenue", "Gaming prizes"
        ),
        spendingTendencies = "Spends on fun, entertainment, dates, hobbies, creative pursuits",
        wealthBuildingTips = listOf(
            "Monetize your hobbies",
            "Turn play into profit",
            "Invest in creative ventures",
            "Build entertainment brand"
        ),

        learningStyle = "Playful, competitive, learns through games and creative expression",
        educationApproach = "Creative learning, sports education, performance training",
        skillDevelopment = listOf("Creative skills", "Sports", "Performance", "Play leadership"),
        mentalStrengths = listOf("Creative thinking", "Playful strategy", "Performance courage"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy"),
        wellnessActivities = listOf(
            "Competitive sports", "Dance", "Performance arts", "Playful workouts",
            "Active recreation", "Heart-pumping activities"
        ),
        stressManagement = "Play, creativity, romance, sports, fun activities",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Competitive sports", "Bold art", "Performance", "Gaming",
            "Dating adventures", "Creative hobbies", "Active play", "Drama"
        ),
        creativeOutlets = listOf("Bold art", "Performance", "Sports", "Creative competition", "Romantic expression"),
        leisureActivities = listOf("Dating", "Sports", "Creative projects", "Entertainment", "Playful adventures"),

        lifeThemes = listOf("Creative boldness", "Romantic courage", "Playful leadership", "Joyful competition"),
        soulPurpose = "To express creativity boldly and inspire playful courage",
        karmaLessons = listOf("Patience in love", "Gentle play", "Collaboration in creativity", "Humility in competition"),
        spiritualGifts = listOf("Creative fire", "Romantic courage", "Playful spirit"),

        homeStyle = "Playful spaces, creative areas, entertainment ready",
        familyRole = "The playful one, creative leader, romantic example",
        domesticNeeds = listOf("Creative space", "Entertainment area", "Playful environment"),

        socialStyle = "Playful, creative, romantic, center of fun attention",
        communicationStrengths = listOf("Creative expression", "Playful banter", "Romantic directness"),
        networkingApproach = "Through fun events, creative circles, playful connections",
        friendshipStyle = "Playful friendships, creative collaborations, competitive fun"
    )

    private fun aries6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 6,

        strengths = listOf("Work ethic", "Health initiative", "Service leadership", "Productivity drive"),
        challenges = listOf("Workplace conflicts", "Burnout", "Impatience with routine", "Stress headaches"),
        motivations = listOf("Work excellence", "Health mastery", "Service leadership"),
        talents = listOf("Fast work", "Health motivation", "Service innovation", "Productivity"),
        coreTraits = listOf("Hardworking", "Health-conscious", "Service-oriented", "Efficient"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through work excellence and health leadership",

        careerFields = listOf(
            "Healthcare", "Fitness", "Personal training", "Nutrition", "Coaching",
            "Operations", "Service industries", "Emergency medicine", "Physical therapy"
        ),
        businessIdeas = listOf(
            "Fitness coaching",
            "Health consulting",
            "Productivity coaching",
            "Wellness startup",
            "Work optimization services",
            "Fast service business",
            "Health tech app",
            "Efficiency consulting"
        ),
        workStyle = "Fast-paced, independent tasks, leads service teams",
        idealWorkEnvironment = "Active, health-focused, efficient, autonomous work",
        leadershipStyle = "Leads by work example, inspires productivity",

        loveStyle = "Attracts through work ethic, values health-conscious partners",
        romanticNeeds = listOf("Healthy lifestyle", "Productivity respect", "Active partnership"),
        idealPartnerTraits = listOf("Health-conscious", "Hardworking", "Active", "Productive"),
        relationshipChallenges = listOf("Work-life balance", "Health obsession", "Service before romance"),
        dealbreakers = listOf("Laziness", "Unhealthy habits", "Poor work ethic"),

        moneyApproach = "Earns through service, daily work, health industries",
        incomeStreams = listOf(
            "Service work", "Health coaching", "Fitness training", "Consulting",
            "Operations management", "Healthcare"
        ),
        spendingTendencies = "Spends on health, fitness, work tools, productivity gear",
        wealthBuildingTips = listOf(
            "Build service-based business",
            "Invest in health industry",
            "Create productivity products",
            "Monetize work expertise"
        ),

        learningStyle = "Practical, hands-on, learns through doing and practice",
        educationApproach = "Vocational training, health certifications, skill-based learning",
        skillDevelopment = listOf("Health knowledge", "Work skills", "Productivity methods", "Service excellence"),
        mentalStrengths = listOf("Practical thinking", "Problem-solving", "Efficiency focus"),

        healthFocus = listOf("Overall health", "Head", "Digestive system", "Stress management"),
        wellnessActivities = listOf(
            "Daily exercise", "HIIT workouts", "Competitive fitness", "Active routines",
            "Health optimization", "Martial arts"
        ),
        stressManagement = "Exercise, healthy routines, active stress relief, productivity",
        bodyAreas = listOf("Intestines", "Digestive system", "Head", "Nervous system"),

        hobbySuggestions = listOf(
            "Fitness challenges", "Health optimization", "Productivity hobbies",
            "Service projects", "Active routines", "Skill building"
        ),
        creativeOutlets = listOf("Health content", "Productivity systems", "Service innovation", "Wellness art"),
        leisureActivities = listOf("Active rest", "Health research", "Productive hobbies", "Service volunteer"),

        lifeThemes = listOf("Work mastery", "Health leadership", "Service excellence", "Daily improvement"),
        soulPurpose = "To serve boldly and inspire health and productivity",
        karmaLessons = listOf("Rest", "Work-life balance", "Patience with process", "Gentleness with body"),
        spiritualGifts = listOf("Healing energy", "Service spirit", "Work dedication"),

        homeStyle = "Clean, organized, home gym, health-focused",
        familyRole = "The health leader, work example, service provider",
        domesticNeeds = listOf("Workout space", "Healthy kitchen", "Organized systems"),

        socialStyle = "Meets people through work, health communities",
        communicationStrengths = listOf("Direct about health", "Work clarity", "Service focus"),
        networkingApproach = "Professional service networks, health circles",
        friendshipStyle = "Workout buddies, work friends, health-conscious connections"
    )

    private fun aries7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 7,

        strengths = listOf("Partnership initiative", "Relationship courage", "Dynamic partnerships", "Bold in relationships"),
        challenges = listOf("Attracts aggressive partners", "Relationship conflicts", "Independence vs partnership", "Dominance battles"),
        motivations = listOf("Dynamic partnerships", "Relationship leadership", "Independent togetherness"),
        talents = listOf("Partnership initiative", "Relationship boldness", "Dynamic connections"),
        coreTraits = listOf("Partnership pioneer", "Independently partnered", "Relationship bold", "Dynamically connected"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through bold partnerships and dynamic relationships",

        careerFields = listOf(
            "Business partnerships", "Sales", "Consulting", "Mediation",
            "Relationship coaching", "Legal services", "Negotiation", "Public relations"
        ),
        businessIdeas = listOf(
            "Partnership ventures",
            "Relationship coaching",
            "Bold consulting firm",
            "Dynamic agency",
            "Negotiation services",
            "Marriage coaching",
            "Partnership mediation",
            "Joint venture creation"
        ),
        workStyle = "Works well with partners who keep up, dynamic collaborations",
        idealWorkEnvironment = "Partnership-based, dynamic, independent collaboration",
        leadershipStyle = "Leads partnerships boldly, inspires through dynamic connections",

        loveStyle = "Seeks bold, independent partners, direct in relationships",
        romanticNeeds = listOf("Dynamic partner", "Independence", "Passion", "Excitement"),
        idealPartnerTraits = listOf("Bold", "Independent", "Confident", "Dynamic", "Passionate"),
        relationshipChallenges = listOf("Power struggles", "Independence conflicts", "Aggression", "Competition"),
        dealbreakers = listOf("Passivity", "Weakness", "Dependency", "Boring"),

        moneyApproach = "Earns through partnerships, negotiations, consulting",
        incomeStreams = listOf(
            "Partnership profits", "Consulting fees", "Sales commissions",
            "Negotiation services", "Relationship coaching"
        ),
        spendingTendencies = "Spends on partner, relationships, social image",
        wealthBuildingTips = listOf(
            "Create win-win partnerships",
            "Build consulting business",
            "Master negotiation",
            "Joint ventures"
        ),

        learningStyle = "Learns through partnerships, debates, dynamic interactions",
        educationApproach = "Partnership learning, debate education, relationship studies",
        skillDevelopment = listOf("Negotiation", "Partnership skills", "Relationship intelligence", "Mediation"),
        mentalStrengths = listOf("Partnership strategy", "Negotiation thinking", "Relationship clarity"),

        healthFocus = listOf("Kidneys", "Lower back", "Adrenal glands", "Partnership stress"),
        wellnessActivities = listOf(
            "Partner workouts", "Competitive sports with partner", "Dynamic couples activities",
            "Martial arts partnerships", "Dance with partner"
        ),
        stressManagement = "Partner time, dynamic relationships, physical partnership activities",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner sports", "Dynamic relationship hobbies", "Social partnerships",
            "Competitive couples activities", "Joint adventures"
        ),
        creativeOutlets = listOf("Partnership projects", "Relationship art", "Dynamic collaborations"),
        leisureActivities = listOf("Partner dates", "Social events", "Dynamic couple time", "Joint hobbies"),

        lifeThemes = listOf("Dynamic partnerships", "Relationship courage", "Independent togetherness", "Bold connections"),
        soulPurpose = "To pioneer dynamic partnerships and bold relationship models",
        karmaLessons = listOf("Cooperation", "Compromise", "Patience with partners", "Gentle relating"),
        spiritualGifts = listOf("Partnership courage", "Relationship boldness", "Dynamic connection ability"),

        homeStyle = "Shared spaces, partner-focused, dynamic decor",
        familyRole = "The partnership model, relationship leader, dynamic connector",
        domesticNeeds = listOf("Partner space", "Dynamic environment", "Independence areas"),

        socialStyle = "Partnership-oriented, dynamic in social settings",
        communicationStrengths = listOf("Direct relating", "Bold partnership communication", "Negotiation"),
        networkingApproach = "Through partnerships, dynamic connections, bold introductions",
        friendshipStyle = "Dynamic friendships, partnership-based, independent connections"
    )

    private fun aries8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 8,

        strengths = listOf("Transformational courage", "Financial boldness", "Sexual directness", "Crisis leadership"),
        challenges = listOf("Power struggles", "Financial risks", "Death/rebirth intensity", "Control battles"),
        motivations = listOf("Transformation", "Power", "Deep resources", "Rebirth"),
        talents = listOf("Crisis management", "Financial risk-taking", "Transformation leadership", "Deep courage"),
        coreTraits = listOf("Transformatively bold", "Financially fearless", "Sexually direct", "Crisis leader"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through transformation, power, and crisis courage",

        careerFields = listOf(
            "Finance", "Surgery", "Psychology", "Crisis management", "Investigation",
            "Tax services", "Insurance", "Transformation coaching", "Death services"
        ),
        businessIdeas = listOf(
            "Investment firm",
            "Crisis consulting",
            "Transformation coaching",
            "Psychology practice",
            "Financial planning",
            "Investigation services",
            "Bold therapy practice",
            "Power dynamics consulting"
        ),
        workStyle = "Intense, transformational, thrives in crisis, power-oriented",
        idealWorkEnvironment = "High-stakes, transformational, powerful, deep resources",
        leadershipStyle = "Crisis leadership, transformational, powerful presence",

        loveStyle = "Intense, passionate, sexually direct, deep intimacy seeker",
        romanticNeeds = listOf("Deep intimacy", "Sexual passion", "Transformational love", "Power balance"),
        idealPartnerTraits = listOf("Intense", "Powerful", "Sexually compatible", "Transformation-ready"),
        relationshipChallenges = listOf("Power struggles", "Sexual intensity", "Control issues", "Jealousy"),
        dealbreakers = listOf("Superficiality", "Sexual incompatibility", "Weakness", "Avoidance"),

        moneyApproach = "Aggressive investing, other people's money, bold financial moves",
        incomeStreams = listOf(
            "Investments", "Other people's money", "Insurance", "Tax work",
            "Crisis management", "Inheritance", "Power-based income"
        ),
        spendingTendencies = "Invests aggressively, spends on transformation, power symbols",
        wealthBuildingTips = listOf(
            "Master investing",
            "Work with OPM",
            "Crisis opportunities",
            "Transformational ventures"
        ),

        learningStyle = "Deep, intense, transformational learning, crisis-driven growth",
        educationApproach = "Psychology, finance, power dynamics, transformation studies",
        skillDevelopment = listOf("Financial mastery", "Crisis management", "Power intelligence", "Transformation"),
        mentalStrengths = listOf("Deep thinking", "Crisis clarity", "Power strategy"),

        healthFocus = listOf("Reproductive organs", "Elimination system", "Sexual health", "Transformation health"),
        wellnessActivities = listOf(
            "Intense workouts", "Transformational yoga", "Sexual health practices",
            "Power exercises", "Crisis fitness"
        ),
        stressManagement = "Intense exercise, sexual release, transformation work, crisis action",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Investing", "Psychology study", "Power dynamics", "Transformation hobbies",
            "Intense activities", "Crisis simulations"
        ),
        creativeOutlets = listOf("Intense art", "Transformational expression", "Power themes", "Crisis storytelling"),
        leisureActivities = listOf("Deep research", "Intense experiences", "Power activities", "Transformation practices"),

        lifeThemes = listOf("Transformation", "Power", "Crisis mastery", "Deep resources", "Rebirth"),
        soulPurpose = "To lead through transformation and master crisis courage",
        karmaLessons = listOf("Surrender", "Sharing power", "Gentle transformation", "Trust"),
        spiritualGifts = listOf("Phoenix energy", "Crisis wisdom", "Transformation power"),

        homeStyle = "Private, intense, transformation space, power aesthetics",
        familyRole = "The transformer, crisis manager, power holder",
        domesticNeeds = listOf("Privacy", "Transformation space", "Power symbols"),

        socialStyle = "Intense connections, power networks, transformation circles",
        communicationStrengths = listOf("Deep directness", "Power communication", "Crisis clarity"),
        networkingApproach = "Power connections, intense relationships, transformation networks",
        friendshipStyle = "Deep bonds, transformational friendships, power alliances"
    )

    private fun aries9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 9,

        strengths = listOf("Philosophical boldness", "Adventure seeking", "Teaching courage", "Belief leadership"),
        challenges = listOf("Dogmatic beliefs", "Impulsive travel", "Philosophical arguments", "Know-it-all tendency"),
        motivations = listOf("Truth seeking", "Adventure", "Teaching", "Expansion"),
        talents = listOf("Bold teaching", "Adventure leadership", "Philosophical courage", "Expansion pioneering"),
        coreTraits = listOf("Philosophically bold", "Adventurous", "Truth seeker", "Expansion leader"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through bold beliefs, adventure, and teaching courage",

        careerFields = listOf(
            "Teaching", "Travel", "Publishing", "Philosophy", "Law",
            "Higher education", "Adventure tourism", "Motivational speaking", "Religious leadership"
        ),
        businessIdeas = listOf(
            "Adventure travel company",
            "Bold teaching platform",
            "Philosophy courses",
            "Motivational speaking",
            "Travel blog/vlog",
            "Publishing house",
            "Belief coaching",
            "Adventure education"
        ),
        workStyle = "Expansive, adventurous, teaching-oriented, belief-driven",
        idealWorkEnvironment = "Educational, travel opportunities, philosophical freedom, expansion",
        leadershipStyle = "Teaches boldly, inspires through adventure and beliefs",

        loveStyle = "Seeks adventurous partners, shared beliefs important",
        romanticNeeds = listOf("Adventure", "Shared philosophy", "Growth", "Freedom"),
        idealPartnerTraits = listOf("Adventurous", "Open-minded", "Philosophical", "Growth-oriented"),
        relationshipChallenges = listOf("Dogmatic conflicts", "Too much freedom", "Philosophical arguments"),
        dealbreakers = listOf("Closed-mindedness", "No adventure", "Different core beliefs", "Small thinking"),

        moneyApproach = "Earns through teaching, travel, publishing, expansion ventures",
        incomeStreams = listOf(
            "Teaching", "Travel income", "Publishing", "Speaking fees",
            "Education", "Adventure tours", "Consulting"
        ),
        spendingTendencies = "Spends on travel, education, books, expansion experiences",
        wealthBuildingTips = listOf(
            "Monetize teaching",
            "Build education business",
            "Travel income",
            "Publish boldly"
        ),

        learningStyle = "Expansive, adventurous, learns through experience and travel",
        educationApproach = "Higher education, travel learning, philosophy, experiential education",
        skillDevelopment = listOf("Teaching", "Philosophy", "Travel skills", "Expansion thinking"),
        mentalStrengths = listOf("Big picture thinking", "Philosophical courage", "Expansion vision"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Travel health"),
        wellnessActivities = listOf(
            "Adventure sports", "Hiking", "Travel fitness", "Outdoor activities",
            "Expansive movements", "International sports"
        ),
        stressManagement = "Travel, adventure, learning, teaching, philosophical exploration",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Adventure travel", "Philosophy study", "Teaching hobbies", "Outdoor adventures",
            "Cultural exploration", "Religious study", "Publishing"
        ),
        creativeOutlets = listOf("Travel writing", "Philosophical art", "Adventure photography", "Teaching content"),
        leisureActivities = listOf("Travel", "Learning", "Teaching", "Adventure", "Cultural experiences"),

        lifeThemes = listOf("Adventure", "Truth seeking", "Expansion", "Teaching courage", "Belief pioneering"),
        soulPurpose = "To teach boldly and pioneer adventurous expansion",
        karmaLessons = listOf("Humility", "Listening to other beliefs", "Patience with learning", "Gentleness in teaching"),
        spiritualGifts = listOf("Truth courage", "Expansion spirit", "Teaching fire"),

        homeStyle = "International decor, books, travel souvenirs, expansive",
        familyRole = "The teacher, adventurer, expansion leader, belief holder",
        domesticNeeds = listOf("Library space", "Travel planning area", "Expansive environment"),

        socialStyle = "International friendships, philosophical circles, adventure groups",
        communicationStrengths = listOf("Bold teaching", "Philosophical clarity", "Adventurous storytelling"),
        networkingApproach = "Through travel, education, philosophy, adventure circles",
        friendshipStyle = "International friends, shared beliefs, adventure buddies"
    )

    private fun aries11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 11,

        strengths = listOf("Social leadership", "Friend loyalty", "Group pioneering", "Goal boldness"),
        challenges = listOf("Group conflicts", "Dominating friendships", "Impatient with causes", "Independent in groups"),
        motivations = listOf("Group leadership", "Goal achievement", "Social change", "Friendship boldness"),
        talents = listOf("Group organizing", "Friend leadership", "Goal initiative", "Social courage"),
        coreTraits = listOf("Social leader", "Friend champion", "Goal pioneer", "Group bold"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through social leadership and bold group participation",

        careerFields = listOf(
            "Community organizing", "Social media", "Networking", "Group leadership",
            "Activism", "Technology", "Innovation", "Social entrepreneurship"
        ),
        businessIdeas = listOf(
            "Social movement startup",
            "Networking platform",
            "Group coaching",
            "Community business",
            "Innovation consulting",
            "Social tech startup",
            "Activist organization",
            "Friend-based ventures"
        ),
        workStyle = "Group leadership, networks well, goal-oriented, socially bold",
        idealWorkEnvironment = "Team-based, innovation-focused, social causes, networked",
        leadershipStyle = "Leads groups boldly, inspires social action, pioneers causes",

        loveStyle = "Friends first, social circles important, independent in relationships",
        romanticNeeds = listOf("Friendship foundation", "Social compatibility", "Group acceptance", "Independence"),
        idealPartnerTraits = listOf("Socially active", "Friend-like", "Goal-oriented", "Independent"),
        relationshipChallenges = listOf("Friend vs lover", "Social time priority", "Group over couple"),
        dealbreakers = listOf("Social incompatibility", "Friend disapproval", "No social life"),

        moneyApproach = "Earns through networks, social ventures, group projects, innovation",
        incomeStreams = listOf(
            "Network income", "Social ventures", "Group projects", "Innovation",
            "Technology", "Community business", "Social enterprise"
        ),
        spendingTendencies = "Spends on friends, social causes, group activities, innovation",
        wealthBuildingTips = listOf(
            "Leverage network",
            "Start social venture",
            "Group investments",
            "Innovation income"
        ),

        learningStyle = "Group learning, social education, innovation study, peer learning",
        educationApproach = "Collaborative education, social learning, technology, innovation",
        skillDevelopment = listOf("Networking", "Social media", "Group leadership", "Innovation"),
        mentalStrengths = listOf("Social intelligence", "Goal clarity", "Innovation thinking"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Social stress"),
        wellnessActivities = listOf(
            "Group fitness", "Team sports", "Social workouts", "Friend activities",
            "Community wellness", "Innovative fitness"
        ),
        stressManagement = "Social time, friend support, group activities, innovation projects",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Group hobbies", "Social clubs", "Team activities", "Innovation projects",
            "Friend gatherings", "Community service", "Social causes"
        ),
        creativeOutlets = listOf("Social art", "Group projects", "Innovation creation", "Community expression"),
        leisureActivities = listOf("Friend time", "Group events", "Social gatherings", "Community activities"),

        lifeThemes = listOf("Social leadership", "Group pioneering", "Goal boldness", "Friend loyalty", "Innovation"),
        soulPurpose = "To lead social groups boldly and pioneer innovative causes",
        karmaLessons = listOf("Cooperation", "Patience with groups", "Sharing leadership", "Compromise"),
        spiritualGifts = listOf("Social courage", "Group pioneering", "Innovation spirit"),

        homeStyle = "Social spaces, friend gatherings, innovative tech, community-oriented",
        familyRole = "The social connector, friend bringer, community leader",
        domesticNeeds = listOf("Party space", "Tech setup", "Friend accommodations"),

        socialStyle = "Social leader, bold in groups, pioneer of friendships",
        communicationStrengths = listOf("Social boldness", "Group communication", "Innovation articulation"),
        networkingApproach = "Bold networking, group leadership, social pioneering",
        friendshipStyle = "Loyal leader of friends, bold social circles, pioneering friendships"
    )

    private fun aries12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aries",
        houseNumber = 12,

        strengths = listOf("Hidden courage", "Spiritual warrior", "Subconscious boldness", "Private leadership"),
        challenges = listOf("Hidden anger", "Unconscious conflicts", "Self-sabotage", "Hidden enemies"),
        motivations = listOf("Spiritual courage", "Hidden strength", "Unconscious mastery", "Private pioneering"),
        talents = listOf("Psychic courage", "Dream boldness", "Spiritual leadership", "Hidden power"),
        coreTraits = listOf("Secretly bold", "Spiritually courageous", "Privately pioneering", "Unconsciously fierce"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden courage and spiritual pioneering",

        careerFields = listOf(
            "Psychology", "Spiritual healing", "Hospital work", "Prison work",
            "Behind-the-scenes leadership", "Research", "Charity", "Retreat work"
        ),
        businessIdeas = listOf(
            "Spiritual coaching",
            "Psychology practice",
            "Healing retreat",
            "Behind-the-scenes consulting",
            "Dream work coaching",
            "Spiritual warrior training",
            "Hidden strength coaching",
            "Unconscious pattern work"
        ),
        workStyle = "Behind-the-scenes leadership, private work, spiritual service",
        idealWorkEnvironment = "Private, spiritual, healing-focused, alone time",
        leadershipStyle = "Spiritual warrior, leads from behind, hidden strength",

        loveStyle = "Private passion, hidden desires, spiritual connection needed",
        romanticNeeds = listOf("Privacy", "Spiritual bond", "Understanding of hidden self", "Alone time"),
        idealPartnerTraits = listOf("Spiritually aware", "Private", "Understanding", "Depth"),
        relationshipChallenges = listOf("Hidden anger", "Self-sabotage", "Unconscious patterns", "Secret conflicts"),
        dealbreakers = listOf("No spiritual depth", "Invasion of privacy", "Ignoring hidden needs"),

        moneyApproach = "Earns through spiritual work, behind-scenes roles, hidden talents",
        incomeStreams = listOf(
            "Spiritual work", "Psychology", "Charity work", "Behind-scenes",
            "Research", "Healing services", "Private coaching"
        ),
        spendingTendencies = "Spends on spiritual growth, retreats, private experiences, healing",
        wealthBuildingTips = listOf(
            "Monetize spiritual gifts",
            "Behind-scenes ventures",
            "Healing business",
            "Private coaching"
        ),

        learningStyle = "Intuitive, spiritual, learns through dreams and meditation",
        educationApproach = "Spiritual studies, psychology, behind-scenes learning, intuitive",
        skillDevelopment = listOf("Spiritual practices", "Psychology", "Dream work", "Hidden strength"),
        mentalStrengths = listOf("Unconscious wisdom", "Spiritual courage", "Hidden clarity"),

        healthFocus = listOf("Feet", "Immune system", "Hidden illnesses", "Spiritual health"),
        wellnessActivities = listOf(
            "Yoga", "Meditation", "Spiritual practices", "Dream work",
            "Private exercise", "Healing therapies", "Water activities"
        ),
        stressManagement = "Solitude, spiritual practice, meditation, dream work, healing",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Meditation", "Dream journaling", "Spiritual study", "Private art",
            "Healing practices", "Solitude activities", "Psychic development"
        ),
        creativeOutlets = listOf("Spiritual art", "Dream expression", "Hidden creativity", "Healing art"),
        leisureActivities = listOf("Retreats", "Meditation", "Solitude", "Spiritual practice", "Dream work"),

        lifeThemes = listOf("Hidden courage", "Spiritual warrior", "Unconscious mastery", "Private pioneering"),
        soulPurpose = "To master hidden courage and pioneer spiritual warriorship",
        karmaLessons = listOf("Conscious awareness", "Releasing hidden anger", "Self-forgiveness", "Surrender"),
        spiritualGifts = listOf("Spiritual warrior energy", "Hidden courage", "Psychic boldness"),

        homeStyle = "Private sanctuary, spiritual space, meditation area, hidden retreat",
        familyRole = "The spiritual guide, hidden protector, private strength",
        domesticNeeds = listOf("Privacy", "Meditation space", "Spiritual environment", "Solitude areas"),

        socialStyle = "Private, few close connections, spiritual circles only",
        communicationStrengths = listOf("Spiritual truth", "Hidden wisdom", "Psychic communication"),
        networkingApproach = "Spiritual networks, private connections, behind-scenes relationships",
        friendshipStyle = "Few deep spiritual friends, private bonds, sacred connections"
    )
}