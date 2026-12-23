package com.example.ui.model

import androidx.compose.ui.graphics.Color

enum class UserRole(val label: String) {
    CUSTOMER("Customer"),
    ASTROLOGER("Astrologer"),
    ADMIN("Admin")
}

enum class AvailabilityStatus(val label: String) {
    ONLINE("Online"),
    BUSY("Busy"),
    OFFLINE("Offline")
}

enum class VerificationStatus(val label: String) {
    VERIFIED("Verified"),
    PENDING("Pending"),
    REJECTED("Rejected")
}

enum class ConsultationType(val label: String) {
    CHAT("Chat"),
    VOICE("Voice Call"),
    VIDEO("Video Call")
}

enum class BookingStatus(val label: String) {
    UPCOMING("Upcoming"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled")
}

enum class RequestStatus(val label: String) {
    PENDING("Pending"),
    ACCEPTED("Accepted"),
    REJECTED("Rejected"),
    COMPLETED("Completed")
}

enum class AvatarStyle {
    PHOTO_MALE,
    PHOTO_FEMALE,
    MONOGRAM
}

data class ReviewItem(
    val id: String,
    val author: String,
    val rating: Float,
    val date: String,
    val comment: String
)

data class Astrologer(
    val id: String,
    val name: String,
    val title: String,
    val experienceYears: Int,
    val specialities: List<String>,
    val languages: List<String>,
    val rating: Float,
    val reviewCount: Int,
    val totalConsultations: Int,
    val chatPricePerMin: Int,
    val callPricePerMin: Int,
    val videoPricePerMin: Int,
    val status: AvailabilityStatus,
    val verification: VerificationStatus,
    val bio: String,
    val education: String,
    val avatarStyle: AvatarStyle,
    val avatarTint: Color,
    val zodiacBadge: String,
    val earningsTotal: Int,
    val isTopRated: Boolean = false,
    val isRecommended: Boolean = false,
    val isPopular: Boolean = false,
    val isActive: Boolean = true,
    val reviews: List<ReviewItem> = emptyList()
)

data class ChatMessage(
    val id: String,
    val senderIsUser: Boolean,
    val text: String,
    val timestamp: String
)

data class WalletTransaction(
    val id: String,
    val title: String,
    val subtitle: String,
    val amount: Int,
    val isCredit: Boolean,
    val dateLabel: String,
    val status: String = "Success"
)

data class RechargePackage(
    val amount: Int,
    val bonusPercent: Int,
    val tag: String? = null
)

data class BookingRecord(
    val id: String,
    val astrologerId: String,
    val astrologerName: String,
    val type: ConsultationType,
    val date: String,
    val timeSlot: String,
    val fee: Int,
    val status: BookingStatus,
    val notes: String = ""
)

data class ConsultationHistoryItem(
    val id: String,
    val partnerName: String,
    val partnerSub: String,
    val type: ConsultationType,
    val durationMinutes: Int,
    val amount: Int,
    val date: String,
    val status: String
)

data class FamilyProfile(
    val id: String,
    val name: String,
    val relation: String,
    val birthDate: String,
    val birthPlace: String
)

data class ZodiacSign(
    val id: String,
    val name: String,
    val sanskritName: String,
    val symbol: String,
    val dateRange: String,
    val element: String,
    val luckyNumber: Int,
    val luckyColor: String,
    val dailyText: String,
    val weeklyText: String,
    val monthlyText: String,
    val loveScore: Int,
    val careerScore: Int,
    val healthScore: Int,
    val financeScore: Int
)

data class KundliReport(
    val name: String,
    val dob: String,
    val time: String,
    val place: String,
    val lagna: String,
    val moonSign: String,
    val nakshatra: String,
    val luckyGem: String,
    val mahadasha: String,
    val summary: String,
    val planetPositions: List<Pair<String, String>>
)

data class TarotCard(
    val name: String,
    val arcana: String,
    val keyword: String,
    val message: String,
    val elementColor: Color
)

data class AstroServiceItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val tag: String,
    val accent: Color
)

data class IncomingRequest(
    val id: String,
    val customerName: String,
    val customerInitials: String,
    val avatarColor: Color,
    val topic: String,
    val type: ConsultationType,
    val estimatedMinutes: Int,
    val estimatedEarning: Int,
    val requestedAt: String,
    val status: RequestStatus = RequestStatus.PENDING
)

data class PayoutRecord(
    val id: String,
    val requesterName: String,
    val amount: Int,
    val date: String,
    val bankSuffix: String,
    val status: String // Pending, Paid, Rejected
)

data class CustomerAdminRecord(
    val id: String,
    val name: String,
    val city: String,
    val phone: String,
    val walletBalance: Int,
    val totalConsultations: Int,
    val totalSpent: Int,
    val joinedDate: String,
    val status: String
)

data class CouponItem(
    val id: String,
    val code: String,
    val discountLabel: String,
    val usageCount: Int,
    val isActive: Boolean
)

data class PromoBannerItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val ctaLabel: String,
    val code: String,
    val isActive: Boolean = true
)

data class RefundRecord(
    val id: String,
    val customerName: String,
    val reason: String,
    val amount: Int,
    val date: String,
    val status: String
)

data class AstrologerProfileState(
    val name: String = "Pt. Rajesh Sharma",
    val title: String = "Senior Vedic & KP Astrologer",
    val bio: String = "Guiding families across India for over 14 years through Vedic astrology, KP horary, and practical remedies tailored for modern life.",
    val experienceYears: Int = 14,
    val specialities: List<String> = listOf("Vedic", "KP System", "Marriage", "Career"),
    val languages: List<String> = listOf("Hindi", "English", "Sanskrit"),
    val chatPrice: Int = 25,
    val callPrice: Int = 35,
    val videoPrice: Int = 55,
    val workingHours: String = "9:00 AM – 10:30 PM",
    val isOnline: Boolean = true,
    val todayEarnings: Int = 4280,
    val weeklyEarnings: Int = 26450,
    val monthlyEarnings: Int = 112800,
    val totalEarnings: Int = 1485000,
    val availableBalance: Int = 38420,
    val totalConsultations: Int = 4820,
    val averageRating: Float = 4.9f,
    val availableDays: Set<String> = setOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
)

data class RegistrationApplication(
    val id: String,
    val fullName: String,
    val mobile: String,
    val email: String,
    val experienceYears: String,
    val specialities: String,
    val languages: String,
    val qualification: String,
    val intro: String,
    val bankName: String,
    val accountLast4: String,
    val uploadedDocsCount: Int,
    val status: VerificationStatus = VerificationStatus.PENDING
)
