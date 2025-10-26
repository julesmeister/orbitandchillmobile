package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Capricorn Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Capricorn: Cardinal Earth - Ambitious, disciplined, responsible, structured, authoritative
 *
 * Moon in Capricorn = Emotional control, practical nurturing, responsible feelings, ambitious security
 */
object MoonInCapricornAttributes {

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
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 1,

        strengths = listOf("Emotional discipline", "Responsible nature", "Ambitious presence", "Practical emotions", "Mature demeanor"),
        challenges = listOf("Emotional coldness", "Difficulty expressing feelings", "Over-serious", "Fear of vulnerability"),
        motivations = listOf("Achievement", "Respect", "Control", "Responsibility"),
        talents = listOf("Emotional control", "Practical problem-solving", "Responsible leadership", "Mature perspective"),
        coreTraits = listOf("Serious", "Ambitious", "Disciplined", "Reserved emotionally", "Responsible"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity centered on control, responsibility, achievement, and practical maturity",

        careerFields = listOf("Business management", "Government", "Corporate leadership", "Finance", "Administration", "Executive roles"),
        businessIdeas = listOf("Business consulting", "Corporate coaching", "Professional development", "Executive services", "Achievement coaching", "Responsibility training"),
        workStyle = "Disciplined, goal-oriented, responsible, needs structure and clear hierarchy",
        idealWorkEnvironment = "Professional, structured, respected authority, clear advancement path",
        leadershipStyle = "Leads through discipline, responsibility, practical wisdom, and earned authority",

        loveStyle = "Reserved, shows love through responsibility and practical support, emotionally controlled",
        romanticNeeds = listOf("Respect", "Stability", "Commitment", "Practical partnership"),
        idealPartnerTraits = listOf("Responsible", "Ambitious", "Mature", "Emotionally stable"),
        relationshipChallenges = listOf("Emotional coldness", "Difficulty being vulnerable", "Over-serious", "Workaholic tendencies"),
        dealbreakers = listOf("Irresponsibility", "Immaturity", "Lack of ambition", "Emotional chaos")
    )

    private fun capricorn2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 2,

        strengths = listOf("Financial discipline", "Practical money management", "Long-term wealth building", "Responsible spending", "Ambitious earning"),
        challenges = listOf("Fear of financial insecurity", "Overly frugal", "Money anxiety", "Work-for-money obsession"),
        motivations = listOf("Financial security", "Wealth accumulation", "Practical resources", "Long-term stability"),
        talents = listOf("Conservative investing", "Disciplined saving", "Practical resource management", "Patient wealth building"),
        coreTraits = listOf("Financially responsible", "Disciplined saver", "Practical earner", "Security-focused"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through disciplined finances, long-term wealth, responsible resources",

        careerFields = listOf("Finance", "Accounting", "Investment management", "Corporate finance", "Estate planning", "Financial consulting"),
        businessIdeas = listOf("Financial planning service", "Conservative investment consulting", "Wealth management", "Retirement planning", "Resource optimization", "Long-term savings coaching"),
        workStyle = "Earns through discipline, patient wealth building, responsible income management",
        idealWorkEnvironment = "Stable income, clear advancement, respected earnings, professional financial setting",
        leadershipStyle = "Leads through financial responsibility and practical resource management",

        loveStyle = "Shows love through financial stability, practical support, responsible resource sharing",
        romanticNeeds = listOf("Financial security together", "Responsible money partnership", "Long-term stability", "Practical resources"),
        idealPartnerTraits = listOf("Financially responsible", "Good with money", "Long-term focused", "Practical"),
        relationshipChallenges = listOf("Money anxiety", "Over-controlling finances", "Fear of spending", "Work obsession"),
        dealbreakers = listOf("Financial irresponsibility", "Reckless spending", "No savings", "Financial dependency")
    )

    private fun capricorn3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 3,

