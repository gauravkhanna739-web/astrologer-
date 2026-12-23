package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ui.data.MockData
import com.example.ui.model.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AstroUiState(
    val currentRole: UserRole = UserRole.CUSTOMER,
    val backStack: List<AppRoute> = listOf(AppRoute.Splash),
    val toastMessage: String? = null,
    val toastIsError: Boolean = false,

    // Customer Data
    val customerName: String = "Aarav Khanna",
    val customerPhone: String = "+91 98102 44410",
    val customerEmail: String = "aarav.khanna@example.com",
    val customerBirthDate: String = "14 Aug 1995",
    val customerBirthPlace: String = "New Delhi, India",
    val walletBalance: Int = 850,
    val promoCredits: Int = 125,
    val astrologers: List<Astrologer> = MockData.initialAstrologers,
    val walletTransactions: List<WalletTransaction> = MockData.initialWalletTransactions,
    val bookings: List<BookingRecord> = MockData.initialBookings,
    val customerHistory: List<ConsultationHistoryItem> = MockData.initialCustomerHistory,
    val familyProfiles: List<FamilyProfile> = MockData.initialFamilyProfiles,
    val selectedZodiacId: String = "aries",
    val kundliReport: KundliReport? = null,
    val drawnTarotCard: TarotCard = MockData.tarotDeck.first(),
    val appliedCoupon: String? = null,
    val selectedListCategory: String = "All",

    // Active Customer Chat & Call Simulation
    val customerChatMessages: List<ChatMessage> = MockData.initialChatMessages,
    val customerChatTyping: Boolean = false,
    val activeSessionSeconds: Int = 0,
    val isMuted: Boolean = false,
    val isSpeakerOn: Boolean = true,
    val isCameraOn: Boolean = true,

    // Astrologer Role Data
    val astrologerProfile: AstrologerProfileState = AstrologerProfileState(),
    val incomingRequests: List<IncomingRequest> = MockData.initialIncomingRequests,
    val astrologerHistory: List<ConsultationHistoryItem> = MockData.initialAstrologerHistory,
    val astroChatMessages: List<ChatMessage> = listOf(
        ChatMessage("am1", false, "Namaste Pandit ji! I just switched jobs and wanted clarity on my growth.", "11:02 AM")
    ),
    val astroChatTyping: Boolean = false,
    val registrationApplications: List<RegistrationApplication> = emptyList(),

    // Admin Role Data
    val adminCustomers: List<CustomerAdminRecord> = MockData.initialCustomers,
    val adminPayouts: List<PayoutRecord> = MockData.initialPayouts,
    val adminCoupons: List<CouponItem> = MockData.initialCoupons,
    val adminBanners: List<PromoBannerItem> = MockData.initialBanners,
    val adminRefunds: List<RefundRecord> = MockData.initialRefunds,
    val platformCommissionPercent: Int = 25,
    val sentPushCount: Int = 14,
    val lastPushPreview: String? = null
) {
    val currentRoute: AppRoute get() = backStack.lastOrNull() ?: AppRoute.RoleSelect
}

class AstroConnectViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AstroUiState())
    val uiState: StateFlow<AstroUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var toastJob: Job? = null
    private var replyIndex = 0
    private var customerReplyIndex = 0

    // --- Navigation ---
    fun navigateTo(route: AppRoute, clearStack: Boolean = false) {
        stopTimerIfLeavingSession(route)
        _uiState.update { state ->
            val newStack = if (clearStack) listOf(route) else state.backStack + route
            state.copy(backStack = newStack)
        }
        if (route is AppRoute.CustomerChat || route is AppRoute.VoiceCall ||
            route is AppRoute.VideoCall || route is AppRoute.AstroChat
        ) {
            startSessionTimer()
        }
    }

    fun selectTab(route: AppRoute) {
        stopTimerIfLeavingSession(route)
        _uiState.update { state -> state.copy(backStack = listOf(route)) }
    }

    fun openAstrologerListWithCategory(category: String?) {
        stopTimerIfLeavingSession(AppRoute.CustomerAstrologers)
        _uiState.update { state ->
            state.copy(
                selectedListCategory = category ?: "All",
                backStack = listOf(AppRoute.CustomerAstrologers)
            )
        }
    }

    fun navigateBack(): Boolean {
        val stack = _uiState.value.backStack
        if (stack.size <= 1) return false
        val previous = stack[stack.size - 2]
        stopTimerIfLeavingSession(previous)
        _uiState.update { state -> state.copy(backStack = stack.dropLast(1)) }
        return true
    }

    fun enterRole(role: UserRole) {
        val startRoute = when (role) {
            UserRole.CUSTOMER -> AppRoute.CustomerHome
            UserRole.ASTROLOGER -> AppRoute.AstroDashboard
            UserRole.ADMIN -> AppRoute.AdminDashboard
        }
        _uiState.update { it.copy(currentRole = role, backStack = listOf(startRoute)) }
        showToast("Switched to ${role.label} demo experience")
    }

    fun openRoleSwitcher() {
        stopTimer()
        _uiState.update { it.copy(backStack = listOf(AppRoute.RoleSelect)) }
    }

    // --- Toast Feedback ---
    fun showToast(message: String, isError: Boolean = false) {
        toastJob?.cancel()
        _uiState.update { it.copy(toastMessage = message, toastIsError = isError) }
        toastJob = viewModelScope.launch {
            delay(2800)
            _uiState.update { it.copy(toastMessage = null) }
        }
    }

    fun dismissToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    // --- Live Session Timer ---
    private fun startSessionTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(activeSessionSeconds = 0, isMuted = false, isSpeakerOn = true, isCameraOn = true) }
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                _uiState.update { it.copy(activeSessionSeconds = it.activeSessionSeconds + 1) }
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    private fun stopTimerIfLeavingSession(nextRoute: AppRoute) {
        val isSession = nextRoute is AppRoute.CustomerChat ||
            nextRoute is AppRoute.VoiceCall ||
            nextRoute is AppRoute.VideoCall ||
            nextRoute is AppRoute.AstroChat
        if (!isSession) stopTimer()
    }

    fun toggleMute() = _uiState.update { it.copy(isMuted = !it.isMuted) }
    fun toggleSpeaker() = _uiState.update { it.copy(isSpeakerOn = !it.isSpeakerOn) }
    fun toggleCamera() = _uiState.update { it.copy(isCameraOn = !it.isCameraOn) }

    // --- Customer Actions ---
    fun getAstrologer(id: String): Astrologer =
        _uiState.value.astrologers.find { it.id == id } ?: _uiState.value.astrologers.first()

    fun sendCustomerMessage(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        val newMsg = ChatMessage(
            id = "m_${System.currentTimeMillis()}",
            senderIsUser = true,
            text = clean,
            timestamp = "Now"
        )
        _uiState.update { it.copy(customerChatMessages = it.customerChatMessages + newMsg, customerChatTyping = true) }
        viewModelScope.launch {
            delay(1300)
            val reply = MockData.simulatedAstroReplies[replyIndex % MockData.simulatedAstroReplies.size]
            replyIndex++
            val astroMsg = ChatMessage(
                id = "a_${System.currentTimeMillis()}",
                senderIsUser = false,
                text = reply,
                timestamp = "Now"
            )
            _uiState.update {
                it.copy(
                    customerChatMessages = it.customerChatMessages + astroMsg,
                    customerChatTyping = false
                )
            }
        }
    }

    fun endCustomerSession(astrologer: Astrologer, type: ConsultationType) {
        val secs = _uiState.value.activeSessionSeconds.coerceAtLeast(60)
        val mins = ((secs + 59) / 60).coerceAtLeast(1)
        val rate = when (type) {
            ConsultationType.CHAT -> astrologer.chatPricePerMin
            ConsultationType.VOICE -> astrologer.callPricePerMin
            ConsultationType.VIDEO -> astrologer.videoPricePerMin
        }
        val cost = (mins * rate).coerceAtMost(_uiState.value.walletBalance)
        stopTimer()
        _uiState.update { state ->
            state.copy(
                walletBalance = (state.walletBalance - cost).coerceAtLeast(0),
                walletTransactions = listOf(
                    WalletTransaction(
                        id = "tx_${System.currentTimeMillis()}",
                        title = "${type.label} with ${astrologer.name}",
                        subtitle = "$mins min(s) @ ₹$rate/min • Demo",
                        amount = cost,
                        isCredit = false,
                        dateLabel = "Just now"
                    )
                ) + state.walletTransactions,
                customerHistory = listOf(
                    ConsultationHistoryItem(
                        id = "ch_${System.currentTimeMillis()}",
                        partnerName = astrologer.name,
                        partnerSub = "${type.label} • $mins min(s)",
                        type = type,
                        durationMinutes = mins,
                        amount = cost,
                        date = "Just now",
                        status = "Completed"
                    )
                ) + state.customerHistory
            )
        }
        navigateBack()
        showToast("Demo ${type.label} ended ($mins min • ₹$cost deducted)")
    }

    fun rechargeWallet(pack: RechargePackage) {
        val bonus = (pack.amount * pack.bonusPercent) / 100
        _uiState.update { state ->
            state.copy(
                walletBalance = state.walletBalance + pack.amount,
                promoCredits = state.promoCredits + bonus,
                walletTransactions = listOf(
                    WalletTransaction(
                        id = "rc_${System.currentTimeMillis()}",
                        title = "Added to Wallet (Demo)",
                        subtitle = "Simulated payment • +₹$bonus promo bonus",
                        amount = pack.amount,
                        isCredit = true,
                        dateLabel = "Just now"
                    )
                ) + state.walletTransactions
            )
        }
        showToast("Added ₹${pack.amount} + ₹$bonus bonus credits (Demo)")
    }

    fun applyPromoCode(code: String) {
        val normalized = code.trim().uppercase()
        if (normalized.isEmpty()) {
            showToast("Enter a promo code first", isError = true)
            return
        }
        val exists = _uiState.value.adminCoupons.any { it.code.equals(normalized, ignoreCase = true) && it.isActive }
        if (exists) {
            _uiState.update { it.copy(appliedCoupon = normalized, promoCredits = it.promoCredits + 50) }
            showToast("Code $normalized applied! +₹50 demo bonus")
        } else {
            showToast("Invalid or inactive promo code", isError = true)
        }
    }

    fun generateKundli(name: String, dob: String, time: String, place: String) {
        val report = MockData.generateDemoKundli(name, dob, time, place)
        _uiState.update { it.copy(kundliReport = report) }
        showToast("Sample Kundli generated (Demo Data)")
    }

    fun selectZodiac(signId: String) = _uiState.update { it.copy(selectedZodiacId = signId) }

    fun drawRandomTarotCard() {
        val current = _uiState.value.drawnTarotCard
        val next = MockData.tarotDeck.filter { it.name != current.name }.random()
        _uiState.update { it.copy(drawnTarotCard = next) }
        showToast("Revealed: ${next.name}")
    }

    fun createBooking(
        astrologer: Astrologer,
        type: ConsultationType,
        date: String,
        timeSlot: String,
        notes: String
    ) {
        val fee = when (type) {
            ConsultationType.CHAT -> astrologer.chatPricePerMin * 15
            ConsultationType.VOICE -> astrologer.callPricePerMin * 15
            ConsultationType.VIDEO -> astrologer.videoPricePerMin * 15
        }
        val record = BookingRecord(
            id = "BK${(1000..9999).random()}",
            astrologerId = astrologer.id,
            astrologerName = astrologer.name,
            type = type,
            date = date,
            timeSlot = timeSlot,
            fee = fee,
            status = BookingStatus.UPCOMING,
            notes = notes.ifBlank { "General life guidance" }
        )
        _uiState.update { it.copy(bookings = listOf(record) + it.bookings) }
        navigateTo(AppRoute.BookingConfirmation(record.id))
    }

    fun addFamilyProfile(name: String, relation: String, dob: String, place: String) {
        if (name.isBlank()) {
            showToast("Please enter a name", isError = true)
            return
        }
        val item = FamilyProfile("f_${System.currentTimeMillis()}", name.trim(), relation.ifBlank { "Family" }, dob.ifBlank { "01 Jan 1995" }, place.ifBlank { "Mumbai" })
        _uiState.update { it.copy(familyProfiles = it.familyProfiles + item) }
        showToast("Saved ${item.name} to Family Profiles")
    }

    // --- Astrologer Actions ---
    fun toggleAstrologerOnline() {
        _uiState.update {
            val next = !it.astrologerProfile.isOnline
            it.copy(astrologerProfile = it.astrologerProfile.copy(isOnline = next))
        }
        val online = _uiState.value.astrologerProfile.isOnline
        showToast(if (online) "You are now Online for consultations" else "You are now Offline")
    }

    fun acceptRequest(requestId: String) {
        val req = _uiState.value.incomingRequests.find { it.id == requestId } ?: return
        _uiState.update { state ->
            state.copy(
                incomingRequests = state.incomingRequests.map {
                    if (it.id == requestId) it.copy(status = RequestStatus.ACCEPTED) else it
                }
            )
        }
        showToast("Accepted ${req.customerName}'s ${req.type.label} request")
    }

    fun rejectRequest(requestId: String) {
        val req = _uiState.value.incomingRequests.find { it.id == requestId } ?: return
        _uiState.update { state ->
            state.copy(
                incomingRequests = state.incomingRequests.map {
                    if (it.id == requestId) it.copy(status = RequestStatus.REJECTED) else it
                }
            )
        }
        showToast("Declined ${req.customerName}'s request")
    }

    fun sendAstroMessage(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        val msg = ChatMessage("am_${System.currentTimeMillis()}", true, clean, "Now")
        _uiState.update { it.copy(astroChatMessages = it.astroChatMessages + msg, astroChatTyping = true) }
        viewModelScope.launch {
            delay(1300)
            val reply = MockData.simulatedCustomerMessages[customerReplyIndex % MockData.simulatedCustomerMessages.size]
            customerReplyIndex++
            _uiState.update {
                it.copy(
                    astroChatMessages = it.astroChatMessages + ChatMessage("cm_${System.currentTimeMillis()}", false, reply, "Now"),
                    astroChatTyping = false
                )
            }
        }
    }

    fun endAstroSession(customerName: String) {
        val mins = ((_uiState.value.activeSessionSeconds.coerceAtLeast(60) + 59) / 60).coerceAtLeast(1)
        val earning = mins * _uiState.value.astrologerProfile.chatPrice
        stopTimer()
        _uiState.update { state ->
            val p = state.astrologerProfile
            state.copy(
                astrologerProfile = p.copy(
                    todayEarnings = p.todayEarnings + earning,
                    availableBalance = p.availableBalance + earning,
                    totalConsultations = p.totalConsultations + 1
                ),
                astrologerHistory = listOf(
                    ConsultationHistoryItem(
                        id = "ah_${System.currentTimeMillis()}",
                        partnerName = customerName,
                        partnerSub = "Chat • $mins min(s)",
                        type = ConsultationType.CHAT,
                        durationMinutes = mins,
                        amount = earning,
                        date = "Just now",
                        status = "Completed"
                    )
                ) + state.astrologerHistory
            )
        }
        navigateBack()
        showToast("Session completed • +₹$earning added to earnings")
    }

    fun requestPayout(amount: Int) {
        val avail = _uiState.value.astrologerProfile.availableBalance
        if (amount <= 0 || amount > avail) {
            showToast("Enter a valid payout amount up to ₹$avail", isError = true)
            return
        }
        _uiState.update { state ->
            state.copy(
                astrologerProfile = state.astrologerProfile.copy(availableBalance = avail - amount),
                adminPayouts = listOf(
                    PayoutRecord("p_${System.currentTimeMillis()}", state.astrologerProfile.name, amount, "Just now", "4821", "Pending")
                ) + state.adminPayouts
            )
        }
        showToast("Payout request of ₹$amount submitted (Demo)")
    }

    fun updateAstrologerSettings(
        bio: String,
        chatPrice: Int,
        callPrice: Int,
        videoPrice: Int,
        workingHours: String,
        languages: List<String>,
        specialities: List<String>,
        availableDays: Set<String>
    ) {
        _uiState.update { state ->
            state.copy(
                astrologerProfile = state.astrologerProfile.copy(
                    bio = bio,
                    chatPrice = chatPrice,
                    callPrice = callPrice,
                    videoPrice = videoPrice,
                    workingHours = workingHours,
                    languages = languages,
                    specialities = specialities,
                    availableDays = availableDays
                )
            )
        }
        showToast("Profile & consultation rates updated")
    }

    fun submitAstrologerRegistration(app: RegistrationApplication) {
        val newAstro = Astrologer(
            id = "a_reg_${System.currentTimeMillis()}",
            name = app.fullName.ifBlank { "New Applicant" },
            title = app.qualification.ifBlank { "Vedic Astrologer" },
            experienceYears = app.experienceYears.toIntOrNull() ?: 5,
            specialities = app.specialities.split(",").map { it.trim() }.filter { it.isNotEmpty() }.ifEmpty { listOf("Vedic") },
            languages = app.languages.split(",").map { it.trim() }.filter { it.isNotEmpty() }.ifEmpty { listOf("Hindi", "English") },
            rating = 4.5f,
            reviewCount = 0,
            totalConsultations = 0,
            chatPricePerMin = 20,
            callPricePerMin = 30,
            videoPricePerMin = 45,
            status = AvailabilityStatus.OFFLINE,
            verification = VerificationStatus.PENDING,
            bio = app.intro.ifBlank { "Recently submitted application awaiting admin approval." },
            education = app.qualification.ifBlank { "Self-certified Practitioner" },
            avatarStyle = AvatarStyle.MONOGRAM,
            avatarTint = androidx.compose.ui.graphics.Color(0xFF5B2D9E),
            zodiacBadge = "✦",
            earningsTotal = 0,
            isActive = false
        )
        _uiState.update { state ->
            state.copy(
                registrationApplications = listOf(app) + state.registrationApplications,
                astrologers = listOf(newAstro) + state.astrologers
            )
        }
        showToast("Application submitted! Visible in Admin > Astrologers.")
        navigateBack()
    }

    // --- Admin Actions ---
    fun setAstrologerVerification(id: String, status: VerificationStatus) {
        _uiState.update { state ->
            state.copy(
                astrologers = state.astrologers.map {
                    if (it.id == id) it.copy(
                        verification = status,
                        isActive = status == VerificationStatus.VERIFIED,
                        status = if (status == VerificationStatus.VERIFIED) AvailabilityStatus.ONLINE else AvailabilityStatus.OFFLINE
                    ) else it
                }
            )
        }
        showToast("Astrologer marked as ${status.label}")
    }

    fun toggleAstrologerActive(id: String) {
        _uiState.update { state ->
            state.copy(
                astrologers = state.astrologers.map {
                    if (it.id == id) it.copy(isActive = !it.isActive) else it
                }
            )
        }
        showToast("Updated astrologer active status")
    }

    fun updatePayoutStatus(id: String, status: String) {
        _uiState.update { state ->
            state.copy(
                adminPayouts = state.adminPayouts.map { if (it.id == id) it.copy(status = status) else it }
            )
        }
        showToast("Payout marked as $status")
    }

    fun approveRefund(id: String) {
        _uiState.update { state ->
            state.copy(
                adminRefunds = state.adminRefunds.map { if (it.id == id) it.copy(status = "Processed") else it }
            )
        }
        showToast("Demo refund processed")
    }

    fun toggleCoupon(id: String) {
        _uiState.update { state ->
            state.copy(
                adminCoupons = state.adminCoupons.map { if (it.id == id) it.copy(isActive = !it.isActive) else it }
            )
        }
    }

    fun addCoupon(code: String, discountLabel: String) {
        val clean = code.trim().uppercase()
        if (clean.isEmpty() || discountLabel.isBlank()) {
            showToast("Enter both coupon code and offer", isError = true)
            return
        }
        _uiState.update { state ->
            state.copy(
                adminCoupons = listOf(
                    CouponItem("cp_${System.currentTimeMillis()}", clean, discountLabel.trim(), 0, true)
                ) + state.adminCoupons
            )
        }
        showToast("Created coupon $clean")
    }

    fun toggleBanner(id: String) {
        _uiState.update { state ->
            state.copy(
                adminBanners = state.adminBanners.map { if (it.id == id) it.copy(isActive = !it.isActive) else it }
            )
        }
    }

    fun sendPushCampaign(title: String, audience: String) {
        if (title.isBlank()) {
            showToast("Enter notification message", isError = true)
            return
        }
        _uiState.update {
            it.copy(sentPushCount = it.sentPushCount + 1, lastPushPreview = "$title • Sent to $audience (Demo)")
        }
        showToast("Demo push notification dispatched to $audience")
    }

    fun updateCommissionPercent(percent: Int) {
        _uiState.update { it.copy(platformCommissionPercent = percent.coerceIn(5, 50)) }
        showToast("Platform commission updated to ${percent.coerceIn(5, 50)}%")
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}
