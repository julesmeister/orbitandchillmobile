package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Pisces Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Pisces: Mutable Water - Intuitive, compassionate, dreamy, spiritual, creative
 *
 * Moon in Pisces = Deeply empathic, emotionally sensitive, intuitive feelings, spiritual nurturing
 */
object MoonInPiscesAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> pisces1stHouse()
            2 -> pisces2ndHouse()
            3 -> pisces3rdHouse()
            4 -> pisces4thHouse()
            5 -> pisces5thHouse()
            6 -> pisces6thHouse()
            7 -> pisces7thHouse()
            8 -> pisces8thHouse()
            9 -> pisces9thHouse()
            10 -> pisces10thHouse()
            11 -> pisces11thHouse()
            12 -> pisces12thHouse()
            else -> null
        }
    }

    private fun pisces1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 1,

        strengths = listOf("Deep empathy", "Intuitive nature", "Compassionate presence", "Creative sensitivity", "Spiritual awareness"),
        challenges = listOf("Overly sensitive", "Boundary issues", "Escapist tendencies", "Emotional overwhelm"),
        motivations = listOf("Spiritual connection", "Compassionate service", "Creative expression", "Emotional unity"),
        talents = listOf("Psychic intuition", "Artistic creativity", "Compassionate healing", "Emotional attunement"),
        coreTraits = listOf("Empathic", "Dreamy", "Intuitive", "Sensitive", "Compassionate"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Identity centered on empathy, intuition, compassion, and spiritual sensitivity",

        careerFields = listOf("Healing arts", "Creative arts", "Spiritual counseling", "Music", "Psychology", "Nonprofit work"),
        businessIdeas = listOf("Healing practice", "Spiritual coaching", "Creative arts business", "Compassionate services", "Intuitive consulting", "Artistic healing"),
        workStyle = "Intuitive, compassionate, needs emotional work, creative approach, spiritually aligned",
        idealWorkEnvironment = "Compassionate, spiritually aligned, creative freedom, healing-focused, gentle",
        leadershipStyle = "Leads through compassion, intuition, spiritual wisdom, and empathic understanding",

        loveStyle = "Deeply romantic, emotionally merged, compassionate, idealizes partner, unconditional love",
        romanticNeeds = listOf("Emotional fusion", "Spiritual connection", "Compassionate understanding", "Romantic idealism"),
        idealPartnerTraits = listOf("Compassionate", "Spiritually aware", "Emotionally deep", "Romantic"),
        relationshipChallenges = listOf("Boundary issues", "Over-idealization", "Emotional overwhelm", "Escapism together"),
        dealbreakers = listOf("Cruelty", "Emotional coldness", "Materialism only", "Spiritual closed-mindedness")
    )

    private fun pisces2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 2,

        strengths = listOf("Intuitive finances", "Compassionate giving", "Creative income", "Spiritual resources", "Generous nature"),
        challenges = listOf("Financial boundaries issues", "Overspending on dreams", "Money illusions", "Difficulty with practical finances"),
        motivations = listOf("Spiritual abundance", "Compassionate sharing", "Creative earning", "Emotional security through faith"),
        talents = listOf("Intuitive investments", "Creative monetization", "Healing income", "Spiritual resource management"),
        coreTraits = listOf("Generous spender", "Intuitive earner", "Compassionate with money", "Dreamy about finances"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through compassionate finances, intuitive resources, spiritual abundance",

        careerFields = listOf("Healing income", "Creative arts sales", "Spiritual services", "Compassionate industries", "Music income", "Nonprofit work"),
        businessIdeas = listOf("Healing services business", "Spiritual products", "Creative arts sales", "Compassionate consulting", "Intuitive coaching", "Artistic ventures"),
        workStyle = "Earns through compassion, creative income, spiritual services, intuitive approaches",
        idealWorkEnvironment = "Compassionate earning, creative income streams, spiritual abundance, generous sharing",
        leadershipStyle = "Leads through compassionate resource management and spiritual abundance mindset",

        loveStyle = "Shows love through generous gifts, compassionate sharing, spiritual abundance together",
        romanticNeeds = listOf("Financial compassion", "Generous sharing", "Spiritual resources", "Dreamy abundance"),
        idealPartnerTraits = listOf("Compassionate with money", "Spiritually abundant", "Generous", "Creative earner"),
        relationshipChallenges = listOf("Financial boundaries", "Overspending on romance", "Money illusions", "Impractical sharing"),
        dealbreakers = listOf("Financial cruelty", "Greed", "Materialistic only", "No compassionate giving")
    )

    private fun pisces3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 3,

        strengths = listOf("Intuitive communication", "Poetic expression", "Compassionate listening", "Creative writing", "Spiritual messaging"),
        challenges = listOf("Confused thinking", "Difficulty with facts", "Overly vague communication", "Emotional thinking"),
        motivations = listOf("Spiritual communication", "Compassionate dialogue", "Creative expression", "Intuitive connection"),
        talents = listOf("Poetic writing", "Intuitive understanding", "Compassionate speech", "Creative storytelling"),
        coreTraits = listOf("Poetic communicator", "Intuitive thinker", "Compassionate listener", "Dreamy speaker"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through intuitive communication, poetic expression, compassionate dialogue",

        careerFields = listOf("Creative writing", "Spiritual teaching", "Poetry", "Music communication", "Compassionate journalism", "Intuitive counseling"),
        businessIdeas = listOf("Spiritual writing", "Poetic content creation", "Intuitive communication coaching", "Creative messaging", "Compassionate storytelling", "Artistic expression"),
        workStyle = "Intuitive communication, poetic expression, compassionate dialogue, creative messaging",
        idealWorkEnvironment = "Creative communication freedom, spiritual dialogue, compassionate listening space, artistic expression",
        leadershipStyle = "Leads through compassionate communication and intuitive understanding",

        loveStyle = "Communicates love poetically, intuitive understanding, compassionate listening, romantic expressions",
        romanticNeeds = listOf("Poetic communication", "Intuitive understanding", "Compassionate dialogue", "Spiritual connection"),
        idealPartnerTraits = listOf("Good listener", "Poetically expressive", "Compassionate communicator", "Spiritually aware"),
        relationshipChallenges = listOf("Vague communication", "Emotional thinking", "Difficulty with direct talk", "Confused messaging"),
        dealbreakers = listOf("Harsh communication", "Lack of empathy", "Purely logical", "No poetic appreciation")
    )

    private fun pisces4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 4,

        strengths = listOf("Compassionate home", "Spiritual roots", "Healing family environment", "Creative domestic life", "Intuitive nurturing"),
        challenges = listOf("Boundary issues at home", "Chaotic family", "Escapist home life", "Overly merged with family"),
        motivations = listOf("Peaceful sanctuary", "Spiritual home", "Compassionate family", "Healing domestic life"),
        talents = listOf("Creating sanctuary", "Spiritual parenting", "Compassionate nurturing", "Healing home environment"),
        coreTraits = listOf("Compassionate parent", "Spiritual home-maker", "Intuitive nurturer", "Healing family member"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through compassionate home, spiritual roots, healing family environment",

        careerFields = listOf("Home healing", "Spiritual home services", "Family therapy", "Compassionate parenting coaching", "Home sanctuary design", "Healing domestic work"),
        businessIdeas = listOf("Home sanctuary consulting", "Spiritual home products", "Healing family services", "Compassionate parenting", "Intuitive home design", "Sanctuary creation"),
        workStyle = "Works from peaceful home sanctuary, spiritual domestic base, compassionate family support",
        idealWorkEnvironment = "Home-based healing work, spiritual domestic setting, compassionate family environment, peaceful sanctuary",
        leadershipStyle = "Leads family through compassion, spiritual values, and intuitive nurturing",

        loveStyle = "Nurtures compassionately, creates spiritual home together, healing family environment, unconditional domestic love",
        romanticNeeds = listOf("Peaceful home sanctuary", "Spiritual domestic life", "Compassionate family", "Healing environment"),
        idealPartnerTraits = listOf("Compassionate parent", "Spiritually home-focused", "Healing presence", "Sanctuary creator"),
        relationshipChallenges = listOf("Home boundaries", "Family enmeshment", "Domestic escapism", "Chaotic home life"),
        dealbreakers = listOf("Harsh home environment", "No spiritual values", "Cruel parenting", "Materialistic home only")
    )

    private fun pisces5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 5,

        strengths = listOf("Deeply creative", "Romantic idealism", "Compassionate self-expression", "Spiritual artistry", "Intuitive playfulness"),
        challenges = listOf("Romanticizing excessively", "Creative escapism", "Unrealistic expectations in romance", "Boundary issues with children"),
        motivations = listOf("Creative transcendence", "Romantic idealism", "Spiritual expression", "Compassionate play"),
        talents = listOf("Artistic genius", "Spiritual creativity", "Compassionate parenting", "Romantic expression"),
        coreTraits = listOf("Deeply creative", "Romantic idealist", "Spiritually expressive", "Compassionate player"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through creative transcendence, romantic idealism, spiritual self-expression",

        careerFields = listOf("Arts", "Music", "Spiritual creativity", "Healing arts", "Romantic arts", "Compassionate entertainment"),
        businessIdeas = listOf("Artistic healing", "Spiritual creative services", "Music therapy business", "Romantic arts", "Compassionate entertainment", "Creative healing"),
        workStyle = "Creatively inspired, spiritually expressive, compassionate artistic approach, romantic vision",
        idealWorkEnvironment = "Creatively free, spiritually inspiring, compassionate arts setting, romantic atmosphere",
        leadershipStyle = "Leads creative projects through spiritual vision and compassionate inspiration",

        loveStyle = "Deeply romantic, idealizes love, emotionally merged, compassionate romance, unconditional love",
        romanticNeeds = listOf("Romantic idealism", "Spiritual connection", "Emotional fusion", "Creative romance"),
        idealPartnerTraits = listOf("Romantic idealist", "Spiritually creative", "Compassionate lover", "Artistically sensitive"),
        relationshipChallenges = listOf("Over-idealization", "Romantic escapism", "Unrealistic expectations", "Boundary loss"),
        dealbreakers = listOf("Unromantic", "Cruel", "Materialistic only", "Emotionally closed")
    )

    private fun pisces6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 6,

        strengths = listOf("Compassionate service", "Intuitive health", "Spiritual wellness", "Healing work ethic", "Selfless routines"),
        challenges = listOf("Martyrdom in service", "Health escapism", "Boundary issues at work", "Chaotic routines"),
        motivations = listOf("Selfless service", "Spiritual healing", "Compassionate work", "Intuitive wellness"),
        talents = listOf("Healing service", "Intuitive health practices", "Compassionate work", "Spiritual wellness"),
        coreTraits = listOf("Selfless servant", "Intuitive healer", "Compassionate worker", "Spiritual wellness-seeker"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through compassionate service, intuitive health, spiritual wellness",

        careerFields = listOf("Healing professions", "Spiritual wellness", "Compassionate service", "Intuitive health", "Nonprofit work", "Caring professions"),
        businessIdeas = listOf("Healing practice", "Spiritual wellness business", "Compassionate service org", "Intuitive health coaching", "Holistic healing", "Selfless service"),
        workStyle = "Compassionate service, intuitive work approach, spiritual wellness focus, selfless dedication",
        idealWorkEnvironment = "Healing-focused workplace, spiritual wellness setting, compassionate service organization, intuitive health",
        leadershipStyle = "Leads through selfless service and compassionate healing approach",

        loveStyle = "Shows love through selfless service, healing care, compassionate support, intuitive help",
        romanticNeeds = listOf("Mutual healing", "Compassionate care", "Spiritual wellness together", "Selfless service"),
        idealPartnerTraits = listOf("Compassionate caregiver", "Health-conscious", "Spiritually well", "Selflessly serving"),
        relationshipChallenges = listOf("Martyrdom", "Over-serving partner", "Health boundaries", "Work enmeshment"),
        dealbreakers = listOf("Selfishness", "Cruelty", "Health neglect", "No compassion")
    )

    private fun pisces7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 7,

        strengths = listOf("Deeply compassionate partnerships", "Spiritual unions", "Unconditional love", "Intuitive relating", "Healing relationships"),
        challenges = listOf("Losing self in partnership", "Idealizing partner excessively", "Boundary dissolution", "Martyrdom in marriage"),
        motivations = listOf("Spiritual union", "Unconditional love", "Compassionate partnership", "Healing marriage"),
        talents = listOf("Unconditional loving", "Spiritual partnership", "Compassionate relating", "Intuitive connection"),
        coreTraits = listOf("Unconditionally loving partner", "Spiritually merged", "Compassionate spouse", "Intuitively relating"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through spiritual unions, unconditional love, compassionate partnerships",

        careerFields = listOf("Relationship healing", "Spiritual counseling", "Compassionate mediation", "Couples therapy", "Partnership coaching", "Healing relationships"),
        businessIdeas = listOf("Spiritual relationship coaching", "Healing partnership services", "Compassionate mediation", "Unconditional love coaching", "Intuitive couples therapy", "Spiritual union consulting"),
        workStyle = "Compassionate collaboration, spiritual partnerships, intuitive teamwork, healing relationships",
        idealWorkEnvironment = "Healing partnership setting, spiritual collaboration, compassionate teamwork, intuitive unions",
        leadershipStyle = "Co-leads through compassion, spiritual vision, and unconditional partnership",

        loveStyle = "Unconditional love, spiritually merged, compassionate partnership, emotional fusion, idealistic marriage",
        romanticNeeds = listOf("Spiritual union", "Unconditional acceptance", "Emotional fusion", "Compassionate partnership"),
        idealPartnerTraits = listOf("Spiritually aware", "Compassionate", "Emotionally deep", "Unconditionally loving"),
        relationshipChallenges = listOf("Boundary dissolution", "Over-idealization", "Martyrdom", "Losing self in partner"),
        dealbreakers = listOf("Cruelty", "Emotional coldness", "Materialism only", "Lack of spirituality")
    )

    private fun pisces8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 8,

        strengths = listOf("Spiritual transformation", "Intuitive psychology", "Compassionate healing", "Transcendent intimacy", "Psychic depth"),
        challenges = listOf("Overwhelming emotional depth", "Escapism through transformation", "Boundary loss in intimacy", "Fear of materiality"),
        motivations = listOf("Spiritual rebirth", "Transcendent intimacy", "Compassionate transformation", "Psychic healing"),
        talents = listOf("Psychic abilities", "Spiritual healing", "Intuitive psychology", "Transcendent transformation"),
        coreTraits = listOf("Psychically deep", "Spiritually transformative", "Compassionately healing", "Transcendently intimate"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotional security through spiritual transformation, psychic depth, transcendent intimacy",

        careerFields = listOf("Spiritual healing", "Psychology", "Psychic services", "Transformation coaching", "Energy healing", "Depth counseling"),
        businessIdeas = listOf("Psychic healing practice", "Spiritual transformation coaching", "Energy healing business", "Intuitive psychology", "Transcendent therapy", "Compassionate depth work"),
        workStyle = "Intuitive depth work, spiritual transformation approach, psychic healing, compassionate psychology",
        idealWorkEnvironment = "Spiritual healing space, psychic practice setting, transformation center, compassionate depth work",
        leadershipStyle = "Leads through spiritual transformation and psychic healing wisdom",

        loveStyle = "Transcendent intimacy, spiritual sexuality, psychic connection, compassionate depth, soul-merged love",
        romanticNeeds = listOf("Spiritual intimacy", "Psychic connection", "Transcendent sexuality", "Compassionate depth"),
        idealPartnerTraits = listOf("Psychically aware", "Spiritually transformative", "Compassionately deep", "Transcendently intimate"),
        relationshipChallenges = listOf("Boundary loss in intimacy", "Overwhelming emotions", "Escapism together", "Too much merging"),
        dealbreakers = listOf("Spiritual closed-mindedness", "Shallow intimacy", "Emotional cruelty", "Materialistic only")
    )

    private fun pisces9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 9,

        strengths = listOf("Spiritual philosophy", "Compassionate beliefs", "Intuitive wisdom", "Transcendent worldview", "Universal love"),
        challenges = listOf("Vague beliefs", "Escapism through philosophy", "Overly idealistic worldview", "Difficulty with practical learning"),
        motivations = listOf("Spiritual truth", "Universal compassion", "Transcendent wisdom", "Mystical exploration"),
        talents = listOf("Spiritual teaching", "Intuitive philosophy", "Compassionate education", "Mystical wisdom"),
        coreTraits = listOf("Spiritual philosopher", "Compassionate teacher", "Intuitive believer", "Mystically wise"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through spiritual philosophy, compassionate beliefs, intuitive wisdom",

        careerFields = listOf("Spiritual teaching", "Philosophy", "Mystical education", "Compassionate higher ed", "Spiritual writing", "Transcendent learning"),
        businessIdeas = listOf("Spiritual education platform", "Mystical teaching business", "Compassionate philosophy coaching", "Intuitive wisdom sharing", "Spiritual retreat teaching", "Transcendent learning"),
        workStyle = "Spiritual teaching approach, compassionate education, intuitive philosophy sharing, mystical wisdom",
        idealWorkEnvironment = "Spiritual education setting, compassionate teaching environment, mystical learning space, transcendent philosophy",
        leadershipStyle = "Leads through spiritual wisdom and compassionate philosophical vision",

        loveStyle = "Spiritual soul connection, universal love, compassionate belief sharing, mystical partnership",
        romanticNeeds = listOf("Spiritual beliefs shared", "Universal love", "Compassionate philosophy", "Mystical connection"),
        idealPartnerTraits = listOf("Spiritually philosophical", "Compassionate teacher", "Intuitive believer", "Mystically wise"),
        relationshipChallenges = listOf("Overly idealistic", "Vague beliefs", "Escapism through philosophy", "Impractical worldview"),
        dealbreakers = listOf("Spiritual closed-mindedness", "Materialistic only", "Cruel beliefs", "No compassion")
    )

    private fun pisces10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 10,

        strengths = listOf("Compassionate career", "Spiritual reputation", "Healing public image", "Intuitive leadership", "Artistic achievement"),
        challenges = listOf("Career boundaries issues", "Public martyrdom", "Vague professional direction", "Escapism through work"),
        motivations = listOf("Compassionate impact", "Spiritual success", "Healing reputation", "Artistic achievement"),
        talents = listOf("Compassionate leadership", "Spiritual authority", "Healing public service", "Intuitive career building"),
        coreTraits = listOf("Compassionate professional", "Spiritually reputable", "Healing leader", "Intuitively successful"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through compassionate career, spiritual reputation, healing public service",

        careerFields = listOf("Healing professions", "Spiritual leadership", "Arts", "Compassionate organizations", "Nonprofit leadership", "Creative industries"),
        businessIdeas = listOf("Healing business", "Spiritual consulting", "Compassionate organization", "Artistic enterprise", "Intuitive coaching practice", "Creative healing services"),
        workStyle = "Compassionate professional approach, spiritual career path, intuitive leadership, healing work",
        idealWorkEnvironment = "Compassionate organization, spiritual workplace, healing profession, creative industry, nonprofit sector",
        leadershipStyle = "Leads through compassion, spiritual vision, healing presence, and intuitive wisdom",

        loveStyle = "Career compassion partnership, spiritual success together, healing public image support, artistic collaboration",
        romanticNeeds = listOf("Career compassion support", "Spiritual professional values", "Healing work together", "Artistic partnership"),
        idealPartnerTraits = listOf("Compassionate professional", "Spiritually successful", "Healing presence", "Artistically supportive"),
        relationshipChallenges = listOf("Work martyrdom", "Career boundaries", "Vague professional path", "Public escapism"),
        dealbreakers = listOf("Cruel career", "Materialistic only success", "No compassion professionally", "Anti-spiritual work")
    )

    private fun pisces11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 11,

        strengths = listOf("Compassionate friendships", "Spiritual community", "Universal love for humanity", "Intuitive networking", "Healing aspirations"),
        challenges = listOf("Boundary issues with friends", "Idealizing groups", "Martyrdom in community", "Vague aspirations"),
        motivations = listOf("Universal compassion", "Spiritual community", "Healing friendships", "Transcendent aspirations"),
        talents = listOf("Compassionate networking", "Spiritual group leadership", "Healing community building", "Intuitive friendships"),
        coreTraits = listOf("Compassionate friend", "Spiritual networker", "Universal lover", "Healing community member"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through compassionate friendships, spiritual community, universal love",

        careerFields = listOf("Nonprofit work", "Spiritual communities", "Healing organizations", "Compassionate causes", "Arts communities", "Universal service"),
        businessIdeas = listOf("Spiritual community platform", "Healing network organization", "Compassionate cause business", "Intuitive friendship services", "Universal love movement", "Artistic community"),
        workStyle = "Compassionate collaboration, spiritual networking, healing group work, intuitive community building",
        idealWorkEnvironment = "Compassionate organization, spiritual community, healing groups, artistic networks, universal service",
        leadershipStyle = "Leads groups through compassion, spiritual vision, and universal love",

        loveStyle = "Universal friendship love, spiritual community romance, compassionate group connection, healing aspirations together",
        romanticNeeds = listOf("Spiritual friendships", "Compassionate community", "Universal love values", "Healing aspirations"),
        idealPartnerTraits = listOf("Compassionate friend", "Spiritually networked", "Universally loving", "Healing community member"),
        relationshipChallenges = listOf("Friend boundaries", "Group idealization", "Community martyrdom", "Vague shared dreams"),
        dealbreakers = listOf("Cruel to friends", "Selfish values", "Materialistic only", "No compassion for others")
    )

    private fun pisces12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Pisces",
        houseNumber = 12,

        strengths = listOf("Deeply spiritual", "Profound compassion", "Psychic abilities", "Transcendent healing", "Universal love"),
        challenges = listOf("Overwhelming sensitivity", "Escapism tendencies", "Boundary dissolution", "Difficulty with material world"),
        motivations = listOf("Spiritual transcendence", "Universal compassion", "Psychic development", "Healing service"),
        talents = listOf("Psychic intuition", "Spiritual healing", "Compassionate service", "Transcendent meditation"),
        coreTraits = listOf("Deeply psychic", "Spiritually transcendent", "Universally compassionate", "Profoundly healing"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through spiritual transcendence, psychic abilities, universal compassion - HOME placement!",

        careerFields = listOf("Spiritual healing", "Psychic services", "Meditation teaching", "Compassionate service", "Energy healing", "Mystical arts"),
        businessIdeas = listOf("Spiritual healing practice", "Psychic consultation business", "Meditation center", "Compassionate retreat", "Energy healing services", "Mystical teaching"),
        workStyle = "Behind-the-scenes healing, spiritual service, psychic work, compassionate transcendence",
        idealWorkEnvironment = "Spiritual sanctuary, healing retreat, psychic practice space, compassionate service organization, mystical setting",
        leadershipStyle = "Leads through spiritual transcendence, psychic wisdom, and universal compassion",

        loveStyle = "Unconditional universal love, spiritual soul connection, psychic intimacy, transcendent partnership, complete emotional fusion",
        romanticNeeds = listOf("Spiritual transcendence together", "Psychic connection", "Universal love", "Complete soul merger"),
        idealPartnerTraits = listOf("Deeply spiritual", "Psychically aware", "Universally compassionate", "Transcendently loving"),
        relationshipChallenges = listOf("Complete boundary loss", "Overwhelming sensitivity", "Escapism together", "Difficulty with practical life"),
        dealbreakers = listOf("Spiritual closed-mindedness", "Cruelty", "Materialism only", "Emotional coldness")
    )
}
