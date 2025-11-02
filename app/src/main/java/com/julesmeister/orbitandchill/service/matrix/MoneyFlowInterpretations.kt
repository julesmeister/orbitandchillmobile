package com.julesmeister.orbitandchill.service.matrix

/**
 * Money Flow (Position K) - How abundance shows up in your life
 * Your relationship with money, wealth, and material success
 */
object MoneyFlowInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> "Money comes when you LEAD. You're not built to work for someone else forever—you make bank when you're in charge. Freelance, entrepreneurship, or leadership roles? That's where your money flows. Stop playing small; your wallet agrees."

            2 -> "Your money comes through RELATIONSHIPS and partnerships. Collaboration pays better than going solo. You earn when you're helping others, creating connections, or working with people. Network = net worth for you."

            3 -> "Money loves your CREATIVITY. Whether it's content creation, arts, communication, or entertainment—you profit from your expressive talents. Boring 9-5? Your bank account sleeps. Creative projects? Cha-ching!"

            4 -> "You build wealth SLOWLY and STEADILY. Real estate, long-term investments, or building a business brick by brick—that's your path. Get-rich-quick schemes? Not your vibe. You're playing the long game and winning."

            5 -> "Money comes through VARIETY and CHANGE. Multiple income streams, side hustles, or careers that offer travel and freedom—that's your flow. Stuck in one lane? Your abundance gets blocked. Diversify everything."

            6 -> "You earn through BEAUTY, harmony, and relationships. Design, counseling, hospitality, luxury goods, or anything that makes life more beautiful—that's your money maker. You sell the experience, not just the product."

            7 -> "Your wealth comes from KNOWLEDGE and expertise. Consulting, coaching, research, or specialized skills—people pay you for what you KNOW. The more you study and master your craft, the more you earn. Your brain is your biggest asset."

            8 -> "POWER and AMBITION drive your money flow. You're meant for high-level positions, executive roles, or owning your empire. Small money doesn't interest you—you're here for the BIG deals. Think bigger; your bank account will follow."

            9 -> "Money comes when you TEACH, guide, or serve humanity. Non-profit work, education, spiritual services, or global impact—you earn by making the world better. Pure greed blocks your flow; purpose unlocks it."

            10 -> "Your finances are like a WHEEL—ups and downs are normal for you. Sometimes it rains, sometimes it pours. You make money through taking calculated risks and trusting timing. Rigid financial plans stress you out. Go with the flow."

            11 -> "You earn through JUSTICE, fairness, and balance. Law, mediation, ethical businesses, or advocacy work—you profit when you're doing what's RIGHT. Shady money feels dirty to you. Integrity IS your abundance strategy."

            12 -> "Money comes when you LET GO of control. Passive income, investments, or spiritual work—you earn by surrendering the hustle. Over-working blocks your flow. Trust, release, and watch abundance find you."

            13 -> "You make money through TRANSFORMATION. Therapy, coaching, death care, renovation, or helping people through transitions—you profit from change. Shallow work doesn't pay you well. Deep transformation? That's your goldmine."

            14 -> "BALANCE creates your wealth. You need work-life harmony to make money flow. Burnout blocks abundance; moderation attracts it. You do well with steady income plus side hustles. Too much or too little? Both mess with your money."

            15 -> "You earn through INFLUENCE, marketing, or material goods. Sales, luxury products, or industries dealing with desire and pleasure—that's your money lane. You understand what people WANT and profit from it."

            16 -> "Money comes through BREAKTHROUGHS and innovation. You make bank when you're disrupting, revolutionizing, or breaking old systems. Traditional career paths might crash and burn, but that's when your real wealth begins. Embrace the chaos."

            17 -> "Your abundance flows through INSPIRATION and hope. Motivational work, creative projects, or anything that uplifts people—that's your money source. Cynical work dries up your finances. Stay true to your optimistic vision."

            18 -> "Money comes from INTUITION and mystery. Psychic work, creative arts, healing, or anything dealing with the subconscious—you profit from the unseen. Logic-based careers confuse your cash flow. Trust your gut; it knows where the money is."

            19 -> "SUCCESS and VISIBILITY attract your wealth. The more you shine, the more you earn. Personal branding, public-facing work, or anything where you're the star—that's your money move. Hiding your light = broke. Shining bright = paid."

            20 -> "You make money through COMPLETION and mastery. Finishing projects, bringing things full circle, or being the expert people come to at the END of their journey—that's your flow. You're paid for results, not potential."

            21 -> "Money flows ABUNDANTLY when you're living your purpose. You can succeed in almost anything, but you earn MOST when you're aligned with your soul's mission. Chase money for money's sake? It runs. Chase your dreams? Money chases you."

            22 -> "Your finances are UNPREDICTABLE but somehow always work out. You make money in unexpected ways, through spontaneous opportunities, or by taking leaps of faith. Rigid budgets stress you out. Trust your journey—abundance finds the brave."

            else -> "Your money path is unique. Trust your instincts about wealth—they'll guide you to abundance."
        }
    }

    fun getKeywords(arcana: Int): List<String> {
        return when (arcana) {
            1 -> listOf("Leadership Pays", "Entrepreneur Energy", "Boss Money", "Independent Wealth")
            2 -> listOf("Partnership Profit", "Collaborative Cash", "Network Wealth", "Team Money")
            3 -> listOf("Creative Income", "Expression Pays", "Content Cash", "Artistic Wealth")
            4 -> listOf("Long-term Wealth", "Build Slowly", "Real Estate", "Stable Income")
            5 -> listOf("Multiple Streams", "Variety Pays", "Freedom Money", "Side Hustle Queen")
            6 -> listOf("Beauty Profit", "Luxury Sales", "Relationship Cash", "Harmony Wealth")
            7 -> listOf("Knowledge = $$$", "Expert Income", "Consultant Cash", "Wisdom Wealth")
            8 -> listOf("Power Money", "Executive Pay", "Big Deals", "Authority Income")
            9 -> listOf("Purpose Profit", "Teaching Pay", "Service Wealth", "Wisdom Income")
            10 -> listOf("Ups and Downs", "Risk Rewards", "Timing Wealth", "Wheel of Fortune")
            11 -> listOf("Fair Pay", "Justice Income", "Ethical Wealth", "Integrity Profit")
            12 -> listOf("Passive Income", "Surrender Wealth", "Let Go Profit", "Flow Money")
            13 -> listOf("Transformation Pay", "Deep Work $$$", "Change Profit", "Rebirth Wealth")
            14 -> listOf("Balanced Income", "Steady + Extra", "Harmony Wealth", "Moderate Flow")
            15 -> listOf("Influence Money", "Sales Master", "Desire Profit", "Marketing Wealth")
            16 -> listOf("Breakthrough Cash", "Innovation Pay", "Disruptor Wealth", "Revolutionary $$$")
            17 -> listOf("Inspiration Income", "Hope Profit", "Visionary Wealth", "Dream Money")
            18 -> listOf("Intuitive Cash", "Mystery Profit", "Psychic Income", "Creative Wealth")
            19 -> listOf("Success Money", "Visibility Pays", "Shine Bright $$$", "Star Income")
            20 -> listOf("Completion Pay", "Mastery Wealth", "Expert Income", "Result Money")
            21 -> listOf("Abundant AF", "Purpose Profit", "Dream Wealth", "Soul Income")
            22 -> listOf("Unexpected Money", "Leap-of-Faith Cash", "Spontaneous Wealth", "Trust Funds")
            else -> listOf("Unique Flow", "Your Way", "Personal Abundance", "Special Income")
        }
    }
}
