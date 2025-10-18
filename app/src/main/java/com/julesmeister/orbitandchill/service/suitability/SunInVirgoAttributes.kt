package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Virgo Placement Attributes
 * Analytical, perfectionist, service-oriented identity
 */
object SunInVirgoAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> virgo1stHouse()
            2 -> virgo2ndHouse()
            3 -> virgo3rdHouse()
            4 -> virgo4thHouse()
            5 -> virgo5thHouse()
            6 -> virgo6thHouse()
            7 -> virgo7thHouse()
            8 -> virgo8thHouse()
            9 -> virgo9thHouse()
            10 -> virgo10thHouse()
            11 -> virgo11thHouse()
            12 -> virgo12thHouse()
            else -> null
        }
    }

    private fun virgo1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 1,

        strengths = listOf("Analytical mind", "Attention to detail", "Service orientation", "Practical skills", "Health consciousness"),
        challenges = listOf("Perfectionism", "Self-criticism", "Worry", "Overthinking", "Modesty to a fault"),
        motivations = listOf("Improvement", "Usefulness", "Perfection", "Health", "Service"),
        talents = listOf("Analysis", "Organization", "Problem-solving", "Craftsmanship", "Efficiency"),
        coreTraits = listOf("Analytical", "Modest", "Helpful", "Precise", "Health-conscious"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Modest, analytical, and service-oriented presentation",

        careerFields = listOf(
            "Healthcare", "Accounting", "Editing", "Quality control", "Research",
            "Nutrition", "Data analysis", "Administration", "Technical writing"
        ),
        businessIdeas = listOf(
            "Health coaching practice",
            "Professional organizing service",
            "Quality control consulting",
            "Nutrition counseling business",
            "Editing and proofreading service",
            "Data analysis consulting",
            "Efficiency optimization firm",
            "Holistic wellness center"
        ),
        workStyle = "Detail-oriented, methodical, focused on quality and continuous improvement",
        idealWorkEnvironment = "Organized, clean, efficient, with clear systems and health-conscious culture",
        leadershipStyle = "Leads by example through competence, helps others improve, practical guidance",

        loveStyle = "Reserved, shows love through service and practical help",
        romanticNeeds = listOf("Reliability", "Cleanliness", "Health compatibility", "Intellectual connection", "Usefulness"),
        idealPartnerTraits = listOf("Clean", "Healthy", "Intelligent", "Reliable", "Organized", "Appreciative"),
        relationshipChallenges = listOf("Criticism", "Perfectionism", "Difficulty relaxing", "Overthinking", "Modesty"),
        dealbreakers = listOf("Sloppiness", "Unhealthy habits", "Unreliability", "Wastefulness", "Messiness"),

        moneyApproach = "Conservative, detailed budgeting, earns through skill and service",
        incomeStreams = listOf(
            "Professional services", "Healthcare work", "Consulting fees", "Skilled labor",
            "Quality control", "Administrative work", "Teaching practical skills"
        ),
        spendingTendencies = "Frugal, practical purchases, invests in health and quality tools",
        wealthBuildingTips = listOf(
            "Build expertise in specialized skill",
            "Create systematic income streams",
            "Invest in health and efficiency",
            "Leverage analytical abilities for financial planning"
        ),

        learningStyle = "Detailed, methodical, hands-on, learns through practice and analysis",
        educationApproach = "Prefers practical, skill-based learning with clear applications",
        skillDevelopment = listOf("Technical skills", "Analytical methods", "Health knowledge", "Organizational systems"),
        mentalStrengths = listOf("Critical thinking", "Attention to detail", "Problem analysis", "Practical intelligence"),

        healthFocus = listOf("Digestive system", "Intestines", "Nervous system", "Diet"),
        wellnessActivities = listOf(
            "Yoga", "Walking", "Cycling", "Pilates", "Clean eating",
            "Structured exercise", "Preventive care", "Holistic health"
        ),
        stressManagement = "Organization, healthy routines, solving problems, helping others",
        bodyAreas = listOf("Intestines", "Digestive system", "Abdomen", "Spleen"),

        hobbySuggestions = listOf(
            "Gardening", "Crafts", "Reading non-fiction", "Organizing",
            "Puzzles", "Health optimization", "Skill development", "Volunteering"
        ),
        creativeOutlets = listOf("Detailed crafts", "Technical art", "Writing", "Practical creativity"),
        leisureActivities = listOf("Nature walks", "Health activities", "Learning", "Organizing projects"),

        lifeThemes = listOf("Service", "Perfection", "Health", "Analysis", "Improvement"),
        soulPurpose = "To serve, heal, and improve through practical skill and analysis",
        karmaLessons = listOf("Self-acceptance", "Letting go of perfection", "Receiving help", "Relaxation"),
        spiritualGifts = listOf("Healing ability", "Discernment", "Service dedication"),

        homeStyle = "Clean, organized, functional, health-conscious, minimalist",
        familyRole = "The helper, health advisor, problem solver, organizer",
        domesticNeeds = listOf("Cleanliness", "Organization", "Functionality", "Health-supporting environment"),

        socialStyle = "Reserved, helpful, observant, selective with friendships",
        communicationStrengths = listOf("Clarity", "Precision", "Helpful advice", "Analytical insight"),
        networkingApproach = "Professional, service-oriented connections, practical networking",
        friendshipStyle = "Loyal and helpful to few close friends, values quality over quantity"
    )

    private fun virgo2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 2,

        strengths = listOf("Financial analysis", "Budgeting skills", "Practical earning", "Value consciousness"),
        challenges = listOf("Money worry", "Undervaluing self", "Scarcity thinking", "Perfectionism about finances"),
        motivations = listOf("Financial security", "Practical value", "Efficient resources", "Earning through skill"),
        talents = listOf("Budget management", "Financial analysis", "Value assessment", "Resource efficiency"),
        coreTraits = listOf("Financially careful", "Analytically resourceful", "Practically valued", "Skill-focused earner"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical skills and careful resource management",

        careerFields = listOf(
            "Accounting", "Financial analysis", "Auditing", "Bookkeeping",
            "Tax preparation", "Budget consulting", "Financial planning", "Value assessment"
        ),
        businessIdeas = listOf(
            "Bookkeeping service",
            "Tax preparation business",
            "Budget consulting",
            "Financial organization service",
            "Frugal living coaching",
            "Value optimization consulting",
            "Audit services",
            "Resource efficiency consulting"
        ),
        workStyle = "Earns through practical skills, detailed work, analytical services",
        idealWorkEnvironment = "Detail-oriented financial work, organized systems, practical application",
        leadershipStyle = "Leads through financial prudence and practical value creation",

        loveStyle = "Shows love through practical gifts and financial support",
        romanticNeeds = listOf("Financial responsibility", "Practical values", "No wastefulness", "Shared budgeting"),
        idealPartnerTraits = listOf("Financially responsible", "Practical", "Not wasteful", "Values quality", "Skilled"),
        relationshipChallenges = listOf("Money worry", "Criticism about spending", "Undervaluing gifts"),
        dealbreakers = listOf("Financial irresponsibility", "Wastefulness", "Laziness", "Impracticality"),

        moneyApproach = "Careful budgeting, earns through skill and service, saves diligently",
        incomeStreams = listOf(
            "Professional services", "Skilled labor", "Consulting", "Analytical work",
            "Teaching practical skills", "Financial services", "Quality work"
        ),
        spendingTendencies = "Very practical, researches purchases, prefers quality over quantity",
        wealthBuildingTips = listOf(
            "Master budgeting and analysis",
            "Build marketable practical skills",
            "Create systematic savings plans",
            "Invest in skill development and tools"
        ),

        learningStyle = "Learns about money management, practical value, financial analysis",
        educationApproach = "Financial courses, accounting, budgeting skills, practical finance",
        skillDevelopment = listOf("Financial analysis", "Budgeting", "Value assessment", "Resource management"),
        mentalStrengths = listOf("Financial analysis", "Budget optimization", "Value calculation"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Stress from money worry"),
        wellnessActivities = listOf(
            "Affordable exercise", "Walking", "Home workouts", "Practical wellness",
            "Budgeted health activities", "DIY fitness"
        ),
        stressManagement = "Financial organization, budgeting clarity, practical planning, saving",
        bodyAreas = listOf("Throat", "Neck", "Jaw", "Thyroid"),

        hobbySuggestions = listOf(
            "Budgeting", "Financial planning", "Value hunting", "Practical crafts",
            "DIY projects", "Skill development", "Frugal hobbies"
        ),
        creativeOutlets = listOf("Practical crafts", "Value creation", "Skill-based art", "Efficient projects"),
        leisureActivities = listOf("Budget shopping", "Practical learning", "Skill practice", "Organized activities"),

        lifeThemes = listOf("Financial efficiency", "Practical value", "Skill earning", "Resource wisdom"),
        soulPurpose = "To create practical value and financial order through skill and analysis",
        karmaLessons = listOf("Self-worth beyond productivity", "Generous spending", "Receiving", "Abundance mindset"),
        spiritualGifts = listOf("Financial wisdom", "Value discernment", "Resource stewardship"),

        homeStyle = "Practical, organized, budget-conscious, quality basics, functional",
        familyRole = "The budget keeper, financial organizer, practical provider, value teacher",
        domesticNeeds = listOf("Financial organization", "Practical possessions", "Quality tools", "Efficiency"),

        socialStyle = "Practical with resources, helpful with money advice, modest spending",
        communicationStrengths = listOf("Financial clarity", "Budget advice", "Value articulation"),
        networkingApproach = "Practical professional connections, skill-based networking, value exchange",
        friendshipStyle = "Practical gift-giving, helpful with finances, values skill-sharing"
    )

    private fun virgo3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 3,

        strengths = listOf("Clear communication", "Analytical writing", "Attention to detail in speech", "Practical teaching"),
        challenges = listOf("Overcritical communication", "Perfectionist about words", "Overthinking speech", "Worry about being misunderstood"),
        motivations = listOf("Clear communication", "Useful information", "Precise expression", "Practical learning"),
        talents = listOf("Editing", "Technical writing", "Teaching practical skills", "Analytical communication"),
        coreTraits = listOf("Precise speaker", "Analytical thinker", "Detailed writer", "Practical communicator"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through precise communication and analytical thinking",

        careerFields = listOf(
            "Editing", "Technical writing", "Journalism", "Teaching",
            "Data analysis", "Research", "Proofreading", "Communications"
        ),
        businessIdeas = listOf(
            "Editing service",
            "Technical writing business",
            "Proofreading company",
            "Educational tutoring",
            "Communication consulting",
            "Analytical writing service",
            "Fact-checking business",
            "Clear communication coaching"
        ),
        workStyle = "Precise communication, analytical thinking, detailed writing, practical teaching",
        idealWorkEnvironment = "Clear communication standards, organized information, quality control",
        leadershipStyle = "Leads through clear communication and practical instruction",

        loveStyle = "Communicates carefully, shows love through helpful advice",
        romanticNeeds = listOf("Clear communication", "Intellectual connection", "Practical discussions", "No mind games"),
        idealPartnerTraits = listOf("Clear communicator", "Intelligent", "Practical", "Detail-oriented", "Honest"),
        relationshipChallenges = listOf("Overcritical speech", "Analyzing everything", "Worry about words"),
        dealbreakers = listOf("Poor communication", "Sloppiness in speech", "Dishonesty", "Vagueness"),

        moneyApproach = "Earns through writing, teaching, communication, analytical skills",
        incomeStreams = listOf(
            "Writing fees", "Editing work", "Teaching income", "Consulting",
            "Technical writing", "Communication services", "Tutoring"
        ),
        spendingTendencies = "Spends on books, courses, communication tools, practical learning",
        wealthBuildingTips = listOf(
            "Monetize writing and communication skills",
            "Build teaching or tutoring business",
            "Create analytical content",
            "Develop specialized knowledge products"
        ),

        learningStyle = "Detailed analysis, practical application, methodical study, critical thinking",
        educationApproach = "Thorough study, skill mastery, practical subjects, analytical methods",
        skillDevelopment = listOf("Writing precision", "Analytical thinking", "Teaching methods", "Communication clarity"),
        mentalStrengths = listOf("Critical analysis", "Attention to detail", "Practical thinking", "Clear logic"),

        healthFocus = listOf("Shoulders", "Arms", "Hands", "Nervous system", "Respiratory health"),
        wellnessActivities = listOf(
            "Walking", "Cycling", "Hand exercises", "Breathing practices",
            "Gentle movement", "Stress reduction", "Mindful exercise"
        ),
        stressManagement = "Writing it out, analyzing problems, organizing thoughts, practical problem-solving",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Writing", "Reading", "Puzzles", "Learning practical skills",
            "Editing hobbies", "Analytical games", "Communication practice"
        ),
        creativeOutlets = listOf("Precise writing", "Technical creativity", "Analytical art", "Detailed crafts"),
        leisureActivities = listOf("Reading", "Writing", "Learning", "Organized study", "Practical exploration"),

        lifeThemes = listOf("Clear communication", "Analytical thinking", "Practical learning", "Precise expression"),
        soulPurpose = "To communicate clearly and teach practical wisdom through analysis",
        karmaLessons = listOf("Accepting imperfection in communication", "Less criticism", "Intuitive thinking", "Relaxed speech"),
        spiritualGifts = listOf("Discerning communication", "Analytical wisdom", "Teaching clarity"),

        homeStyle = "Organized library, clear spaces, functional communication areas, tidy",
        familyRole = "The communicator, teacher, analyzer, helpful advisor, editor",
        domesticNeeds = listOf("Study space", "Organization", "Clear communication", "Learning resources"),

        socialStyle = "Careful communicator, helpful with advice, analytical in discussions",
        communicationStrengths = listOf("Precision", "Clarity", "Helpful advice", "Analytical insight"),
        networkingApproach = "Professional communication, practical connections, skill-sharing networks",
        friendshipStyle = "Helpful communicator, good listener, analytical friend, practical advisor"
    )

    private fun virgo4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 4,

        strengths = listOf("Organized home", "Practical family care", "Clean environment", "Health-conscious foundation"),
        challenges = listOf("Home perfectionism", "Critical of family", "Worry about home", "Over-organizing"),
        motivations = listOf("Perfect home", "Family health", "Organized foundation", "Practical sanctuary"),
        talents = listOf("Home organization", "Family health management", "Practical care", "Efficient homemaking"),
        coreTraits = listOf("Organized at core", "Health-conscious roots", "Practically nurturing", "Detailed foundation"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through organized home and practical family care",

        careerFields = listOf(
            "Home organization", "Professional organizing", "Home health care",
            "Real estate staging", "Interior organizing", "Family health consulting"
        ),
        businessIdeas = listOf(
            "Professional organizing business",
            "Home health consulting",
            "Decluttering service",
            "Home efficiency consulting",
            "Family wellness coaching",
            "Home staging business",
            "Organizational systems company",
            "Domestic efficiency service"
        ),
        workStyle = "May work from organized home office, practical home business",
        idealWorkEnvironment = "Clean home office, organized systems, health-conscious environment",
        leadershipStyle = "Leads family through practical care and organization",

        loveStyle = "Shows love through home care, practical family support",
        romanticNeeds = listOf("Clean home", "Organized family life", "Health-conscious partner", "Practical foundation"),
        idealPartnerTraits = listOf("Clean", "Organized", "Health-conscious", "Helpful at home", "Practical"),
        relationshipChallenges = listOf("Home perfectionism", "Critical about cleanliness", "Over-organizing"),
        dealbreakers = listOf("Messiness", "Unhealthy home", "Disorganization", "Laziness about home care"),

        moneyApproach = "Invests in practical home improvements, health, organization systems",
        incomeStreams = listOf(
            "Home-based business", "Organizing services", "Family health work",
            "Real estate staging", "Domestic consulting", "Home efficiency"
        ),
        spendingTendencies = "Spends on home organization, health products, practical home items, cleaning",
        wealthBuildingTips = listOf(
            "Build home-based service business",
            "Invest in home value through organization",
            "Create domestic efficiency income",
            "Monetize organizational skills"
        ),

        learningStyle = "Learns about home management, family health, practical domestic skills",
        educationApproach = "Home economics, health education, organizational systems, practical care",
        skillDevelopment = listOf("Home organization", "Family health", "Domestic efficiency", "Practical care"),
        mentalStrengths = listOf("Home planning", "Family analysis", "Organizational thinking"),

        healthFocus = listOf("Stomach", "Chest", "Digestive health", "Emotional stress from home"),
        wellnessActivities = listOf(
            "Home workouts", "Family health activities", "Walking", "Home yoga",
            "Cooking healthy meals", "Garden work", "Domestic movement"
        ),
        stressManagement = "Organizing home, cleaning, healthy cooking, family care routines",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home organizing", "Gardening", "Healthy cooking", "Decluttering",
            "Family health projects", "Home improvement", "Domestic crafts"
        ),
        creativeOutlets = listOf("Home design", "Organizational systems", "Practical crafts", "Efficient solutions"),
        leisureActivities = listOf("Home projects", "Family care", "Organizing", "Health activities", "Clean relaxation"),

        lifeThemes = listOf("Home organization", "Family health", "Practical foundation", "Domestic efficiency"),
        soulPurpose = "To create organized, healthy home and family foundation",
        karmaLessons = listOf("Accepting home imperfection", "Emotional expression", "Less control", "Relaxed family life"),
        spiritualGifts = listOf("Home healing", "Family service", "Organizational wisdom"),

        homeStyle = "Extremely organized, clean, functional, health-conscious, minimalist, efficient",
        familyRole = "The organizer, health keeper, cleaner, practical caregiver, efficiency expert",
        domesticNeeds = listOf("Extreme cleanliness", "Organization", "Functionality", "Health support"),

        socialStyle = "Selective home entertaining, organized gatherings, clean hospitality",
        communicationStrengths = listOf("Family care advice", "Home organization tips", "Health guidance"),
        networkingApproach = "Family networks, home-based connections, domestic circles",
        friendshipStyle = "Helps friends organize homes, practical family advice, health-conscious connections"
    )

    private fun virgo5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 5,

        strengths = listOf("Skillful creativity", "Practical hobbies", "Detailed art", "Modest performance"),
        challenges = listOf("Creative perfectionism", "Difficulty playing", "Critical of own creativity", "Reserved romance"),
        motivations = listOf("Perfect creativity", "Useful hobbies", "Skilled expression", "Practical joy"),
        talents = listOf("Detailed crafts", "Technical creativity", "Practical arts", "Skillful hobbies"),
        coreTraits = listOf("Practically creative", "Modest performer", "Skillfully playful", "Detail-oriented artist"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical creativity and skillful self-expression",

        careerFields = listOf(
            "Crafts", "Technical arts", "Editing creative work", "Art restoration",
            "Precision arts", "Teaching creative skills", "Quality control in arts"
        ),
        businessIdeas = listOf(
            "Craft business",
            "Technical art service",
            "Restoration work",
            "Creative skills teaching",
            "Handmade quality goods",
            "Precision art studio",
            "Craft consulting",
            "Skillful hobby monetization"
        ),
        workStyle = "Perfectionist about creative work, practical artistic approach, skilled craftsmanship",
        idealWorkEnvironment = "Clean studio, organized creative space, quality-focused art environment",
        leadershipStyle = "Leads through skillful example and practical creative guidance",

        loveStyle = "Reserved romance, shows love through practical acts and helpful service",
        romanticNeeds = listOf("Practical romance", "Shared hobbies", "Clean dating", "Modest affection"),
        idealPartnerTraits = listOf("Practical", "Skillful", "Clean", "Health-conscious", "Appreciative of details"),
        relationshipChallenges = listOf("Critical in romance", "Difficulty with spontaneity", "Reserved affection", "Perfectionism"),
        dealbreakers = listOf("Sloppiness", "Unhealthy habits", "Lack of practical skills", "Wastefulness"),

        moneyApproach = "Earns through creative skills, practical hobbies, detailed craftsmanship",
        incomeStreams = listOf(
            "Craft sales", "Art restoration", "Teaching creative skills", "Handmade goods",
            "Technical art", "Precision work", "Quality crafts"
        ),
        spendingTendencies = "Spends on quality craft supplies, practical hobbies, skill development",
        wealthBuildingTips = listOf(
            "Monetize detailed craft skills",
            "Build quality handmade business",
            "Teach practical creative skills",
            "Create precision art income"
        ),

        learningStyle = "Learns creative skills methodically, practical artistic development, perfectionist practice",
        educationApproach = "Skill-based art education, practical creativity training, technical arts",
        skillDevelopment = listOf("Craft mastery", "Technical creativity", "Precision arts", "Practical skills"),
        mentalStrengths = listOf("Detailed creativity", "Analytical art", "Practical imagination"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy"),
        wellnessActivities = listOf(
            "Walking", "Practical fitness", "Healthy hobbies", "Active crafts",
            "Organized exercise", "Skill-based movement", "Modest activities"
        ),
        stressManagement = "Detailed hobbies, practical creativity, organized play, skillful activities",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Detailed crafts", "Practical arts", "Precision hobbies", "Skill development",
            "Useful creativity", "Quality handwork", "Organized play"
        ),
        creativeOutlets = listOf("Detailed art", "Technical creativity", "Precision crafts", "Practical making"),
        leisureActivities = listOf("Skillful hobbies", "Practical play", "Organized recreation", "Quality time"),

        lifeThemes = listOf("Skillful creativity", "Practical joy", "Perfect hobbies", "Useful expression"),
        soulPurpose = "To create practical beauty and joy through skillful, detailed expression",
        karmaLessons = listOf("Creative spontaneity", "Playful imperfection", "Relaxed romance", "Joyful freedom"),
        spiritualGifts = listOf("Healing crafts", "Practical creativity", "Skillful service"),

        homeStyle = "Organized creative spaces, craft areas, practical hobby rooms, clean",
        familyRole = "The skilled one, craft teacher, practical creator, helpful hobbyist",
        domesticNeeds = listOf("Craft space", "Organization", "Quality supplies", "Clean creativity"),

        socialStyle = "Reserved socially, shares practical hobbies, modest fun",
        communicationStrengths = listOf("Teaching skills", "Practical creativity", "Detailed expression"),
        networkingApproach = "Skill-sharing circles, craft communities, practical creative networks",
        friendshipStyle = "Shares skills, practical play, helpful hobbies, quality time"
    )

    private fun virgo6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 6,

        strengths = listOf("Work excellence", "Health mastery", "Service perfection", "Routine optimization", "Detail mastery"),
        challenges = listOf("Workaholism", "Health anxiety", "Perfectionism", "Burnout", "Overthinking work"),
        motivations = listOf("Perfect work", "Optimal health", "Service excellence", "Routine mastery"),
        talents = listOf("Work organization", "Health analysis", "Service quality", "Efficiency optimization"),
        coreTraits = listOf("Perfectly hardworking", "Health-obsessed", "Service-oriented", "Detail-focused", "Efficiency expert"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through work perfection and health optimization (Virgo's domicile)",

        careerFields = listOf(
            "Healthcare", "Nutrition", "Quality control", "Professional organizing",
            "Health coaching", "Medical fields", "Efficiency consulting", "Wellness"
        ),
        businessIdeas = listOf(
            "Health coaching practice",
            "Nutrition consulting",
            "Professional organizing empire",
            "Quality control company",
            "Wellness optimization service",
            "Efficiency consulting firm",
            "Health analysis business",
            "Work optimization consulting"
        ),
        workStyle = "Extremely detail-oriented, perfectionist, efficient, health-conscious work habits",
        idealWorkEnvironment = "Organized, clean, health-focused, quality-oriented, efficient systems",
        leadershipStyle = "Leads through work excellence, teaches optimization, models health",

        loveStyle = "May meet partner through work, values health compatibility, shows love through service",
        romanticNeeds = listOf("Health compatibility", "Work understanding", "Clean habits", "Service exchange"),
        idealPartnerTraits = listOf("Health-conscious", "Hardworking", "Clean", "Organized", "Helpful"),
        relationshipChallenges = listOf("Work-life balance", "Health obsession", "Critical tendencies", "Perfectionism"),
        dealbreakers = listOf("Laziness", "Unhealthy habits", "Messiness", "Poor work ethic", "Disorganization"),

        moneyApproach = "Earns through skilled service, healthcare, quality work, efficiency",
        incomeStreams = listOf(
            "Healthcare services", "Consulting", "Quality work", "Efficiency services",
            "Health coaching", "Professional organizing", "Skilled labor"
        ),
        spendingTendencies = "Spends on health, work tools, quality services, efficiency aids, wellness",
        wealthBuildingTips = listOf(
            "Master health and wellness services",
            "Build quality-focused business",
            "Create efficiency consulting income",
            "Leverage analytical work skills"
        ),

        learningStyle = "Practical skill mastery, health education, work optimization, detailed study",
        educationApproach = "Health certifications, professional training, skill mastery, quality education",
        skillDevelopment = listOf("Health expertise", "Work optimization", "Service excellence", "Quality mastery"),
        mentalStrengths = listOf("Analytical perfection", "Health intelligence", "Work efficiency"),

        healthFocus = listOf("Digestive system", "Overall health optimization", "Preventive care", "Nutrition"),
        wellnessActivities = listOf(
            "Structured exercise", "Nutritional optimization", "Health tracking", "Preventive care",
            "Clean eating", "Organized fitness", "Wellness routines", "Health analysis"
        ),
        stressManagement = "Perfect routines, health optimization, work organization, service excellence",
        bodyAreas = listOf("Intestines", "Digestive system", "Abdomen", "Spleen"),

        hobbySuggestions = listOf(
            "Health optimization", "Work improvement", "Skill mastery", "Organized hobbies",
            "Quality pursuits", "Efficiency projects", "Service volunteering"
        ),
        creativeOutlets = listOf("Health content", "Work systems", "Quality projects", "Efficiency art"),
        leisureActivities = listOf("Health activities", "Organized relaxation", "Skill practice", "Quality time"),

        lifeThemes = listOf("Work perfection", "Health mastery", "Service excellence", "Routine optimization", "Detail focus"),
        soulPurpose = "To achieve work and health perfection through service and analysis",
        karmaLessons = listOf("Accepting imperfection", "Rest", "Receiving service", "Relaxation", "Self-compassion"),
        spiritualGifts = listOf("Healing mastery", "Service dedication", "Analytical wisdom"),

        homeStyle = "Extremely organized, spotlessly clean, health-optimized, functional perfection",
        familyRole = "The health expert, work model, service provider, organizer, perfectionist",
        domesticNeeds = listOf("Perfect organization", "Health optimization", "Clean environment", "Efficiency"),

        socialStyle = "Work connections, health communities, service circles, quality relationships",
        communicationStrengths = listOf("Health expertise", "Work optimization", "Service clarity", "Detail precision"),
        networkingApproach = "Professional health networks, quality circles, service communities",
        friendshipStyle = "Work friends, health buddies, service connections, quality relationships"
    )

    private fun virgo7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 7,

        strengths = listOf("Helpful partnerships", "Practical relationships", "Service-oriented bonding", "Detail-focused partnerships"),
        challenges = listOf("Critical of partners", "Perfectionist in relationships", "Attracts partners needing fixing", "Worry in partnerships"),
        motivations = listOf("Perfect partnership", "Helpful relationships", "Practical bonding", "Service exchange"),
        talents = listOf("Partner improvement", "Practical support", "Relationship analysis", "Helpful bonding"),
        coreTraits = listOf("Analytically partnered", "Service-oriented in relationships", "Practical bonding", "Detail-focused partnerships"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical partnerships and helpful relationships",

        careerFields = listOf(
            "Relationship counseling", "Partnership consulting", "Marriage therapy",
            "Business partnerships", "Consulting", "Professional services", "Partnership analysis"
        ),
        businessIdeas = listOf(
            "Relationship improvement coaching",
            "Partnership optimization consulting",
            "Marriage counseling practice",
            "Business partnership consulting",
            "Practical relationship coaching",
            "Partnership efficiency service",
            "Relationship analysis firm",
            "Service-based partnerships"
        ),
        workStyle = "Works well in practical partnerships, service-oriented collaborations, analytical teamwork",
        idealWorkEnvironment = "Organized partnerships, clear roles, practical collaboration, service focus",
        leadershipStyle = "Leads through helpful partnerships and practical relationship guidance",

        loveStyle = "Shows love through practical help, service, and improvement of partner's life",
        romanticNeeds = listOf("Practical partnership", "Helpful exchange", "Clean habits", "Organized relationship", "Health compatibility"),
        idealPartnerTraits = listOf("Appreciative", "Clean", "Organized", "Healthy", "Practical", "Hardworking"),
        relationshipChallenges = listOf("Overcritical", "Trying to fix partner", "Perfectionism", "Worry", "Analysis paralysis"),
        dealbreakers = listOf("Messiness", "Unhealthy habits", "Laziness", "Lack of appreciation", "Disorganization"),

        moneyApproach = "Earns through partnerships, consulting, practical services, helpful relationships",
        incomeStreams = listOf(
            "Partnership consulting", "Relationship services", "Business partnerships",
            "Practical consulting", "Service work", "Helpful professions"
        ),
        spendingTendencies = "Spends practically on partnership needs, helpful services, relationship improvement",
        wealthBuildingTips = listOf(
            "Build service-based partnerships",
            "Create consulting business",
            "Leverage analytical relationship skills",
            "Develop practical partnership income"
        ),

        learningStyle = "Learns through partnerships, practical relationship study, analytical bonding",
        educationApproach = "Relationship education, partnership training, counseling courses, practical study",
        skillDevelopment = listOf("Partnership skills", "Relationship analysis", "Practical bonding", "Service orientation"),
        mentalStrengths = listOf("Relationship analysis", "Partnership thinking", "Practical bonding intelligence"),

        healthFocus = listOf("Kidneys", "Lower back", "Partnership stress", "Digestive issues from worry"),
        wellnessActivities = listOf(
            "Partner workouts", "Couples health activities", "Practical fitness together",
            "Organized exercise", "Health-focused bonding", "Service activities"
        ),
        stressManagement = "Helping partner, practical relationship work, organized bonding, service exchange",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner activities", "Practical hobbies together", "Service projects",
            "Organized couple time", "Health activities", "Helpful partnerships"
        ),
        creativeOutlets = listOf("Partnership projects", "Practical collaboration", "Service art", "Helpful creativity"),
        leisureActivities = listOf("Practical partner time", "Service activities", "Organized dating", "Helpful bonding"),

        lifeThemes = listOf("Practical partnerships", "Service relationships", "Helpful bonding", "Relationship improvement"),
        soulPurpose = "To create practical, helpful partnerships and serve through relationships",
        karmaLessons = listOf("Accepting partner imperfections", "Less criticism", "Receiving help", "Relaxed relating"),
        spiritualGifts = listOf("Healing partnerships", "Service bonding", "Practical relationship wisdom"),

        homeStyle = "Organized for partnership, practical shared spaces, clean together, functional",
        familyRole = "The helper, partner improver, practical supporter, relationship organizer",
        domesticNeeds = listOf("Shared organization", "Practical partnership space", "Clean environment"),

        socialStyle = "Practical partnerships, service-oriented relationships, helpful bonding",
        communicationStrengths = listOf("Helpful advice", "Practical partnering", "Analytical relationships"),
        networkingApproach = "Service partnerships, practical connections, helpful professional relationships",
        friendshipStyle = "Helpful to partner's friends, practical social bonds, service-oriented relationships"
    )

    private fun virgo8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 8,

        strengths = listOf("Financial analysis of shared resources", "Practical transformation", "Detailed crisis management", "Organized depth"),
        challenges = listOf("Worry about shared finances", "Analyzing intimacy", "Perfectionism about transformation", "Control through criticism"),
        motivations = listOf("Perfect shared resources", "Practical transformation", "Organized depth", "Efficient crisis management"),
        talents = listOf("Financial analysis", "Crisis organization", "Practical healing", "Detailed resource management"),
        coreTraits = listOf("Analytically deep", "Practically transformative", "Resource-organized", "Detail-oriented in crisis"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical transformation and analytical depth",

        careerFields = listOf(
            "Financial analysis", "Tax preparation", "Estate planning", "Crisis counseling",
            "Therapy", "Research", "Investigation", "Healing professions"
        ),
        businessIdeas = listOf(
            "Tax consulting business",
            "Estate planning service",
            "Crisis management consulting",
            "Financial analysis firm",
            "Practical therapy practice",
            "Research consulting",
            "Organized transformation coaching",
            "Detailed investigation service"
        ),
        workStyle = "Analytical depth work, practical crisis management, detailed transformation",
        idealWorkEnvironment = "Organized research, practical depth work, analytical crisis management",
        leadershipStyle = "Leads through practical crisis management and analytical transformation",

        loveStyle = "Analyzes intimacy, practical depth, shows love through healing help",
        romanticNeeds = listOf("Clean intimacy", "Practical depth", "Health-conscious sharing", "Organized resources"),
        idealPartnerTraits = listOf("Financially organized", "Healthy intimacy", "Practical depth", "Crisis-capable"),
        relationshipChallenges = listOf("Analyzing everything", "Critical intimacy", "Worry about sharing", "Perfectionism"),
        dealbreakers = listOf("Financial messiness", "Unhealthy intimacy", "Crisis chaos", "Resource waste"),

        moneyApproach = "Analyzes shared resources, practical investments, detailed financial planning",
        incomeStreams = listOf(
            "Financial analysis", "Tax services", "Estate planning", "Crisis consulting",
            "Research income", "Therapy fees", "Investigation work"
        ),
        spendingTendencies = "Careful with shared resources, practical transformation investments, health focus",
        wealthBuildingTips = listOf(
            "Master financial analysis and tax optimization",
            "Build crisis consulting business",
            "Create practical transformation income",
            "Leverage analytical depth skills"
        ),

        learningStyle = "Deep analytical study, practical transformation learning, organized research",
        educationApproach = "Financial education, psychology, crisis management, practical depth study",
        skillDevelopment = listOf("Financial analysis", "Crisis management", "Practical healing", "Research skills"),
        mentalStrengths = listOf("Deep analysis", "Crisis thinking", "Transformation intelligence"),

        healthFocus = listOf("Reproductive health", "Elimination system", "Deep health analysis", "Intimate wellness"),
        wellnessActivities = listOf(
            "Organized healing", "Practical transformation", "Health optimization", "Crisis fitness",
            "Deep wellness", "Analytical health", "Structured recovery"
        ),
        stressManagement = "Analyzing crisis, practical transformation, organized healing, detailed problem-solving",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Financial research", "Depth study", "Practical transformation", "Crisis learning",
            "Healing hobbies", "Analytical depth", "Organized recovery"
        ),
        creativeOutlets = listOf("Depth writing", "Transformation art", "Analytical expression", "Practical healing"),
        leisureActivities = listOf("Deep research", "Practical transformation", "Organized depth", "Crisis study"),

        lifeThemes = listOf("Practical transformation", "Financial analysis", "Organized depth", "Crisis mastery"),
        soulPurpose = "To transform and heal through practical analysis and organized depth",
        karmaLessons = listOf("Embracing mystery", "Less control", "Accepting imperfect transformation", "Deep trust"),
        spiritualGifts = listOf("Healing analysis", "Practical transformation", "Crisis wisdom"),

        homeStyle = "Private, organized, practically deep, clean intimacy space, efficient",
        familyRole = "The crisis manager, financial analyzer, practical healer, resource organizer",
        domesticNeeds = listOf("Privacy", "Organization", "Practical depth", "Clean intimate space"),

        socialStyle = "Selective depth, practical intimate circles, analytical close bonds",
        communicationStrengths = listOf("Crisis clarity", "Financial analysis", "Practical depth", "Healing advice"),
        networkingApproach = "Professional depth connections, analytical circles, practical transformation networks",
        friendshipStyle = "Deep analytical bonds, practical crisis support, organized intimate friendships"
    )

    private fun virgo9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 9,

        strengths = listOf("Practical philosophy", "Analytical learning", "Detailed study", "Useful education"),
        challenges = listOf("Skepticism", "Overthinking beliefs", "Missing big picture", "Critical of philosophies"),
        motivations = listOf("Practical wisdom", "Useful knowledge", "Analytical understanding", "Detailed learning"),
        talents = listOf("Detailed research", "Practical teaching", "Analytical study", "Useful education"),
        coreTraits = listOf("Practically wise", "Analytically educated", "Detail-oriented learner", "Skeptically philosophical"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical wisdom and analytical learning",

        careerFields = listOf(
            "Teaching practical subjects", "Research", "Technical writing", "Practical philosophy",
            "Education", "Analysis", "Fact-checking", "Academic editing"
        ),
        businessIdeas = listOf(
            "Practical education company",
            "Research consulting",
            "Technical training business",
            "Fact-checking service",
            "Analytical teaching platform",
            "Practical philosophy courses",
            "Detailed study programs",
            "Useful knowledge products"
        ),
        workStyle = "Detailed teaching, analytical education, practical wisdom sharing, research-oriented",
        idealWorkEnvironment = "Academic analysis, practical teaching, detailed research, organized education",
        leadershipStyle = "Teaches through practical analysis and detailed research",

        loveStyle = "Seeks educated partner, values practical wisdom, analytical romance",
        romanticNeeds = listOf("Intellectual compatibility", "Practical beliefs", "Analytical discussions", "Useful learning together"),
        idealPartnerTraits = listOf("Educated", "Practical", "Analytical", "Detail-oriented", "Wise"),
        relationshipChallenges = listOf("Overthinking beliefs", "Critical of partner's views", "Skepticism", "Missing romance"),
        dealbreakers = listOf("Ignorance", "Impractical beliefs", "Illogical thinking", "Sloppy learning"),

        moneyApproach = "Earns through teaching, research, analysis, practical education",
        incomeStreams = listOf(
            "Teaching fees", "Research income", "Consulting", "Writing",
            "Educational services", "Analytical work", "Training programs"
        ),
        spendingTendencies = "Spends on education, books, research tools, practical learning, courses",
        wealthBuildingTips = listOf(
            "Build practical education business",
            "Create analytical research income",
            "Monetize teaching expertise",
            "Develop useful knowledge products"
        ),

        learningStyle = "Detailed analytical study, practical wisdom, methodical research, skeptical inquiry",
        educationApproach = "Advanced degrees in practical fields, research-based learning, analytical study",
        skillDevelopment = listOf("Research skills", "Analytical teaching", "Practical wisdom", "Detail mastery"),
        mentalStrengths = listOf("Analytical philosophy", "Detailed thinking", "Practical intelligence"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Stress from overthinking"),
        wellnessActivities = listOf(
            "Walking", "Practical fitness", "Health research", "Analytical wellness",
            "Organized exercise", "Educational health", "Detailed fitness"
        ),
        stressManagement = "Practical learning, analytical study, detailed research, organized education",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Research", "Practical study", "Detailed learning", "Analytical reading",
            "Educational travel", "Fact-checking", "Skeptical inquiry"
        ),
        creativeOutlets = listOf("Analytical writing", "Research art", "Educational content", "Practical philosophy"),
        leisureActivities = listOf("Learning", "Research", "Educational activities", "Practical study", "Analytical exploration"),

        lifeThemes = listOf("Practical wisdom", "Analytical learning", "Detailed education", "Useful knowledge"),
        soulPurpose = "To teach practical wisdom through analytical research and detailed study",
        karmaLessons = listOf("Faith", "Big picture thinking", "Less skepticism", "Intuitive wisdom"),
        spiritualGifts = listOf("Analytical wisdom", "Practical teaching", "Detailed discernment"),

        homeStyle = "Full of books, organized library, practical study spaces, research-oriented",
        familyRole = "The teacher, researcher, analyst, practical educator, fact-checker",
        domesticNeeds = listOf("Study space", "Library", "Organization", "Research tools"),

        socialStyle = "Educational circles, analytical discussions, practical wisdom sharing",
        communicationStrengths = listOf("Detailed teaching", "Analytical wisdom", "Practical philosophy"),
        networkingApproach = "Academic networks, research circles, educational connections, analytical communities",
        friendshipStyle = "Intellectual friends, practical learners, analytical companions, educated circles"
    )

    private fun virgo10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 10,

        strengths = listOf("Professional competence", "Reputation for quality", "Skilled career", "Public service", "Detail mastery"),
        challenges = listOf("Career perfectionism", "Public criticism", "Workaholism", "Modest ambition", "Burnout"),
        motivations = listOf("Career excellence", "Professional perfection", "Public service", "Skilled reputation"),
        talents = listOf("Professional skills", "Quality work", "Career analysis", "Public service"),
        coreTraits = listOf("Professionally skilled", "Public servant", "Career perfectionist", "Quality-focused achiever"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through skilled career and professional service",

        careerFields = listOf(
            "Healthcare leadership", "Quality control executive", "Professional services",
            "Skilled professions", "Service industry leadership", "Analysis director", "Efficiency consulting"
        ),
        businessIdeas = listOf(
            "Professional services firm",
            "Quality consulting company",
            "Healthcare business",
            "Efficiency optimization empire",
            "Skilled service business",
            "Professional organizing empire",
            "Analysis consulting firm",
            "Public service organization"
        ),
        workStyle = "Perfectionist professional, skilled worker, quality-focused career, service-oriented",
        idealWorkEnvironment = "Professional excellence, quality standards, skilled environment, organized leadership",
        leadershipStyle = "Leads through competence, quality, and professional service excellence",

        loveStyle = "Career often prioritized, seeks supportive partner for professional life",
        romanticNeeds = listOf("Career support", "Understanding of work dedication", "Practical partnership", "Quality time"),
        idealPartnerTraits = listOf("Supportive", "Understanding", "Organized", "Practical", "Professional"),
        relationshipChallenges = listOf("Work-life balance", "Career perfectionism", "Professional stress", "Time management"),
        dealbreakers = listOf("Career sabotage", "Lack of understanding", "Disorganization", "Laziness"),

        moneyApproach = "Earns through professional skills, quality work, service excellence, competence",
        incomeStreams = listOf(
            "Professional salary", "Consulting fees", "Quality services", "Skilled work",
            "Analysis income", "Service business", "Professional excellence"
        ),
        spendingTendencies = "Invests in professional image, quality tools, career development, skill improvement",
        wealthBuildingTips = listOf(
            "Master professional skills",
            "Build quality-based business",
            "Create service excellence income",
            "Leverage analytical career abilities"
        ),

        learningStyle = "Professional development, skill mastery, quality education, practical training",
        educationApproach = "Professional certifications, advanced skills, quality education, competence building",
        skillDevelopment = listOf("Professional excellence", "Quality mastery", "Career skills", "Service leadership"),
        mentalStrengths = listOf("Career analysis", "Professional thinking", "Quality intelligence"),

        healthFocus = listOf("Career stress", "Burnout prevention", "Work-related health", "Perfectionism stress"),
        wellnessActivities = listOf(
            "Organized fitness", "Professional wellness", "Stress management", "Quality health",
            "Work-life balance activities", "Preventive care", "Structured exercise"
        ),
        stressManagement = "Professional excellence, career organization, quality achievement, service success",
        bodyAreas = listOf("Knees", "Bones", "Skin (10th house)", "Digestive system (Virgo)"),

        hobbySuggestions = listOf(
            "Professional development", "Skill hobbies", "Quality pursuits", "Service volunteering",
            "Career activities", "Organized hobbies", "Excellence-focused"
        ),
        creativeOutlets = listOf("Professional writing", "Quality projects", "Skill-based art", "Service creativity"),
        leisureActivities = listOf("Professional networking", "Quality time", "Skill practice", "Organized relaxation"),

        lifeThemes = listOf("Professional excellence", "Public service", "Career perfection", "Skilled achievement"),
        soulPurpose = "To achieve professional mastery through skilled service and quality excellence",
        karmaLessons = listOf("Work-life balance", "Accepting career imperfection", "Receiving recognition", "Less criticism"),
        spiritualGifts = listOf("Service leadership", "Professional wisdom", "Quality mastery"),

        homeStyle = "Professional, organized, quality furnishings, work-oriented, efficient",
        familyRole = "The professional achiever, career model, quality provider, service leader",
        domesticNeeds = listOf("Home office", "Professional environment", "Organization", "Quality"),

        socialStyle = "Professional networks, service circles, quality connections, skilled relationships",
        communicationStrengths = listOf("Professional competence", "Quality communication", "Service clarity"),
        networkingApproach = "Professional excellence, quality connections, service networks, skilled relationships",
        friendshipStyle = "Professional colleagues, quality friends, service-oriented, skilled connections"
    )

    private fun virgo11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 11,

        strengths = listOf("Helpful friendships", "Organized groups", "Practical goals", "Service-oriented community"),
        challenges = listOf("Critical of friends", "Perfectionist about goals", "Selective friendships", "Worry about community"),
        motivations = listOf("Useful friendships", "Practical goals", "Organized community", "Service causes"),
        talents = listOf("Organizing groups", "Helpful networking", "Practical goal-setting", "Community service"),
        coreTraits = listOf("Selectively social", "Service-oriented friend", "Practical goal-setter", "Organized networker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through helpful friendships and practical community service",

        careerFields = listOf(
            "Community organizing", "Service organizations", "Group coordination",
            "Practical networking", "Volunteer management", "Social services", "Community health"
        ),
        businessIdeas = listOf(
            "Community service organization",
            "Volunteer coordination business",
            "Practical networking platform",
            "Service-oriented social venture",
            "Group organizing service",
            "Community health business",
            "Useful social enterprise",
            "Practical cause organization"
        ),
        workStyle = "Organized networking, practical group work, service-oriented community involvement",
        idealWorkEnvironment = "Service community, organized groups, practical causes, helpful networks",
        leadershipStyle = "Leads through organized service and practical community improvement",

        loveStyle = "May meet partner through service work, values helpful friendships, practical social life",
        romanticNeeds = listOf("Shared service values", "Practical social life", "Helpful partnership", "Organized friendships"),
        idealPartnerTraits = listOf("Service-oriented", "Helpful", "Organized", "Practical", "Community-minded"),
        relationshipChallenges = listOf("Critical of partner's friends", "Perfectionist about social life", "Selective"),
        dealbreakers = listOf("Selfish friends", "Disorganized social life", "No service values", "Unhelpful"),

        moneyApproach = "Earns through community work, service organizations, practical networking",
        incomeStreams = listOf(
            "Service organizations", "Community work", "Group consulting", "Networking services",
            "Volunteer coordination", "Social services", "Practical causes"
        ),
        spendingTendencies = "Spends on service causes, practical groups, helpful organizations, community health",
        wealthBuildingTips = listOf(
            "Build service-oriented business",
            "Create community health income",
            "Monetize organizational skills",
            "Develop practical networking services"
        ),

        learningStyle = "Learns through service groups, practical community education, helpful networks",
        educationApproach = "Service learning, community education, practical group study, organized training",
        skillDevelopment = listOf("Community organizing", "Service skills", "Practical networking", "Group coordination"),
        mentalStrengths = listOf("Community analysis", "Practical goal-setting", "Service intelligence"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Community stress"),
        wellnessActivities = listOf(
            "Group fitness", "Service activities", "Community health", "Organized exercise",
            "Practical wellness groups", "Helpful health activities", "Social fitness"
        ),
        stressManagement = "Service work, community organizing, practical friendships, helpful activities",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Service volunteering", "Community organizing", "Practical group hobbies",
            "Helpful activities", "Organized social events", "Service causes"
        ),
        creativeOutlets = listOf("Community projects", "Service art", "Practical group creativity", "Helpful expression"),
        leisureActivities = listOf("Service events", "Community gatherings", "Practical social time", "Helpful activities"),

        lifeThemes = listOf("Service friendships", "Practical community", "Organized goals", "Helpful networking"),
        soulPurpose = "To serve community through practical organization and helpful friendships",
        karmaLessons = listOf("Accepting friend imperfections", "Less critical", "Spontaneous socializing", "Relaxed goals"),
        spiritualGifts = listOf("Service community", "Practical networking", "Helpful friendship"),

        homeStyle = "Organized for gatherings, practical social space, service-oriented, clean",
        familyRole = "The community organizer, helpful friend, service coordinator, practical networker",
        domesticNeeds = listOf("Space for service work", "Organization", "Practical social areas"),

        socialStyle = "Selective but helpful, organized friendships, service-oriented, practical networking",
        communicationStrengths = listOf("Helpful advice", "Practical networking", "Service clarity"),
        networkingApproach = "Service networks, practical connections, helpful professional relationships, organized groups",
        friendshipStyle = "Helpful to friends, practical bonds, service-oriented, quality over quantity"
    )

    private fun virgo12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Virgo",
        houseNumber = 12,

        strengths = listOf("Hidden service", "Analytical spirituality", "Practical compassion", "Organized healing"),
        challenges = listOf("Health anxiety", "Hidden criticism", "Spiritual perfectionism", "Worry in solitude"),
        motivations = listOf("Hidden helping", "Spiritual analysis", "Practical healing", "Organized compassion"),
        talents = listOf("Behind-scenes service", "Analytical healing", "Practical spirituality", "Hidden organization"),
        coreTraits = listOf("Secretly helpful", "Spiritually analytical", "Hidden healer", "Practically compassionate"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through hidden service and practical spiritual healing",

        careerFields = listOf(
            "Healthcare", "Therapy", "Spiritual counseling", "Behind-scenes healing",
            "Research", "Hospital work", "Retreat management", "Private practice"
        ),
        businessIdeas = listOf(
            "Private healing practice",
            "Spiritual health coaching",
            "Behind-scenes service business",
            "Retreat organization",
            "Analytical therapy practice",
            "Hidden healing center",
            "Practical spiritual consulting",
            "Private health services"
        ),
        workStyle = "Behind-scenes helping, practical healing work, organized compassion, analytical service",
        idealWorkEnvironment = "Private healing spaces, organized retreat centers, analytical compassion work",
        leadershipStyle = "Leads through hidden service and practical healing guidance",

        loveStyle = "Hidden devotion, practical spiritual connection, shows love through healing service",
        romanticNeeds = listOf("Spiritual health compatibility", "Private connection", "Practical compassion", "Healing partnership"),
        idealPartnerTraits = listOf("Spiritually healthy", "Understanding", "Private", "Compassionate", "Organized"),
        relationshipChallenges = listOf("Hidden worry", "Health anxiety", "Spiritual perfectionism", "Overcritical"),
        dealbreakers = listOf("Spiritual unhealthiness", "No compassion", "Chaotic energy", "Lack of privacy"),

        moneyApproach = "Earns through healing work, behind-scenes service, practical spirituality, private practice",
        incomeStreams = listOf(
            "Healing services", "Private practice", "Spiritual work", "Behind-scenes helping",
            "Analytical therapy", "Retreat work", "Compassionate services"
        ),
        spendingTendencies = "Spends on spiritual health, healing tools, retreat experiences, private wellness",
        wealthBuildingTips = listOf(
            "Build private healing practice",
            "Create spiritual health income",
            "Monetize analytical compassion",
            "Develop behind-scenes service business"
        ),

        learningStyle = "Private study, spiritual analysis, practical healing education, solitary learning",
        educationApproach = "Spiritual health courses, healing training, analytical therapy, private study",
        skillDevelopment = listOf("Healing skills", "Spiritual analysis", "Practical compassion", "Hidden service"),
        mentalStrengths = listOf("Spiritual intelligence", "Healing analysis", "Compassionate thinking"),

        healthFocus = listOf("Feet", "Immune system", "Spiritual health", "Hidden illness", "Nervous system"),
        wellnessActivities = listOf(
            "Meditation", "Private yoga", "Spiritual healing", "Organized compassion",
            "Analytical wellness", "Retreat practices", "Hidden healing", "Practical spirituality"
        ),
        stressManagement = "Private healing, spiritual analysis, organized meditation, practical compassion",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Private meditation", "Spiritual study", "Healing practices", "Analytical solitude",
            "Compassionate service", "Organized retreat", "Hidden helping"
        ),
        creativeOutlets = listOf("Healing art", "Spiritual writing", "Compassionate expression", "Analytical creativity"),
        leisureActivities = listOf("Retreats", "Private healing", "Spiritual analysis", "Organized solitude", "Compassionate time"),

        lifeThemes = listOf("Hidden service", "Spiritual healing", "Practical compassion", "Analytical spirituality"),
        soulPurpose = "To heal and serve from behind the scenes through practical spiritual compassion",
        karmaLessons = listOf("Accepting spiritual imperfection", "Less worry", "Receiving healing", "Surrendering control"),
        spiritualGifts = listOf("Healing wisdom", "Analytical compassion", "Practical spirituality"),

        homeStyle = "Private sanctuary, organized meditation space, healing environment, clean spiritual space",
        familyRole = "The hidden healer, spiritual analyst, private helper, compassionate guide",
        domesticNeeds = listOf("Privacy", "Meditation space", "Healing environment", "Organization"),

        socialStyle = "Very private, selective spiritual circles, compassionate service, analytical solitude",
        communicationStrengths = listOf("Healing wisdom", "Spiritual analysis", "Compassionate clarity"),
        networkingApproach = "Healing circles, spiritual communities, private connections, service networks",
        friendshipStyle = "Few deep spiritual friends, healing bonds, practical compassion, analytical support"
    )
}