        strengths = listOf("Practical communication", "Disciplined thinking", "Responsible learning", "Structured speech", "Mature perspective"),
        challenges = listOf("Overly serious communication", "Pessimistic thinking", "Difficulty with light conversation", "Rigid mindset"),
        motivations = listOf("Practical knowledge", "Responsible communication", "Structured learning", "Purposeful speech"),
        talents = listOf("Professional communication", "Practical problem-solving", "Structured teaching", "Responsible messaging"),
        coreTraits = listOf("Serious communicator", "Practical thinker", "Disciplined learner", "Reserved speaker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through practical communication, disciplined learning, responsible speech",

        careerFields = listOf("Professional writing", "Business communication", "Technical writing", "Corporate training", "Structured education", "Professional speaking"),
        businessIdeas = listOf("Business communication consulting", "Professional development training", "Corporate writing services", "Structured learning platform", "Practical coaching", "Professional newsletter"),
        workStyle = "Disciplined communication, practical messaging, structured dialogue",
        idealWorkEnvironment = "Professional communication setting, structured learning environment, respected voice",
        leadershipStyle = "Leads through practical wisdom and disciplined communication",

        loveStyle = "Communicates love practically, serious conversations, responsible dialogue",
        romanticNeeds = listOf("Meaningful conversation", "Practical communication", "Respectful dialogue", "Mature discussion"),
        idealPartnerTraits = listOf("Good communicator", "Mature", "Practical thinker", "Responsible speaker"),
        relationshipChallenges = listOf("Over-serious talk", "Difficulty with small talk", "Pessimistic communication"),
        dealbreakers = listOf("Immature communication", "Irresponsible speech", "Lack of depth", "Frivolous conversation")
    )

    private fun capricorn4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 4,

        strengths = listOf("Responsible parenting", "Structured home", "Practical family", "Disciplined roots", "Stable foundation"),
        challenges = listOf("Cold family environment", "Overly strict upbringing", "Difficulty expressing family love", "Work-home imbalance"),
        motivations = listOf("Family stability", "Home security", "Responsible roots", "Practical foundation"),
        talents = listOf("Home management", "Responsible nurturing", "Practical parenting", "Stable foundation building"),
        coreTraits = listOf("Responsible parent", "Structured home-maker", "Practical nurturer", "Disciplined roots"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through responsible home, structured family, practical roots",

        careerFields = listOf("Real estate management", "Home-based business", "Family counseling", "Estate management", "Home administration", "Family business"),
        businessIdeas = listOf("Home management consulting", "Family business coaching", "Practical parenting services", "Real estate investment", "Home organization", "Family legacy planning"),
        workStyle = "Works from stable home base, responsible domestic management, structured family life",
        idealWorkEnvironment = "Home-based professional setting, stable domestic foundation, respected family structure",
        leadershipStyle = "Leads family through responsibility, discipline, and practical wisdom",

        loveStyle = "Nurtures through responsibility, practical support, stable home creation, disciplined care",
        romanticNeeds = listOf("Stable home", "Responsible partnership", "Long-term family planning", "Practical domestic life"),
        idealPartnerTraits = listOf("Family-oriented", "Responsible parent", "Home-stable", "Practically nurturing"),
        relationshipChallenges = listOf("Emotional coldness at home", "Over-strict parenting", "Work-home imbalance"),
        dealbreakers = listOf("Domestic irresponsibility", "Unstable home life", "Immature parenting", "No family commitment")
    )

    private fun capricorn5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 5,

        strengths = listOf("Disciplined creativity", "Responsible romance", "Practical self-expression", "Mature play", "Structured artistry"),
        challenges = listOf("Difficulty having fun", "Overly serious romance", "Work-over-play mentality", "Controlled self-expression"),
        motivations = listOf("Productive creativity", "Responsible romance", "Practical pleasure", "Purposeful play"),
        talents = listOf("Professional creativity", "Structured arts", "Responsible parenting", "Practical self-expression"),
        coreTraits = listOf("Serious creator", "Responsible romantic", "Disciplined artist", "Mature player"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through disciplined creativity, responsible romance, practical pleasure",

        careerFields = listOf("Professional arts", "Creative management", "Structured entertainment", "Child development", "Creative consulting", "Artistic business"),
        businessIdeas = listOf("Creative business consulting", "Structured art services", "Professional entertainment", "Responsible parenting coaching", "Practical creativity training", "Artistic management"),
        workStyle = "Disciplined creativity, productive self-expression, professional artistic approach",
        idealWorkEnvironment = "Professional creative setting, structured artistic environment, respected expression",
        leadershipStyle = "Leads creative projects through discipline and practical vision",

        loveStyle = "Reserved romance, shows love through responsible commitment, practical expressions",
        romanticNeeds = listOf("Serious commitment", "Responsible romance", "Long-term relationship", "Practical love"),
        idealPartnerTraits = listOf("Mature", "Committed", "Responsible", "Serious about relationship"),
        relationshipChallenges = listOf("Difficulty being playful", "Overly serious romance", "Work obsession", "Controlled expression"),
        dealbreakers = listOf("Immaturity", "Casual romance", "Irresponsibility", "Lack of commitment")
    )

