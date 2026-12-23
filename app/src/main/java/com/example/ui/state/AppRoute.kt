package com.example.ui.state

sealed class AppRoute {
    // Entry
    data object Splash : AppRoute()
    data object RoleSelect : AppRoute()

    // Customer Bottom Tabs
    data object CustomerHome : AppRoute()
    data object CustomerAstrologers : AppRoute()
    data object CustomerConsultations : AppRoute()
    data object CustomerWallet : AppRoute()
    data object CustomerProfile : AppRoute()

    // Customer Secondary Screens
    data class AstrologerDetail(val astrologerId: String) : AppRoute()
    data class CustomerChat(val astrologerId: String) : AppRoute()
    data class VoiceCall(val astrologerId: String) : AppRoute()
    data class VideoCall(val astrologerId: String) : AppRoute()
    data object Kundli : AppRoute()
    data class Horoscope(val initialSignId: String = "aries") : AppRoute()
    data class OtherServices(val initialServiceId: String? = null) : AppRoute()
    data class Booking(val preselectedAstrologerId: String? = null) : AppRoute()
    data class BookingConfirmation(val bookingId: String) : AppRoute()

    // Astrologer Bottom Tabs
    data object AstroDashboard : AppRoute()
    data object AstroRequests : AppRoute()
    data object AstroEarnings : AppRoute()
    data object AstroHistory : AppRoute()
    data object AstroProfileSettings : AppRoute()

    // Astrologer Secondary Screens
    data class AstroChat(val customerName: String, val topic: String) : AppRoute()
    data object AstroRegistration : AppRoute()

    // Admin Sections
    data object AdminDashboard : AppRoute()
    data object AdminAstrologers : AppRoute()
    data object AdminCustomers : AppRoute()
    data object AdminConsultations : AppRoute()
    data object AdminFinance : AppRoute()
    data object AdminMarketing : AppRoute()
    data object AdminReports : AppRoute()
    data object AdminSettings : AppRoute()
}
