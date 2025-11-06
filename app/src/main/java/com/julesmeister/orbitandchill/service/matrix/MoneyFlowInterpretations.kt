package com.julesmeister.orbitandchill.service.matrix

/**
 * Money Flow (Position K) - How abundance shows up in your life
 * Your relationship with money, wealth, and material success
 */
object MoneyFlowInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> """Money comes when you LEAD. You're not built to work for someone else forever—you make bank when you're in charge.

BEST PATHS: Entrepreneur (any industry), CEO/founder, freelance consultant, independent contractor, franchise owner, sales director, personal trainer with own studio, real estate agent/broker, business coach, motivational speaker, project lead who runs teams, creative director, clinic/practice owner (medical, dental, legal), restaurant/bar owner, contractor (construction, design, etc.), talent agent, brand strategist, influencer with own product line.

ALTERNATIVE INCOME: Online course creator, coaching programs, affiliate marketing empire, dropshipping business, Amazon FBA, consulting packages, productized services, licensing your methods/systems.

INDUSTRIES: Any industry where you can be THE BOSS - tech startups, real estate, business coaching, personal training, direct sales, management consulting, creative agencies, medical/dental practices, law firms, restaurants, construction, e-commerce, coaching/consulting."""

            2 -> """Your money comes through RELATIONSHIPS and partnerships. Collaboration pays better than going solo. You earn when you're helping others and creating connections.

BEST PATHS: Business partnerships (co-founders), matchmaking/dating services, HR specialist/recruiter, couples/relationship therapist, wedding planner, real estate team partner, franchise partnerships, collaborative consulting, networking coordinator, community manager, relationship coach, family mediator, doula/birth support, grief counselor, social worker, customer success manager, account manager, collaboration facilitator, co-working space manager, joint venture broker.

ALTERNATIVE INCOME: Referral programs, affiliate partnerships, joint ventures with profit splits, MLM/network marketing (if done ethically), partnership brokering, introduction fees, collaboration coaching.

INDUSTRIES: Wedding/event planning, relationship coaching, recruiting/HR, mediation/conflict resolution, business partnerships, social platforms, co-working spaces, therapy/counseling, community building, networking events, referral services."""

            3 -> """Money loves your CREATIVITY. Whether it's content creation, arts, communication, or entertainment—you profit from your expressive talents. Boring 9-5? Your bank account sleeps.

BEST PATHS: Content creator (YouTube/TikTok/Instagram), artist (painter, sculptor, digital), writer/author/blogger, social media manager, graphic designer, video editor, photographer, podcaster, musician/producer, fashion designer, jewelry maker, creative director, copywriter, brand designer, illustrator, animator, voice actor, comedian, event designer, makeup artist, tattoo artist, UX/UI designer, game designer, comic artist, calligrapher.

ALTERNATIVE INCOME: Sell art/designs on Etsy/Redbubble, NFTs, stock photos/videos, Patreon/Ko-fi subscriptions, commissioned work, design templates, digital products, art prints, merchandise, sponsored content, ad revenue, freelance gigs.

INDUSTRIES: Digital media, entertainment, advertising, publishing, fashion, performing arts, influencer marketing, creative agencies, design studios, art galleries, music industry, film/TV, gaming, e-commerce (creative products)."""

            4 -> """You build wealth SLOWLY and STEADILY. Real estate, long-term investments, or building a business brick by brick—that's your path. Get-rich-quick schemes? Not your vibe.

BEST PATHS: Real estate investor/landlord, property manager, architect, accountant/CPA, financial planner, construction business owner, contractor, agricultural business (farming, ranching), wealth management advisor, estate planner, property developer, land investor, mortgage broker, building inspector, appraiser, traditional banker, insurance agent, tax specialist, bookkeeper, property flipper (long-term), storage facility owner, warehouse owner.

ALTERNATIVE INCOME: Rental properties, land investment, dividend stocks, index funds, real estate crowdfunding, farmland investment, REITs, buy-and-hold real estate, equipment rentals.

INDUSTRIES: Real estate, construction, agriculture/farming, banking, insurance, traditional finance, property development, manufacturing, accounting, estate planning, land development."""

            5 -> """Money comes through VARIETY and CHANGE. Multiple income streams, side hustles, or careers that offer travel and freedom—that's your flow. Stuck in one lane? Your abundance gets blocked.

BEST PATHS: Travel blogger/vlogger, import/export business, freelance journalist, tour guide, translator/interpreter, international consultant, flight attendant, travel agent, digital nomad (any field), location-independent freelancer, Airbnb host, travel photographer, teaching English abroad, international sales, logistics coordinator, cultural liaison, language teacher, adventure guide, cruise ship worker, international recruiter, expat consultant, multi-business owner (3+ ventures).

ALTERNATIVE INCOME: Run 5+ side hustles simultaneously, dropshipping from multiple countries, international arbitrage, travel affiliate programs, selling products from different markets, gig economy (Uber/DoorDash + freelancing + online store), seasonal businesses in different locations.

INDUSTRIES: Travel & tourism, international trade, transportation, logistics, languages, multi-channel retail, digital nomad businesses, import/export, hospitality, adventure tourism, expat services, gig economy."""

            6 -> """You earn through BEAUTY, harmony, and relationships. Design, counseling, hospitality, luxury goods—you profit from making life more beautiful. You sell the experience, not just the product.

BEST PATHS: Interior designer, luxury brand consultant, relationship counselor, spa/salon owner, wedding planner, art dealer, hospitality manager, esthetician, makeup artist, hairstylist, boutique owner, jewelry designer, florist, event planner, personal stylist, image consultant, luxury real estate agent, concierge services, relationship coach, sommelier, fine dining manager, art curator, gallery owner, lifestyle brand owner, beauty influencer.

ALTERNATIVE INCOME: Sell aesthetic products (candles, home decor), beauty affiliate marketing, styling services, create luxury experiences, high-end photography, curated subscription boxes, design templates, aesthetic coaching.

INDUSTRIES: Luxury goods, hospitality, beauty & wellness, interior design, art curation, high-end retail, relationship services, event planning, fashion, fine dining, luxury travel, aesthetic brands."""

            7 -> """Your wealth comes from KNOWLEDGE and expertise. Consulting, coaching, research, or specialized skills—people pay you for what you KNOW. Your brain is your biggest asset.

BEST PATHS: Specialized consultant (any niche), technical expert, researcher/scientist, professor/lecturer, executive coach, business analyst, data scientist, specialist doctor (surgeon, specialist), lawyer (expert in niche), subject matter expert, certification instructor, thought leader, expert witness, strategist, SEO specialist, cybersecurity expert, engineer, mastermind facilitator, online course creator (expert level), author (non-fiction expertise).

ALTERNATIVE INCOME: High-ticket consulting (${'$'}10k+ packages), expert courses/masterclasses, speaking fees, licensing your IP, proprietary systems, certification programs you create, research grants, expert advisory boards.

INDUSTRIES: Education, consulting, research institutions, specialized medicine, law, technology expertise, analytics, academic publishing, think tanks, specialized software, expert networks."""

            8 -> """POWER and AMBITION drive your money flow. You're meant for high-level positions, executive roles, or owning your empire. Small money doesn't interest you—you're here for the BIG deals.

BEST PATHS: CEO/founder, business mogul (multiple companies), investment banker, corporate executive (VP/C-suite), empire builder, venture capitalist, angel investor, high-stakes lawyer, political consultant, hedge fund manager, private equity partner, commercial real estate developer, M&A specialist, board director (multiple boards), serial entrepreneur, industry titan, power broker.

ALTERNATIVE INCOME: Large-scale real estate portfolios, investment portfolios (${'$'}millions), equity stakes in companies, board seats with equity, advisory roles for enterprises, speaking fees (${'$'}50k+), book deals.

INDUSTRIES: Finance (investment banking), corporate leadership, private equity, large-scale real estate, mergers & acquisitions, high-level law, political strategy, hedge funds, venture capital."""

            9 -> """Money comes when you TEACH, guide, or serve humanity. Non-profit leadership, education, spiritual services, or global impact—you earn by making the world better. Purpose unlocks your flow.

BEST PATHS: Teacher/professor, spiritual guide/guru, non-profit director/founder, humanitarian worker, life coach, minister/priest/rabbi, wisdom keeper, cultural educator, philosophical writer, social entrepreneur, international aid worker, mentor, chaplain, ethics consultant, sustainability advisor, social impact consultant, grant writer, community organizer, elder care advocate.

ALTERNATIVE INCOME: Speaking at purpose-driven events, purpose-aligned books, grants for social impact, crowdfunding for causes, purpose-driven courses, donation-based work, impact investing returns, teaching abroad.

INDUSTRIES: Education, non-profit sector, spiritual services, humanitarian aid, cultural preservation, philosophy, higher education, global development, social entrepreneurship, sustainability, ethics."""

            10 -> """Your finances are like a WHEEL—ups and downs are normal. You make money through taking calculated risks and trusting timing. Rigid financial plans stress you out. Go with the flow.

BEST PATHS: Day trader/stock trader, professional gambler (poker, sports betting), options trader, crypto trader, opportunity investor, trend forecaster, seasonal business owner (Christmas, summer, etc.), freelancer (feast/famine cycles), crisis turnaround specialist, distressed asset buyer, flip businesses, short-term rental arbitrage, domain flipper, swing trader, gig economy hustler, emergency services contractor.

ALTERNATIVE INCOME: Speculative investments, timing the market, buying low/selling high, seasonal income models, opportunity-based flips, lottery/gambling winnings (yes, really), windfall investments.

INDUSTRIES: Stock market/trading, gambling/casino, venture capital (early/risky), seasonal retail, crisis management, freelance economy, speculative investments, crypto/NFTs, distressed assets."""

            11 -> """You earn through JUSTICE, fairness, and balance. Law, mediation, ethical businesses, or advocacy work—you profit when you're doing what's RIGHT. Integrity IS your abundance strategy.

BEST PATHS: Lawyer (family/civil rights/employment), judge, mediator, arbitrator, HR director, DEI consultant, ethical business consultant, contract negotiator, compliance officer, fairness advocate, labor union rep, ombudsman, title IX coordinator, ethics officer, fair trade business owner, transparent business model creator, B-Corp founder, whistleblower advocate, workers' rights attorney.

ALTERNATIVE INCOME: Mediation fees, arbitration services, ethics consulting, fairness audits, compliance training, ethical investing, fair-trade product sales, transparent business models.

INDUSTRIES: Law, mediation, human rights, ethical consulting, regulatory compliance, contract law, dispute resolution, social justice organizations, fair trade, transparency-focused businesses, DEI."""

            12 -> """Money comes when you LET GO of control. Passive income, investments, or spiritual work—you earn by surrendering the hustle. Over-working blocks your flow. Trust and release.

BEST PATHS: Dividend investor, rental property owner (hire PM), royalty earner (books/music/patents), spiritual healer, energy worker, meditation teacher, retreat facilitator, trust fund manager, licensing income, automated online business, sleep income (courses that sell while you sleep), artist selling prints/NFTs, photographer selling stock, inheritance manager, silent partner in businesses.

ALTERNATIVE INCOME: Fully passive: dividends, rental income (property manager handles it), royalties, automated sales funnels, evergreen courses, print-on-demand, stock photography/video, app revenue, intellectual property licensing.

INDUSTRIES: Passive investments, spiritual healing, retreat centers, royalty-based income (books/music/patents), long-term investments, energy healing, contemplative services, automated businesses."""

            13 -> """You make money through TRANSFORMATION. Therapy, coaching, death care, renovation, or helping people through transitions—you profit from deep change. Shallow work doesn't pay well.

BEST PATHS: Therapist/psychologist, transformation coach, funeral director, embalmer, hospice care, house flipper, bankruptcy lawyer, foreclosure specialist, crisis counselor, divorce mediator, addiction counselor, rehab specialist, life transition coach, midlife crisis coach, career change consultant, identity coach, shadow work facilitator, grief counselor, end-of-life doula, estate liquidator.

ALTERNATIVE INCOME: High-ticket transformation programs, intensive retreats, crisis intervention fees, property transformation (flipping), helping people through major life changes (charge premium).

INDUSTRIES: Mental health, death care (funeral homes/cremation), home renovation/flipping, bankruptcy services, crisis counseling, rehabilitation, transformation coaching, hospice, divorce services, addiction treatment."""

            14 -> """BALANCE creates your wealth. You need work-life harmony to make money flow. Burnout blocks abundance. You do well with steady income PLUS side hustles. Moderation attracts money.

BEST PATHS: Part-time W2 job + side business, health & wellness coach, work-life balance consultant, yoga instructor (part-time), holistic practitioner, balanced portfolio investor, part-time employee + rental income, wellness blogger + corporate job, fitness instructor + stable income, integrative health practitioner, life balance coach, hybrid work consultant, wellness program designer.

ALTERNATIVE INCOME: Steady paycheck + one profitable side hustle, balanced investment portfolio (stocks + real estate), teaching part-time + freelancing, W2 benefits + passion project income.

INDUSTRIES: Health & wellness, yoga/fitness, holistic health, lifestyle coaching, work-life consulting, integrative medicine, balanced lifestyle brands, hybrid work models, wellness tech."""

            15 -> """You earn through INFLUENCE, marketing, or material goods. Sales, luxury products, or industries dealing with desire and pleasure—that's your lane. You understand what people WANT.

BEST PATHS: Sales executive (high-ticket), influencer/content creator, luxury brand sales, persuasion copywriter, affiliate marketer, MLM top performer, desire-based marketer, charismatic salesperson, seduction coach, pleasure industry (legal), nightlife entrepreneur, luxury car sales, high-end real estate sales, wine/spirits sales, cannabis industry, adult entertainment business, beauty/cosmetics sales, fashion sales.

ALTERNATIVE INCOME: High-commission sales, affiliate income (promote what people desire), influencer sponsorships, selling pleasure/desire products, seduction/dating coaching, nightlife ventures.

INDUSTRIES: Sales, marketing, luxury goods, desire-based industries (fashion/beauty/pleasure), affiliate marketing, influence marketing, persuasion-based businesses, nightlife, cannabis, adult industries."""

            16 -> """Money comes through BREAKTHROUGHS and innovation. You make bank when you're disrupting, revolutionizing, or breaking old systems. Traditional paths might crash—then your real wealth begins.

BEST PATHS: Tech disruptor/founder, innovation consultant, startup investor (high-risk/high-reward), revolutionary business models, crisis opportunity capitalist, system-breaker entrepreneur, blockchain developer, AI/ML innovator, biotech pioneer, space tech entrepreneur, disruptive app creator, platform economy innovator, metaverse builder, quantum computing, clean energy disruptor.

ALTERNATIVE INCOME: Crypto early investments, NFT projects, disruptive startups, revolutionary patents, platform equity, breakthrough products that change industries.

INDUSTRIES: Tech disruption, innovative startups, blockchain/crypto/Web3, revolutionary industries, crisis-born opportunities, system-changing ventures, AI/ML, biotech, space tech, clean energy."""

            17 -> """Your abundance flows through INSPIRATION and hope. Motivational work, creative projects, or anything that uplifts people—that's your money source. Cynical work dries up your finances.

BEST PATHS: Motivational speaker, inspirational content creator, hope coach, visionary artist, dream coach, life design consultant, vision board facilitator, aspirational brand builder, inspirational author, uplifting podcaster, positive psychology coach, manifestation teacher, law of attraction coach, inspirational photographer, hope-focused therapist, future-focused consultant.

ALTERNATIVE INCOME: Inspirational courses, motivational speaking fees, hopeful content (YouTube/Instagram), vision coaching packages, manifestation workshops, inspirational books/merchandise.

INDUSTRIES: Motivational speaking, inspirational content, vision coaching, hope-centered brands, aspirational marketing, dream-focused industries, positive psychology, manifestation coaching."""

            18 -> """Money comes from INTUITION and mystery. Psychic work, creative arts, healing, or anything dealing with the subconscious—you profit from the unseen. Logic-based careers confuse your cash flow.

BEST PATHS: Psychic reader, intuitive consultant, dream analyst, subconscious coach, mystery writer/novelist, spiritual medium, channeler, intuitive healer, tarot/oracle reader, astrologer, symbolic artist, past life regressionist, energy reader, akashic records reader, intuitive business consultant, mystical content creator, shadow work facilitator, depth psychologist.

ALTERNATIVE INCOME: Psychic readings (online/in-person), intuitive coaching packages, mystery novels, symbolic art sales, spiritual courses on intuition, dream interpretation sessions, channeling sessions.

INDUSTRIES: Psychic services, intuitive healing, mystical arts, dream interpretation, subconscious coaching, spiritual mediumship, mystery entertainment, depth psychology, esoteric publishing."""

            19 -> """SUCCESS and VISIBILITY attract your wealth. The more you shine, the more you earn. Personal branding, public-facing work, or anything where you're the STAR—that's your money move.

BEST PATHS: Celebrity entrepreneur, personal brand builder, public speaker, performer/entertainer, influencer (high-visibility), TV personality, podcast host, radio host, actor/actress, model, fame-based business owner, spotlight professional, social media star, reality TV star, YouTube celebrity, public figure, brand ambassador, keynote speaker, thought leader with media presence.

ALTERNATIVE INCOME: Speaking engagements, brand deals, sponsorships, appearance fees, celebrity product lines, personal brand licensing, media appearances, endorsements.

INDUSTRIES: Entertainment, personal branding, public speaking, celebrity businesses, influencer marketing, performance arts, media personality, TV/film, social media, celebrity entrepreneurship."""

            20 -> """You make money through COMPLETION and mastery. Finishing projects, bringing things full circle, or being the expert people come to at the END—that's your flow. You're paid for RESULTS.

BEST PATHS: Project completion specialist, turnaround consultant, closer (sales), master craftsperson, legacy builder, finishing expert, final-stage specialist, business turnaround expert, problem solver (hired to finish what others started), capstone consultant, senior advisor, master coach, expert finisher, estate completion specialist, project rescue specialist.

ALTERNATIVE INCOME: Performance-based pay (paid on completion), result-based consulting, finishing bonuses, turnaround fees, success fees, completion bonuses, legacy work (paid for finished results).

INDUSTRIES: Project management, turnaround consulting, completion services, master-level crafts, legacy industries, finishing services, result-based consulting, senior advisory, rescue consulting."""

            21 -> """Money flows ABUNDANTLY when you're living your purpose. You can succeed in almost anything, but you earn MOST when you're aligned with your soul's mission. Chase your dreams; money chases you.

BEST PATHS: Purpose-driven entrepreneur, soul-aligned business owner, mission-based ventures, calling-focused work, alignment coach, purpose consultant, whatever your SOUL truly desires (artist, healer, teacher, builder—whatever lights you up), passion project that becomes profitable, dream-fulfillment business, authentic brand aligned with values.

ALTERNATIVE INCOME: Literally ANY income source that aligns with your unique purpose. Money follows passion and purpose for you. Do what you love; abundance follows naturally.

INDUSTRIES: ANY industry that aligns with your unique soul mission—you're unlimited. Follow purpose first, money second. The money ALWAYS follows purpose for you. Your only job: find your calling."""

            22 -> """Your finances are UNPREDICTABLE but somehow always work out. You make money in unexpected ways, spontaneous opportunities, or by taking leaps of faith. Rigid budgets stress you out.

BEST PATHS: Spontaneous entrepreneur (start businesses on a whim), opportunity-based freelancer, unconventional income sources, unexpected windfalls, leap-of-faith businesses, wild card ventures, random gigs that pay surprisingly well, unusual income combos, "wrong place, right time" money, serendipitous opportunities, unconventional hustles, oddball income streams.

ALTERNATIVE INCOME: Lottery wins (yes, really more likely for you), unexpected inheritances, random opportunities that appear, spontaneous business ideas that work, unconventional income nobody expects, bizarre but profitable ventures.

INDUSTRIES: Unconventional paths, opportunity-based income, unexpected industries nobody saw coming, spontaneous ventures, wild card businesses, non-traditional income streams that defy logic but work."""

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
            7 -> listOf("Knowledge = ${'$'}${'$'}${'$'}", "Expert Income", "Consultant Cash", "Wisdom Wealth")
            8 -> listOf("Power Money", "Executive Pay", "Big Deals", "Authority Income")
            9 -> listOf("Purpose Profit", "Teaching Pay", "Service Wealth", "Wisdom Income")
            10 -> listOf("Ups and Downs", "Risk Rewards", "Timing Wealth", "Wheel of Fortune")
            11 -> listOf("Fair Pay", "Justice Income", "Ethical Wealth", "Integrity Profit")
            12 -> listOf("Passive Income", "Surrender Wealth", "Let Go Profit", "Flow Money")
            13 -> listOf("Transformation Pay", "Deep Work ${'$'}${'$'}${'$'}", "Change Profit", "Rebirth Wealth")
            14 -> listOf("Balanced Income", "Steady + Extra", "Harmony Wealth", "Moderate Flow")
            15 -> listOf("Influence Money", "Sales Master", "Desire Profit", "Marketing Wealth")
            16 -> listOf("Breakthrough Cash", "Innovation Pay", "Disruptor Wealth", "Revolutionary ${'$'}${'$'}${'$'}")
            17 -> listOf("Inspiration Income", "Hope Profit", "Visionary Wealth", "Dream Money")
            18 -> listOf("Intuitive Cash", "Mystery Profit", "Psychic Income", "Creative Wealth")
            19 -> listOf("Success Money", "Visibility Pays", "Shine Bright ${'$'}${'$'}${'$'}", "Star Income")
            20 -> listOf("Completion Pay", "Mastery Wealth", "Expert Income", "Result Money")
            21 -> listOf("Abundant AF", "Purpose Profit", "Dream Wealth", "Soul Income")
            22 -> listOf("Unexpected Money", "Leap-of-Faith Cash", "Spontaneous Wealth", "Trust Funds")
            else -> listOf("Unique Flow", "Your Way", "Personal Abundance", "Special Income")
        }
    }
}
