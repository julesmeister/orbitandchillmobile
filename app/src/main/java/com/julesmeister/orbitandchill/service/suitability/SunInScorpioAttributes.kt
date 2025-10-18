package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Scorpio Placement Attributes
 * Intense, transformative, powerful identity
 */
object SunInScorpioAttributes {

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
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 1,

        strengths = listOf("Intensity", "Depth", "Magnetism", "Resilience", "Transformation"),
        challenges = listOf("Control issues", "Jealousy", "Suspicion", "Power struggles", "Obsessiveness"),
        motivations = listOf("Power", "Deep truth", "Transformation", "Control", "Mastery"),
        talents = listOf("Psychology", "Investigation", "Crisis management", "Depth perception", "Regeneration"),
        coreTraits = listOf("Intense", "Magnetic", "Private", "Powerful", "Transformative"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Magnetic, penetrating, and intensely powerful to others",

        careerFields = listOf(
            "Psychology", "Investigation", "Surgery", "Research", "Crisis management",
            "Detective work", "Psychiatry", "Occult sciences", "Finance", "Transformation coaching"
        ),
        businessIdeas = listOf(
            "Private investigation firm",
            "Psychology practice",
            "Crisis management consulting",
            "Research company",
            "Transformation coaching",
            "Investment firm",
            "Forensic consulting",
            "Depth therapy practice"
        ),
        workStyle = "Intense, focused, all-or-nothing, needs depth and control",
        idealWorkEnvironment = "Private, powerful position, deep work, transformational impact",
        leadershipStyle = "Powerful and transformative, leads through intensity and depth",

        loveStyle = "All-or-nothing, intense, loyal, deeply passionate",
        romanticNeeds = listOf("Depth", "Loyalty", "Intensity", "Trust", "Transformation"),
        idealPartnerTraits = listOf("Loyal", "Deep", "Strong", "Trustworthy", "Intense"),
        relationshipChallenges = listOf("Jealousy", "Control", "Trust issues", "Power struggles", "Intensity"),
        dealbreakers = listOf("Betrayal", "Superficiality", "Disloyalty", "Weakness", "Dishonesty"),

        moneyApproach = "Earns through power, depth, crisis, transformation, investigation",
        incomeStreams = listOf(
            "Private practice", "Investigation fees", "Crisis management",
            "Investment income", "Research grants", "Transformation coaching", "Surgery fees"
        ),
        spendingTendencies = "Strategic spending, invests in power and quality, controls resources",
        wealthBuildingTips = listOf(
            "Master investing",
            "Build powerful position",
            "Crisis opportunities",
            "Deep expertise monetization"
        ),

        learningStyle = "Deep, intense, all-or-nothing, investigative approach",
        educationApproach = "Prefers depth over breadth, masters subjects, research-oriented",
        skillDevelopment = listOf("Psychology", "Investigation", "Power dynamics", "Crisis mastery", "Depth work"),
        mentalStrengths = listOf("Penetrating insight", "Focus", "Strategic thinking", "Depth perception"),

        healthFocus = listOf("Reproductive organs", "Elimination system", "Genitals", "Colon"),
        wellnessActivities = listOf(
            "Intense workouts", "Martial arts", "Power yoga", "Transformational practices",
            "Deep tissue work", "Sexual health", "Elimination focus"
        ),
        stressManagement = "Intense exercise, transformation work, power activities, strategic control",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Nose"),

        hobbySuggestions = listOf(
            "Psychology study", "Investigation", "Occult research", "Power sports",
            "Deep reading", "Transformation practices", "Strategic games", "Intense activities"
        ),
        creativeOutlets = listOf("Dark art", "Depth writing", "Transformational expression", "Powerful creativity"),
        leisureActivities = listOf("Deep research", "Strategic activities", "Power development", "Transformation"),

        lifeThemes = listOf("Power", "Transformation", "Depth", "Control", "Regeneration"),
        soulPurpose = "To transform through intensity and master personal power",
        karmaLessons = listOf("Trust", "Letting go", "Vulnerability", "Forgiveness", "Release"),
        spiritualGifts = listOf("Phoenix energy", "Depth perception", "Transformational power"),

        homeStyle = "Private sanctuary, powerful aesthetics, hidden spaces, intense privacy",
        familyRole = "The powerful one, protector, transformer, intensity holder",
        domesticNeeds = listOf("Privacy", "Control", "Power", "Deep spaces", "Security"),

        socialStyle = "Private, selective, intense connections, magnetic presence",
        communicationStrengths = listOf("Depth", "Penetrating insight", "Power", "Strategic truth"),
        networkingApproach = "Strategic connections, powerful relationships, selective networking",
        friendshipStyle = "Few deep loyal bonds, all-or-nothing friendships, protective"
    )

    private fun scorpio2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 2,

