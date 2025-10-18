package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Aquarius Placement Attributes
 * Innovative, humanitarian, independent identity
 */
object SunInAquariusAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> aquarius1stHouse()
            2 -> aquarius2ndHouse()
            3 -> aquarius3rdHouse()
            4 -> aquarius4thHouse()
            5 -> aquarius5thHouse()
            6 -> aquarius6thHouse()
            7 -> aquarius7thHouse()
            8 -> aquarius8thHouse()
            9 -> aquarius9thHouse()
            10 -> aquarius10thHouse()
            11 -> aquarius11thHouse()
            12 -> aquarius12thHouse()
            else -> null
        }
    }

    private fun aquarius1stHouse() = PlacementAttributes(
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
    )

    private fun aquarius10thHouse() = PlacementAttributes(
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
    )

    private fun aquarius11thHouse() = PlacementAttributes(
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

    private fun aquarius2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 2,

        strengths = listOf("Unique earning methods", "Tech-savvy finance", "Values independence", "Innovative income"),
        challenges = listOf("Unpredictable income", "Unconventional = risky", "Detached from material"),
        motivations = listOf("Financial freedom", "Innovative wealth", "Unique value system"),
        talents = listOf("Tech money", "Community wealth", "Future finance trends"),
        coreTraits = listOf("Financially innovative", "Tech-earning", "Independence-valued", "Future-oriented"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through innovative earning and unique value system",

        careerFields = listOf(
            "Cryptocurrency", "Tech finance", "Social enterprise", "Crowdfunding",
            "Innovation consulting", "Tech sales", "Network marketing", "Future tech"
        ),
        businessIdeas = listOf(
            "Crypto/blockchain ventures",
            "Tech financial services",
            "Community currency",
            "Innovation funding platform",
            "Tech product sales",
            "Future trend consulting",
            "Network-based income",
            "Social finance company"
        ),
        workStyle = "Independent earning, tech-based, prefers innovative payment models",
        idealWorkEnvironment = "Tech-forward, flexible compensation, equity-based",
        leadershipStyle = "Leads financial innovation, inspires unique earning",

        loveStyle = "Values shared progressive values over material wealth",
        romanticNeeds = listOf("Intellectual values", "Financial independence", "Shared ideals"),
        idealPartnerTraits = listOf("Financially independent", "Tech-savvy", "Progressive values", "Open-minded"),
        relationshipChallenges = listOf("Detached from material romance", "Unconventional money views"),
        dealbreakers = listOf("Materialism", "Traditional money views", "Financial control"),

        moneyApproach = "Innovative, tech-based, earns through networks and future trends",
        incomeStreams = listOf(
            "Tech ventures", "Crypto", "Network income", "Innovation consulting",
            "Social enterprises", "Crowdfunding", "Tech equity"
        ),
        spendingTendencies = "Spends on tech, causes, experiences, community, future trends",
        wealthBuildingTips = listOf(
            "Invest in emerging tech early",
            "Build network-based income",
            "Leverage community for wealth",
            "Stay ahead of trends"
        ),

        learningStyle = "Learns about innovative finance, tech trends, future economics",
        educationApproach = "Self-taught finance, online courses, tech education",
        skillDevelopment = listOf("Crypto knowledge", "Tech finance", "Network building", "Trend analysis"),
        mentalStrengths = listOf("Future financial vision", "Tech money understanding", "Innovation value"),

        healthFocus = listOf("Neck", "Throat", "Thyroid", "Tech stress"),
        wellnessActivities = listOf(
            "Group fitness", "Tech-assisted workouts", "Community wellness",
            "Innovative exercises", "Social sports"
        ),
        stressManagement = "Social support, tech breaks, community connection, innovation",
        bodyAreas = listOf("Neck", "Throat", "Thyroid", "Vocal cords"),

        hobbySuggestions = listOf(
            "Crypto investing", "Tech gadgets", "Future trends study", "Community projects",
            "Innovation research", "Social causes", "Network building"
        ),
        creativeOutlets = listOf("Tech art", "Digital assets", "Community value creation", "Innovation content"),
        leisureActivities = listOf("Tech shopping", "Community events", "Innovation conferences", "Social gatherings"),

        lifeThemes = listOf("Financial innovation", "Unique values", "Tech wealth", "Community economics"),
        soulPurpose = "To innovate financial systems and model progressive values",
        karmaLessons = listOf("Material grounding", "Financial stability", "Traditional value appreciation"),
        spiritualGifts = listOf("Future financial vision", "Community wealth", "Innovation value"),

        homeStyle = "Tech-integrated, minimalist, values experiences over things",
        familyRole = "The financial innovator, teaches progressive values",
        domesticNeeds = listOf("Tech setup", "Community space", "Future-forward environment"),

        socialStyle = "Values-based connections, attracts through uniqueness",
        communicationStrengths = listOf("Value articulation", "Tech communication", "Innovation talk"),
        networkingApproach = "Network-based wealth building, community value",
        friendshipStyle = "Values diverse perspectives, tech-savvy friends"
    )

    private fun aquarius3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 3,

        strengths = listOf("Innovative communication", "Tech-savvy mind", "Progressive ideas", "Network thinking"),
        challenges = listOf("Too detached intellectually", "Stubborn in beliefs", "Aloof communication"),
        motivations = listOf("Intellectual freedom", "Innovative ideas", "Progressive thinking"),
        talents = listOf("Tech communication", "Network building", "Future ideas", "Group facilitation"),
        coreTraits = listOf("Intellectually innovative", "Tech communicator", "Progressive thinker", "Network mind"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through innovative communication and progressive ideas",

        careerFields = listOf(
            "Tech writing", "Social media", "Innovation journalism", "Online education",
            "Tech broadcasting", "Network marketing", "Progressive media", "Future trends"
        ),
        businessIdeas = listOf(
            "Tech blog/podcast",
            "Social media agency",
            "Innovation newsletter",
            "Online course platform",
            "Tech journalism",
            "Network communication",
            "Progressive media company",
            "Future trend analysis"
        ),
        workStyle = "Independent thinking, online communication, network-based",
        idealWorkEnvironment = "Tech-forward, flexible, online, collaborative",
        leadershipStyle = "Thought leadership, inspires through innovative ideas",

        loveStyle = "Mental connection first, communication is key",
        romanticNeeds = listOf("Intellectual stimulation", "Progressive dialogue", "Tech communication"),
        idealPartnerTraits = listOf("Intellectually curious", "Tech-savvy", "Open-minded", "Communicative"),
        relationshipChallenges = listOf("Emotional detachment", "Too intellectual", "Aloof communication"),
        dealbreakers = listOf("Close-mindedness", "Anti-tech", "Traditional thinking", "Lack of curiosity"),

        moneyApproach = "Earns through communication, tech writing, online content, networks",
        incomeStreams = listOf(
            "Tech content", "Online courses", "Social media", "Network marketing",
            "Innovation consulting", "Speaking", "Writing"
        ),
        spendingTendencies = "Spends on tech, online services, education, community",
        wealthBuildingTips = listOf(
            "Build online presence",
            "Create tech content",
            "Leverage networks",
            "Monetize ideas"
        ),

        learningStyle = "Online learning, collaborative, learns through networks and tech",
        educationApproach = "Self-directed, online courses, peer learning, tech education",
        skillDevelopment = listOf("Tech communication", "Social media", "Network building", "Innovation thinking"),
        mentalStrengths = listOf("Abstract thinking", "Future ideas", "Systems thinking", "Network intelligence"),

        healthFocus = listOf("Nervous system", "Shoulders", "Arms", "Hands", "Tech stress"),
        wellnessActivities = listOf(
            "Group classes", "Tech-assisted fitness", "Community activities",
            "Social sports", "Mind-body balance"
        ),
        stressManagement = "Social connection, tech breaks, innovation projects, community",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Tech tinkering", "Online communities", "Social media", "Innovation research",
            "Group learning", "Future studies", "Progressive causes"
        ),
        creativeOutlets = listOf("Tech content", "Digital art", "Social media creation", "Innovation writing"),
        leisureActivities = listOf("Online forums", "Meetups", "Tech events", "Community gatherings", "Learning"),

        lifeThemes = listOf("Innovative communication", "Progressive ideas", "Tech thinking", "Network intelligence"),
        soulPurpose = "To communicate innovative ideas and inspire progressive thinking",
        karmaLessons = listOf("Emotional communication", "Listening", "Traditional wisdom", "Grounded thinking"),
        spiritualGifts = listOf("Visionary communication", "Future ideas", "Network consciousness"),

        homeStyle = "Tech-integrated, books and gadgets, communicative environment",
        familyRole = "The tech expert, idea person, progressive thinker",
        domesticNeeds = listOf("Fast internet", "Tech setup", "Communication space"),

        socialStyle = "Network builder, online presence, community connector",
        communicationStrengths = listOf("Innovation articulation", "Tech fluency", "Group facilitation"),
        networkingApproach = "Online networking, tech communities, progressive circles",
        friendshipStyle = "Intellectual friends, tech buddies, diverse network"
    )

    private fun aquarius4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 4,

        strengths = listOf("Unconventional home", "Community family", "Innovative roots", "Progressive foundation"),
        challenges = listOf("Emotional detachment from family", "Unstable roots", "Unconventional upbringing"),
        motivations = listOf("Freedom at home", "Community roots", "Progressive family"),
        talents = listOf("Creating chosen family", "Community building", "Innovative home life"),
        coreTraits = listOf("Unconventional roots", "Community-oriented", "Progressive core", "Tech home"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through unconventional home and progressive roots",

        careerFields = listOf(
            "Home tech", "Community housing", "Real estate innovation", "Smart homes",
            "Alternative living", "Home-based tech business", "Family therapy", "Ancestral healing"
        ),
        businessIdeas = listOf(
            "Smart home business",
            "Community housing project",
            "Home-based tech venture",
            "Alternative living spaces",
            "Family coaching",
            "Home innovation consulting",
            "Tech home services",
            "Community co-housing"
        ),
        workStyle = "Works from home, community-based ventures, tech integration",
        idealWorkEnvironment = "Home office with tech, community space, flexible",
        leadershipStyle = "Creates alternative family models, community leadership",

        loveStyle = "Needs emotional independence, family must accept uniqueness",
        romanticNeeds = listOf("Emotional freedom", "Accepting family", "Progressive partnership"),
        idealPartnerTraits = listOf("Emotionally independent", "Family-flexible", "Open-minded", "Tech-friendly"),
        relationshipChallenges = listOf("Emotional detachment", "Unconventional home needs", "Family independence"),
        dealbreakers = listOf("Traditional family expectations", "Emotional control", "Rigid home life"),

        moneyApproach = "Invests in home tech, community property, alternative real estate",
        incomeStreams = listOf(
            "Home-based business", "Tech home services", "Community housing",
            "Real estate innovation", "Smart home consulting"
        ),
        spendingTendencies = "Spends on home tech, community, family causes, alternative living",
        wealthBuildingTips = listOf(
            "Invest in home tech",
            "Community real estate",
            "Alternative housing",
            "Home-based business"
        ),

        learningStyle = "Learns about family systems, emotional independence, home innovation",
        educationApproach = "Self-directed emotional growth, tech home education, community learning",
        skillDevelopment = listOf("Emotional intelligence", "Home tech", "Community building", "Alternative living"),
        mentalStrengths = listOf("Emotional independence", "Community thinking", "Home innovation"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health", "Home environment"),
        wellnessActivities = listOf(
            "Home workouts", "Community fitness", "Tech-assisted wellness",
            "Group activities", "Family activities"
        ),
        stressManagement = "Community support, home retreat, tech relaxation, chosen family",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home tech", "Community projects", "Alternative living research",
            "Family innovation", "Smart home", "Genealogy with tech"
        ),
        creativeOutlets = listOf("Home design", "Community art", "Tech home projects", "Family innovation"),
        leisureActivities = listOf("Home gatherings", "Community events", "Tech home time", "Chosen family"),

        lifeThemes = listOf("Unconventional roots", "Community family", "Emotional independence", "Home innovation"),
        soulPurpose = "To create alternative family models and community roots",
        karmaLessons = listOf("Emotional depth", "Traditional family appreciation", "Groundedness", "Intimacy"),
        spiritualGifts = listOf("Community healing", "Family innovation", "Emotional freedom"),

        homeStyle = "Tech-integrated, communal spaces, unconventional, modern",
        familyRole = "The different one, tech expert, community connector",
        domesticNeeds = listOf("Tech amenities", "Community access", "Personal space", "Flexibility"),

        socialStyle = "Home is community hub, chosen family oriented",
        communicationStrengths = listOf("Family innovation", "Community building", "Emotional independence"),
        networkingApproach = "Through home gatherings, community events, chosen family",
        friendshipStyle = "Friends are family, community is home"
    )

    private fun aquarius5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 5,

        strengths = listOf("Creative innovation", "Unique romance", "Playful rebellion", "Original expression"),
        challenges = listOf("Emotionally detached in romance", "Unpredictable creativity", "Unusual dating"),
        motivations = listOf("Creative freedom", "Unique self-expression", "Romantic independence"),
        talents = listOf("Tech creativity", "Innovative play", "Unique performance", "Social creativity"),
        coreTraits = listOf("Creatively unique", "Romantically unconventional", "Playfully innovative", "Expressively free"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through unique creativity and unconventional romance",

        careerFields = listOf(
            "Tech art", "Digital entertainment", "Social media creation", "Innovation performance",
            "Tech gaming", "Creative technology", "Alternative entertainment", "Future arts"
        ),
        businessIdeas = listOf(
            "Tech art business",
            "Digital entertainment platform",
            "Creative tech startup",
            "Innovation performance company",
            "Social media content",
            "Tech gaming venture",
            "Alternative arts company",
            "Creative community platform"
        ),
        workStyle = "Creative freedom, tech integration, community collaboration",
        idealWorkEnvironment = "Creative, tech-forward, flexible, innovative",
        leadershipStyle = "Inspires through unique creativity and innovation",

        loveStyle = "Friendship first, intellectual romance, needs freedom",
        romanticNeeds = listOf("Intellectual connection", "Friendship base", "Freedom", "Shared ideals"),
        idealPartnerTraits = listOf("Friend-like", "Intellectually stimulating", "Independent", "Unconventional"),
        relationshipChallenges = listOf("Emotional detachment", "Too much independence", "Friendship confusion"),
        dealbreakers = listOf("Possessiveness", "Conventional romance", "Emotional drama", "Narrow-mindedness"),

        moneyApproach = "Earns through creative tech, digital art, social media, innovation",
        incomeStreams = listOf(
            "Digital art", "Tech creativity", "Social media", "Creative tech",
            "Entertainment", "Innovation content", "Creative community"
        ),
        spendingTendencies = "Spends on tech gadgets, experiences, social causes, creative tools",
        wealthBuildingTips = listOf(
            "Monetize creativity with tech",
            "Build online creative brand",
            "Leverage social media",
            "Innovation content"
        ),

        learningStyle = "Creative, experimental, learns through play and innovation",
        educationApproach = "Online creative courses, tech arts, experimental learning",
        skillDevelopment = listOf("Tech creativity", "Digital arts", "Social media", "Innovation performance"),
        mentalStrengths = listOf("Creative innovation", "Unique thinking", "Experimental mindset"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy"),
        wellnessActivities = listOf(
            "Group fitness", "Tech-assisted workouts", "Dance", "Creative movement",
            "Social sports", "Innovative exercises"
        ),
        stressManagement = "Creative expression, social connection, tech play, community",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Tech art", "Digital creativity", "Social media", "Innovation projects",
            "Creative tech", "Group activities", "Alternative arts"
        ),
        creativeOutlets = listOf("Digital art", "Tech creativity", "Social media content", "Innovation performance"),
        leisureActivities = listOf("Creative tech time", "Social events", "Innovation play", "Community arts"),

        lifeThemes = listOf("Creative innovation", "Romantic freedom", "Unique expression", "Playful rebellion"),
        soulPurpose = "To express unique creativity and inspire innovative play",
        karmaLessons = listOf("Emotional depth", "Romantic commitment", "Traditional creativity appreciation"),
        spiritualGifts = listOf("Creative vision", "Innovation spirit", "Unique expression"),

        homeStyle = "Creative space, tech art, playful environment",
        familyRole = "The creative one, tech artist, unique spirit",
        domesticNeeds = listOf("Creative space", "Tech setup", "Freedom to express"),

        socialStyle = "Social creativity, creative community, unique expression",
        communicationStrengths = listOf("Creative communication", "Innovation expression", "Social creativity"),
        networkingApproach = "Through creative communities, tech arts, social innovation",
        friendshipStyle = "Creative friends, tech buddies, unique connections"
    )

    private fun aquarius6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 6,

        strengths = listOf("Innovative work methods", "Tech-savvy service", "Progressive health", "Unique routine"),
        challenges = listOf("Irregular routines", "Rebellious at work", "Unpredictable health"),
        motivations = listOf("Work innovation", "Service freedom", "Health progress"),
        talents = listOf("Tech work", "Innovative service", "Future health trends", "Work-life balance"),
        coreTraits = listOf("Innovative worker", "Tech health-conscious", "Service innovator", "Routine rebel"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through innovative work and progressive health",

        careerFields = listOf(
            "Tech support", "Health tech", "Innovation consulting", "Wellness tech",
            "Remote work", "Service innovation", "Tech healthcare", "Future work trends"
        ),
        businessIdeas = listOf(
            "Health tech startup",
            "Wellness innovation",
            "Remote work services",
            "Tech productivity tools",
            "Service innovation company",
            "Future work consulting",
            "Tech healthcare services",
            "Work-life balance tech"
        ),
        workStyle = "Remote, flexible, tech-integrated, innovation-focused",
        idealWorkEnvironment = "Tech-forward, remote options, flexible, progressive",
        leadershipStyle = "Inspires work innovation, creates progressive systems",

        loveStyle = "Attracts through work innovation, values health-conscious partners",
        romanticNeeds = listOf("Intellectual partnership", "Health alignment", "Work understanding"),
        idealPartnerTraits = listOf("Health-conscious", "Tech-savvy", "Flexible", "Progressive"),
        relationshipChallenges = listOf("Work obsession", "Irregular schedule", "Health experiments"),
        dealbreakers = listOf("Traditional work views", "Anti-tech", "Unhealthy habits", "Rigid routines"),

        moneyApproach = "Earns through tech services, innovation work, health tech",
        incomeStreams = listOf(
            "Tech services", "Health consulting", "Remote work", "Innovation services",
            "Wellness tech", "Productivity tools", "Service innovation"
        ),
        spendingTendencies = "Spends on tech, health innovations, productivity tools, wellness",
        wealthBuildingTips = listOf(
            "Build tech service business",
            "Health tech innovations",
            "Remote work income",
            "Productivity products"
        ),

        learningStyle = "Learns through tech, online courses, innovative methods",
        educationApproach = "Online learning, tech certifications, future trends, experimental",
        skillDevelopment = listOf("Tech skills", "Health tech", "Innovation methods", "Productivity systems"),
        mentalStrengths = listOf("Systems thinking", "Innovation focus", "Future work vision"),

        healthFocus = listOf("Overall wellness", "Ankles", "Circulation", "Nervous system"),
        wellnessActivities = listOf(
            "Tech-assisted fitness", "Group wellness", "Innovative workouts",
            "Community fitness", "Wellness tech", "Experimental health"
        ),
        stressManagement = "Tech wellness, social support, innovation breaks, community",
        bodyAreas = listOf("Intestines", "Digestive system", "Ankles", "Circulation"),

        hobbySuggestions = listOf(
            "Health tech", "Productivity optimization", "Wellness innovation",
            "Remote work mastery", "Tech services", "Future work trends"
        ),
        creativeOutlets = listOf("Tech innovation", "Productivity systems", "Wellness content", "Service innovation"),
        leisureActivities = listOf("Tech downtime", "Community wellness", "Innovation projects", "Social health"),

        lifeThemes = listOf("Work innovation", "Health progress", "Service excellence", "Future work"),
        soulPurpose = "To innovate work and service while pioneering health tech",
        karmaLessons = listOf("Routine discipline", "Traditional work value", "Health consistency", "Groundedness"),
        spiritualGifts = listOf("Work vision", "Health innovation", "Service progress"),

        homeStyle = "Tech workspace, health-focused, organized but flexible",
        familyRole = "The tech worker, health innovator, flexible one",
        domesticNeeds = listOf("Home office tech", "Wellness space", "Flexible environment"),

        socialStyle = "Connects through work communities, health networks, tech circles",
        communicationStrengths = listOf("Tech communication", "Innovation articulation", "Service clarity"),
        networkingApproach = "Professional tech networks, health communities, innovation circles",
        friendshipStyle = "Work friends, health buddies, tech connections"
    )

    private fun aquarius7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 7,

        strengths = listOf("Progressive partnerships", "Intellectual connections", "Independent togetherness", "Unique relationships"),
        challenges = listOf("Attracts eccentric partners", "Emotional detachment", "Too much independence", "Unconventional commitment"),
        motivations = listOf("Intellectual partnership", "Freedom in relationships", "Progressive connections"),
        talents = listOf("Equal partnerships", "Intellectual bonding", "Network relationships", "Innovative connections"),
        coreTraits = listOf("Partnership innovator", "Intellectually connected", "Independently partnered", "Progressive partner"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through progressive partnerships and intellectual connections",

        careerFields = listOf(
            "Tech partnerships", "Innovation consulting", "Network businesses", "Progressive law",
            "Relationship coaching", "Social enterprises", "Partnership ventures", "Collaborative tech"
        ),
        businessIdeas = listOf(
            "Tech partnership ventures",
            "Innovation consulting firm",
            "Network-based business",
            "Progressive mediation",
            "Relationship tech platform",
            "Social partnership company",
            "Collaborative ventures",
            "Partnership innovation"
        ),
        workStyle = "Equal partnerships, collaborative, tech-integrated, progressive",
        idealWorkEnvironment = "Partnership-based, tech-forward, equal, innovative",
        leadershipStyle = "Collaborative leadership, equal partnerships, innovative connections",

        loveStyle = "Friendship foundation, intellectual connection, needs independence",
        romanticNeeds = listOf("Intellectual stimulation", "Freedom", "Friendship base", "Shared ideals"),
        idealPartnerTraits = listOf("Intellectually equal", "Independent", "Progressive", "Unconventional", "Tech-savvy"),
        relationshipChallenges = listOf("Emotional detachment", "Too much independence", "Unconventional needs", "Friendship confusion"),
        dealbreakers = listOf("Possessiveness", "Traditional expectations", "Close-mindedness", "Emotional drama"),

        moneyApproach = "Earns through partnerships, networks, collaborative ventures",
        incomeStreams = listOf(
            "Partnership profits", "Network income", "Consulting", "Collaborative ventures",
            "Tech partnerships", "Social enterprises", "Innovation consulting"
        ),
        spendingTendencies = "Spends on partner, relationships, social causes, experiences",
        wealthBuildingTips = listOf(
            "Create equal partnerships",
            "Build network businesses",
            "Leverage collaborations",
            "Innovation partnerships"
        ),

        learningStyle = "Learns through partnerships, collaborative study, intellectual exchange",
        educationApproach = "Partnership learning, online collaboration, intellectual partnerships",
        skillDevelopment = listOf("Partnership skills", "Networking", "Collaboration", "Intellectual bonding"),
        mentalStrengths = listOf("Partnership intelligence", "Collaborative thinking", "Intellectual connection"),

        healthFocus = listOf("Kidneys", "Lower back", "Partnership stress", "Social health"),
        wellnessActivities = listOf(
            "Partner workouts", "Group fitness", "Social wellness",
            "Collaborative sports", "Community activities"
        ),
        stressManagement = "Social connection, partnership support, community, intellectual stimulation",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner activities", "Social groups", "Intellectual partnerships",
            "Community projects", "Collaborative hobbies", "Network events"
        ),
        creativeOutlets = listOf("Collaborative projects", "Partnership creativity", "Social innovation", "Network art"),
        leisureActivities = listOf("Social events", "Partner time", "Community gatherings", "Intellectual salons"),

        lifeThemes = listOf("Progressive partnerships", "Intellectual connections", "Independent togetherness", "Collaborative innovation"),
        soulPurpose = "To pioneer progressive partnerships and model independent togetherness",
        karmaLessons = listOf("Emotional intimacy", "Commitment depth", "Partnership vulnerability", "Traditional relationship value"),
        spiritualGifts = listOf("Partnership vision", "Intellectual bonding", "Collaborative spirit"),

        homeStyle = "Shared but independent spaces, tech-integrated, social",
        familyRole = "The partnership model, intellectual connector, progressive example",
        domesticNeeds = listOf("Independent space", "Tech setup", "Social areas", "Partnership equality"),

        socialStyle = "Partnership-oriented, intellectual connections, network focused",
        communicationStrengths = listOf("Intellectual dialogue", "Partnership communication", "Collaborative clarity"),
        networkingApproach = "Through partnerships, intellectual circles, progressive networks",
        friendshipStyle = "Friends first, intellectual equals, progressive connections"
    )

    private fun aquarius8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 8,

        strengths = listOf("Innovative transformation", "Tech finance", "Progressive psychology", "Future insights"),
        challenges = listOf("Detached from emotions", "Unpredictable resources", "Unconventional intimacy", "Rebellious transformation"),
        motivations = listOf("Psychological innovation", "Financial freedom", "Transformative progress"),
        talents = listOf("Tech investing", "Psychological insight", "Transformation innovation", "Future finance"),
        coreTraits = listOf("Transformatively innovative", "Psychologically progressive", "Financially tech-savvy", "Intimately independent"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through innovative transformation and progressive psychology",

        careerFields = listOf(
            "Crypto/blockchain", "Tech psychology", "Innovation finance", "Future research",
            "Transformation coaching", "Tech therapy", "Alternative healing", "Progressive psychology"
        ),
        businessIdeas = listOf(
            "Crypto investment firm",
            "Tech psychology practice",
            "Innovation finance company",
            "Transformation tech platform",
            "Progressive therapy practice",
            "Alternative healing tech",
            "Future research company",
            "Psychological innovation"
        ),
        workStyle = "Deep tech work, transformational, innovative, independent",
        idealWorkEnvironment = "Tech-forward, transformational, research-based, progressive",
        leadershipStyle = "Transformation through innovation, psychological insight, tech leadership",

        loveStyle = "Intellectually intimate, emotionally independent, sexually progressive",
        romanticNeeds = listOf("Intellectual intimacy", "Emotional freedom", "Sexual innovation", "Shared transformation"),
        idealPartnerTraits = listOf("Psychologically aware", "Financially independent", "Sexually open-minded", "Transformative"),
        relationshipChallenges = listOf("Emotional detachment", "Intimacy independence", "Unconventional sexuality", "Transformation instability"),
        dealbreakers = listOf("Emotional manipulation", "Financial control", "Sexual conservatism", "Psychological closedness"),

        moneyApproach = "Innovative investing, crypto, tech finance, OPM, future trends",
        incomeStreams = listOf(
            "Crypto investments", "Tech finance", "Innovation consulting", "Transformation coaching",
            "Psychology tech", "Alternative healing", "Research grants"
        ),
        spendingTendencies = "Invests in tech, transformation, psychology, future trends",
        wealthBuildingTips = listOf(
            "Invest in crypto/blockchain early",
            "Master tech finance",
            "Leverage innovation trends",
            "Transformation ventures"
        ),

        learningStyle = "Deep research, psychological study, tech finance, transformation",
        educationApproach = "Online psychology, tech finance courses, alternative healing, innovation research",
        skillDevelopment = listOf("Crypto knowledge", "Psychology", "Tech finance", "Transformation methods"),
        mentalStrengths = listOf("Deep insight", "Future vision", "Psychological understanding", "Innovation intelligence"),

        healthFocus = listOf("Reproductive organs", "Elimination system", "Sexual health", "Psychological health"),
        wellnessActivities = listOf(
            "Innovative fitness", "Tech wellness", "Alternative therapies",
            "Psychological practices", "Transformation rituals"
        ),
        stressManagement = "Deep work, transformation practices, tech relaxation, psychological insight",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Crypto trading", "Psychology study", "Transformation research",
            "Tech finance", "Alternative healing", "Future trends"
        ),
        creativeOutlets = listOf("Psychological art", "Tech transformation", "Innovation expression", "Deep content"),
        leisureActivities = listOf("Deep research", "Transformation practices", "Tech finance", "Psychology study"),

        lifeThemes = listOf("Innovative transformation", "Psychological progress", "Financial tech", "Future insights"),
        soulPurpose = "To transform through innovation and pioneer progressive psychology",
        karmaLessons = listOf("Emotional depth", "Traditional intimacy", "Financial stability", "Surrender"),
        spiritualGifts = listOf("Transformation vision", "Psychological insight", "Future seeing"),

        homeStyle = "Private tech sanctuary, transformation space, research area",
        familyRole = "The transformer, psychologist, financial innovator",
        domesticNeeds = listOf("Privacy", "Tech setup", "Transformation space", "Research area"),

        socialStyle = "Selective depth connections, psychological circles, tech finance networks",
        communicationStrengths = listOf("Psychological insight", "Tech finance clarity", "Transformation articulation"),
        networkingApproach = "Deep tech networks, psychology circles, innovation finance",
        friendshipStyle = "Few deep connections, psychological bonds, transformative friendships"
    )

    private fun aquarius9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 9,

        strengths = listOf("Progressive philosophy", "Tech education", "Innovation teaching", "Future vision"),
        challenges = listOf("Dogmatic about progress", "Rebellious beliefs", "Unstable travel", "Too futuristic"),
        motivations = listOf("Progressive truth", "Innovation education", "Future exploration"),
        talents = listOf("Tech teaching", "Progressive education", "Future trends", "Innovation philosophy"),
        coreTraits = listOf("Philosophically progressive", "Innovatively educated", "Future-seeking", "Globally connected"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through progressive philosophy and innovation education",

        careerFields = listOf(
            "Online education", "Tech teaching", "Future studies", "Progressive philosophy",
            "Innovation research", "Global tech", "Alternative education", "Future trends"
        ),
        businessIdeas = listOf(
            "Online education platform",
            "Tech teaching company",
            "Future research firm",
            "Progressive philosophy courses",
            "Innovation education",
            "Global tech consulting",
            "Alternative learning platform",
            "Future trend analysis"
        ),
        workStyle = "Global, online, innovation-focused, teaching-oriented",
        idealWorkEnvironment = "Online education, tech-forward, global, progressive",
        leadershipStyle = "Teaches innovation, inspires progressive thinking, future visioning",

        loveStyle = "Seeks intellectually expansive partners, shared progressive values",
        romanticNeeds = listOf("Intellectual expansion", "Progressive philosophy", "Global connection", "Shared vision"),
        idealPartnerTraits = listOf("Intellectually curious", "Globally minded", "Progressive", "Visionary", "Tech-savvy"),
        relationshipChallenges = listOf("Too independent", "Detached beliefs", "Travel unpredictability", "Philosophical stubbornness"),
        dealbreakers = listOf("Close-mindedness", "Traditional beliefs", "Narrow worldview", "Anti-progress"),

        moneyApproach = "Earns through online education, tech teaching, innovation consulting",
        incomeStreams = listOf(
            "Online courses", "Tech teaching", "Innovation consulting", "Global ventures",
            "Future research", "Speaking", "Publishing"
        ),
        spendingTendencies = "Spends on travel tech, education, global experiences, innovation",
        wealthBuildingTips = listOf(
            "Build online education business",
            "Global tech ventures",
            "Innovation teaching",
            "Future trend consulting"
        ),

        learningStyle = "Online learning, global education, progressive philosophy, tech-based",
        educationApproach = "Online courses, global study, alternative education, future trends",
        skillDevelopment = listOf("Tech teaching", "Global networking", "Innovation philosophy", "Future vision"),
        mentalStrengths = listOf("Future thinking", "Global perspective", "Systems vision", "Innovation philosophy"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Travel health"),
        wellnessActivities = listOf(
            "Global fitness trends", "Tech-assisted workouts", "Group activities",
            "Alternative wellness", "Innovation exercises"
        ),
        stressManagement = "Global connection, online community, innovation projects, learning",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Online learning", "Tech travel", "Global networking", "Future studies",
            "Progressive philosophy", "Innovation research", "Alternative education"
        ),
        creativeOutlets = listOf("Online content", "Global innovation", "Tech education", "Future vision"),
        leisureActivities = listOf("Online communities", "Tech conferences", "Global events", "Innovation summits"),

        lifeThemes = listOf("Progressive philosophy", "Innovation education", "Future vision", "Global connection"),
        soulPurpose = "To teach innovation and pioneer progressive global philosophy",
        karmaLessons = listOf("Traditional wisdom", "Grounded beliefs", "Local connection", "Patience with others"),
        spiritualGifts = listOf("Future vision", "Global consciousness", "Innovation spirit"),

        homeStyle = "Global decor, tech library, progressive books, international",
        familyRole = "The teacher, visionary, global connector, progressive philosopher",
        domesticNeeds = listOf("Library space", "Tech setup", "Global connection", "Learning environment"),

        socialStyle = "Global friendships, online communities, progressive circles",
        communicationStrengths = listOf("Teaching innovation", "Progressive articulation", "Global communication"),
        networkingApproach = "Global tech networks, online communities, progressive circles",
        friendshipStyle = "Global friends, intellectual equals, progressive thinkers"
    )

    private fun aquarius12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Aquarius",
        houseNumber = 12,

        strengths = listOf("Hidden innovation", "Spiritual progress", "Psychic tech", "Collective unconscious"),
        challenges = listOf("Hidden rebellion", "Unconscious detachment", "Spiritual instability", "Secret uniqueness"),
        motivations = listOf("Spiritual innovation", "Collective healing", "Hidden progress"),
        talents = listOf("Psychic insight", "Spiritual innovation", "Collective healing", "Hidden genius"),
        coreTraits = listOf("Secretly visionary", "Spiritually progressive", "Psychically innovative", "Unconsciously unique"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden innovation and spiritual progress",

        careerFields = listOf(
            "Spiritual tech", "Alternative healing", "Psychology", "Hidden research",
            "Spiritual innovation", "Collective healing", "Behind-scenes tech", "Future spirituality"
        ),
        businessIdeas = listOf(
            "Spiritual tech platform",
            "Alternative healing tech",
            "Psychology innovation",
            "Hidden genius consulting",
            "Spiritual progress courses",
            "Collective healing practice",
            "Behind-scenes innovation",
            "Future spirituality tech"
        ),
        workStyle = "Behind-the-scenes innovation, spiritual service, collective healing",
        idealWorkEnvironment = "Private, spiritual, innovative, collective service",
        leadershipStyle = "Spiritual innovation, leads from behind, collective vision",

        loveStyle = "Spiritual connection, hidden passion, collective love",
        romanticNeeds = listOf("Spiritual bond", "Hidden understanding", "Collective values", "Privacy"),
        idealPartnerTraits = listOf("Spiritually aware", "Psychically sensitive", "Progressive", "Understanding"),
        relationshipChallenges = listOf("Hidden detachment", "Unconscious rebellion", "Spiritual instability", "Secret independence"),
        dealbreakers = listOf("Spiritual closedness", "Traditional spirituality", "Invasion of privacy", "Psychic insensitivity"),

        moneyApproach = "Earns through spiritual tech, healing, collective service, hidden innovation",
        incomeStreams = listOf(
            "Spiritual tech", "Alternative healing", "Psychology", "Collective healing",
            "Behind-scenes consulting", "Spiritual innovation", "Hidden genius work"
        ),
        spendingTendencies = "Spends on spiritual growth, retreats, healing, tech spirituality",
        wealthBuildingTips = listOf(
            "Monetize spiritual tech",
            "Alternative healing business",
            "Collective healing services",
            "Hidden genius consulting"
        ),

        learningStyle = "Intuitive, spiritual, learns through collective unconscious, psychic insight",
        educationApproach = "Spiritual innovation, alternative learning, psychic development, collective wisdom",
        skillDevelopment = listOf("Spiritual tech", "Psychic skills", "Collective healing", "Hidden innovation"),
        mentalStrengths = listOf("Psychic insight", "Spiritual vision", "Collective consciousness", "Hidden genius"),

        healthFocus = listOf("Feet", "Immune system", "Spiritual health", "Collective wellness"),
        wellnessActivities = listOf(
            "Spiritual practices", "Alternative healing", "Group meditation", "Tech-assisted spirituality",
            "Collective wellness", "Psychic development"
        ),
        stressManagement = "Spiritual practice, collective healing, meditation, hidden retreat",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Spiritual tech", "Meditation", "Psychic development", "Alternative healing",
            "Collective practices", "Hidden innovation", "Future spirituality"
        ),
        creativeOutlets = listOf("Spiritual art", "Psychic expression", "Collective creativity", "Hidden genius"),
        leisureActivities = listOf("Spiritual retreats", "Meditation", "Collective gatherings", "Hidden practices"),

        lifeThemes = listOf("Hidden innovation", "Spiritual progress", "Collective healing", "Psychic awakening"),
        soulPurpose = "To innovate spirituality and heal the collective unconscious",
        karmaLessons = listOf("Conscious awareness", "Emotional depth", "Traditional spirituality appreciation", "Groundedness"),
        spiritualGifts = listOf("Psychic innovation", "Spiritual vision", "Collective healing", "Hidden genius"),

        homeStyle = "Spiritual sanctuary, tech meditation space, collective energy",
        familyRole = "The spiritual innovator, hidden genius, collective healer",
        domesticNeeds = listOf("Spiritual space", "Privacy", "Meditation area", "Tech spirituality setup"),

        socialStyle = "Spiritual circles, collective communities, hidden networks",
        communicationStrengths = listOf("Psychic communication", "Spiritual vision", "Collective insight"),
        networkingApproach = "Spiritual networks, collective circles, hidden connections",
        friendshipStyle = "Spiritual friends, collective bonds, hidden genius connections"
    )
}