    private fun capricorn6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 6,

        strengths = listOf("Disciplined work ethic", "Responsible health", "Structured routines", "Practical service", "Ambitious productivity"),
        challenges = listOf("Workaholic tendencies", "Health anxiety", "Overly rigid routines", "Sacrificing wellness for work"),
        motivations = listOf("Professional excellence", "Health discipline", "Productive routines", "Responsible service"),
        talents = listOf("Structured productivity", "Disciplined health management", "Professional work ethic", "Practical service"),
        coreTraits = listOf("Hard worker", "Disciplined health-seeker", "Structured routine-keeper", "Responsible servant"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through disciplined work, structured health, responsible service",

        careerFields = listOf("Corporate management", "Health administration", "Professional services", "Productivity consulting", "Workplace efficiency", "Health management"),
        businessIdeas = listOf("Productivity coaching", "Workplace efficiency consulting", "Health management services", "Professional development", "Structured wellness programs", "Corporate service business"),
        workStyle = "Highly disciplined, structured routines, ambitious work ethic, responsible service",
        idealWorkEnvironment = "Professional setting, clear hierarchy, structured work, respected service role",
        leadershipStyle = "Leads through work ethic example, disciplined service, and practical efficiency",

        loveStyle = "Shows love through acts of service, practical support, responsible help, disciplined care",
        romanticNeeds = listOf("Productive partnership", "Mutual work support", "Responsible daily life", "Structured routines together"),
        idealPartnerTraits = listOf("Hard-working", "Health-conscious", "Disciplined", "Responsible"),
        relationshipChallenges = listOf("Workaholism", "Rigid routines", "Health anxiety", "Service burnout"),
        dealbreakers = listOf("Laziness", "Irresponsibility", "Unhealthy habits", "No work ethic")
    )

    private fun capricorn7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 7,

        strengths = listOf("Committed partnerships", "Responsible marriage", "Practical relationships", "Stable unions", "Long-term focus"),
        challenges = listOf("Emotional coldness in partnership", "Choosing partners for status", "Overly serious relationships", "Difficulty being vulnerable"),
        motivations = listOf("Stable marriage", "Respected partnership", "Practical union", "Long-term commitment"),
        talents = listOf("Building lasting partnerships", "Responsible collaboration", "Practical mediation", "Stable relationships"),
        coreTraits = listOf("Committed partner", "Responsible spouse", "Practical collaborator", "Serious about relationships"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through committed partnerships, responsible marriage, stable unions",

        careerFields = listOf("Business partnerships", "Corporate law", "Contract management", "Professional mediation", "Marriage counseling", "Partnership consulting"),
        businessIdeas = listOf("Partnership consulting", "Business collaboration services", "Contract negotiation", "Professional mediation", "Marriage planning services", "Long-term relationship coaching"),
        workStyle = "Professional partnerships, disciplined collaboration, responsible contracts",
        idealWorkEnvironment = "Professional partnership setting, structured collaborations, respected unions",
        leadershipStyle = "Co-leads through responsibility, discipline, and practical partnership",

        loveStyle = "Serious commitment, responsible partnership, practical love, shows devotion through stability",
        romanticNeeds = listOf("Long-term commitment", "Stable relationship", "Mutual respect", "Practical partnership"),
        idealPartnerTraits = listOf("Responsible", "Committed", "Mature", "Professionally successful", "Stable"),
        relationshipChallenges = listOf("Emotional coldness", "Status-focused partner choice", "Work-relationship imbalance"),
        dealbreakers = listOf("Commitment-phobia", "Irresponsibility", "Immaturity", "Instability")
    )

    private fun capricorn8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 8,