        strengths = listOf("Financial intensity", "Resource control", "Investment power", "Wealth transformation"),
        challenges = listOf("Money control issues", "Financial obsession", "Resource power struggles", "Possessiveness"),
        motivations = listOf("Financial power", "Resource control", "Wealth mastery", "Value transformation"),
        talents = listOf("Investing", "Financial strategy", "Resource regeneration", "Money psychology"),
        coreTraits = listOf("Financially intense", "Resourceful", "Wealthy through transformation", "Money power"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through financial power and resource transformation",

        careerFields = listOf(
            "Finance", "Investment banking", "Tax services", "Insurance", "Estate planning",
            "Financial investigation", "Wealth management", "Resource consulting"
        ),
        businessIdeas = listOf(
            "Investment firm",
            "Financial investigation",
            "Wealth transformation coaching",
            "Tax consulting",
            "Estate planning services",
            "Insurance company",
            "Resource management",
            "Financial psychology practice"
        ),
        workStyle = "Intense about earning, strategic with resources, all-or-nothing with money",
        idealWorkEnvironment = "Financial power, resource control, transformation opportunities, strategic",
        leadershipStyle = "Leads through financial power and resource mastery",

        loveStyle = "Values deep loyalty, intense about shared resources, possessive",
        romanticNeeds = listOf("Financial trust", "Resource loyalty", "Deep values", "Money honesty"),
        idealPartnerTraits = listOf("Financially trustworthy", "Resourceful", "Deep values", "Loyal with money"),
        relationshipChallenges = listOf("Money control", "Financial possessiveness", "Resource power struggles"),
        dealbreakers = listOf("Financial betrayal", "Money dishonesty", "Resource disloyalty", "Shallow values"),

        moneyApproach = "Intense, strategic, all-or-nothing, transformational with wealth",
        incomeStreams = listOf(
            "Investments", "Financial services", "Tax work", "Insurance",
            "Estate income", "Resource consulting", "Other people's money", "Inheritance"
        ),
        spendingTendencies = "Strategic spending, invests for power, quality over quantity, controls money",
        wealthBuildingTips = listOf(
            "Master investing",
            "Strategic financial moves",
            "Work with other people's money",
            "Transform resources"
        ),

        learningStyle = "Deep financial education, investigates money, masters wealth psychology",
        educationApproach = "Financial mastery, investment education, resource psychology, strategic learning",
        skillDevelopment = listOf("Financial mastery", "Investment strategy", "Resource control", "Money psychology"),
        mentalStrengths = listOf("Financial strategy", "Resource insight", "Investment focus", "Money power"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Money stress affects health"),
        wellnessActivities = listOf(
            "Intense workouts", "Power activities", "Transformational practices",
            "Financial stress release", "Strategic wellness"
        ),
        stressManagement = "Financial control, investment focus, resource mastery, power moves",
        bodyAreas = listOf("Neck", "Throat", "Jaw", "Thyroid"),

        hobbySuggestions = listOf(
            "Investment study", "Financial research", "Resource development",
            "Money psychology", "Wealth transformation", "Strategic planning"
        ),
        creativeOutlets = listOf("Financial content", "Wealth transformation", "Resource art", "Money mastery"),
        leisureActivities = listOf("Investment research", "Financial planning", "Resource strategy", "Wealth study"),

        lifeThemes = listOf("Financial power", "Resource transformation", "Wealth mastery", "Money control"),
        soulPurpose = "To master financial power and transform resources",
        karmaLessons = listOf("Letting go of money control", "Sharing resources", "Financial trust", "Generosity"),
        spiritualGifts = listOf("Financial regeneration", "Resource transformation", "Wealth power"),

        homeStyle = "Quality possessions, powerful aesthetics, controlled environment, strategic",
        familyRole = "The financial power, resource controller, wealth transformer",
        domesticNeeds = listOf("Financial security", "Quality items", "Resource control", "Power aesthetics"),

        socialStyle = "Values deep connections, strategic with resources, selective sharing",
        communicationStrengths = listOf("Financial honesty", "Resource depth", "Money power", "Strategic values"),
        networkingApproach = "Financial power networks, resource circles, strategic connections",
        friendshipStyle = "Values loyalty, deep resource trust, strategic sharing"
    )

    private fun scorpio3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 3,

        strengths = listOf("Deep communication", "Investigative mind", "Penetrating words", "Psychological insight"),
        challenges = listOf("Harsh speech", "Mental obsession", "Suspicious thinking", "Cutting words"),
        motivations = listOf("Deep truth", "Mental power", "Investigative learning", "Psychological understanding"),
        talents = listOf("Investigation", "Psychology", "Research", "Depth communication", "Secret-keeping"),
        coreTraits = listOf("Deep thinker", "Investigative communicator", "Penetrating mind", "Powerful words"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through deep communication and investigative thinking",

        careerFields = listOf(
            "Investigation", "Journalism (investigative)", "Psychology", "Research writing",
            "Detective work", "Depth interviewing", "Forensic communication", "Crisis communication"
        ),
        businessIdeas = listOf(
            "Investigation services",
            "Psychology writing",
            "Research consulting",
            "Depth journalism",
            "Forensic communication",
            "Crisis PR firm",
            "Investigation blog",
            "Psychological content creation"
        ),
        workStyle = "Intensely communicative, deep research, investigative approach, focused thinking",
        idealWorkEnvironment = "Deep work, research-oriented, investigative freedom, psychological depth",
        leadershipStyle = "Leads through penetrating insight and powerful communication",

        loveStyle = "Communicates deeply, intense conversations, psychological connection needed",
        romanticNeeds = listOf("Deep talks", "Mental intimacy", "Psychological depth", "Truth"),
        idealPartnerTraits = listOf("Deep thinker", "Honest", "Psychologically aware", "Intense communicator"),
        relationshipChallenges = listOf("Harsh words", "Mental control", "Suspicious communication", "Intensity"),
        dealbreakers = listOf("Superficial talk", "Dishonesty", "Mental weakness", "Shallow thinking"),

        moneyApproach = "Earns through investigation, writing, research, deep communication",
        incomeStreams = listOf(
            "Investigation fees", "Writing income", "Research grants",
            "Psychology communication", "Consulting", "Depth journalism", "Speaking fees"
        ),
        spendingTendencies = "Spends on research tools, psychology books, investigation equipment, depth learning",
        wealthBuildingTips = listOf(
            "Monetize investigation skills",
            "Build depth content brand",
            "Psychology writing income",
            "Research consulting"
        ),

        learningStyle = "Deep, investigative, obsessive learning, masters subjects thoroughly",
        educationApproach = "Research-oriented, psychology, investigation, depth over breadth",
        skillDevelopment = listOf("Investigation", "Psychology", "Research", "Deep communication", "Analysis"),
        mentalStrengths = listOf("Penetrating insight", "Focus", "Depth perception", "Strategic thinking"),

        healthFocus = listOf("Lungs", "Nervous system", "Arms", "Hands", "Mental intensity"),
        wellnessActivities = listOf(
            "Intense mental activities", "Deep breathing", "Strategic games",
            "Psychological practices", "Focused movement"
        ),
        stressManagement = "Deep thinking, investigation, research, writing, psychological exploration",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Investigation hobbies", "Psychology study", "Research projects", "Deep reading",
            "Mystery solving", "Strategic games", "Depth writing", "Forensic study"
        ),
        creativeOutlets = listOf("Depth writing", "Psychological content", "Investigation art", "Dark poetry"),
        leisureActivities = listOf("Research", "Deep reading", "Investigation", "Psychology study", "Mystery"),

        lifeThemes = listOf("Deep communication", "Investigation", "Psychological insight", "Mental power"),
        soulPurpose = "To uncover truth through deep communication and investigation",
        karmaLessons = listOf("Gentle communication", "Mental release", "Trust in talk", "Light conversation"),
        spiritualGifts = listOf("Truth perception", "Psychological insight", "Investigative power"),

        homeStyle = "Research library, investigation space, psychological books, private study",
        familyRole = "The investigator, deep thinker, truth-teller, psychological insight holder",
        domesticNeeds = listOf("Study space", "Privacy for thinking", "Research tools", "Deep library"),

        socialStyle = "Selective communication, deep conversations only, penetrating presence",
        communicationStrengths = listOf("Depth", "Insight", "Investigation", "Psychological truth", "Power"),
        networkingApproach = "Strategic connections, deep relationships, investigative circles",
        friendshipStyle = "Few deep friends, intense conversations, loyal connections"
    )

    private fun scorpio4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 4,

