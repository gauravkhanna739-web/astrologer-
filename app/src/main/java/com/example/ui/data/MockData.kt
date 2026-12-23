package com.example.ui.data

import androidx.compose.ui.graphics.Color
import com.example.ui.model.*

object MockData {

    val allSpecialities = listOf(
        "All", "Vedic", "Tarot", "Numerology", "Vastu", "KP System", "Palmistry", "Love & Marriage", "Career"
    )

    val initialAstrologers: List<Astrologer> = listOf(
        Astrologer(
            id = "a1",
            name = "Pt. Rajesh Sharma",
            title = "Vedic & KP Acharya",
            experienceYears = 14,
            specialities = listOf("Vedic", "KP System", "Career", "Love & Marriage"),
            languages = listOf("Hindi", "English", "Sanskrit"),
            rating = 4.9f,
            reviewCount = 2480,
            totalConsultations = 12450,
            chatPricePerMin = 25,
            callPricePerMin = 35,
            videoPricePerMin = 55,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Gold medalist in Jyotish Shastra from Sampurnanand Sanskrit University. Known for precise career timing, marriage compatibility, and gentle practical remedies.",
            education = "Acharya in Jyotish Shastra, Varanasi",
            avatarStyle = AvatarStyle.PHOTO_MALE,
            avatarTint = Color(0xFF4B247F),
            zodiacBadge = "♐",
            earningsTotal = 1485000,
            isTopRated = true,
            isRecommended = true,
            isPopular = true,
            reviews = listOf(
                ReviewItem("r1", "Ananya Verma", 5.0f, "2 days ago", "His timeline for my job switch was spot-on. Very calm and respectful."),
                ReviewItem("r2", "Siddharth Nair", 4.8f, "1 week ago", "Explained our Kundli Milan clearly without any fear-mongering."),
                ReviewItem("r3", "Pooja Kapoor", 5.0f, "2 weeks ago", "Always brings clarity and peace of mind. Highly recommended!")
            )
        ),
        Astrologer(
            id = "a2",
            name = "Tarot Meera Iyer",
            title = "Intuitive Tarot & Angel Reader",
            experienceYears = 9,
            specialities = listOf("Tarot", "Love & Marriage", "Career"),
            languages = listOf("English", "Hindi", "Tamil"),
            rating = 4.9f,
            reviewCount = 1915,
            totalConsultations = 9840,
            chatPricePerMin = 30,
            callPricePerMin = 40,
            videoPricePerMin = 60,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Certified Rider-Waite tarot reader specializing in relationship clarity, life transitions, and soulful decision-making with compassionate actionable guidance.",
            education = "Certified Intuitive Reader, Chennai",
            avatarStyle = AvatarStyle.PHOTO_FEMALE,
            avatarTint = Color(0xFF6B2D7A),
            zodiacBadge = "♓",
            earningsTotal = 1120000,
            isTopRated = true,
            isRecommended = true,
            isPopular = true,
            reviews = listOf(
                ReviewItem("r4", "Ritika Singh", 5.0f, "Yesterday", "Meera felt like talking to a wise friend. Every card resonated deeply."),
                ReviewItem("r5", "Kabir Mehta", 4.9f, "5 days ago", "Quick, honest, and super empathetic during a tough career call.")
            )
        ),
        Astrologer(
            id = "a3",
            name = "Acharya Vikramaditya",
            title = "Senior Parashari Astrologer",
            experienceYears = 21,
            specialities = listOf("Vedic", "Vastu", "Career"),
            languages = listOf("Hindi", "English"),
            rating = 4.8f,
            reviewCount = 3320,
            totalConsultations = 18600,
            chatPricePerMin = 45,
            callPricePerMin = 60,
            videoPricePerMin = 85,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Two decades of mentoring founders, executives, and families with classical Parashari astrology, dasha forecasting, and authentic Vastu alignments.",
            education = "Ph.D. in Vedic Astrology, Jaipur",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF2D195E),
            zodiacBadge = "♌",
            earningsTotal = 2460000,
            isTopRated = true,
            isPopular = true,
            reviews = listOf(
                ReviewItem("r6", "Rohan Deshmukh", 5.0f, "3 days ago", "Consulted before launching my venture. His Vastu tips transformed our office.")
            )
        ),
        Astrologer(
            id = "a4",
            name = "Dr. Kavita Joshi",
            title = "Numerologist & Lo Shu Expert",
            experienceYears = 12,
            specialities = listOf("Numerology", "Name Correction", "Career"),
            languages = listOf("Hindi", "English", "Marathi"),
            rating = 4.7f,
            reviewCount = 1260,
            totalConsultations = 7110,
            chatPricePerMin = 22,
            callPricePerMin = 30,
            videoPricePerMin = 50,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Combining Chaldean, Pythagorean, and Lo Shu Grid numerology to help individuals pick lucky business names, dates, and life-path alignment strategies.",
            education = "Doctorate in Applied Numerology, Pune",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF7B3173),
            zodiacBadge = "♎",
            earningsTotal = 795000,
            isRecommended = true,
            reviews = listOf(
                ReviewItem("r7", "Neha Malhotra", 4.8f, "4 days ago", "Updated my brand spelling per Kavita ji's guidance—huge positive shift!")
            )
        ),
        Astrologer(
            id = "a5",
            name = "Pt. Devendra Mishra",
            title = "Nadi & Matchmaking Specialist",
            experienceYears = 16,
            specialities = listOf("Vedic", "Love & Marriage", "KP System"),
            languages = listOf("Hindi", "Bhojpuri", "English"),
            rating = 4.8f,
            reviewCount = 1640,
            totalConsultations = 8950,
            chatPricePerMin = 28,
            callPricePerMin = 38,
            videoPricePerMin = 58,
            status = AvailabilityStatus.BUSY,
            verification = VerificationStatus.VERIFIED,
            bio = "Trusted by thousands of families for in-depth Ashtakoota & Nadi marriage matching, Mangal Dosha clarity, and muhurat selection for auspicious events.",
            education = "Jyotish Visharad, Prayagraj",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF3E2068),
            zodiacBadge = "♉",
            earningsTotal = 980000,
            isPopular = true
        ),
        Astrologer(
            id = "a6",
            name = "Anjali Kulkarni",
            title = "Vastu & Crystal Healer",
            experienceYears = 10,
            specialities = listOf("Vastu", "Tarot", "Palmistry"),
            languages = listOf("English", "Marathi", "Hindi"),
            rating = 4.7f,
            reviewCount = 980,
            totalConsultations = 5320,
            chatPricePerMin = 20,
            callPricePerMin = 28,
            videoPricePerMin = 45,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Interior architect turned Vastu consultant creating modern, demolition-free spatial harmony for apartments, studios, and commercial spaces.",
            education = "B.Arch & Certified Vastu Acharya, Mumbai",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF56308D),
            zodiacBadge = "♍",
            earningsTotal = 610000,
            isRecommended = true
        ),
        Astrologer(
            id = "a7",
            name = "Swami Narayanan",
            title = "South Indian Panchang Master",
            experienceYears = 24,
            specialities = listOf("Vedic", "KP System", "Palmistry"),
            languages = listOf("Tamil", "Malayalam", "English"),
            rating = 4.9f,
            reviewCount = 2890,
            totalConsultations = 15200,
            chatPricePerMin = 40,
            callPricePerMin = 55,
            videoPricePerMin = 80,
            status = AvailabilityStatus.OFFLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Renowned practitioner of Prasna Marga, palm reading, and sacred muhurat timing with a serene, deeply scholarly approach.",
            education = "Traditional Gurukul Lineage, Kochi",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF281853),
            zodiacBadge = "♑",
            earningsTotal = 1920000,
            isTopRated = true
        ),
        Astrologer(
            id = "a8",
            name = "Nandini Banerjee",
            title = "Tarot & Past-Life Counsellor",
            experienceYears = 7,
            specialities = listOf("Tarot", "Love & Marriage", "Numerology"),
            languages = listOf("Bengali", "English", "Hindi"),
            rating = 4.8f,
            reviewCount = 870,
            totalConsultations = 4680,
            chatPricePerMin = 18,
            callPricePerMin = 25,
            videoPricePerMin = 40,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Blends intuitive tarot spreads with emotional wellness coaching to bring grounded clarity to modern relationships and self-growth.",
            education = "M.Sc. Psychology & Tarot Master, Kolkata",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF81306C),
            zodiacBadge = "♋",
            earningsTotal = 425000,
            isPopular = true
        ),
        Astrologer(
            id = "a9",
            name = "Pt. Arvind Trivedi",
            title = "Palmistry & Gemology Advisor",
            experienceYears = 15,
            specialities = listOf("Palmistry", "Vedic", "Vastu"),
            languages = listOf("Hindi", "Gujarati", "English"),
            rating = 4.6f,
            reviewCount = 1120,
            totalConsultations = 6210,
            chatPricePerMin = 24,
            callPricePerMin = 32,
            videoPricePerMin = 48,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Expert in Hast Rekha (palmistry), gemstone suitability, and planetary remedies rooted in classical Indian texts.",
            education = "Ratna & Jyotish Shastri, Ahmedabad",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF472578),
            zodiacBadge = "♈",
            earningsTotal = 710000
        ),
        Astrologer(
            id = "a10",
            name = "Riya Sen",
            title = "Modern Vedic & Love Coach",
            experienceYears = 6,
            specialities = listOf("Love & Marriage", "Tarot", "Numerology"),
            languages = listOf("English", "Hindi"),
            rating = 4.7f,
            reviewCount = 740,
            totalConsultations = 3820,
            chatPricePerMin = 15,
            callPricePerMin = 22,
            videoPricePerMin = 38,
            status = AvailabilityStatus.ONLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Makes Vedic astrology relatable for Gen-Z and millennials navigating dating, career pivots, and personal purpose.",
            education = "Certified Astro-Counsellor, Bengaluru",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF6935A3),
            zodiacBadge = "♊",
            earningsTotal = 315000,
            isRecommended = true
        ),
        Astrologer(
            id = "a11",
            name = "Acharya Harish Verma",
            title = "KP Horary & Stock Timing",
            experienceYears = 18,
            specialities = listOf("KP System", "Career", "Vedic"),
            languages = listOf("Hindi", "Punjabi", "English"),
            rating = 4.8f,
            reviewCount = 1530,
            totalConsultations = 8410,
            chatPricePerMin = 35,
            callPricePerMin = 45,
            videoPricePerMin = 70,
            status = AvailabilityStatus.BUSY,
            verification = VerificationStatus.VERIFIED,
            bio = "Mathematically oriented KP astrologer focused on corporate timing, property purchases, and precise Prashna answers.",
            education = "M.Tech & KP Gold Medalist, Chandigarh",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF33206B),
            zodiacBadge = "♏",
            earningsTotal = 1280000
        ),
        Astrologer(
            id = "a12",
            name = "Shruti Deshpande",
            title = "Prashna & Numerology Reader",
            experienceYears = 8,
            specialities = listOf("Numerology", "Tarot", "Vastu"),
            languages = listOf("Marathi", "English", "Hindi"),
            rating = 4.6f,
            reviewCount = 610,
            totalConsultations = 3240,
            chatPricePerMin = 16,
            callPricePerMin = 24,
            videoPricePerMin = 36,
            status = AvailabilityStatus.OFFLINE,
            verification = VerificationStatus.VERIFIED,
            bio = "Clear, structured readings for personal branding, relocation decisions, and harmonious home energy.",
            education = "Certified Numerologist, Nagpur",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF5D2D96),
            zodiacBadge = "♒",
            earningsTotal = 285000
        ),
        Astrologer(
            id = "a13",
            name = "Pt. Suresh Tiwari",
            title = "Vedic Rituals & Kundli",
            experienceYears = 11,
            specialities = listOf("Vedic", "Love & Marriage"),
            languages = listOf("Hindi", "Sanskrit"),
            rating = 4.5f,
            reviewCount = 180,
            totalConsultations = 420,
            chatPricePerMin = 18,
            callPricePerMin = 26,
            videoPricePerMin = 42,
            status = AvailabilityStatus.OFFLINE,
            verification = VerificationStatus.PENDING,
            bio = "Applicant awaiting platform verification. Experienced in traditional Janampatri analysis and planetary shanti guidance.",
            education = "Shastri, Haridwar",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF4A2E75),
            zodiacBadge = "♓",
            earningsTotal = 42000,
            isActive = false
        ),
        Astrologer(
            id = "a14",
            name = "Maya Krishnan",
            title = "Oracle & Moon Phase Reader",
            experienceYears = 5,
            specialities = listOf("Tarot", "Numerology"),
            languages = listOf("English", "Tamil"),
            rating = 4.6f,
            reviewCount = 95,
            totalConsultations = 210,
            chatPricePerMin = 20,
            callPricePerMin = 28,
            videoPricePerMin = 45,
            status = AvailabilityStatus.OFFLINE,
            verification = VerificationStatus.PENDING,
            bio = "Applicant awaiting onboarding review. Focuses on lunar cycle journaling, oracle spreads, and career clarity.",
            education = "Certified Oracle Coach, Hyderabad",
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = Color(0xFF77368A),
            zodiacBadge = "♋",
            earningsTotal = 18500,
            isActive = false
        )
    )

    val rechargePackages = listOf(
        RechargePackage(99, 10, null),
        RechargePackage(199, 15, "Starter"),
        RechargePackage(499, 25, "Popular"),
        RechargePackage(999, 30, "Best Value"),
        RechargePackage(1999, 40, "VIP Bonus")
    )

    val initialWalletTransactions = listOf(
        WalletTransaction("t1", "Added to Wallet", "Simulated UPI Recharge • Bonus ₹125", 499, true, "Today, 10:15 AM"),
        WalletTransaction("t2", "Chat with Pt. Rajesh Sharma", "8 mins @ ₹25/min", 200, false, "Yesterday, 8:42 PM"),
        WalletTransaction("t3", "Welcome Bonus Credit", "Promo: ASTROFIRST", 100, true, "18 Dec 2026"),
        WalletTransaction("t4", "Call with Tarot Meera Iyer", "6 mins @ ₹40/min", 240, false, "14 Dec 2026"),
        WalletTransaction("t5", "Added to Wallet", "Simulated Card Recharge", 199, true, "10 Dec 2026")
    )

    val initialBookings = listOf(
        BookingRecord(
            id = "b1",
            astrologerId = "a1",
            astrologerName = "Pt. Rajesh Sharma",
            type = ConsultationType.VIDEO,
            date = "24 Dec 2026",
            timeSlot = "07:00 PM",
            fee = 550,
            status = BookingStatus.UPCOMING,
            notes = "Career transition & 2027 annual dasha review"
        ),
        BookingRecord(
            id = "b2",
            astrologerId = "a2",
            astrologerName = "Tarot Meera Iyer",
            type = ConsultationType.CHAT,
            date = "16 Dec 2026",
            timeSlot = "09:15 PM",
            fee = 300,
            status = BookingStatus.COMPLETED,
            notes = "Relationship clarity spread"
        ),
        BookingRecord(
            id = "b3",
            astrologerId = "a6",
            astrologerName = "Anjali Kulkarni",
            type = ConsultationType.VOICE,
            date = "09 Dec 2026",
            timeSlot = "11:00 AM",
            fee = 280,
            status = BookingStatus.CANCELLED,
            notes = "Home office Vastu layout check"
        )
    )

    val initialCustomerHistory = listOf(
        ConsultationHistoryItem("ch1", "Pt. Rajesh Sharma", "Vedic & KP • 8 mins", ConsultationType.CHAT, 8, 200, "Yesterday", "Completed"),
        ConsultationHistoryItem("ch2", "Tarot Meera Iyer", "Love & Clarity • 6 mins", ConsultationType.VOICE, 6, 240, "14 Dec 2026", "Completed"),
        ConsultationHistoryItem("ch3", "Acharya Vikramaditya", "Career Dasha • 12 mins", ConsultationType.VIDEO, 12, 1020, "05 Dec 2026", "Completed"),
        ConsultationHistoryItem("ch4", "Dr. Kavita Joshi", "Name Correction • 10 mins", ConsultationType.CHAT, 10, 220, "28 Nov 2026", "Completed")
    )

    val initialFamilyProfiles = listOf(
        FamilyProfile("f1", "Aarav Khanna", "Self", "14 Aug 1995", "New Delhi"),
        FamilyProfile("f2", "Priya Khanna", "Spouse", "22 Nov 1996", "Mumbai"),
        FamilyProfile("f3", "Vihaan Khanna", "Son", "04 Mar 2023", "Bengaluru")
    )

    val initialChatMessages = listOf(
        ChatMessage("m1", false, "Namaste Aarav! I am viewing your birth chart now. How may I guide you today?", "10:30 AM"),
        ChatMessage("m2", true, "Namaste Pandit ji, I am considering a leadership role change early next year.", "10:31 AM"),
        ChatMessage("m3", false, "Jupiter's transit into your 10th house favors expansion starting February. Shall we inspect your dasha timeline closely?", "10:31 AM")
    )

    val simulatedAstroReplies = listOf(
        "I see strong supportive alignment around the next waxing moon. Stay patient for two weeks before signing final documents.",
        "Your Venus and Mercury placement encourages clear, calm communication right now. Avoid rushing emotional decisions.",
        "This is a favorable window for learning, mentoring, and structured growth. A simple Thursday gratitude ritual will keep focus steady.",
        "Financially, stability improves steadily after the 15th of next month. Prioritize long-term value over short-term impulse.",
        "Your Kundli shows resilient inner strength. Would you like me to summarize the best dates for your upcoming milestone?"
    )

    val simulatedCustomerMessages = listOf(
        "Thank you! That really puts my mind at ease. What about the coming month for finances?",
        "Could you also share one simple remedy I can practice every morning?",
        "Should I wait until after mid-January to finalize my agreement?",
        "This matches what I have been feeling lately. Any auspicious color for my interview?"
    )

    val zodiacSigns = listOf(
        ZodiacSign("aries", "Aries", "Mesha", "♈", "Mar 21 – Apr 19", "Fire", 9, "Crimson",
            "Bold conversations unlock overdue progress at work. Pause briefly before reacting in personal discussions.",
            "Mid-week brings renewed ambition and a collaborative surprise that lifts morale.",
            "A decisive month for career visibility, disciplined savings, and vitality.", 84, 92, 80, 78),
        ZodiacSign("taurus", "Taurus", "Vrishabha", "♉", "Apr 20 – May 20", "Earth", 6, "Emerald",
            "Grounded focus pays off today. A comforting conversation restores balance at home.",
            "Financial planning shines this week—review subscriptions and long-term goals.",
            "Patience harvests tangible stability in property, craft, and partnerships.", 88, 82, 86, 91),
        ZodiacSign("gemini", "Gemini", "Mithuna", "♊", "May 21 – Jun 20", "Air", 5, "Amber",
            "Curiosity sparks an unexpected opportunity. Keep your schedule light for spontaneous ideas.",
            "Networking and writing flow effortlessly; follow up on a message you postponed.",
            "A lively cycle of learning, short travel, and social expansion.", 79, 89, 77, 81),
        ZodiacSign("cancer", "Cancer", "Karka", "♋", "Jun 21 – Jul 22", "Water", 2, "Pearl White",
            "Trust your intuition in family matters. Evening stillness recharges emotional reserves.",
            "Warmth returns to close bonds; prioritize restorative sleep and mindful meals.",
            "Home upgrades and heartfelt commitments take joyful center stage.", 93, 76, 85, 83),
        ZodiacSign("leo", "Leo", "Simha", "♌", "Jul 23 – Aug 22", "Fire", 1, "Royal Gold",
            "Your natural poise draws helpful allies. Share credit generously for lasting harmony.",
            "Creative projects gain admiring attention; pitch boldly before Friday.",
            "Leadership breakthroughs and celebration illuminate the weeks ahead.", 89, 94, 88, 86),
        ZodiacSign("virgo", "Virgo", "Kanya", "♍", "Aug 23 – Sep 22", "Earth", 3, "Sage",
            "Tiny refinements create noticeable calm today. Celebrate completed checklists instead of chasing perfection.",
            "Clarity arrives around a work process; delegation frees up energy.",
            "Wellness routines and smart investments compound smoothly this month.", 76, 90, 92, 88),
        ZodiacSign("libra", "Libra", "Tula", "♎", "Sep 23 – Oct 22", "Air", 7, "Rose Gold",
            "Harmony returns where tension lingered. An aesthetic upgrade lifts your workspace mood.",
            "Partnerships flourish when expectations are spoken kindly and clearly.",
            "Art, romance, and balanced agreements shape a memorable chapter.", 94, 83, 81, 84),
        ZodiacSign("scorpio", "Scorpio", "Vrishchika", "♏", "Oct 23 – Nov 21", "Water", 8, "Deep Maroon",
            "Deep focus uncovers what others missed. Guard your energy by choosing conversations wisely.",
            "Transformation accelerates in finance and personal habits.",
            "Courageous honesty clears the way for lasting renewal and trust.", 87, 88, 79, 90),
        ZodiacSign("sagittarius", "Sagittarius", "Dhanu", "♐", "Nov 22 – Dec 21", "Fire", 3, "Saffron",
            "Optimism is contagious today—an inspiring mentor or book shifts your perspective.",
            "Travel plans or higher-study inquiries move forward briskly.",
            "Horizons widen across career exploration, faith, and joyful friendships.", 85, 91, 89, 82),
        ZodiacSign("capricorn", "Capricorn", "Makara", "♑", "Dec 22 – Jan 19", "Earth", 4, "Indigo",
            "Steady discipline wins quiet respect. A practical mentor confirms you are on track.",
            "Structure your priorities early; weekend rest feels richly earned.",
            "Long-term ambitions crystallize with strong executive support.", 80, 95, 84, 93),
        ZodiacSign("aquarius", "Aquarius", "Kumbha", "♒", "Jan 20 – Feb 18", "Air", 11, "Violet",
            "Original thinking solves a lingering bottleneck. Team brainstorming feels energizing.",
            "Community connections open doors you hadn't imagined.",
            "Innovation, independence, and meaningful collaborations thrive.", 82, 87, 83, 85),
        ZodiacSign("pisces", "Pisces", "Meena", "♓", "Feb 19 – Mar 20", "Water", 7, "Sea Teal",
            "Gentle creativity flows easily. Music, meditation, or journaling brings crisp insight.",
            "A compassionate gesture deepens trust with someone close.",
            "Intuition sharpens beautifully—balance dreamy vision with steady steps.", 92, 79, 87, 80)
    )

    val tarotDeck = listOf(
        TarotCard("The Star", "Major Arcana • XVII", "Hope & Renewal",
            "Serene clarity replaces recent uncertainty. Keep trusting the steady path you are building—alignment is unfolding.", Color(0xFF4A2587)),
        TarotCard("The Sun", "Major Arcana • XIX", "Joy & Vitality",
            "A bright window of recognition, warmth, and open-hearted success. Step forward with quiet confidence.", Color(0xFFC48A18)),
        TarotCard("The Empress", "Major Arcana • III", "Abundance & Care",
            "Nurture your ideas and loved ones with patience. Creative abundance flourishes effortlessly around you.", Color(0xFF7B2F70)),
        TarotCard("Wheel of Fortune", "Major Arcana • X", "Turning Point",
            "Fortunate momentum arrives swiftly. Welcome positive shifts and stay adaptable as new doors open.", Color(0xFF2B4C8C)),
        TarotCard("The Magician", "Major Arcana • I", "Manifestation",
            "Every skill and resource you need is already in your hands. Focus your intention and take the first step.", Color(0xFF5D2A96))
    )

    val otherServices = listOf(
        AstroServiceItem("tarot", "Tarot Reading", "Draw a daily card & message", "Interactive", Color(0xFF6B2D82)),
        AstroServiceItem("numerology", "Numerology", "Life Path & lucky number", "Calculator", Color(0xFF3E2478)),
        AstroServiceItem("vastu", "Vastu Shastra", "Room-by-room harmony guide", "Home", Color(0xFF8A5A12)),
        AstroServiceItem("palmistry", "Palmistry", "Heart, Head & Life lines", "Guide", Color(0xFF572B94)),
        AstroServiceItem("matching", "Kundli Matching", "Ashtakoota 36-Guna score", "Marriage", Color(0xFF9C2C5E)),
        AstroServiceItem("compatibility", "Love Match", "Zodiac chemistry check", "Popular", Color(0xFF7A2D6E)),
        AstroServiceItem("panchang", "Today's Panchang", "Tithi, Nakshatra & Muhurat", "Daily", Color(0xFF2B4C8C)),
        AstroServiceItem("reports", "Astro Reports", "Detailed life & career PDFs", "Sample", Color(0xFF2D1E5E))
    )

    val initialIncomingRequests = listOf(
        IncomingRequest("rq1", "Rohan Kapoor", "RK", Color(0xFF5A2E98), "Career growth & switch timing", ConsultationType.CHAT, 12, 300, "Just now"),
        IncomingRequest("rq2", "Simran Gill", "SG", Color(0xFF8C3273), "Marriage Kundli compatibility", ConsultationType.VOICE, 15, 525, "2 mins ago"),
        IncomingRequest("rq3", "Vikram Rao", "VR", Color(0xFF2B4C8C), "New office Vastu orientation", ConsultationType.VIDEO, 20, 1100, "5 mins ago"),
        IncomingRequest("rq4", "Megha Shah", "MS", Color(0xFF6E439C), "Monthly finance clarity", ConsultationType.CHAT, 10, 250, "14 mins ago", RequestStatus.ACCEPTED)
    )

    val initialAstrologerHistory = listOf(
        ConsultationHistoryItem("ah1", "Ananya Verma", "Career & Dasha • 14 mins", ConsultationType.CHAT, 14, 350, "Today, 9:40 AM", "Completed"),
        ConsultationHistoryItem("ah2", "Siddharth Nair", "Kundli Milan • 20 mins", ConsultationType.VIDEO, 20, 1100, "Yesterday", "Completed"),
        ConsultationHistoryItem("ah3", "Priya Malhotra", "Saturn Transit • 11 mins", ConsultationType.VOICE, 11, 385, "Yesterday", "Completed"),
        ConsultationHistoryItem("ah4", "Karan Bhatia", "Business Muhurat • 18 mins", ConsultationType.VIDEO, 18, 990, "20 Dec 2026", "Completed"),
        ConsultationHistoryItem("ah5", "Divya Menon", "Relationship • 9 mins", ConsultationType.CHAT, 9, 225, "18 Dec 2026", "Completed")
    )

    val initialCustomers = listOf(
        CustomerAdminRecord("c1", "Aarav Khanna", "New Delhi", "+91 98102 ••410", 850, 14, 4620, "12 Mar 2026", "Active"),
        CustomerAdminRecord("c2", "Ananya Verma", "Bengaluru", "+91 99018 ••821", 1240, 22, 8140, "04 Feb 2026", "Active"),
        CustomerAdminRecord("c3", "Siddharth Nair", "Kochi", "+91 94471 ••209", 420, 9, 2950, "19 Jun 2026", "Active"),
        CustomerAdminRecord("c4", "Ritika Singh", "Mumbai", "+91 98201 ••556", 2150, 31, 13480, "28 Jan 2026", "VIP"),
        CustomerAdminRecord("c5", "Kabir Mehta", "Ahmedabad", "+91 97250 ••119", 180, 5, 1620, "11 Sep 2026", "Active"),
        CustomerAdminRecord("c6", "Pooja Kapoor", "Jaipur", "+91 94140 ••734", 690, 12, 3890, "02 May 2026", "Active")
    )

    val initialPayouts = listOf(
        PayoutRecord("p1", "Pt. Rajesh Sharma", 18500, "23 Dec 2026", "4821", "Pending"),
        PayoutRecord("p2", "Tarot Meera Iyer", 14200, "22 Dec 2026", "9034", "Pending"),
        PayoutRecord("p3", "Acharya Vikramaditya", 32000, "20 Dec 2026", "1178", "Paid"),
        PayoutRecord("p4", "Dr. Kavita Joshi", 9800, "18 Dec 2026", "6642", "Paid")
    )

    val initialCoupons = listOf(
        CouponItem("cp1", "ASTROFIRST", "₹100 bonus on first recharge", 1420, true),
        CouponItem("cp2", "NAKSHATRA25", "25% extra on ₹499+ wallet pack", 864, true),
        CouponItem("cp3", "FULLMOON15", "15% off video consultations", 312, true),
        CouponItem("cp4", "DIWALIVIP", "40% bonus credits (seasonal)", 2190, false)
    )

    val initialBanners = listOf(
        PromoBannerItem("bn1", "First Consultation Special", "Get ₹100 bonus credits on your first recharge", "Claim Now", "ASTROFIRST", true),
        PromoBannerItem("bn2", "2027 Annual Kundli Report", "Personalized career, love & dasha predictions", "Explore", "YEAR2027", true),
        PromoBannerItem("bn3", "Live Video Tarot Sessions", "Face-to-face clarity with verified masters", "Book Slot", "FULLMOON15", true)
    )

    val initialRefunds = listOf(
        RefundRecord("rf1", "Kabir Mehta", "Dropped network in demo call", 120, "21 Dec 2026", "Processed"),
        RefundRecord("rf2", "Divya Menon", "Duplicate booking cancelled", 300, "19 Dec 2026", "Processed"),
        RefundRecord("rf3", "Nikhil Joshi", "Astrologer went offline", 210, "16 Dec 2026", "Pending")
    )

    // Analytics series for Reports & Dashboard Canvas charts
    val monthlyRevenueLakhs = listOf(4.2f, 5.1f, 4.8f, 6.4f, 7.3f, 8.9f, 9.6f)
    val monthLabels = listOf("Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
    val monthlyConsultations = listOf(3800f, 4450f, 4210f, 5600f, 6180f, 7420f, 8290f)
    val userGrowthThousands = listOf(18.4f, 22.1f, 26.8f, 31.5f, 38.2f, 44.6f, 52.8f)

    fun generateDemoKundli(name: String, dob: String, time: String, place: String): KundliReport {
        return KundliReport(
            name = name.ifBlank { "Aarav Khanna" },
            dob = dob.ifBlank { "14 Aug 1995" },
            time = time.ifBlank { "07:35 AM" },
            place = place.ifBlank { "New Delhi, India" },
            lagna = "Leo (Simha)",
            moonSign = "Aquarius (Kumbha)",
            nakshatra = "Shatabhisha • Pada 2",
            luckyGem = "Yellow Sapphire (Pukhraj)",
            mahadasha = "Jupiter (Guru) • 2024–2040",
            summary = "Strong solar placement in the ascendant bestows natural leadership, dignity, and resilience. Jupiter's ongoing phase supports higher learning, financial expansion, and auspicious partnerships.",
            planetPositions = listOf(
                "Sun (Surya)" to "Leo • 27°14' • House 1",
                "Moon (Chandra)" to "Aquarius • 11°08' • House 7",
                "Mars (Mangal)" to "Virgo • 19°42' • House 2",
                "Mercury (Budh)" to "Leo • 08°55' • House 1",
                "Jupiter (Guru)" to "Scorpio • 14°21' • House 4",
                "Venus (Shukra)" to "Cancer • 24°36' • House 12",
                "Saturn (Shani)" to "Pisces • 02°11' • House 8"
            )
        )
    }
}