        strengths = listOf("Controlled transformation", "Responsible shared resources", "Practical psychology", "Disciplined intimacy", "Stable depth"),
        challenges = listOf("Fear of emotional depth", "Controlling intimacy", "Power struggles over resources", "Difficulty surrendering"),
        motivations = listOf("Controlled transformation", "Financial security through others", "Practical depth", "Responsible intimacy"),
        talents = listOf("Resource management", "Practical psychology", "Disciplined transformation", "Stable intimacy"),
        coreTraits = listOf("Controlled depth", "Responsible sharer", "Practical transformer", "Disciplined intimacy"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotional security through controlled transformation, responsible resources, practical depth",

        careerFields = listOf("Financial planning", "Estate management", "Psychology", "Transformation coaching", "Resource consulting", "Depth work"),
        businessIdeas = listOf("Estate planning service", "Financial transformation consulting", "Psychology practice", "Resource management", "Inheritance consulting", "Depth coaching"),
        workStyle = "Disciplined depth work, responsible resource management, practical transformation",
        idealWorkEnvironment = "Professional depth setting, structured intimacy work, respected transformation role",
        leadershipStyle = "Leads through controlled transformation and responsible resource management",

        loveStyle = "Reserved intimacy, practical depth, shows love through resource sharing, controlled vulnerability",
        romanticNeeds = listOf("Financial stability", "Controlled intimacy", "Practical depth", "Responsible resource sharing"),
        idealPartnerTraits = listOf("Financially responsible", "Emotionally stable", "Mature depth", "Practical intimacy"),
        relationshipChallenges = listOf("Fear of vulnerability", "Controlling resources", "Power struggles", "Emotional coldness"),
        dealbreakers = listOf("Financial irresponsibility", "Emotional chaos", "Shallow intimacy", "Resource recklessness")
    )

    private fun capricorn9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 9,

        strengths = listOf("Practical philosophy", "Disciplined higher education", "Responsible beliefs", "Structured expansion", "Mature worldview"),
        challenges = listOf("Rigid beliefs", "Pessimistic philosophy", "Difficulty with abstract thinking", "Overly practical worldview"),
        motivations = listOf("Practical wisdom", "Structured learning", "Responsible beliefs", "Purposeful expansion"),
        talents = listOf("Practical teaching", "Structured philosophy", "Responsible education", "Disciplined expansion"),
        coreTraits = listOf("Practical philosopher", "Disciplined student", "Responsible teacher", "Structured believer"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through practical philosophy, disciplined education, responsible beliefs",

        careerFields = listOf("Higher education administration", "Professional teaching", "Business philosophy", "Corporate training", "Practical education", "Structured learning"),
        businessIdeas = listOf("Professional education business", "Practical philosophy coaching", "Corporate training services", "Structured learning platform", "Responsible teaching", "Business wisdom consulting"),
        workStyle = "Disciplined learning, practical teaching, structured philosophical approach",
        idealWorkEnvironment = "Professional education setting, structured learning environment, respected teaching role",
        leadershipStyle = "Leads through practical wisdom and disciplined education",

        loveStyle = "Philosophical partnership through practical wisdom, responsible belief sharing, mature worldview",
        romanticNeeds = listOf("Shared practical values", "Responsible beliefs", "Mature philosophy", "Structured growth together"),
        idealPartnerTraits = listOf("Educated", "Practical philosopher", "Responsible believer", "Mature worldview"),
        relationshipChallenges = listOf("Rigid beliefs", "Pessimistic philosophy", "Over-practicality"),
        dealbreakers = listOf("Irresponsible beliefs", "Immaturity", "Reckless expansion", "Lack of education")
    )

    private fun capricorn10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 10,

        strengths = listOf("Professional excellence", "Ambitious career", "Respected authority", "Disciplined success", "Public responsibility"),
        challenges = listOf("Workaholism", "Sacrificing emotions for career", "Overly serious reputation", "Status obsession"),
        motivations = listOf("Professional success", "Public respect", "Career achievement", "Authority position"),
        talents = listOf("Professional leadership", "Career building", "Public responsibility", "Ambitious achievement"),
        coreTraits = listOf("Highly ambitious", "Professionally focused", "Publicly responsible", "Career-driven"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotional security through career success, professional respect, public authority - HOME placement!",

        careerFields = listOf("Executive leadership", "Corporate management", "Government", "Professional authority", "Business leadership", "Public administration"),
        businessIdeas = listOf("Executive coaching empire", "Corporate consulting", "Professional development business", "Leadership training", "Career coaching", "Authority consulting"),
        workStyle = "Highly ambitious, disciplined career builder, responsible professional, authority-seeking",
        idealWorkEnvironment = "Professional setting, clear hierarchy, respected position, advancement opportunities",
        leadershipStyle = "Leads through authority, discipline, responsibility, and professional excellence",

        loveStyle = "Career-focused partnership, practical support, shows love through professional success, power couple",
        romanticNeeds = listOf("Career support", "Professional respect", "Ambitious partnership", "Public stability"),
        idealPartnerTraits = listOf("Professionally successful", "Ambitious", "Respected", "Career-supportive"),
        relationshipChallenges = listOf("Workaholism", "Career before relationship", "Emotional unavailability", "Status focus"),
        dealbreakers = listOf("Career sabotage", "Lack of ambition", "Public embarrassment", "Irresponsibility")
    )

