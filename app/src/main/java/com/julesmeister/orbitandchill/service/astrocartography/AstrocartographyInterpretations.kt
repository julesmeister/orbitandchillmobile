package com.julesmeister.orbitandchill.service.astrocartography

import com.julesmeister.orbitandchill.data.AstroLineType
import com.julesmeister.orbitandchill.data.LineInterpretation
import com.julesmeister.orbitandchill.data.LineTypeInfo

/**
 * Astrocartography Interpretations - Line meaning and recommendations
 * Separated from main service for better organization
 */
object AstrocartographyInterpretations {

    /**
     * Get interpretation for a planetary line
     */
    fun getLineInterpretation(planet: String, lineType: AstroLineType): LineInterpretation {
        val (title, description, recommendation) = when (lineType) {
            AstroLineType.MC -> getMCInterpretation(planet)
            AstroLineType.IC -> getICInterpretation(planet)
            AstroLineType.AC -> getACInterpretation(planet)
            AstroLineType.DC -> getDCInterpretation(planet)
        }
        
        return LineInterpretation(
            planet = planet,
            lineType = lineType,
            title = "$planet ${LineTypeInfo.getShortName(lineType)}",
            description = description,
            recommendation = recommendation
        )
    }

    private fun getMCInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Career Recognition",
                "Your Sun on the MC brings public visibility and leadership opportunities. You're recognized for your authentic self.",
                "Great for career advancement, public roles, and leadership positions."
            )
            "Moon" -> Triple(
                "Public Sensitivity",
                "Your Moon on the MC connects career with emotional needs. Your public image reflects your inner feelings.",
                "Good for caring professions, public service, and nurturing roles."
            )
            "Mercury" -> Triple(
                "Communications Career",
                "Mercury on the MC favors careers involving communication, writing, teaching, or technology.",
                "Excellent for media, teaching, writing, and information-based work."
            )
            "Venus" -> Triple(
                "Artistic Success",
                "Venus on the MC brings charm and artistic ability into your public life. Success through beauty and harmony.",
                "Ideal for arts, design, fashion, beauty industry, and diplomatic roles."
            )
            "Mars" -> Triple(
                "Ambitious Drive",
                "Mars on the MC gives strong ambition and competitive drive in career. You fight for your position.",
                "Good for competitive fields, sports, military, and entrepreneurial ventures."
            )
            "Jupiter" -> Triple(
                "Career Expansion",
                "Jupiter on the MC brings opportunities, growth, and possibly international connections to your career.",
                "Excellent for teaching, publishing, travel-related work, and business expansion."
            )
            "Saturn" -> Triple(
                "Structured Achievement",
                "Saturn on the MC brings responsibility and hard-won success. Career built through discipline over time.",
                "Good for management, administration, established institutions, and senior positions."
            )
            "Uranus" -> Triple(
                "Innovative Career",
                "Uranus on the MC brings uniqueness and innovation to your public life. Unconventional career paths.",
                "Great for technology, innovation, reform, and breaking new ground."
            )
            "Neptune" -> Triple(
                "Inspiring Vision",
                "Neptune on the MC brings imagination and spiritual qualities to career. Inspiring but potentially unclear boundaries.",
                "Good for arts, healing, spirituality, film, and creative fields."
            )
            "Pluto" -> Triple(
                "Transformative Power",
                "Pluto on the MC brings intensity and transformative power to career. Potential for significant impact.",
                "Powerful for research, psychology, transformation work, and positions of influence."
            )
            else -> Triple(
                "Career Significance",
                "This planetary energy influences your career and public standing significantly.",
                "Consider how this planet's qualities manifest in your professional life."
            )
        }
    }

    private fun getICInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Inner Foundation",
                "Sun on the IC strengthens your connection to home and roots. Your identity is grounded in family.",
                "Focus on creating a home that reflects your true self."
            )
            "Moon" -> Triple(
                "Emotional Home",
                "Moon on the IC brings deep emotional needs for security and nurturing at home.",
                "Prioritize emotional comfort and family connections."
            )
            "Mercury" -> Triple(
                "Learning Environment",
                "Mercury on the IC favors a home that supports learning, communication, and intellectual growth.",
                "Create a study space and keep learning materials at home."
            )
            "Venus" -> Triple(
                "Harmonious Home",
                "Venus on the IC brings beauty and harmony to your domestic life. Pleasurable home environment.",
                "Decorate beautifully and create a peaceful sanctuary."
            )
            "Mars" -> Triple(
                "Active Home Life",
                "Mars on the IC brings energy and activity to home life. May work from home or have active household.",
                "Channel energy into home projects and physical activity at home."
            )
            "Jupiter" -> Triple(
                "Generous Home",
                "Jupiter on the IC brings abundance and expansion to family life. Large or welcoming home.",
                "Great for hosting, large family, or creating space for growth."
            )
            "Saturn" -> Triple(
                "Structured Home",
                "Saturn on the IC brings structure and responsibility to home life. Traditional family values.",
                "Focus on building lasting foundations and long-term security."
            )
            "Uranus" -> Triple(
                "Unconventional Home",
                "Uranus on the IC brings uniqueness to home and family. Unconventional living situations.",
                "Embrace unique living arrangements and freedom at home."
            )
            "Neptune" -> Triple(
                "Dreamy Home",
                "Neptune on the IC brings imagination and spirituality to home life. Ethereal home environment.",
                "Create a spiritual sanctuary and allow creative expression at home."
            )
            "Pluto" -> Triple(
                "Transformative Home",
                "Pluto on the IC brings intensity and transformation to family and roots.",
                "Deep healing and transformation can occur through family connections."
            )
            else -> Triple(
                "Home Significance",
                "This planet strongly influences your home life and inner foundation.",
                "Consider how this planetary energy manifests in your domestic sphere."
            )
        }
    }

    private fun getACInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Radiant Self",
                "Sun on the AC makes you shine and attract attention. Your identity is strongly projected outward.",
                "Be yourself fully. Great for leadership and being recognized."
            )
            "Moon" -> Triple(
                "Emotional Presence",
                "Moon on the AC makes you emotionally responsive and nurturing. Others sense your feelings.",
                "Trust your instincts and care for yourself and others."
            )
            "Mercury" -> Triple(
                "Expressive Communication",
                "Mercury on the AC makes you communicative and mentally active. Express yourself readily.",
                "Share your ideas freely. Great for networking and social connections."
            )
            "Venus" -> Triple(
                "Charming Demeanor",
                "Venus on the AC brings charm, grace, and attractiveness. People are drawn to your presence.",
                "Use your natural charm diplomatically. Good for social situations."
            )
            "Mars" -> Triple(
                "Assertive Energy",
                "Mars on the AC brings assertiveness and physical energy. You take initiative and action.",
                "Channel your energy constructively. Good for sports and competitive activities."
            )
            "Jupiter" -> Triple(
                "Expansive Personality",
                "Jupiter on the AC brings optimism and generosity. You appear fortunate and expansive.",
                "Share your enthusiasm and embrace opportunities that come your way."
            )
            "Saturn" -> Triple(
                "Serious Presence",
                "Saturn on the AC brings seriousness and responsibility. You appear mature and reliable.",
                "Build your reputation through integrity and consistent effort."
            )
            "Uranus" -> Triple(
                "Unique Identity",
                "Uranus on the AC makes you appear unique and unconventional. You stand out from the crowd.",
                "Embrace your individuality and don't be afraid to be different."
            )
            "Neptune" -> Triple(
                "Mystical Aura",
                "Neptune on the AC brings a dreamy, mystical quality. You may appear elusive or sensitive.",
                "Develop healthy boundaries while maintaining your intuitive gifts."
            )
            "Pluto" -> Triple(
                "Intense Impact",
                "Pluto on the AC brings intensity and transformative power to your presence.",
                "Use your power wisely. Good for healing and transformation work."
            )
            else -> Triple(
                "Personal Significance",
                "This planet strongly influences your personal expression and how others see you.",
                "Consider how this planetary energy shapes your approach to life."
            )
        }
    }

    private fun getDCInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Partner Recognition",
                "Sun on the DC attracts partners who help you shine or represent your ideal self.",
                "Look for partners who support your self-expression and identity."
            )
            "Moon" -> Triple(
                "Emotional Partnerships",
                "Moon on the DC attracts nurturing partners. Relationships fulfill emotional needs.",
                "Seek partners who provide emotional security and understanding."
            )
            "Mercury" -> Triple(
                "Intellectual Partners",
                "Mercury on the DC attracts communicative, mentally stimulating partners.",
                "Value intellectual connection and good communication in relationships."
            )
            "Venus" -> Triple(
                "Loving Relationships",
                "Venus on the DC attracts loving, harmonious partnerships. Strong desire for beauty in relationships.",
                "Seek beauty, harmony, and mutual appreciation in partnerships."
            )
            "Mars" -> Triple(
                "Dynamic Partnerships",
                "Mars on the DC attracts active, assertive partners. Relationships have energy and passion.",
                "Balance independence with partnership. Good for working partnerships."
            )
            "Jupiter" -> Triple(
                "Beneficial Partners",
                "Jupiter on the DC attracts fortunate, expansive partners. Relationships bring growth.",
                "Look for partners who expand your horizons and bring opportunities."
            )
            "Saturn" -> Triple(
                "Committed Partnerships",
                "Saturn on the DC attracts serious, mature partners or brings lessons through relationships.",
                "Build lasting commitments with responsible, reliable partners."
            )
            "Uranus" -> Triple(
                "Unconventional Partners",
                "Uranus on the DC attracts unique, unconventional partners. Relationships may be unusual.",
                "Embrace freedom and uniqueness in partnerships."
            )
            "Neptune" -> Triple(
                "Idealized Partners",
                "Neptune on the DC attracts romantic, spiritual partners. May idealize relationships.",
                "Maintain clear vision while appreciating the spiritual connection."
            )
            "Pluto" -> Triple(
                "Transformative Partners",
                "Pluto on the DC attracts intense, transformative partners. Deep, powerful relationships.",
                "Embrace depth and transformation through significant relationships."
            )
            else -> Triple(
                "Partnership Significance",
                "This planet strongly influences your relationships and what you seek in others.",
                "Consider how this planetary energy manifests in your partnerships."
            )
        }
    }
}