        strengths = listOf("Deep roots", "Family loyalty", "Emotional intensity", "Protective home", "Transformational foundation"),
        challenges = listOf("Family secrets", "Home control issues", "Emotional intensity", "Power struggles at home", "Hidden roots"),
        motivations = listOf("Family power", "Deep roots", "Home control", "Emotional mastery", "Foundation transformation"),
        talents = listOf("Family protection", "Emotional depth", "Home transformation", "Ancestral power"),
        coreTraits = listOf("Intensely rooted", "Protective", "Emotionally deep", "Powerful foundation", "Private about home"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through deep roots and powerful family foundation",

        careerFields = listOf(
            "Real estate (transformation)", "Family therapy", "Genealogy", "Home investigation",
            "Property development", "Ancestral healing", "Family business", "Emotional counseling"
        ),
        businessIdeas = listOf(
            "Real estate transformation",
            "Family therapy practice",
            "Genealogy investigation",
            "Home staging (dramatic)",
            "Property investment",
            "Ancestral healing services",
            "Family business consulting",
            "Home-based psychology practice"
        ),
        workStyle = "May work from private home, family business involvement, intense foundation",
        idealWorkEnvironment = "Home office, private base, family involvement, powerful foundation",
        leadershipStyle = "Leads family with intensity and protection",

        loveStyle = "Wants deep family connection with partner, protective, intense about home",
        romanticNeeds = listOf("Deep roots together", "Family loyalty", "Home privacy", "Emotional depth"),
        idealPartnerTraits = listOf("Family-oriented", "Loyal", "Deep", "Protective", "Intense"),
        relationshipChallenges = listOf("Family control", "Home power struggles", "Emotional intensity", "Privacy needs"),
        dealbreakers = listOf("Family betrayal", "Home disloyalty", "Shallow emotions", "Public home life"),

        moneyApproach = "Invests in property, real estate transformation, family business, powerful foundation",
        incomeStreams = listOf(
            "Real estate", "Property income", "Family business",
            "Home-based work", "Genealogy services", "Family therapy", "Investment properties"
        ),
        spendingTendencies = "Spends on home power, family security, property improvements, privacy",
        wealthBuildingTips = listOf(
            "Real estate investment",
            "Property transformation",
            "Family business building",
            "Home-based income"
        ),

        learningStyle = "Learns from family patterns, emotional depth, ancestral wisdom, root investigation",
        educationApproach = "Family psychology, emotional mastery, genealogy, home studies",
        skillDevelopment = listOf("Emotional depth", "Family protection", "Home power", "Ancestral wisdom"),
        mentalStrengths = listOf("Emotional insight", "Family strategy", "Root understanding", "Home power"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health", "Digestive intensity"),
        wellnessActivities = listOf(
            "Home workouts", "Private exercise", "Emotional release work",
            "Family activities", "Protective practices", "Deep tissue work"
        ),
        stressManagement = "Home retreat, family time, emotional processing, private space, power restoration",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Genealogy research", "Home improvement", "Family history investigation",
            "Private hobbies", "Ancestral healing", "Home transformation projects"
        ),
        creativeOutlets = listOf("Home design", "Family storytelling", "Emotional art", "Ancestral crafts"),
        leisureActivities = listOf("Home privacy", "Family depth", "Emotional processing", "Root exploration"),

        lifeThemes = listOf("Deep roots", "Family power", "Emotional intensity", "Home transformation", "Ancestral mastery"),
        soulPurpose = "To transform family patterns and build powerful emotional foundation",
        karmaLessons = listOf("Releasing family control", "Emotional vulnerability", "Home openness", "Trust in family"),
        spiritualGifts = listOf("Ancestral power", "Emotional depth", "Family protection", "Root transformation"),

        homeStyle = "Private sanctuary, powerful aesthetics, hidden spaces, family secrets, intense privacy",
        familyRole = "The protector, power holder, emotional depth keeper, family transformer",
        domesticNeeds = listOf("Privacy", "Security", "Power", "Control", "Deep spaces"),

        socialStyle = "Private about home life, protective of family, selective with domestic matters",
        communicationStrengths = listOf("Emotional depth", "Family loyalty", "Protective communication", "Root honesty"),
        networkingApproach = "Through family, strategic home connections, protective circles",
        friendshipStyle = "Friends are family, protective bonds, deep home sharing (selective)"
    )

    private fun scorpio5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 5,

        strengths = listOf("Creative intensity", "Passionate romance", "Transformational art", "Powerful self-expression"),
        challenges = listOf("Romantic obsession", "Creative control", "Jealousy in love", "Intense drama", "All-or-nothing play"),
        motivations = listOf("Deep romance", "Powerful creativity", "Transformational expression", "Intense joy"),
        talents = listOf("Deep art", "Passionate performance", "Transformational creativity", "Intense romance"),
        coreTraits = listOf("Intensely creative", "Passionately romantic", "Powerfully expressive", "All-or-nothing in play"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through intense creativity and passionate romance",

        careerFields = listOf(
            "Intense arts", "Performance (dramatic)", "Entertainment (dark)", "Psychology of creativity",
            "Children's psychology", "Dramatic coaching", "Transformational art therapy", "Power sports"
        ),
        businessIdeas = listOf(
            "Art therapy practice",
            "Dramatic performance company",
            "Intense entertainment",
            "Psychology coaching",
            "Children's depth therapy",
            "Transformational art business",
            "Power sports coaching",
            "Creative transformation services"
        ),
        workStyle = "Intensely creative, all-or-nothing, passionate about work, powerful expression",
        idealWorkEnvironment = "Creative freedom with depth, transformational work, intense expression, power",
        leadershipStyle = "Leads creative teams with intensity and transformational vision",

        loveStyle = "All-or-nothing romance, intensely passionate, loyal, deeply committed",
        romanticNeeds = listOf("Depth", "Passion", "Loyalty", "Intensity", "Transformation"),
        idealPartnerTraits = listOf("Intense", "Loyal", "Passionate", "Deep", "Strong", "Committed"),
        relationshipChallenges = listOf("Jealousy", "Possessiveness", "Intensity", "Drama", "Control in love"),
        dealbreakers = listOf("Betrayal", "Superficial love", "Disloyalty", "Casual romance", "Shallow passion"),

        moneyApproach = "Earns through intense creativity, passionate work, transformational art, power expression",
        incomeStreams = listOf(
            "Creative work", "Performance fees", "Art sales", "Coaching income",
            "Entertainment", "Art therapy", "Power sports income"
        ),
        spendingTendencies = "Spends on intense experiences, passionate dates, creative power, transformational fun",
        wealthBuildingTips = listOf(
            "Monetize deep creativity",
            "Build intense art brand",
            "Transformational coaching",
            "Power expression income"
        ),

        learningStyle = "Learns through intensity, creative immersion, passionate study, all-or-nothing",
        educationApproach = "Creative depth, performance mastery, transformational art, psychological play",
        skillDevelopment = listOf("Intense creativity", "Passionate expression", "Transformational art", "Power performance"),
        mentalStrengths = listOf("Creative intensity", "Passionate focus", "Transformational vision", "Depth in play"),

        healthFocus = listOf("Heart", "Back", "Spine", "Romantic stress", "Creative energy"),
        wellnessActivities = listOf(
            "Intense sports", "Power yoga", "Transformational dance", "Passionate movement",
            "Deep workouts", "Martial arts", "Sexual health"
        ),
        stressManagement = "Intense creativity, passionate romance, transformational art, power play, deep expression",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Intense arts", "Passionate hobbies", "Transformational creativity", "Power sports",
            "Deep dating", "Dramatic performance", "Psychological games", "All-or-nothing play"
        ),
        creativeOutlets = listOf("Dark art", "Intense performance", "Transformational expression", "Passionate creativity"),
        leisureActivities = listOf("Intense dating", "Deep entertainment", "Transformational experiences", "Power play"),