    private fun capricorn11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 11,

        strengths = listOf("Professional friendships", "Responsible groups", "Practical aspirations", "Structured community", "Ambitious goals"),
        challenges = listOf("Difficulty with casual friendships", "Choosing friends for status", "Overly serious social life", "Goal obsession"),
        motivations = listOf("Professional networking", "Ambitious goals", "Responsible community", "Structured aspirations"),
        talents = listOf("Professional networking", "Goal achievement", "Responsible group leadership", "Practical community building"),
        coreTraits = listOf("Professional networker", "Ambitious goal-setter", "Responsible friend", "Structured community member"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotional security through professional friendships, ambitious goals, responsible community",

        careerFields = listOf("Professional networking", "Community management", "Goal coaching", "Professional associations", "Corporate networking", "Group leadership"),
        businessIdeas = listOf("Professional networking platform", "Goal achievement coaching", "Business networking groups", "Professional community building", "Aspiration consulting", "Structured group services"),
        workStyle = "Professional teams, ambitious goals, structured networking, responsible collaboration",
        idealWorkEnvironment = "Professional network, structured community, respected group position, clear goals",
        leadershipStyle = "Leads groups through discipline, responsibility, and practical goal achievement",

        loveStyle = "Professional friendship romance, shows love through goal support, responsible social partnership",
        romanticNeeds = listOf("Ambitious partnership", "Professional social life", "Shared long-term goals", "Respected network"),
        idealPartnerTraits = listOf("Professionally networked", "Ambitious", "Responsible friend", "Goal-oriented"),
        relationshipChallenges = listOf("Status-focused friendships", "Overly serious social life", "Work networking balance"),
        dealbreakers = listOf("Socially irresponsible", "No ambition", "Public embarrassment", "Lack of goals")
    )

    private fun capricorn12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Capricorn",
        houseNumber = 12,

        strengths = listOf("Disciplined spirituality", "Practical healing", "Responsible compassion", "Structured transcendence", "Controlled surrender"),
        challenges = listOf("Fear of losing control spiritually", "Difficulty surrendering", "Rigid spiritual practices", "Work escapism"),
        motivations = listOf("Practical spirituality", "Controlled healing", "Responsible compassion", "Disciplined transcendence"),
        talents = listOf("Structured meditation", "Practical healing", "Responsible service", "Disciplined spirituality"),
        coreTraits = listOf("Practically spiritual", "Controlled healer", "Responsible servant", "Disciplined transcendent"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through disciplined spirituality, practical healing, responsible compassion",

        careerFields = listOf("Spiritual counseling", "Practical healing", "Behind-the-scenes management", "Structured meditation", "Professional service", "Compassionate administration"),
        businessIdeas = listOf("Structured spiritual practice", "Practical healing business", "Professional service organization", "Disciplined meditation center", "Responsible retreat center", "Compassionate consulting"),
        workStyle = "Behind-the-scenes discipline, practical healing work, responsible service, structured spirituality",
        idealWorkEnvironment = "Professional spiritual setting, structured healing environment, respected service role",
        leadershipStyle = "Leads through disciplined compassion and practical spiritual wisdom",

        loveStyle = "Shows love through practical service, responsible compassion, disciplined spiritual support",
        romanticNeeds = listOf("Practical spiritual partnership", "Responsible healing together", "Structured compassion", "Controlled intimacy"),
        idealPartnerTraits = listOf("Practically spiritual", "Responsible healer", "Disciplined compassion", "Mature service"),
        relationshipChallenges = listOf("Difficulty surrendering", "Controlled spirituality", "Fear of vulnerability"),
        dealbreakers = listOf("Spiritual chaos", "Irresponsible compassion", "Lack of discipline", "Emotional messiness")
    )
}
