package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Scorpio Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Scorpio: Fixed Water - Intense, transformative, deep, mysterious, powerful, investigative
 *
 * Moon in Scorpio = Emotional intensity, deep feelings, transformative emotions, powerful instincts
 */
object MoonInScorpioAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> scorpio1stHouse()
            2 -> scorpio2ndHouse()
            3 -> scorpio3rdHouse()
            4 -> scorpio4thHouse()
            5 -> scorpio5thHouse()
            6 -> scorpio6thHouse()
            7 -> scorpio7thHouse()
            8 -> scorpio8thHouse()
            9 -> scorpio9thHouse()
            10 -> scorpio10thHouse()
            11 -> scorpio11thHouse()
            12 -> scorpio12thHouse()
            else -> null
        }
    }

    private fun scorpio1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 1,

        strengths = listOf("Emotional depth", "Powerful presence", "Intense magnetism", "Psychological insight", "Transformative strength"),
        challenges = listOf("Emotional intensity", "Trust issues", "Controlling tendencies", "Hidden feelings", "Jealousy"),
        motivations = listOf("Emotional truth", "Power and control", "Deep transformation", "Uncovering secrets"),
        talents = listOf("Reading people", "Emotional resilience", "Transformative ability", "Psychological depth"),
        coreTraits = listOf("Intense", "Mysterious", "Powerful", "Deep", "Magnetic"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Intense magnetic presence, hidden emotional depths, powerful aura, mysterious demeanor",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Psychology", "Therapy", "Investigation", "Research",
            "Surgery", "Forensics", "Occult studies", "Crisis management",
            "Detective work", "Depth counseling", "Transformative coaching", "Power dynamics analysis"
        ),
        businessIdeas = listOf(
            "Depth psychology practice",
            "Transformation coaching",
            "Investigation services",
            "Crisis intervention business",
            "Occult/mystery shop",
            "Power coaching",
            "Shadow work retreats",
            "Intense healing center"
        ),
        workStyle = "Intensely focused, needs depth and meaning, all-or-nothing approach, powerful work ethic",
        idealWorkEnvironment = "Private, allows depth work, transformative, crisis-focused, powerful culture",
        leadershipStyle = "Leads through emotional power and transformative presence, magnetic authority",

        // LOVE & RELATIONSHIPS
        loveStyle = "Intensely passionate, deeply loyal, emotionally consuming, transformative love",
        romanticNeeds = listOf("Deep intimacy", "Emotional honesty", "Loyalty", "Sexual intensity", "Soul connection", "Trust"),
        idealPartnerTraits = listOf("Emotionally deep", "Loyal", "Intense", "Trustworthy", "Powerful", "Mysterious", "Sexually passionate"),
        relationshipChallenges = listOf("Jealousy", "Control issues", "Trust problems", "Emotional intensity", "Power struggles"),
        dealbreakers = listOf("Betrayal", "Superficiality", "Dishonesty", "Disloyalty", "Emotional weakness"),

        // MONEY & FINANCES
        moneyApproach = "Intense about financial power, all-or-nothing with money, transformative wealth approach",
        incomeStreams = listOf(
            "Crisis work income", "Transformation coaching", "Investigation fees",
            "Psychology practice", "Deep research grants", "Power consulting"
        ),
        spendingTendencies = "Intense spending on power items, transformation tools, deep experiences, quality over quantity",
        wealthBuildingTips = listOf(
            "Use emotional intensity for wealth",
            "Transform financial crises into gains",
            "Invest deeply and strategically",
            "Build powerful income sources"
        ),

        // LEARNING & GROWTH
        learningStyle = "Deep immersion, all-or-nothing study, intense focus, transformative learning",
        educationApproach = "Obsessive mastery, depth over breadth, psychology and mystery focus",
        skillDevelopment = listOf("Psychological mastery", "Power dynamics", "Transformation skills", "Deep research"),
        mentalStrengths = listOf("Penetrating insight", "Emotional intelligence", "Strategic thinking", "Pattern recognition"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Reproductive system", "Elimination organs", "Sexual health", "Emotional detox", "Holding tension"),
        wellnessActivities = listOf(
            "Intense workouts", "Transformative yoga", "Power training",
            "Deep meditation", "Sexual wellness", "Emotional release work", "Shadow work"
        ),
        stressManagement = "Deep emotional processing, transformation work, intense physical release, power activities",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Sexual organs"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Psychology study", "Mystery solving", "Occult exploration",
            "Deep research", "Power training", "Transformation practices", "Investigating secrets"
        ),
        creativeOutlets = listOf("Dark art", "Intense writing", "Transformative expression", "Psychological creativity"),
        leisureActivities = listOf("Deep reading", "Mystery exploration", "Intense experiences", "Transformative practices"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Emotional transformation", "Power and depth", "Uncovering truth", "Intense living"),
        soulPurpose = "To transform through emotional intensity and help others face their depths",
        karmaLessons = listOf("Trust", "Letting go of control", "Forgiveness", "Vulnerability", "Lightness"),
        spiritualGifts = listOf("Emotional power", "Transformative ability", "Psychic depth", "Healing intensity"),

        // HOME & FAMILY
        homeStyle = "Private sanctuary, intense atmosphere, mysterious decor, powerful energy, deeply personal",
        familyRole = "The intense one, emotional depth holder, family transformer, power center",
        domesticNeeds = listOf("Deep privacy", "Emotional safety", "Power and control", "Transformative space"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Intensely selective, deeply loyal to chosen few, magnetic presence, mysterious aura",
        communicationStrengths = listOf("Reading subtext", "Emotional honesty", "Powerful speech", "Depth expression"),
        networkingApproach = "Strategic deep connections, powerful networking, transformative relationships",
        friendshipStyle = "Loyal to death, intensely connected, deep bonds, all-or-nothing friendships"
    )

    private fun scorpio2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 2,

        strengths = listOf("Intense earning power", "Financial transformation", "Deep resource management", "Powerful value creation"),
        challenges = listOf("Financial obsession", "Money control issues", "Fear of financial loss", "Extreme spending patterns"),
        motivations = listOf("Financial power", "Resource control", "Wealth transformation", "Deep security"),
        talents = listOf("Financial investigation", "Deep value assessment", "Transformative earning", "Power wealth building"),
        coreTraits = listOf("Financially intense", "Resource powerful", "Deeply valuable", "Transformative earner"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions tied to financial power and deep security, intense about resources",

        careerFields = listOf(
            "Financial investigation", "Crisis finance", "Debt recovery",
            "Estate management", "Financial psychology", "Investment research",
            "Forensic accounting", "Power finance", "Transformation consulting"
        ),
        businessIdeas = listOf(
            "Financial crisis consulting",
            "Debt transformation services",
            "Investment investigation",
            "Estate planning",
            "Financial psychology practice",
            "Power wealth coaching",
            "Crisis resource management",
            "Deep value consulting"
        ),
        workStyle = "Intensely focused on earning, deep financial analysis, transformative value work",
        idealWorkEnvironment = "Financial power focus, crisis management, deep research, transformative culture",
        leadershipStyle = "Leads through financial power and transformative resource management",

        loveStyle = "Shows love through financial support, intense about shared resources, deep value sharing",
        romanticNeeds = listOf("Financial trust", "Deep resource sharing", "Power balance with money", "Transformative wealth together"),
        idealPartnerTraits = listOf("Financially trustworthy", "Deep about values", "Powerful earner", "Transformative with money"),
        relationshipChallenges = listOf("Financial control battles", "Money trust issues", "Obsession with shared wealth", "Power struggles over resources"),
        dealbreakers = listOf("Financial betrayal", "Superficial values", "Money dishonesty", "Wasteful spending"),

        moneyApproach = "Intense all-or-nothing earning, transformative wealth building, deep financial strategy, power accumulation",
        incomeStreams = listOf(
            "Crisis finance income", "Investigation fees", "Transformation consulting",
            "Deep research grants", "Psychology of money work", "Power wealth management"
        ),
        spendingTendencies = "Intense strategic spending, investment in power, transformation tools, deep quality purchases",
        wealthBuildingTips = listOf(
            "Use crisis for financial transformation",
            "Deep strategic investing",
            "Build powerful income sources",
            "Transform financial trauma into wealth",
            "Control through financial power"
        ),

        learningStyle = "Deep financial education, intense money study, transformative wealth learning",
        educationApproach = "Obsessive financial mastery, psychology of money, crisis finance focus",
        skillDevelopment = listOf("Financial investigation", "Deep value analysis", "Crisis money management", "Power wealth building"),
        mentalStrengths = listOf("Financial psychology insight", "Deep resource strategy", "Crisis opportunity recognition"),

        healthFocus = listOf("Throat/neck tension from money stress", "Elimination issues", "Holding financial fear in body"),
        wellnessActivities = listOf(
            "Intense exercise for money stress", "Transformative practices",
            "Deep breathing for financial anxiety", "Power yoga", "Release work"
        ),
        stressManagement = "Deep financial planning, transformation work with money, intense strategy sessions, power control",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Elimination system"),

        hobbySuggestions = listOf(
            "Financial psychology study", "Investment research", "Value investigation",
            "Crisis finance learning", "Power wealth strategies", "Deep collecting"
        ),
        creativeOutlets = listOf("Financial writing", "Money transformation blogging", "Deep value expression"),
        leisureActivities = listOf("Strategic investing", "Financial research", "Power wealth building", "Transformation planning"),

        lifeThemes = listOf("Financial transformation", "Resource power", "Deep value", "Wealth intensity"),
        soulPurpose = "To transform financial crises into power and build deep lasting wealth",
        karmaLessons = listOf("Financial trust", "Letting go of money control", "Sharing resources", "Non-attachment to wealth"),
        spiritualGifts = listOf("Financial transformation power", "Deep value intuition", "Crisis wealth wisdom"),

        homeStyle = "Invested in powerful possessions, deep quality items, transformative resources, intense value focus",
        familyRole = "Financial power holder, resource transformer, deep provider, crisis wealth manager",
        domesticNeeds = listOf("Financial control space", "Power resources", "Deep quality possessions", "Transformation tools"),

        socialStyle = "Intense about shared values, deep financial discussions, powerful resource networks",
        communicationStrengths = listOf("Financial depth communication", "Money honesty", "Value transformation talk"),
        networkingApproach = "Strategic financial connections, powerful resource relationships, deep value networks",
        friendshipStyle = "Intensely loyal with resources, deep value sharing, transformative financial support"
    )

    private fun scorpio3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 3,

        strengths = listOf("Penetrating communication", "Deep thinking", "Psychological insight", "Powerful words", "Investigative mind"),
        challenges = listOf("Intense conversations", "Secretive communication", "Obsessive thinking", "Sharp criticism", "Mental darkness"),
        motivations = listOf("Uncovering truth", "Deep understanding", "Powerful communication", "Psychological learning"),
        talents = listOf("Reading between lines", "Deep research", "Psychological analysis", "Powerful speaking"),
        coreTraits = listOf("Intensely curious", "Deeply communicative", "Psychologically aware", "Powerfully expressive"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through deep communication and intense learning, penetrating expression",

        careerFields = listOf(
            "Investigative journalism", "Psychology writing", "Mystery writing",
            "Deep research", "Crisis communication", "Therapy communication",
            "Occult teaching", "Intense public speaking", "Transformation education"
        ),
        businessIdeas = listOf(
            "Psychological content creation",
            "Investigation writing services",
            "Deep research consulting",
            "Mystery podcasting",
            "Transformation communication coaching",
            "Crisis messaging",
            "Occult education platform",
            "Intense speaking business"
        ),
        workStyle = "Deep focused communication, intense research, powerful messaging, transformative teaching",
        idealWorkEnvironment = "Private communication space, depth-focused, crisis messaging, powerful culture",
        leadershipStyle = "Leads through penetrating communication and psychological insight",

        loveStyle = "Needs deep intense conversations, psychological connection, powerful honest communication",
        romanticNeeds = listOf("Deep talks", "Emotional honesty", "Psychological understanding", "Powerful communication", "Truth telling"),
        idealPartnerTraits = listOf("Deeply communicative", "Psychologically aware", "Honest", "Intense", "Intelligent"),
        relationshipChallenges = listOf("Too intense communication", "Secretiveness", "Sharp words", "Obsessive discussions", "Mental power struggles"),
        dealbreakers = listOf("Superficial talk", "Dishonest communication", "Mental weakness", "Avoiding depth"),

        moneyApproach = "Earns through deep communication and powerful words, investigation income, transformation teaching",
        incomeStreams = listOf(
            "Writing income", "Deep research fees", "Psychology communication",
            "Investigation journalism", "Transformation teaching", "Powerful speaking fees"
        ),
        spendingTendencies = "Intense spending on books, research, communication tools, psychology education, deep learning",
        wealthBuildingTips = listOf(
            "Monetize psychological insight",
            "Deep communication expertise",
            "Investigation writing income",
            "Powerful speaking fees"
        ),

        learningStyle = "Obsessive deep study, intense focus, transformative education, psychological mastery",
        educationApproach = "All-or-nothing learning, depth over breadth, psychology and mystery focus, intense study",
        skillDevelopment = listOf("Deep communication", "Psychological analysis", "Investigation skills", "Powerful expression"),
        mentalStrengths = listOf("Penetrating insight", "Deep thinking", "Psychological understanding", "Truth detection"),

        healthFocus = listOf("Respiratory intensity", "Shoulder/arm tension", "Nervous system from deep thinking", "Holding mental stress"),
        wellnessActivities = listOf(
            "Intense journaling", "Deep breathing", "Transformative writing",
            "Power yoga", "Emotional release through words", "Shadow communication work"
        ),
        stressManagement = "Deep writing, intense conversations, psychological processing, powerful expression, transformation communication",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Mystery reading", "Psychological study", "Investigation hobbies",
            "Deep research", "Occult learning", "Intense writing", "Truth seeking"
        ),
        creativeOutlets = listOf("Dark writing", "Psychological blogging", "Mystery storytelling", "Intense poetry"),
        leisureActivities = listOf("Deep reading", "Intense conversations", "Research hobbies", "Psychological exploration"),

        lifeThemes = listOf("Deep communication", "Psychological truth", "Intense learning", "Powerful expression"),
        soulPurpose = "To communicate psychological truth and transform through powerful words",
        karmaLessons = listOf("Light conversation", "Mental letting go", "Kind communication", "Trusting words"),
        spiritualGifts = listOf("Psychological communication power", "Truth-speaking gift", "Deep teaching ability"),

        homeStyle = "Intense communication environment, psychological books everywhere, deep discussion space, powerful energy",
        familyRole = "Deep communicator, psychological insight holder, truth teller, intense learner",
        domesticNeeds = listOf("Private study space", "Deep communication area", "Psychological resources", "Intense learning environment"),

        socialStyle = "Intense local connections, deep neighborhood bonds, psychological community presence",
        communicationStrengths = listOf("Penetrating insight", "Emotional honesty", "Powerful words", "Deep expression", "Truth telling"),
        networkingApproach = "Deep local connections, intense networking, psychological relationships, powerful bonds",
        friendshipStyle = "Intensely communicative with chosen few, deep conversations, psychological sharing, powerful loyalty"
    )

    private fun scorpio4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 4,

        strengths = listOf("Deep emotional roots", "Powerful family bonds", "Transformative home", "Intense privacy", "Protective instincts"),
        challenges = listOf("Family power struggles", "Intense childhood wounds", "Controlling at home", "Hidden family secrets", "Emotional extremes privately"),
        motivations = listOf("Deep family security", "Home transformation", "Emotional power base", "Private intensity"),
        talents = listOf("Creating powerful home sanctuary", "Family crisis navigation", "Deep emotional foundation", "Transformative nurturing"),
        coreTraits = listOf("Intensely private", "Deeply rooted", "Powerfully protective", "Transformatively nurturing"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions strongest at home, needs intense privacy, powerful family bonds, deep roots",

        careerFields = listOf(
            "Home-based psychology", "Real estate transformation", "Family crisis work",
            "Home investigation", "Private intense therapy", "Estate management",
            "Family secrets work", "Home power consulting", "Deep interior work"
        ),
        businessIdeas = listOf(
            "Home transformation business",
            "Family crisis coaching",
            "Real estate power deals",
            "Private therapy practice",
            "Home investigation services",
            "Estate planning",
            "Family healing retreats",
            "Deep home consulting"
        ),
        workStyle = "Works powerfully from private home base, intense about domestic work, transformative home business",
        idealWorkEnvironment = "Private home sanctuary, deep intense space, powerful personal base, transformative environment",
        leadershipStyle = "Leads family through emotional power and transformative protection",

        loveStyle = "Intensely protective of home life, deeply committed to family, powerful domestic bonds",
        romanticNeeds = listOf("Deep home security", "Intense privacy", "Powerful family bond", "Transformative domestic life", "Emotional home truth"),
        idealPartnerTraits = listOf("Deeply committed", "Intensely private", "Family loyal", "Emotionally powerful", "Transformative"),
        relationshipChallenges = listOf("Home control battles", "Intense family drama", "Privacy obsession", "Emotional power struggles at home"),
        dealbreakers = listOf("Family betrayal", "Invading home privacy", "Superficial domestic life", "Disloyalty to roots"),

        moneyApproach = "Earns from private home power, real estate transformation, family business intensity, deep domestic income",
        incomeStreams = listOf(
            "Home-based intense work", "Real estate power income", "Family business",
            "Private therapy fees", "Estate management", "Home transformation consulting"
        ),
        spendingTendencies = "Intense home investments, powerful property purchases, deep quality domestic items, transformation tools",
        wealthBuildingTips = listOf(
            "Build home-based power income",
            "Real estate transformation investing",
            "Family business intensity",
            "Deep domestic wealth"
        ),

        learningStyle = "Deep private learning, intense home study, transformative family education, powerful root exploration",
        educationApproach = "Private intense education, family psychology focus, home-based deep learning, transformative studies",
        skillDevelopment = listOf("Emotional depth mastery", "Family crisis navigation", "Home power management", "Transformative nurturing"),
        mentalStrengths = listOf("Deep family understanding", "Emotional foundation strength", "Crisis home management"),

        healthFocus = listOf("Stomach issues from family intensity", "Digestive stress from emotions", "Holding family trauma", "Reproductive health"),
        wellnessActivities = listOf(
            "Home yoga sanctuary", "Private intense workouts", "Family healing practices",
            "Deep meditation at home", "Emotional release work", "Transformative home wellness"
        ),
        stressManagement = "Private intense solitude, home transformation work, deep emotional processing, family crisis management",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system", "Reproductive organs"),

        hobbySuggestions = listOf(
            "Family psychology study", "Home transformation projects", "Private intense hobbies",
            "Genealogy investigation", "Deep family healing", "Home power development"
        ),
        creativeOutlets = listOf("Private intense art", "Family story writing", "Home transformation expression"),
        leisureActivities = listOf("Deep home time", "Private intense activities", "Family bonding", "Transformative domestic pursuits"),

        lifeThemes = listOf("Deep family bonds", "Home transformation", "Emotional power base", "Private intensity"),
        soulPurpose = "To transform family patterns and create powerful emotional foundation",
        karmaLessons = listOf("Releasing family control", "Healing childhood wounds", "Trusting home security", "Letting go of secrets"),
        spiritualGifts = listOf("Family healing power", "Deep emotional wisdom", "Transformative nurturing", "Protective instincts"),

        homeStyle = "Intensely private sanctuary, powerful dark décor, mysterious atmosphere, deep personal space, transformative energy",
        familyRole = "Emotional power center, family crisis navigator, deep protector, transformation catalyst",
        domesticNeeds = listOf("Complete privacy", "Intense personal space", "Power and control at home", "Deep emotional safety", "Transformative sanctuary"),

        socialStyle = "Extremely private about home, selects who enters carefully, intense with family circle",
        communicationStrengths = listOf("Deep family honesty", "Powerful emotional expression", "Crisis communication", "Transformative truth"),
        networkingApproach = "Private family networks, intense home-based connections, powerful root relationships",
        friendshipStyle = "Very few allowed into home sanctuary, intensely loyal to those admitted, deep family-like bonds"
    )

    private fun scorpio5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 5,

        strengths = listOf("Passionate creativity", "Intense romance", "Deep artistic expression", "Powerful with children", "Transformative joy"),
        challenges = listOf("Obsessive love", "Jealous in romance", "All-or-nothing pleasure", "Controlling with children", "Addictive tendencies"),
        motivations = listOf("Deep passionate love", "Intense creative expression", "Powerful joy", "Transformative pleasure"),
        talents = listOf("Deep creative work", "Intense romantic connection", "Powerful artistic expression", "Transformative play"),
        coreTraits = listOf("Passionately creative", "Intensely romantic", "Deeply playful", "Powerfully expressive"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through intense creativity and passionate romance, deep transformative joy",

        careerFields = listOf(
            "Passionate performance", "Deep creative arts", "Child psychology",
            "Intense entertainment", "Transformative coaching", "Power sports",
            "Casino/speculation", "Passionate teaching", "Creative therapy"
        ),
        businessIdeas = listOf(
            "Intense creative studio",
            "Passionate performance coaching",
            "Child transformation programs",
            "Deep art therapy",
            "Power creativity courses",
            "Intense entertainment",
            "Transformative joy workshops",
            "Passionate arts business"
        ),
        workStyle = "Intensely creative, passionate project focus, all-or-nothing artistic work, transformative expression",
        idealWorkEnvironment = "Deep creative freedom, passionate culture, intense artistic focus, transformative atmosphere",
        leadershipStyle = "Leads creatively through passion and intensity, transformative artistic vision",

        loveStyle = "INTENSELY passionate, all-consuming romance, deeply loyal in love, transformative relationships",
        romanticNeeds = listOf("Deep soul connection", "Intense passion", "Emotional honesty", "Sexual intensity", "Loyalty", "Transformative love", "Power and mystery"),
        idealPartnerTraits = listOf("Intensely passionate", "Deeply loyal", "Emotionally powerful", "Sexually magnetic", "Mysterious", "Transformative"),
        relationshipChallenges = listOf("Jealousy", "Obsessive love", "Power struggles in romance", "Control issues", "Intensity overwhelming partners"),
        dealbreakers = listOf("Superficial romance", "Betrayal", "Dishonesty in love", "Lack of passion", "Emotional weakness"),

        moneyApproach = "Intense with speculative ventures, passionate creative income, transformative risk-taking, power gambling",
        incomeStreams = listOf(
            "Passionate creative work", "Intense performance income", "Child psychology fees",
            "Transformative coaching", "Deep artistic sales", "Power speculation gains"
        ),
        spendingTendencies = "Intense spending on romance, passionate creative materials, transformative experiences, power pleasures",
        wealthBuildingTips = listOf(
            "Channel passion into income carefully",
            "Deep creative monetization",
            "Strategic speculation only",
            "Transform creative intensity into wealth"
        ),

        learningStyle = "Passionate obsessive learning, intense creative study, deep artistic mastery, transformative education",
        educationApproach = "All-or-nothing creative education, passionate artistic focus, deep expressive learning",
        skillDevelopment = listOf("Intense creativity", "Passionate expression", "Deep artistic mastery", "Transformative performance"),
        mentalStrengths = listOf("Creative depth", "Passionate focus", "Artistic intensity", "Transformative imagination"),

        healthFocus = listOf("Heart health from intensity", "Back issues", "Reproductive system", "Holding passionate energy"),
        wellnessActivities = listOf(
            "Intense passionate workouts", "Transformative dance", "Power yoga",
            "Deep creative movement", "Sexual wellness", "Passionate sports"
        ),
        stressManagement = "Passionate creative expression, intense romance, deep artistic work, transformative play, power activities",
        bodyAreas = listOf("Heart", "Back", "Spine", "Reproductive organs"),

        hobbySuggestions = listOf(
            "Passionate creative arts", "Intense hobbies", "Deep artistic pursuits",
            "Power sports", "Transformative play", "Romantic intensity", "Mystery games"
        ),
        creativeOutlets = listOf("Dark intense art", "Passionate performance", "Deep creative expression", "Transformative writing"),
        leisureActivities = listOf("Intense romance", "Passionate hobbies", "Deep creative time", "Transformative play", "Power activities"),

        lifeThemes = listOf("Passionate creativity", "Intense romance", "Deep joy", "Transformative pleasure"),
        soulPurpose = "To express passion intensely and transform through deep creative love",
        karmaLessons = listOf("Letting go in love", "Light playfulness", "Non-obsessive romance", "Trusting joy", "Sharing creative power"),
        spiritualGifts = listOf("Passionate creative power", "Deep romantic wisdom", "Transformative joy", "Intense artistic gifts"),

        homeStyle = "Passionate creative space, intense romantic atmosphere, deep artistic environment, transformative play areas",
        familyRole = "Intensely passionate parent/relative, deep with children, transformative play leader, powerful creative force",
        domesticNeeds = listOf("Passionate creative space", "Intense romantic privacy", "Deep artistic freedom", "Transformative play environment"),

        socialStyle = "Intensely passionate socially, deep creative expression, powerful romantic presence, transformative joy",
        communicationStrengths = listOf("Passionate expression", "Deep creative articulation", "Intense romantic communication", "Transformative artistic talk"),
        networkingApproach = "Passionate creative connections, intense artistic networks, deep romantic bonds, transformative relationships",
        friendshipStyle = "Intensely loyal creative friendships, passionate play bonds, deep artistic connections, transformative joy sharing"
    )

    private fun scorpio6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 6,

        strengths = listOf("Intense work dedication", "Deep health focus", "Transformative service", "Powerful healing", "Crisis work excellence"),
        challenges = listOf("Work obsession", "Health paranoia", "Control at work", "Burnout from intensity", "Extreme health measures"),
        motivations = listOf("Perfect deep service", "Health transformation", "Work power", "Crisis mastery"),
        talents = listOf("Crisis healthcare", "Deep healing work", "Intense service", "Transformative routines"),
        coreTraits = listOf("Intensely hardworking", "Deeply health-focused", "Powerfully serving", "Transformatively dedicated"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through intense work and deep health focus, transformative daily service",

        careerFields = listOf(
            "Surgery", "Crisis healthcare", "Trauma therapy", "Intensive care",
            "Deep healing arts", "Forensic work", "Transformative medicine",
            "Occupational crisis therapy", "Power wellness", "Investigation health"
        ),
        businessIdeas = listOf(
            "Crisis health practice",
            "Trauma healing center",
            "Deep wellness coaching",
            "Transformative medicine",
            "Intensive therapy services",
            "Power healing retreats",
            "Crisis occupational consulting",
            "Deep health investigation"
        ),
        workStyle = "ALL-OR-NOTHING work intensity, deep service dedication, crisis excellence, transformative work ethic",
        idealWorkEnvironment = "Crisis-focused, deep healing culture, intense service, transformative healthcare, power-oriented",
        leadershipStyle = "Leads through intense work example and crisis service mastery",

        loveStyle = "Shows love through intense service and health care, deep daily devotion, transformative helping",
        romanticNeeds = listOf("Appreciation of intense service", "Deep health connection", "Transformative daily life", "Crisis support", "Power partnership"),
        idealPartnerTraits = listOf("Appreciates intensity", "Health-conscious", "Dedicated", "Crisis-capable", "Transformative"),
        relationshipChallenges = listOf("Work obsession", "Health control of partner", "Intense service overwhelming", "Crisis-focused"),
        dealbreakers = listOf("Lazy partner", "Unhealthy lifestyle", "No appreciation for service", "Superficial daily life"),

        moneyApproach = "Earns through intense crisis work, deep healing services, transformative dedication, power wellness",
        incomeStreams = listOf(
            "Crisis healthcare income", "Intensive therapy fees", "Deep healing work pay",
            "Transformative wellness coaching", "Power service income", "Investigation health fees"
        ),
        spendingTendencies = "Intense spending on health transformation, power wellness tools, crisis preparedness, deep healing",
        wealthBuildingTips = listOf(
            "Build crisis expertise income",
            "Deep healing mastery fees",
            "Transformative service premium",
            "Power wellness business"
        ),

        learningStyle = "Obsessive health mastery, intense skill focus, deep service learning, crisis training excellence",
        educationApproach = "ALL-OR-NOTHING health education, transformative healing study, crisis work training",
        skillDevelopment = listOf("Crisis healthcare mastery", "Deep healing skills", "Transformative service", "Intensive wellness"),
        mentalStrengths = listOf("Crisis analysis", "Deep health understanding", "Transformative problem-solving", "Intense dedication"),

        healthFocus = listOf("Digestive system INTENSE", "Elimination organs CRITICAL", "Reproductive health", "Holding stress intensely", "Psychosomatic intensity"),
        wellnessActivities = listOf(
            "Intense daily workouts", "Transformative yoga", "Deep detox practices",
            "Power fitness routines", "Crisis-level wellness", "Extreme health measures", "Shadow health work"
        ),
        stressManagement = "CRITICAL - Deep health practices, transformative wellness, intense physical release, crisis management, shadow work",
        bodyAreas = listOf("Intestines", "Colon", "Digestive system", "Reproductive organs", "Elimination system"),

        hobbySuggestions = listOf(
            "Deep health research", "Crisis wellness study", "Intense service volunteering",
            "Transformative healing practices", "Power health optimization", "Medical mysteries"
        ),
        creativeOutlets = listOf("Health transformation writing", "Crisis wellness blogging", "Deep healing expression"),
        leisureActivities = listOf("Intense health activities", "Deep wellness practices", "Transformative self-care", "Crisis preparation"),

        lifeThemes = listOf("Intense service", "Deep health transformation", "Crisis work mastery", "Power wellness"),
        soulPurpose = "To master crisis healing and transform health through intense service dedication",
        karmaLessons = listOf("Work-life balance", "Healthy not extreme wellness", "Receiving service", "Letting go of health control", "Moderation"),
        spiritualGifts = listOf("Crisis healing power", "Deep health wisdom", "Transformative service gift", "Intense dedication"),

        homeStyle = "Intensely organized for wellness, deep health focus, transformative routines, power efficiency, crisis-ready",
        familyRole = "Family health crisis manager, intense service provider, deep wellness advocate, transformation catalyst",
        domesticNeeds = listOf("Perfect health environment", "Intense wellness setup", "Deep routine structure", "Transformative space", "Crisis preparedness"),

        socialStyle = "Intense service to community, deep health advocacy, powerful work presence, crisis helping",
        communicationStrengths = listOf("Crisis health communication", "Deep wellness articulation", "Transformative service talk", "Intense dedication expression"),
        networkingApproach = "Crisis service networks, deep health connections, intensive care relationships, transformative bonds",
        friendshipStyle = "Shows friendship through intense service and health help, crisis support, deep loyal dedication"
    )

    private fun scorpio7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 7,

        strengths = listOf("Deep committed partnerships", "Intense loyalty", "Transformative relationships", "Powerful bonding", "Soul connections"),
        challenges = listOf("Jealousy in partnerships", "Control in relationships", "Trust issues with commitment", "Power struggles", "Obsessive relating"),
        motivations = listOf("Deep soul partnership", "Intense commitment", "Transformative relating", "Power and loyalty"),
        talents = listOf("Deep partnership bonding", "Crisis relationship navigation", "Transformative commitment", "Powerful relating"),
        coreTraits = listOf("Intensely committed", "Deeply partnered", "Powerfully loyal", "Transformatively relating"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through deep intense partnerships, transformative committed relationships",

        careerFields = listOf(
            "Couples therapy (depth)", "Crisis mediation", "Partnership psychology",
            "Deep relationship coaching", "Transformative counseling", "Power partnerships",
            "Intense collaboration", "Crisis couple work", "Soul contract consulting"
        ),
        businessIdeas = listOf(
            "Deep couples therapy practice",
            "Crisis relationship coaching",
            "Transformative partnership consulting",
            "Power collaboration business",
            "Intense mediation services",
            "Soul connection coaching",
            "Partnership crisis intervention",
            "Deep commitment workshops"
        ),
        workStyle = "Works intensely with deep partners, all-or-nothing collaboration, powerful teamwork, transformative partnerships",
        idealWorkEnvironment = "Deep partnership culture, intense collaboration, crisis-oriented, transformative teamwork, power dynamics",
        leadershipStyle = "Leads through intense partnership and transformative collaboration power",

        loveStyle = "ALL-OR-NOTHING committed partnership, intensely loyal, deeply transformative marriage, soul bonding",
        romanticNeeds = listOf("Deep soul connection", "Intense loyalty", "Complete trust", "Transformative commitment", "Power balance", "Sexual intensity", "Emotional fusion"),
        idealPartnerTraits = listOf("Intensely loyal", "Deeply committed", "Emotionally powerful", "Transformative", "Trustworthy", "Sexually passionate", "Crisis-capable"),
        relationshipChallenges = listOf("Extreme jealousy", "Control battles", "Trust paranoia", "Intensity overwhelming", "Power struggles", "Obsessive commitment"),
        dealbreakers = listOf("BETRAYAL (unforgivable)", "Superficial commitment", "Dishonesty", "Disloyalty", "Emotional weakness", "Lack of depth"),

        moneyApproach = "Intense about joint finances, deep strategic partnerships, transformative shared resources, power wealth building together",
        incomeStreams = listOf(
            "Partnership business income", "Crisis couples work", "Deep collaboration fees",
            "Transformative counseling", "Power mediation income", "Joint ventures"
        ),
        spendingTendencies = "Intense joint purchases, deep quality investments together, transformative experiences as couple, power items",
        wealthBuildingTips = listOf(
            "Deep strategic partnership ventures",
            "Transform relationship into wealth",
            "Power collaboration income",
            "Crisis couple business mastery"
        ),

        learningStyle = "Deep partnership learning, intense with coaches/mentors, transformative collaborative study, power dynamics mastery",
        educationApproach = "Partnership psychology focus, crisis relationship training, deep commitment studies, transformative relating",
        skillDevelopment = listOf("Deep partnership skills", "Crisis relating", "Transformative commitment", "Power collaboration"),
        mentalStrengths = listOf("Partnership psychology insight", "Crisis relationship navigation", "Deep bonding understanding"),

        healthFocus = listOf("Lower back from partnership stress", "Kidney health", "Sexual/reproductive health", "Holding relationship intensity"),
        wellnessActivities = listOf(
            "Intense couples workouts", "Transformative partner yoga", "Deep relationship practices",
            "Power couples activities", "Sexual wellness together", "Crisis bonding exercises"
        ),
        stressManagement = "Deep couple communication, transformative relationship work, intense partnered activities, crisis navigation together",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Reproductive organs"),

        hobbySuggestions = listOf(
            "Deep couples activities", "Crisis relationship study", "Transformative partnership work",
            "Power couple hobbies", "Intense shared pursuits", "Soul connection practices"
        ),
        creativeOutlets = listOf("Partnership writing", "Deep relationship blogging", "Transformative couple expression"),
        leisureActivities = listOf("Intense couple time", "Deep bonding activities", "Transformative shared experiences", "Power dates"),

        lifeThemes = listOf("Deep soul partnership", "Intense commitment", "Transformative relating", "Power and loyalty"),
        soulPurpose = "To experience transformative soul partnerships and master deep committed relating",
        karmaLessons = listOf("Trusting partners", "Releasing control", "Healthy jealousy management", "Balance in power", "Forgiveness"),
        spiritualGifts = listOf("Deep bonding power", "Transformative relationship wisdom", "Soul connection mastery", "Loyalty gifts"),

        homeStyle = "Intense couple sanctuary, deep partnership space, powerful shared environment, transformative together, private",
        familyRole = "Intensely committed partner, deeply loyal spouse, transformative relationship holder, power sharer",
        domesticNeeds = listOf("Deep couple privacy", "Intense partnership space", "Transformative shared sanctuary", "Power balance at home"),

        socialStyle = "Intensely coupled publicly, deep partnership presence, powerful together, transformative social unit",
        communicationStrengths = listOf("Deep couple honesty", "Intense partnership talk", "Transformative relating communication", "Power dynamics articulation"),
        networkingApproach = "Intense partnership networks, deep coupled connections, transformative relationship bonds, power collaboration circles",
        friendshipStyle = "Partnership comes first, intense one-on-one bonds, deep commitment to select few, transformative loyal friendships"
    )

    private fun scorpio8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 8,

        strengths = listOf("ULTIMATE emotional depth", "Psychic power", "Crisis mastery", "Transformative genius", "Death/rebirth wisdom"),
        challenges = listOf("Extreme emotional intensity", "Obsession with darkness", "Power addiction", "Fear of vulnerability", "Control at all costs"),
        motivations = listOf("Ultimate truth", "Complete transformation", "Total power", "Death transcendence"),
        talents = listOf("Psychic ability", "Crisis navigation mastery", "Death work", "Complete transformation", "Power wielding"),
        coreTraits = listOf("INTENSELY powerful", "Psychically gifted", "Transformation master", "Death-rebirth expert"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "MAXIMUM emotional intensity, psychic depths, transformative power, death-rebirth mastery",

        careerFields = listOf(
            "Death doula", "Trauma surgery", "Crisis psychiatry", "Occult mastery",
            "Forensic psychology", "Estate/inheritance law", "Sex therapy",
            "Past-life regression", "Transformational coaching", "Power psychology"
        ),
        businessIdeas = listOf(
            "Death and dying coaching",
            "Trauma healing center",
            "Occult mystery school",
            "Power transformation retreats",
            "Crisis psychology practice",
            "Estate mastery consulting",
            "Sexual healing services",
            "Psychic development school"
        ),
        workStyle = "ULTIMATE intensity, complete dedication, crisis excellence, transformative mastery, power focus",
        idealWorkEnvironment = "Crisis/death work, transformative culture, occult acceptance, power dynamics, deep psychological",
        leadershipStyle = "Leads through ultimate power and complete transformation mastery",

        loveStyle = "SOUL-DEEP intimacy, complete fusion, transformative sexuality, death-rebirth in love, ultimate vulnerability",
        romanticNeeds = listOf("Complete soul merging", "Ultimate trust", "Transformative sexuality", "Psychic connection", "Crisis bonding", "Death-level intimacy", "Total honesty"),
        idealPartnerTraits = listOf("Fearlessly deep", "Psychically open", "Sexually transformative", "Crisis-capable", "Ultimate loyalty", "Power-balanced"),
        relationshipChallenges = listOf("Intensity destroying relationships", "Power obsession", "Control addiction", "Fear of complete vulnerability", "Jealousy extremes"),
        dealbreakers = listOf("Betrayal (soul death)", "Superficiality", "Fear of depth", "Dishonesty about darkness", "Weakness in crisis"),

        moneyApproach = "INTENSE with shared resources, crisis financial mastery, inheritance focus, transformative wealth, power money",
        incomeStreams = listOf(
            "Crisis work premium income", "Death work fees", "Transformation mastery coaching",
            "Occult services", "Inheritance management", "Power psychology income"
        ),
        spendingTendencies = "Intense transformative purchases, power tools, occult resources, crisis preparedness, deep quality extreme",
        wealthBuildingTips = listOf(
            "Master crisis for wealth",
            "Transform death into income",
            "Ultimate power expertise",
            "Occult business mastery",
            "Inheritance strategic positioning"
        ),

        learningStyle = "OBSESSIVE depth mastery, transformative education, occult study, crisis training, psychic development",
        educationApproach = "Complete immersion, death/transformation studies, occult mastery, psychology depth, power dynamics",
        skillDevelopment = listOf("Psychic mastery", "Crisis excellence", "Death work skills", "Transformation expertise", "Ultimate power"),
        mentalStrengths = listOf("Psychic insight", "Crisis clarity", "Death wisdom", "Transformation understanding", "Power mastery"),

        healthFocus = listOf("Reproductive/sexual health CRITICAL", "Elimination mastery", "Psychic health", "Holding ultimate intensity", "Death-rebirth cycles"),
        wellnessActivities = listOf(
            "Transformative yoga", "Intense tantra", "Death meditation",
            "Power training", "Sexual wellness mastery", "Shadow work depth", "Psychic practices"
        ),
        stressManagement = "CRITICAL - Deep transformation work, crisis mastery, death contemplation, psychic practices, ultimate shadow integration",
        bodyAreas = listOf("Reproductive organs", "Sexual organs", "Colon", "Elimination system", "Psychic centers"),

        hobbySuggestions = listOf(
            "Occult mastery", "Death studies", "Psychic development",
            "Crisis training", "Transformation practices", "Power dynamics study", "Sexual healing"
        ),
        creativeOutlets = listOf("Dark transformative art", "Death writing", "Occult expression", "Psychic creativity"),
        leisureActivities = listOf("Deep occult study", "Transformation practices", "Crisis simulation", "Psychic exploration", "Death contemplation"),

        lifeThemes = listOf("Death and rebirth", "Ultimate transformation", "Psychic power", "Crisis mastery"),
        soulPurpose = "To master death-rebirth transformation and wield ultimate psychic emotional power",
        karmaLessons = listOf("Healthy power use", "Trust in vulnerability", "Letting go of control", "Light balance with darkness", "Forgiveness at soul level"),
        spiritualGifts = listOf("Psychic power mastery", "Death wisdom", "Ultimate transformation ability", "Crisis navigation genius"),

        homeStyle = "Ultimate private sanctuary, occult atmosphere, transformative power space, psychic protection, death-rebirth energy",
        familyRole = "Family crisis master, transformation catalyst, psychic protector, power center, death wisdom holder",
        domesticNeeds = listOf("COMPLETE privacy", "Transformative sanctuary", "Occult safety", "Psychic protection", "Ultimate control"),

        socialStyle = "EXTREMELY selective, psychic connections only, ultimate loyalty to chosen, transformative bonds",
        communicationStrengths = listOf("Psychic truth-telling", "Crisis communication mastery", "Transformative honesty", "Ultimate depth expression"),
        networkingApproach = "Soul-level connections only, psychic networks, crisis bonds, transformative relationships, power circles",
        friendshipStyle = "RIDE-OR-DIE loyalty, soul family only, transformative bonds, psychic connection, crisis-tested friendships"
    )

    private fun scorpio9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 9,

        strengths = listOf("Deep philosophical truth", "Intense belief systems", "Transformative education", "Powerful teaching", "Occult wisdom"),
        challenges = listOf("Extreme beliefs", "Obsessive philosophy", "Dark worldview", "Intense spiritual crisis", "Controlling teachings"),
        motivations = listOf("Ultimate truth seeking", "Deep wisdom", "Transformative beliefs", "Power knowledge"),
        talents = listOf("Deep teaching", "Occult education", "Transformative philosophy", "Crisis wisdom"),
        coreTraits = listOf("Intensely philosophical", "Deeply wise", "Powerfully teaching", "Transformatively seeking"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through deep philosophy and transformative beliefs, intense truth seeking",

        careerFields = listOf(
            "Transformative teaching", "Occult education", "Crisis philosophy",
            "Deep psychology teaching", "Intense higher education", "Power wisdom coaching",
            "Transformative publishing", "Spiritual crisis work", "Mystery school teaching"
        ),
        businessIdeas = listOf(
            "Transformative wisdom school",
            "Occult education platform",
            "Crisis philosophy coaching",
            "Deep teaching business",
            "Power knowledge courses",
            "Spiritual transformation retreats",
            "Mystery publishing",
            "Intense education consulting"
        ),
        workStyle = "Intensely focused on deep teaching, transformative education work, powerful wisdom sharing",
        idealWorkEnvironment = "Deep learning culture, transformative education, occult acceptance, crisis wisdom focus",
        leadershipStyle = "Leads through deep wisdom and transformative philosophical power",

        loveStyle = "Needs deep philosophical connection, transformative beliefs together, intense spiritual bonding",
        romanticNeeds = listOf("Deep belief sharing", "Transformative philosophy", "Intense spiritual connection", "Crisis wisdom together"),
        idealPartnerTraits = listOf("Deeply philosophical", "Transformative beliefs", "Intense wisdom", "Occult openness", "Crisis perspective"),
        relationshipChallenges = listOf("Extreme belief differences", "Philosophical control", "Dark worldview conflicts", "Intensity in beliefs"),
        dealbreakers = listOf("Superficial beliefs", "Closed-minded philosophy", "Fear of truth", "Spiritual weakness"),

        moneyApproach = "Earns through deep teaching, transformative wisdom, occult knowledge, crisis philosophy income",
        incomeStreams = listOf(
            "Transformative teaching income", "Occult education fees", "Crisis wisdom coaching",
            "Deep publishing royalties", "Power knowledge courses", "Spiritual transformation retreats"
        ),
        spendingTendencies = "Intense spending on deep education, transformative travel, occult resources, crisis wisdom tools",
        wealthBuildingTips = listOf(
            "Build deep teaching expertise",
            "Transformative wisdom income",
            "Occult knowledge monetization",
            "Crisis philosophy consulting"
        ),

        learningStyle = "Obsessive philosophical study, transformative higher education, deep wisdom seeking, occult mastery",
        educationApproach = "ALL-OR-NOTHING belief exploration, transformative studies, crisis philosophy, occult education",
        skillDevelopment = listOf("Deep teaching mastery", "Transformative philosophy", "Occult wisdom", "Crisis perspective"),
        mentalStrengths = listOf("Deep truth understanding", "Transformative philosophical insight", "Crisis wisdom", "Occult knowledge"),

        healthFocus = listOf("Hip/thigh health", "Liver health", "Travel crisis health", "Holding philosophical intensity"),
        wellnessActivities = listOf(
            "Transformative travel fitness", "Deep yoga practices", "Intense hiking",
            "Power movement", "Spiritual physical practices", "Crisis adventure activities"
        ),
        stressManagement = "Deep philosophical study, transformative learning, occult exploration, crisis wisdom seeking, intense truth pursuit",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Deep philosophy study", "Occult exploration", "Transformative travel",
            "Crisis wisdom seeking", "Intense education", "Power knowledge pursuits"
        ),
        creativeOutlets = listOf("Transformative philosophical writing", "Occult teaching content", "Deep wisdom blogging"),
        leisureActivities = listOf("Intense learning", "Deep philosophical reading", "Transformative travel", "Occult exploration"),

        lifeThemes = listOf("Deep truth seeking", "Transformative philosophy", "Occult wisdom", "Crisis beliefs"),
        soulPurpose = "To seek ultimate truth and teach transformative philosophy with power",
        karmaLessons = listOf("Light philosophy balance", "Open-minded beliefs", "Releasing control of truth", "Faith beyond darkness"),
        spiritualGifts = listOf("Deep wisdom power", "Transformative teaching gift", "Occult knowledge", "Crisis philosophy mastery"),

        homeStyle = "Deep philosophical library, occult resources, transformative learning space, intense wisdom atmosphere",
        familyRole = "Family philosopher, deep teacher, transformative wisdom holder, crisis perspective guide",
        domesticNeeds = listOf("Deep study sanctuary", "Occult resources", "Transformative learning space", "Philosophical privacy"),

        socialStyle = "Intensely philosophical socially, deep wisdom sharing, transformative belief networks, occult connections",
        communicationStrengths = listOf("Deep truth teaching", "Transformative philosophy articulation", "Occult wisdom sharing", "Crisis perspective expression"),
        networkingApproach = "Deep philosophical connections, transformative wisdom networks, occult circles, crisis belief bonds",
        friendshipStyle = "Intense philosophical friendships, deep wisdom sharing, transformative belief bonds, occult exploration together"
    )

    private fun scorpio10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 10,

        strengths = listOf("Powerful career presence", "Intense professional dedication", "Transformative leadership", "Crisis management mastery", "Magnetic authority"),
        challenges = listOf("Career obsession", "Power struggles at work", "Control in leadership", "Intense public scrutiny", "Burnout from ambition"),
        motivations = listOf("Ultimate career power", "Professional transformation", "Public influence", "Legacy building"),
        talents = listOf("Crisis leadership", "Transformative management", "Power wielding", "Professional intensity"),
        coreTraits = listOf("Intensely ambitious", "Powerfully leading", "Transformatively achieving", "Magnetically authoritative"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through intense career power and transformative public presence",

        careerFields = listOf(
            "CEO/Executive (crisis industries)", "Surgeon", "Crisis management",
            "Power psychology", "Investigation leadership", "Transformative consulting",
            "Forensic executive", "Power politics", "Intense public service"
        ),
        businessIdeas = listOf(
            "Crisis management firm",
            "Transformative consulting empire",
            "Power leadership coaching",
            "Investigation company",
            "Intense healthcare business",
            "Crisis executive training",
            "Transformative public service",
            "Power influence consulting"
        ),
        workStyle = "ALL-OR-NOTHING career intensity, transformative professional dedication, power-focused leadership",
        idealWorkEnvironment = "Crisis leadership role, transformative industry, power culture, intense public visibility",
        leadershipStyle = "Leads through intense power and transformative crisis mastery, magnetic commanding authority",

        loveStyle = "Career is major life focus, needs powerful supportive partner, transformative work-life integration",
        romanticNeeds = listOf("Understanding career intensity", "Power partnership", "Professional support", "Crisis capability", "Transformation together"),
        idealPartnerTraits = listOf("Career-supportive", "Powerful", "Crisis-capable", "Ambitious", "Transformative", "Loyal"),
        relationshipChallenges = listOf("Work obsession consuming relationship", "Power struggles", "Career control", "Intensity overwhelming"),
        dealbreakers = listOf("Career sabotage", "Weakness in crisis", "Lack of ambition", "Superficial life", "Disloyalty"),

        moneyApproach = "Intense professional earnings, crisis premium income, transformative wealth building, power accumulation",
        incomeStreams = listOf(
            "Executive crisis salary", "Power consulting fees", "Transformative leadership income",
            "Investigation premiums", "Crisis management fees", "Public influence compensation"
        ),
        spendingTendencies = "Intense career image investments, power status items, transformative professional development, quality extreme",
        wealthBuildingTips = listOf(
            "Build crisis expertise premium",
            "Transform professional intensity into wealth",
            "Power leadership positioning",
            "Public influence monetization"
        ),

        learningStyle = "Obsessive professional development, crisis leadership training, transformative career education, power mastery",
        educationApproach = "Executive crisis education, transformative leadership training, power psychology studies, intense mastery",
        skillDevelopment = listOf("Crisis leadership mastery", "Power management", "Transformative executive skills", "Intense professional excellence"),
        mentalStrengths = listOf("Crisis strategic thinking", "Power dynamics mastery", "Transformative professional vision", "Intense focus"),

        healthFocus = listOf("Career burnout CRITICAL", "Knee health", "Professional stress intensity", "Holding power tension"),
        wellnessActivities = listOf(
            "Intense executive fitness", "Power yoga", "Transformative wellness",
            "Crisis stress management", "Professional detox", "Leadership wellness retreats"
        ),
        stressManagement = "CRITICAL - Power activities, transformative breaks, crisis management practices, intense physical release, professional boundaries",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth"),

        hobbySuggestions = listOf(
            "Power professional development", "Crisis leadership study", "Transformative career planning",
            "Public influence building", "Intense achievement pursuits", "Executive mastery"
        ),
        creativeOutlets = listOf("Professional power writing", "Transformative leadership content", "Crisis management blogging"),
        leisureActivities = listOf("Intense professional events", "Power networking", "Transformative career activities", "Executive wellness"),

        lifeThemes = listOf("Career power mastery", "Professional transformation", "Public intensity", "Crisis leadership"),
        soulPurpose = "To wield ultimate professional power and transform industries through crisis leadership",
        karmaLessons = listOf("Work-life balance", "Power sharing", "Vulnerability in leadership", "Releasing career control", "Rest as power"),
        spiritualGifts = listOf("Crisis leadership power", "Professional transformation ability", "Public influence mastery", "Executive intensity gifts"),

        homeStyle = "Professional power sanctuary, intense executive space, transformative career base, crisis-ready, status private",
        familyRole = "Powerful provider, career intensity example, transformative achiever, crisis leader",
        domesticNeeds = listOf("Perfect executive home office", "Power professional space", "Transformative career environment", "Crisis capability"),

        socialStyle = "Intensely powerful public presence, transformative professional networking, crisis leadership reputation",
        communicationStrengths = listOf("Power executive communication", "Crisis leadership articulation", "Transformative professional expression", "Intense authority"),
        networkingApproach = "Strategic power connections, crisis leadership networks, transformative professional bonds, intense influence circles",
        friendshipStyle = "Professional power friendships, crisis-tested relationships, transformative peer bonds, intense loyal connections"
    )

    private fun scorpio11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 11,

        strengths = listOf("Loyal powerful friendships", "Transformative community", "Intense goal focus", "Deep social bonds", "Crisis group work"),
        challenges = listOf("Jealousy in friendships", "Control in groups", "Trust issues with friends", "Intense social drama", "Power struggles in community"),
        motivations = listOf("Deep loyal friendships", "Transformative goals", "Powerful community", "Crisis social work"),
        talents = listOf("Deep friend bonding", "Crisis community navigation", "Transformative group work", "Power networking"),
        coreTraits = listOf("Intensely loyal friend", "Deeply community-focused", "Powerfully goal-driven", "Transformatively social"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions through deep friendships and transformative community, intense social bonds",

        careerFields = listOf(
            "Crisis community organizing", "Transformative activism", "Power networking",
            "Deep group therapy", "Intense social work", "Crisis advocacy",
            "Transformative nonprofit leadership", "Power community building", "Investigation networks"
        ),
        businessIdeas = listOf(
            "Crisis community platform",
            "Transformative activism organization",
            "Power networking business",
            "Deep group coaching",
            "Intense social services",
            "Crisis advocacy group",
            "Transformative community center",
            "Loyal friendship consulting"
        ),
        workStyle = "Intensely loyal teamwork, deep group dedication, transformative community work, power networking",
        idealWorkEnvironment = "Crisis community focus, transformative team culture, power networks, deep group bonds",
        leadershipStyle = "Leads groups through intense loyalty and transformative community power",

        loveStyle = "Needs deep friendship foundation, transformative social life together, intense community sharing",
        romanticNeeds = listOf("Best friend partnership", "Deep social connection", "Transformative community life", "Crisis bonding", "Power network sharing"),
        idealPartnerTraits = listOf("Loyal friend", "Deeply social", "Transformative", "Community-minded", "Crisis-capable", "Power-balanced"),
        relationshipChallenges = listOf("Jealousy of friends", "Control of social life", "Intensity in friendships", "Power struggles in community"),
        dealbreakers = listOf("Friend betrayal", "Superficial social life", "Disloyal community", "Weak friendships"),

        moneyApproach = "Earns through deep community work, transformative networking, crisis group income, power social ventures",
        incomeStreams = listOf(
            "Community crisis income", "Transformative group work fees", "Power networking consulting",
            "Deep social services", "Intense activism compensation", "Loyal friend collaborations"
        ),
        spendingTendencies = "Intense spending on friends, transformative community causes, crisis group support, power network investments",
        wealthBuildingTips = listOf(
            "Build deep network income",
            "Transform community into wealth",
            "Crisis group expertise",
            "Power friendship ventures"
        ),

        learningStyle = "Intense group learning, deep peer study, transformative community education, crisis training together",
        educationApproach = "Deep friendship learning, transformative group studies, crisis community education, power network mastery",
        skillDevelopment = listOf("Deep networking", "Crisis community organizing", "Transformative group facilitation", "Power friendship building"),
        mentalStrengths = listOf("Group psychology insight", "Crisis community navigation", "Transformative social understanding", "Power dynamics awareness"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Social stress intensity", "Holding friendship emotions"),
        wellnessActivities = listOf(
            "Intense group fitness", "Transformative team activities", "Power community wellness",
            "Crisis group exercises", "Deep social practices", "Loyal friend workouts"
        ),
        stressManagement = "Deep friendship time, transformative community work, intense group activities, crisis social support, power networking",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Shins"),

        hobbySuggestions = listOf(
            "Deep group activities", "Crisis community volunteering", "Transformative activism",
            "Power networking events", "Intense social causes", "Loyal friendship pursuits"
        ),
        creativeOutlets = listOf("Community transformation writing", "Crisis activism content", "Deep social blogging"),
        leisureActivities = listOf("Intense friend time", "Deep group activities", "Transformative social events", "Crisis community work"),

        lifeThemes = listOf("Deep loyal friendships", "Transformative community", "Intense social bonds", "Crisis group work"),
        soulPurpose = "To create deeply loyal friendships and transform community through crisis work",
        karmaLessons = listOf("Trust in friendships", "Letting go of social control", "Healthy group dynamics", "Light social fun"),
        spiritualGifts = listOf("Deep friendship power", "Community transformation ability", "Crisis social wisdom", "Loyal bonding gifts"),

        homeStyle = "Deep friend gathering space, transformative community hub, intense social atmosphere, crisis group sanctuary",
        familyRole = "Loyal friend-bringer, community transformer, crisis social organizer, power networker",
        domesticNeeds = listOf("Deep friend space", "Transformative gathering areas", "Intense privacy for select friends", "Crisis group capability"),

        socialStyle = "INTENSELY loyal to chosen friends, deep community presence, transformative social power, crisis group leadership",
        communicationStrengths = listOf("Deep friendship honesty", "Crisis community articulation", "Transformative social expression", "Power network communication"),
        networkingApproach = "Strategic deep connections, transformative community networks, crisis bonds, power friendship circles",
        friendshipStyle = "RIDE-OR-DIE loyalty, deep soul friendships, transformative bonds, crisis-tested relationships, intense devotion to chosen few"
    )

    private fun scorpio12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Scorpio",
        houseNumber = 12,

        strengths = listOf("Deep spiritual power", "Psychic gifts", "Hidden healing ability", "Shadow work mastery", "Unconscious transformation"),
        challenges = listOf("Hidden emotional intensity", "Unconscious control issues", "Secret fears", "Repressed power", "Psychic overwhelm"),
        motivations = listOf("Spiritual transformation", "Psychic mastery", "Hidden power", "Unconscious healing"),
        talents = listOf("Deep meditation", "Psychic ability", "Shadow integration", "Spiritual crisis work"),
        coreTraits = listOf("Secretly powerful", "Psychically gifted", "Spiritually intense", "Unconsciously transformative"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions hidden in deep unconscious, psychic intensity, spiritual transformation power",

        careerFields = listOf(
            "Spiritual psychology", "Psychic healing", "Shadow work therapy",
            "Hospital/hospice spiritual care", "Past-life regression", "Deep meditation teaching",
            "Unconscious healing", "Spiritual crisis counseling", "Occult spiritual work"
        ),
        businessIdeas = listOf(
            "Psychic healing practice",
            "Shadow work retreats",
            "Spiritual transformation center",
            "Deep meditation school",
            "Unconscious healing services",
            "Past-life therapy",
            "Occult spiritual consulting",
            "Crisis spiritual counseling"
        ),
        workStyle = "Works best in deep solitude, psychic spiritual service, transformative behind-scenes healing",
        idealWorkEnvironment = "Private spiritual space, psychic safety, transformative healing culture, deep unconscious work",
        leadershipStyle = "Leads quietly through psychic power and deep spiritual transformation",

        loveStyle = "Hidden intense depths, psychic connection needs, spiritual transformation together, unconscious bonding",
        romanticNeeds = listOf("Psychic understanding", "Spiritual depth", "Hidden intensity respect", "Transformative connection", "Unconscious safety"),
        idealPartnerTraits = listOf("Psychically aware", "Spiritually deep", "Shadow-integrated", "Transformation-capable", "Unconsciously powerful"),
        relationshipChallenges = listOf("Hidden control patterns", "Unconscious intensity", "Secret fears", "Psychic overwhelm", "Spiritual crisis"),
        dealbreakers = listOf("Spiritual shallowness", "Psychic closed-mindedness", "Fear of shadow", "Unconscious weakness"),

        moneyApproach = "Hidden income sources, psychic work earnings, spiritual transformation fees, unconscious wealth patterns",
        incomeStreams = listOf(
            "Psychic healing income", "Shadow work fees", "Spiritual transformation coaching",
            "Deep meditation teaching", "Unconscious healing services", "Behind-scenes spiritual work"
        ),
        spendingTendencies = "Intense spending on spiritual tools, psychic development, shadow work resources, transformation practices",
        wealthBuildingTips = listOf(
            "Build psychic service income",
            "Transform unconscious patterns into wealth",
            "Shadow work mastery fees",
            "Spiritual crisis expertise"
        ),

        learningStyle = "Deep unconscious absorption, psychic learning, spiritual transformation study, shadow integration mastery",
        educationApproach = "Spiritual psychology, psychic development, shadow work training, unconscious mastery, transformative spirituality",
        skillDevelopment = listOf("Psychic mastery", "Shadow integration", "Spiritual transformation", "Unconscious healing", "Deep meditation"),
        mentalStrengths = listOf("Psychic insight", "Unconscious understanding", "Spiritual depth", "Shadow wisdom", "Transformation power"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Immune system", "Psychic health CRITICAL", "Unconscious stress manifestation"),
        wellnessActivities = listOf(
            "Deep meditation practice", "Transformative yoga", "Psychic protection work",
            "Shadow integration", "Spiritual healing", "Unconscious release", "Intense alone time practices"
        ),
        stressManagement = "CRITICAL - Deep solitude, psychic practices, shadow work, spiritual transformation, unconscious processing, meditation mastery",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland", "Psychic centers"),

        hobbySuggestions = listOf(
            "Deep meditation", "Psychic development", "Shadow work practice",
            "Spiritual transformation study", "Occult exploration", "Unconscious integration", "Past-life regression"
        ),
        creativeOutlets = listOf("Psychic art", "Shadow writing", "Spiritual transformation expression", "Unconscious channeling"),
        leisureActivities = listOf("Deep spiritual practice", "Psychic exploration", "Shadow integration", "Transformative solitude", "Meditation"),

        lifeThemes = listOf("Psychic mastery", "Shadow integration", "Spiritual transformation", "Unconscious power"),
        soulPurpose = "To master psychic gifts and transform through deep shadow integration and spiritual power",
        karmaLessons = listOf("Releasing unconscious control", "Trusting psychic gifts", "Healing hidden fears", "Light spiritual balance", "Conscious power use"),
        spiritualGifts = listOf("POWERFUL psychic abilities", "Shadow work mastery", "Spiritual transformation power", "Unconscious healing genius"),

        homeStyle = "ULTIMATE private sanctuary, psychic protection, spiritual transformation space, shadow work safe, occult atmosphere",
        familyRole = "Hidden family healer, psychic protector, shadow work guide, spiritual crisis support, unconscious transformer",
        domesticNeeds = listOf("COMPLETE privacy", "Psychic safety", "Spiritual transformation sanctuary", "Shadow work space", "Deep solitude"),

        socialStyle = "EXTREMELY private, psychic selective connections, spiritual depth only, transformative intimate circles",
        communicationStrengths = listOf("Psychic truth communication", "Shadow honesty", "Spiritual depth expression", "Unconscious insight sharing"),
        networkingApproach = "Psychic soul connections only, spiritual transformation networks, shadow work circles, deep unconscious bonds",
        friendshipStyle = "Very few soul-deep friendships, psychic connections, shadow-integrated bonds, transformative spiritual relationships"
    )
}