        lifeThemes = listOf("Creative intensity", "Passionate romance", "Transformational expression", "Joyful power"),
        soulPurpose = "To express transformational creativity and inspire through passionate depth",
        karmaLessons = listOf("Letting go in love", "Creative release", "Playful lightness", "Trust in romance"),
        spiritualGifts = listOf("Creative transformation", "Passionate power", "Artistic depth"),

        homeStyle = "Dramatic decor, creative spaces, romantic intensity, powerful aesthetics",
        familyRole = "The passionate one, creative transformer, romantic intensity holder",
        domesticNeeds = listOf("Creative space", "Romantic privacy", "Dramatic environment", "Power expression areas"),

        socialStyle = "Intensely social in select settings, passionate presence, dramatic flair",
        communicationStrengths = listOf("Passionate expression", "Creative depth", "Romantic intensity", "Powerful play"),
        networkingApproach = "Through creative intensity, passionate circles, transformational art communities",
        friendshipStyle = "Intense creative friendships, passionate collaborations, all-or-nothing play connections"
    )

    private fun scorpio6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 6,

        strengths = listOf("Intense work ethic", "Transformational service", "Deep healing", "Powerful productivity"),
        challenges = listOf("Work obsession", "Control at work", "Health intensity", "All-or-nothing routine"),
        motivations = listOf("Work mastery", "Healing power", "Service transformation", "Productivity control"),
        talents = listOf("Deep healing", "Crisis work", "Transformational service", "Intense productivity"),
        coreTraits = listOf("Intensely dedicated", "Transformational worker", "Deep healer", "Powerful service"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through intense work and transformational service",

        careerFields = listOf(
            "Surgery", "Psychology", "Crisis work", "Transformational therapy", "Investigation",
            "Forensics", "Intensive care", "Deep healing", "Research medicine"
        ),
        businessIdeas = listOf(
            "Psychology practice",
            "Crisis management services",
            "Transformational therapy",
            "Intensive healing center",
            "Forensic services",
            "Deep wellness coaching",
            "Research consulting",
            "Power productivity coaching"
        ),
        workStyle = "All-or-nothing, intensely focused, transformational approach, powerful dedication",
        idealWorkEnvironment = "Deep work, crisis-oriented, transformational service, power and control",
        leadershipStyle = "Leads through intense dedication and transformational service",

        loveStyle = "Attracts through intense work ethic, values healthy boundaries, powerful service",
        romanticNeeds = listOf("Work respect", "Health consciousness", "Deep service", "Productivity partnership"),
        idealPartnerTraits = listOf("Hardworking", "Health-conscious", "Deep", "Dedicated", "Intense"),
        relationshipChallenges = listOf("Work obsession", "Health control", "Service intensity", "All-or-nothing routine"),
        dealbreakers = listOf("Laziness", "Health betrayal", "Shallow work", "No dedication"),

        moneyApproach = "Earns through intense service, healing work, crisis management, transformational dedication",
        incomeStreams = listOf(
            "Service fees", "Healing income", "Crisis work", "Psychology practice",
            "Research grants", "Intensive care", "Consulting", "Transformation coaching"
        ),
        spendingTendencies = "Spends on health transformation, work power, productivity tools, healing services",
        wealthBuildingTips = listOf(
            "Build healing practice",
            "Crisis service mastery",
            "Transformational business",
            "Deep service expertise"
        ),

        learningStyle = "Deep practical learning, masters work skills, obsessive study, transformational approach",
        educationApproach = "Vocational mastery, healing education, crisis training, deep service learning",
        skillDevelopment = listOf("Healing mastery", "Crisis skills", "Transformational service", "Deep productivity"),
        mentalStrengths = listOf("Intense focus", "Deep analysis", "Crisis clarity", "Transformational insight"),

        healthFocus = listOf("Digestive system", "Elimination", "Reproductive health", "Transformation health", "Detox"),
        wellnessActivities = listOf(
            "Intense daily exercise", "Transformational yoga", "Deep healing practices",
            "Detox routines", "Power fitness", "Martial arts", "Sexual health focus"
        ),
        stressManagement = "Intense exercise, work focus, transformational practices, healing activities, power restoration",
        bodyAreas = listOf("Intestines", "Digestive system", "Reproductive organs", "Elimination"),

        hobbySuggestions = listOf(
            "Health transformation", "Work mastery hobbies", "Healing practices",
            "Crisis volunteering", "Intense fitness", "Productivity optimization"
        ),
        creativeOutlets = listOf("Health content", "Work transformation", "Healing art", "Service innovation"),
        leisureActivities = listOf("Intense rest", "Health research", "Transformational practices", "Deep healing"),

        lifeThemes = listOf("Work intensity", "Healing transformation", "Service power", "Productivity mastery"),
        soulPurpose = "To serve through intense healing and transform through dedicated work",
        karmaLessons = listOf("Work-life balance", "Health release", "Service without control", "Routine flexibility"),
        spiritualGifts = listOf("Healing power", "Service transformation", "Work dedication", "Crisis mastery"),

        homeStyle = "Health-focused, organized intensely, home gym, healing space, powerful productivity",
        familyRole = "The healer, intense worker, service provider, health transformer",
        domesticNeeds = listOf("Healing space", "Workout area", "Health focus", "Productivity zone", "Privacy"),

        socialStyle = "Connects through work, healing communities, intense service circles",
        communicationStrengths = listOf("Health truth", "Work depth", "Service power", "Healing honesty"),
        networkingApproach = "Through work, healing circles, crisis networks, transformational service",
        friendshipStyle = "Work friends, healing connections, intense service bonds, dedicated relationships"
    )

    private fun scorpio7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 7,

        strengths = listOf("Deep partnerships", "Loyal relationships", "Transformational connections", "Powerful unions"),
        challenges = listOf("Control in relationships", "Jealousy", "Power struggles", "Intense relating", "Trust issues"),
        motivations = listOf("Deep connection", "Loyal partnership", "Transformational union", "Powerful relating"),
        talents = listOf("Deep bonding", "Loyal commitment", "Transformational relating", "Powerful partnerships"),
        coreTraits = listOf("Intensely partnered", "Deeply loyal", "Transformationally connected", "Powerfully united"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through intense partnerships and transformational relationships",

        careerFields = listOf(
            "Psychology partnerships", "Investigation consulting", "Crisis mediation",
            "Transformational coaching partnerships", "Deep therapy", "Power consulting", "Strategic partnerships"
        ),
        businessIdeas = listOf(
            "Psychology partnership practice",
            "Investigation firm with partner",
            "Crisis consulting duo",
            "Transformational coaching partnerships",
            "Deep therapy practice",
            "Power consulting firm",
            "Strategic partnership ventures"
        ),
        workStyle = "Works intensely with partners, deep collaboration, all-or-nothing partnerships",
        idealWorkEnvironment = "Deep partnerships, transformational work, powerful collaboration, control shared",
        leadershipStyle = "Leads partnerships with intensity and transformational power",

        loveStyle = "All-or-nothing commitment, intensely loyal, deeply passionate, transformational love",
        romanticNeeds = listOf("Depth", "Loyalty", "Intensity", "Trust", "Transformation", "Power balance"),
        idealPartnerTraits = listOf("Loyal", "Deep", "Intense", "Strong", "Trustworthy", "Transformative"),
        relationshipChallenges = listOf("Jealousy", "Control", "Power struggles", "Trust issues", "Intensity", "Possessiveness"),
        dealbreakers = listOf("Betrayal", "Disloyalty", "Superficiality", "Weakness", "Dishonesty", "Casual relating"),

        moneyApproach = "Earns through partnerships, transformational consulting, deep collaboration, power work",
        incomeStreams = listOf(
            "Partnership income", "Consulting fees", "Psychology practice",
            "Transformation coaching", "Investigation services", "Power consulting"
        ),
        spendingTendencies = "Spends on partnership power, relationship depth, transformational experiences together",
        wealthBuildingTips = listOf(
            "Build powerful partnerships",
            "Transformational consulting",
            "Deep collaboration ventures",
            "Strategic partnership income"
        ),

        learningStyle = "Learns through intense relationships, deep partnerships, transformational connections",
        educationApproach = "Partnership learning, relationship psychology, deep collaboration studies",
        skillDevelopment = listOf("Deep relating", "Partnership power", "Transformational connection", "Loyalty mastery"),
        mentalStrengths = listOf("Relationship depth", "Partnership strategy", "Connection insight", "Union power"),

        healthFocus = listOf("Kidneys", "Lower back", "Bladder", "Partnership stress", "Relationship intensity"),
        wellnessActivities = listOf(
            "Partner workouts", "Intense couples activities", "Transformational practices together",
            "Deep tissue work", "Power yoga with partner", "Martial arts partnership"
        ),
        stressManagement = "Deep partner time, transformational relating, intense connection, power balance restoration",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Deep partner activities", "Transformational relating", "Intense couple hobbies",
            "Psychology study together", "Power dynamics exploration", "Joint investigation"
        ),
        creativeOutlets = listOf("Partnership projects", "Relationship art", "Transformational collaboration", "Deep expression"),
        leisureActivities = listOf("Intense dates", "Deep partner time", "Transformational experiences", "Power activities"),

        lifeThemes = listOf("Deep partnership", "Loyal relating", "Transformational union", "Powerful connection"),
        soulPurpose = "To transform through deep partnerships and master loyal relating",
        karmaLessons = listOf("Releasing control", "Partnership trust", "Balanced power", "Letting go in love"),
        spiritualGifts = listOf("Deep bonding", "Loyal transformation", "Partnership power", "Union mastery"),

        homeStyle = "Shared sanctuary, powerful aesthetics, private couple space, intense intimacy",
        familyRole = "The intense partner, loyal spouse, transformational connector, power balancer",
        domesticNeeds = listOf("Privacy for couple", "Power balance", "Deep intimacy space", "Transformational environment"),

        socialStyle = "Partnership-focused, intense relating, selective connections, powerful presence",
        communicationStrengths = listOf("Deep relating", "Honest partnership talk", "Transformational communication", "Power truth"),
        networkingApproach = "Through partnerships, deep connections, transformational circles, power relationships",
        friendshipStyle = "Partnership friendships, deep couples connections, loyal intense bonds"
    )

    private fun scorpio8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 8,

        strengths = listOf("Natural transformation", "Financial power", "Sexual mastery", "Crisis excellence", "Regeneration"),
        challenges = listOf("Obsession", "Control extremes", "Power addiction", "Destructive tendencies", "Intensity overload"),
        motivations = listOf("Absolute power", "Total transformation", "Deep intimacy", "Crisis mastery", "Rebirth"),
        talents = listOf("Phoenix rising", "Financial mastery", "Sexual power", "Crisis leadership", "Deep healing"),
        coreTraits = listOf("Intensely transformative", "Powerfully regenerative", "Deeply intimate", "Crisis master"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through total transformation and absolute power (natural placement)",

        careerFields = listOf(
            "Surgery", "Psychology", "Occult", "Finance", "Investigation",
            "Forensics", "Crisis management", "Death services", "Transformation coaching", "Tantric work"
        ),
        businessIdeas = listOf(
            "Investment empire",
            "Psychology practice (depth)",
            "Crisis consulting firm",
            "Transformation coaching",
            "Occult services",
            "Forensic investigation",
            "Death doula services",
            "Power dynamics consulting"
        ),
        workStyle = "All-or-nothing intensity, transformational focus, power-driven, crisis excellence",
        idealWorkEnvironment = "Total control, deep transformation work, crisis focus, power mastery, intimacy",
        leadershipStyle = "Leads through crisis with total power and transformational mastery",

        loveStyle = "Sexually intense, deeply intimate, all-or-nothing passion, soul merging, transformational",
        romanticNeeds = listOf("Deep intimacy", "Sexual mastery", "Total loyalty", "Transformation", "Soul connection", "Power balance"),
        idealPartnerTraits = listOf("Intense", "Loyal", "Sexually powerful", "Deep", "Transformative", "Strong"),
        relationshipChallenges = listOf("Control obsession", "Jealousy extremes", "Power battles", "Intensity overload", "Possessiveness"),
        dealbreakers = listOf("Betrayal", "Shallow intimacy", "Sexual incompatibility", "Weakness", "Surface living"),

        moneyApproach = "Masters investing, controls others' resources, crisis opportunities, absolute financial power",
        incomeStreams = listOf(
            "Investments", "Other people's money", "Crisis work", "Psychology income",
            "Inheritance", "Transformational work", "Power consulting", "Occult services"
        ),
        spendingTendencies = "Invests for power, transformation spending, quality for control, strategic mastery",
        wealthBuildingTips = listOf(
            "Master OPM (other people's money)",
            "Crisis opportunities",
            "Investment mastery",
            "Transformational business empire"
        ),

        learningStyle = "Obsessive depth learning, transformation through crisis, masters dark subjects, total immersion",
        educationApproach = "Psychology mastery, occult studies, finance, death/rebirth, power dynamics, sexuality",
        skillDevelopment = listOf("Financial mastery", "Crisis excellence", "Sexual power", "Transformation", "Occult knowledge"),
        mentalStrengths = listOf("Penetrating depth", "Crisis clarity", "Transformational vision", "Power strategy", "Absolute focus"),

        healthFocus = listOf("Reproductive organs", "Elimination", "Genitals", "Sexual health", "Transformation health", "Detox"),
        wellnessActivities = listOf(
            "Intense transformational yoga", "Sexual health practices", "Detox rituals",
            "Power workouts", "Martial arts mastery", "Deep tissue work", "Tantric practices"
        ),
        stressManagement = "Intense transformation, sexual release, crisis action, power restoration, deep healing",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Genitals"),

        hobbySuggestions = listOf(
            "Occult study", "Investment mastery", "Psychology depth", "Sexual exploration",
            "Crisis preparation", "Transformation practices", "Power development", "Death meditation"
        ),
        creativeOutlets = listOf("Dark art", "Transformational expression", "Sexual art", "Crisis storytelling", "Power themes"),
        leisureActivities = listOf("Deep transformation", "Occult exploration", "Financial research", "Sexual discovery", "Crisis study"),

        lifeThemes = listOf("Total transformation", "Absolute power", "Deep intimacy", "Crisis mastery", "Regeneration", "Rebirth"),
        soulPurpose = "To master transformation and wield absolute power for regeneration",
        karmaLessons = listOf("Releasing control", "Surrendering power", "Trust in transformation", "Letting die", "Vulnerability"),
        spiritualGifts = listOf("Phoenix mastery", "Crisis wisdom", "Transformation power", "Regeneration ability", "Death wisdom"),

        homeStyle = "Private fortress, powerful aesthetics, hidden spaces, transformational environment, intense privacy",
        familyRole = "The transformer, power holder, crisis master, regenerator, depth keeper",
        domesticNeeds = listOf("Total privacy", "Power control", "Transformation space", "Intimate sanctuary", "Hidden depths"),

        socialStyle = "Intensely selective, powerful presence, deep bonds only, transformational connections",
        communicationStrengths = listOf("Absolute honesty", "Deep truth", "Crisis clarity", "Transformational talk", "Power speech"),
        networkingApproach = "Strategic power connections, transformation circles, crisis networks, occult communities",
        friendshipStyle = "Few soul bonds, life-death loyalty, transformational friendships, absolute trust"
    )

    private fun scorpio9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 9,

        strengths = listOf("Deep philosophy", "Transformational beliefs", "Intense truth-seeking", "Powerful wisdom"),
        challenges = listOf("Dogmatic intensity", "Obsessive beliefs", "Dark philosophy", "Extreme views"),
        motivations = listOf("Deep truth", "Transformational wisdom", "Powerful beliefs", "Intense exploration"),
        talents = listOf("Deep teaching", "Transformational philosophy", "Intense research", "Powerful wisdom"),
        coreTraits = listOf("Intensely philosophical", "Deeply wise", "Transformationally educated", "Powerfully believing"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through deep philosophy and transformational wisdom",

        careerFields = listOf(
            "Psychology education", "Occult teaching", "Transformational philosophy", "Deep research",
            "Investigation abroad", "Crisis education", "Death studies", "Power dynamics teaching"
        ),
        businessIdeas = listOf(
            "Transformational teaching",
            "Occult education platform",
            "Psychology courses",
            "Deep research consulting",
            "Crisis wisdom teaching",
            "Death studies programs",
            "Power philosophy courses",
            "Transformation retreats"
        ),
        workStyle = "Intensely educational, deep research, transformational teaching, powerful beliefs",
        idealWorkEnvironment = "Deep study freedom, transformational education, intense research, powerful teaching",
        leadershipStyle = "Teaches with intensity and transforms through powerful wisdom",

        loveStyle = "Seeks deep philosophical partner, intense beliefs shared, transformational growth together",
        romanticNeeds = listOf("Deep beliefs", "Transformational growth", "Intense exploration", "Powerful wisdom sharing"),
        idealPartnerTraits = listOf("Deep thinker", "Transformative", "Intense", "Wise", "Open to darkness"),
        relationshipChallenges = listOf("Belief intensity", "Dogmatic views", "Dark philosophy", "Extreme positions"),
        dealbreakers = listOf("Shallow beliefs", "Surface philosophy", "No depth", "Weak convictions"),

        moneyApproach = "Earns through deep teaching, transformational education, intense research, powerful wisdom",
        incomeStreams = listOf(
            "Teaching income", "Research grants", "Publishing (depth)",
            "Transformation courses", "Occult services", "Crisis education", "Consulting"
        ),
        spendingTendencies = "Spends on deep education, transformational travel, intense research, powerful books",
        wealthBuildingTips = listOf(
            "Build transformational teaching",
            "Deep education business",
            "Intense research consulting",
            "Publish powerful wisdom"
        ),

        learningStyle = "Obsessive deep learning, transformational education, intense research, all-or-nothing study",
        educationApproach = "Higher education intensity, psychology, occult, death studies, transformation, power",
        skillDevelopment = listOf("Deep teaching", "Transformational wisdom", "Intense research", "Powerful philosophy"),
        mentalStrengths = listOf("Deep insight", "Transformational vision", "Intense focus", "Powerful understanding"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Elimination", "Travel health", "Transformation health"),
        wellnessActivities = listOf(
            "Intense outdoor activities", "Transformational yoga", "Deep hiking",
            "Power sports", "Investigation travel", "Detox retreats"
        ),
        stressManagement = "Deep study, transformational travel, intense research, powerful teaching, dark exploration",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Deep philosophy study", "Transformational travel", "Occult research",
            "Psychology education", "Crisis study", "Death meditation", "Power wisdom"
        ),
        creativeOutlets = listOf("Deep writing", "Transformational teaching", "Dark philosophy", "Powerful content"),
        leisureActivities = listOf("Intense study", "Deep travel", "Transformation exploration", "Research"),

        lifeThemes = listOf("Deep philosophy", "Transformational wisdom", "Intense truth", "Powerful beliefs"),
        soulPurpose = "To teach transformational wisdom and seek deep truth",
        karmaLessons = listOf("Belief flexibility", "Light philosophy", "Open-mindedness", "Releasing dogma"),
        spiritualGifts = listOf("Deep wisdom", "Transformational teaching", "Intense truth perception", "Powerful philosophy"),

        homeStyle = "Deep library, occult books, transformational decor, powerful aesthetics, research space",
        familyRole = "The deep teacher, transformational guide, intense philosopher, power wisdom holder",
        domesticNeeds = listOf("Research library", "Deep study space", "Transformation area", "Powerful environment"),

        socialStyle = "Deep philosophical circles, transformational communities, intense teaching presence",
        communicationStrengths = listOf("Deep teaching", "Transformational wisdom", "Intense truth", "Powerful philosophy"),
        networkingApproach = "Through deep education, transformation circles, occult communities, power teaching",
        friendshipStyle = "Deep philosophical friends, transformational connections, intense wisdom bonds"
    )

    private fun scorpio10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 10,

        strengths = listOf("Powerful career", "Transformational leadership", "Crisis mastery", "Professional intensity", "Strategic reputation"),
        challenges = listOf("Career control obsession", "Professional power struggles", "Intense reputation", "Work extremes"),
        motivations = listOf("Career power", "Professional transformation", "Public mastery", "Reputation control"),
        talents = listOf("Crisis leadership", "Professional power", "Transformational career", "Strategic mastery"),
        coreTraits = listOf("Powerfully professional", "Intensely ambitious", "Transformationally successful", "Reputation master"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through powerful career and transformational leadership",

        careerFields = listOf(
            "Executive (crisis)", "Surgery", "Psychology leader", "Investigation chief",
            "CEO (transformation)", "Finance executive", "Crisis management director", "Power consulting"
        ),
        businessIdeas = listOf(
            "Transformation company",
            "Crisis management firm",
            "Psychology practice empire",
            "Investigation agency",
            "Power consulting firm",
            "Investment company",
            "Executive coaching (intensity)",
            "Strategic advisory"
        ),
        workStyle = "All-or-nothing career, intense ambition, transformational leadership, power-driven success",
        idealWorkEnvironment = "Executive power, crisis leadership, transformational impact, public mastery, control",
        leadershipStyle = "Leads with intensity and transforms organizations through power",

        loveStyle = "Career intense but seeks loyal partner, powerful professional image, transformational relationship",
        romanticNeeds = listOf("Career support", "Power respect", "Professional loyalty", "Transformational partnership"),
        idealPartnerTraits = listOf("Supportive of career intensity", "Loyal", "Strong", "Understanding of power"),
        relationshipChallenges = listOf("Career obsession", "Work control", "Professional intensity", "Power priority"),
        dealbreakers = listOf("Career sabotage", "Professional betrayal", "Weakness", "Disloyalty to success"),

        moneyApproach = "Earns through powerful positions, crisis leadership, transformational work, executive mastery",
        incomeStreams = listOf(
            "Executive salary", "Power consulting", "Crisis management fees",
            "Transformation coaching", "Investment income", "Board positions", "Strategic advisory"
        ),
        spendingTendencies = "Invests in career power, professional image, transformational development, control symbols",
        wealthBuildingTips = listOf(
            "Build power empire",
            "Crisis leadership mastery",
            "Transformation business",
            "Executive position leverage"
        ),

        learningStyle = "Career-focused intensity, professional mastery, executive education, power development",
        educationApproach = "MBA intensity, executive training, crisis education, power dynamics, transformation",
        skillDevelopment = listOf("Executive mastery", "Crisis leadership", "Power dynamics", "Transformation", "Strategic control"),
        mentalStrengths = listOf("Strategic vision", "Crisis clarity", "Power intelligence", "Transformational planning"),

        healthFocus = listOf("Knees", "Bones", "Skin", "Career stress", "Executive burnout", "Power exhaustion"),
        wellnessActivities = listOf(
            "Executive intense fitness", "Power yoga", "Strategic sports",
            "Transformational practices", "Crisis stress release", "Detox"
        ),
        stressManagement = "Power restoration, career control, transformational practices, executive intensity management",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth"),

        hobbySuggestions = listOf(
            "Executive networking", "Power development", "Crisis preparation",
            "Professional mastery", "Strategic games", "Transformation study"
        ),
        creativeOutlets = listOf("Industry transformation", "Professional writing", "Power speaking", "Strategic innovation"),
        leisureActivities = listOf("Executive events", "Power networking", "Professional intensity", "Crisis study"),

        lifeThemes = listOf("Career power", "Professional transformation", "Executive mastery", "Public intensity", "Strategic reputation"),
        soulPurpose = "To lead with power and transform through professional mastery",
        karmaLessons = listOf("Work-life balance", "Career release", "Power sharing", "Professional vulnerability"),
        spiritualGifts = listOf("Crisis leadership", "Professional transformation", "Executive power", "Strategic mastery"),

        homeStyle = "Status power, professional sanctuary, executive aesthetics, transformational space, private intensity",
        familyRole = "The powerful provider, career master, transformational leader, intensity holder",
        domesticNeeds = listOf("Executive home office", "Power environment", "Professional space", "Control center"),

        socialStyle = "Professional power networks, executive circles, transformational leadership presence",
        communicationStrengths = listOf("Executive power", "Professional intensity", "Strategic truth", "Transformation leadership"),
        networkingApproach = "Through power positions, crisis networks, executive circles, transformation leadership",
        friendshipStyle = "Professional power relationships, executive connections, strategic alliances"
    )

    private fun scorpio11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 11,

        strengths = listOf("Deep friendships", "Loyal community", "Transformational goals", "Powerful networks"),
        challenges = listOf("Control in groups", "Friendship intensity", "Social power struggles", "All-or-nothing community"),
        motivations = listOf("Deep connections", "Loyal circles", "Transformational causes", "Power networks"),
        talents = listOf("Deep networking", "Loyal community building", "Transformational organizing", "Power connections"),
        coreTraits = listOf("Intensely social", "Deeply loyal friend", "Transformationally networked", "Powerfully connected"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through deep friendships and transformational community",

        careerFields = listOf(
            "Community transformation", "Social psychology", "Group crisis work", "Network power",
            "Activist (intense)", "Social investigation", "Community healing", "Power organizing"
        ),
        businessIdeas = listOf(
            "Transformational community platform",
            "Deep networking service",
            "Social psychology practice",
            "Crisis community support",
            "Power network consulting",
            "Group transformation coaching",
            "Activist organization",
            "Community healing center"
        ),
        workStyle = "Intense community focus, deep networking, transformational group work, power circles",
        idealWorkEnvironment = "Deep community, transformational causes, power networks, loyal teams, intensity",
        leadershipStyle = "Leads communities with intensity and transforms through power networks",

        loveStyle = "Friends first but intense, seeks loyal partner, deep social values, transformational community together",
        romanticNeeds = listOf("Deep friendship", "Loyal social circle", "Transformational goals together", "Power network support"),
        idealPartnerTraits = listOf("Socially deep", "Loyal friend", "Intense", "Transformative", "Powerful"),
        relationshipChallenges = listOf("Friendship control", "Social intensity", "Group power struggles", "Community obsession"),
        dealbreakers = listOf("Friend betrayal", "Social disloyalty", "Shallow community", "Weak networks"),

        moneyApproach = "Earns through power networks, transformational community work, deep social ventures",
        incomeStreams = listOf(
            "Network income", "Community transformation", "Social ventures",
            "Group coaching", "Activist income", "Power consulting", "Community healing"
        ),
        spendingTendencies = "Spends on loyal friends, transformational causes, power networks, deep community",
        wealthBuildingTips = listOf(
            "Build power network",
            "Community transformation business",
            "Deep social ventures",
            "Loyal circle leverage"
        ),

        learningStyle = "Deep social learning, community transformation, power networking education, loyal circles",
        educationApproach = "Social psychology, community transformation, network power, group dynamics, activism",
        skillDevelopment = listOf("Deep networking", "Community transformation", "Power circles", "Loyal leadership"),
        mentalStrengths = listOf("Social strategy", "Deep connection insight", "Transformational vision", "Network power"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Social stress", "Community intensity"),
        wellnessActivities = listOf(
            "Group intense fitness", "Community transformation", "Power team sports",
            "Social deep activities", "Loyal friend workouts", "Detox circles"
        ),
        stressManagement = "Deep friend time, transformational community, power network restoration, loyal circles",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Deep friend activities", "Community transformation", "Social causes (intense)",
            "Power networking", "Group investigation", "Loyal circle building", "Activist work"
        ),
        creativeOutlets = listOf("Social transformation", "Community art", "Power network projects", "Group depth expression"),
        leisureActivities = listOf("Deep friend gatherings", "Community transformation events", "Power social activities"),

        lifeThemes = listOf("Deep friendship", "Loyal community", "Transformational goals", "Power networks", "Social intensity"),
        soulPurpose = "To transform communities through deep loyalty and powerful networks",
        karmaLessons = listOf("Releasing social control", "Group trust", "Community flexibility", "Friendship freedom"),
        spiritualGifts = listOf("Deep loyalty", "Community transformation", "Power networking", "Social healing"),

        homeStyle = "Deep friend spaces, loyal gatherings, transformational community hub, power network center",
        familyRole = "The loyal friend bringer, community transformer, power networker, social depth keeper",
        domesticNeeds = listOf("Deep gathering space", "Loyal friend area", "Transformation zone", "Power network hub"),

        socialStyle = "Intensely loyal, deep friendships only, transformational presence, powerful networks",
        communicationStrengths = listOf("Deep social truth", "Loyal communication", "Transformational group talk", "Power networking"),
        networkingApproach = "Through deep connections, loyal circles, transformational causes, power communities",
        friendshipStyle = "Few intensely loyal friends, life-death bonds, transformational circles, power alliances"
    )

    private fun scorpio12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Scorpio",
        houseNumber = 12,

        strengths = listOf("Hidden power", "Spiritual transformation", "Psychic depth", "Unconscious mastery", "Secret strength"),
        challenges = listOf("Hidden obsession", "Unconscious control", "Secret enemies", "Self-undoing through intensity"),
        motivations = listOf("Hidden mastery", "Spiritual power", "Unconscious transformation", "Secret control"),
        talents = listOf("Psychic power", "Hidden healing", "Spiritual transformation", "Unconscious depth"),
        coreTraits = listOf("Secretly powerful", "Spiritually transformative", "Psychically intense", "Unconsciously deep"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden power and spiritual transformation",

        careerFields = listOf(
            "Psychology (depth)", "Spiritual healing", "Occult work", "Behind-scenes investigation",
            "Hospital work (intense)", "Prison psychology", "Research (hidden)", "Spiritual transformation"
        ),
        businessIdeas = listOf(
            "Spiritual transformation practice",
            "Hidden healing services",
            "Occult consulting",
            "Behind-scenes investigation",
            "Psychology practice (deep)",
            "Dream work (intense)",
            "Spiritual power coaching",
            "Unconscious pattern work"
        ),
        workStyle = "Behind-scenes power, hidden transformation, spiritual intensity, private mastery",
        idealWorkEnvironment = "Hidden power, spiritual depth, private transformation, unconscious work, solitude",
        leadershipStyle = "Leads from shadows with hidden power and spiritual transformation",

        loveStyle = "Hidden passion, spiritual depth needed, secret desires, transformational intimacy, private intensity",
        romanticNeeds = listOf("Privacy", "Spiritual depth", "Hidden understanding", "Transformational love", "Secret power"),
        idealPartnerTraits = listOf("Spiritually deep", "Psychically aware", "Understanding of shadows", "Transformative", "Private"),
        relationshipChallenges = listOf("Hidden control", "Unconscious patterns", "Secret obsession", "Self-undoing through love"),
        dealbreakers = listOf("No spiritual depth", "Invasion of hidden self", "Shallow spirituality", "Public exposure"),

        moneyApproach = "Earns through hidden work, spiritual transformation, behind-scenes power, psychic services",
        incomeStreams = listOf(
            "Spiritual work", "Hidden services", "Psychology income", "Occult work",
            "Behind-scenes consulting", "Psychic services", "Transformation coaching", "Research grants"
        ),
        spendingTendencies = "Spends on spiritual power, hidden growth, transformation, psychic development, private healing",
        wealthBuildingTips = listOf(
            "Hidden power services",
            "Spiritual transformation business",
            "Behind-scenes consulting",
            "Psychic work income"
        ),

        learningStyle = "Unconscious learning, spiritual transformation, psychic education, hidden mastery",
        educationApproach = "Spiritual depth, psychology, occult studies, unconscious work, transformation",
        skillDevelopment = listOf("Psychic power", "Spiritual transformation", "Hidden healing", "Unconscious mastery"),
        mentalStrengths = listOf("Psychic insight", "Spiritual depth", "Unconscious wisdom", "Hidden power", "Transformational clarity"),

        healthFocus = listOf("Feet", "Immune system", "Hidden illness", "Spiritual health", "Unconscious patterns", "Psychic wellness"),
        wellnessActivities = listOf(
            "Private intense yoga", "Spiritual transformation", "Psychic practices",
            "Hidden healing", "Detox rituals", "Dream work", "Meditation (deep)"
        ),
        stressManagement = "Solitude power restoration, spiritual transformation, psychic practices, hidden healing, deep meditation",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Spiritual transformation study", "Occult research", "Psychic development",
            "Dream work (intense)", "Hidden power practices", "Meditation mastery", "Shadow work"
        ),
        creativeOutlets = listOf("Spiritual art", "Hidden expression", "Psychic creativity", "Transformation art", "Shadow work"),
        leisureActivities = listOf("Spiritual retreats", "Hidden exploration", "Psychic study", "Transformation practices", "Solitude power"),

        lifeThemes = listOf("Hidden power", "Spiritual transformation", "Psychic mastery", "Unconscious depth", "Secret strength"),
        soulPurpose = "To master hidden power and transform through spiritual depth",
        karmaLessons = listOf("Conscious awareness", "Releasing hidden control", "Trust in light", "Surrender", "Forgiveness"),
        spiritualGifts = listOf("Psychic power", "Spiritual transformation", "Hidden healing", "Phoenix from ashes", "Shadow mastery"),

        homeStyle = "Private sanctuary, powerful aesthetics, hidden spaces, spiritual transformation area, psychic privacy",
        familyRole = "The hidden power, spiritual transformer, psychic guide, shadow keeper, secret strength",
        domesticNeeds = listOf("Total privacy", "Spiritual space", "Hidden sanctuary", "Transformation area", "Psychic zone", "Solitude power"),

        socialStyle = "Few deep spiritual connections, hidden bonds, transformational circles, psychic privacy",
        communicationStrengths = listOf("Psychic truth", "Spiritual depth", "Hidden wisdom", "Transformational talk", "Shadow honesty"),
        networkingApproach = "Through spiritual transformation, hidden circles, psychic communities, shadow work groups",
        friendshipStyle = "Few soul-deep bonds, spiritual transformation friends, psychic connections, hidden loyalty"
    )
}
