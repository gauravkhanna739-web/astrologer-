package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.AstroToastBanner
import com.example.ui.model.ConsultationType
import com.example.ui.screens.admin.*
import com.example.ui.screens.astrologer.*
import com.example.ui.screens.customer.*
import com.example.ui.screens.entry.RoleSelectionScreen
import com.example.ui.screens.entry.SplashScreen
import com.example.ui.state.AppRoute
import com.example.ui.state.AstroConnectViewModel
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AstroConnectTheme {
                AstroConnectApp()
            }
        }
    }
}

private data class NavTab(val route: AppRoute, val label: String, val icon: ImageVector)

private val customerTabs = listOf(
    NavTab(AppRoute.CustomerHome, "Home", Icons.Default.Home),
    NavTab(AppRoute.CustomerAstrologers, "Astrologers", Icons.Default.Psychology),
    NavTab(AppRoute.CustomerConsultations, "Sessions", Icons.Default.Forum),
    NavTab(AppRoute.CustomerWallet, "Wallet", Icons.Default.AccountBalanceWallet),
    NavTab(AppRoute.CustomerProfile, "Profile", Icons.Default.Person)
)

private val astrologerTabs = listOf(
    NavTab(AppRoute.AstroDashboard, "Dashboard", Icons.Default.Dashboard),
    NavTab(AppRoute.AstroRequests, "Requests", Icons.Default.NotificationsActive),
    NavTab(AppRoute.AstroEarnings, "Earnings", Icons.Default.CurrencyRupee),
    NavTab(AppRoute.AstroHistory, "History", Icons.Default.History),
    NavTab(AppRoute.AstroProfileSettings, "Profile", Icons.Default.ManageAccounts)
)

@Composable
fun AstroConnectApp(vm: AstroConnectViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val route = state.currentRoute

    BackHandler(enabled = state.backStack.size > 1) {
        vm.navigateBack()
    }

    val showCustomerBottomBar = route is AppRoute.CustomerHome ||
        route is AppRoute.CustomerAstrologers ||
        route is AppRoute.CustomerConsultations ||
        route is AppRoute.CustomerWallet ||
        route is AppRoute.CustomerProfile

    val showAstrologerBottomBar = route is AppRoute.AstroDashboard ||
        route is AppRoute.AstroRequests ||
        route is AppRoute.AstroEarnings ||
        route is AppRoute.AstroHistory ||
        route is AppRoute.AstroProfileSettings

    val isAdminRoute = route is AppRoute.AdminDashboard ||
        route is AppRoute.AdminAstrologers ||
        route is AppRoute.AdminCustomers ||
        route is AppRoute.AdminConsultations ||
        route is AppRoute.AdminFinance ||
        route is AppRoute.AdminMarketing ||
        route is AppRoute.AdminReports ||
        route is AppRoute.AdminSettings

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                when {
                    showCustomerBottomBar -> AstroBottomNavBar(customerTabs, route) { vm.selectTab(it) }
                    showAstrologerBottomBar -> AstroBottomNavBar(astrologerTabs, route) { vm.selectTab(it) }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = innerPadding.calculateBottomPadding())
            ) {
                if (isAdminRoute) {
                    AdminShell(
                        currentRoute = route,
                        onSelectRoute = { vm.selectTab(it) },
                        onSwitchRole = { vm.openRoleSwitcher() }
                    ) {
                        when (route) {
                            AppRoute.AdminDashboard -> AdminDashboardScreen(state) { vm.selectTab(it) }
                            AppRoute.AdminAstrologers -> AdminAstrologersScreen(
                                astrologers = state.astrologers,
                                onSetVerification = vm::setAstrologerVerification,
                                onToggleActive = vm::toggleAstrologerActive
                            )
                            AppRoute.AdminCustomers -> AdminCustomersScreen(state.adminCustomers)
                            AppRoute.AdminConsultations -> AdminConsultationsScreen(state)
                            AppRoute.AdminFinance -> AdminFinanceScreen(
                                state = state,
                                onUpdatePayout = vm::updatePayoutStatus,
                                onApproveRefund = vm::approveRefund
                            )
                            AppRoute.AdminMarketing -> AdminMarketingScreen(
                                state = state,
                                onToggleBanner = vm::toggleBanner,
                                onToggleCoupon = vm::toggleCoupon,
                                onAddCoupon = vm::addCoupon,
                                onSendPush = vm::sendPushCampaign
                            )
                            AppRoute.AdminReports -> AdminReportsScreen(state)
                            AppRoute.AdminSettings -> AdminSettingsScreen(
                                commissionPercent = state.platformCommissionPercent,
                                onUpdateCommission = vm::updateCommissionPercent,
                                onSwitchRole = vm::openRoleSwitcher
                            )
                            else -> AdminDashboardScreen(state) { vm.selectTab(it) }
                        }
                    }
                } else {
                    Crossfade(targetState = route, label = "astro_nav") { screen ->
                        when (screen) {
                            AppRoute.Splash -> SplashScreen(
                                onFinished = { vm.navigateTo(AppRoute.RoleSelect, clearStack = true) }
                            )
                            AppRoute.RoleSelect -> RoleSelectionScreen(
                                onSelectRole = vm::enterRole
                            )

                            // Customer Screens
                            AppRoute.CustomerHome -> CustomerHomeScreen(
                                state = state,
                                onSwitchRole = vm::openRoleSwitcher,
                                onOpenWallet = { vm.selectTab(AppRoute.CustomerWallet) },
                                onOpenProfile = { vm.selectTab(AppRoute.CustomerProfile) },
                                onOpenAstrologerList = { vm.openAstrologerListWithCategory(it) },
                                onOpenAstrologerDetail = { vm.navigateTo(AppRoute.AstrologerDetail(it)) },
                                onStartChat = { vm.navigateTo(AppRoute.CustomerChat(it)) },
                                onStartCall = { vm.navigateTo(AppRoute.VoiceCall(it)) },
                                onOpenKundli = { vm.navigateTo(AppRoute.Kundli) },
                                onOpenHoroscope = { vm.navigateTo(AppRoute.Horoscope(it)) },
                                onOpenOtherService = { vm.navigateTo(AppRoute.OtherServices(it)) },
                                onOpenBooking = { vm.navigateTo(AppRoute.Booking()) },
                                onApplyBannerPromo = vm::applyPromoCode
                            )
                            AppRoute.CustomerAstrologers -> AstrologerListScreen(
                                astrologers = state.astrologers,
                                initialCategory = state.selectedListCategory,
                                onSwitchRole = vm::openRoleSwitcher,
                                onOpenDetail = { vm.navigateTo(AppRoute.AstrologerDetail(it)) },
                                onStartChat = { vm.navigateTo(AppRoute.CustomerChat(it)) },
                                onStartCall = { vm.navigateTo(AppRoute.VoiceCall(it)) }
                            )
                            AppRoute.CustomerConsultations -> CustomerConsultationsScreen(
                                state = state,
                                onSwitchRole = vm::openRoleSwitcher,
                                onOpenChat = { vm.navigateTo(AppRoute.CustomerChat(it)) },
                                onOpenBooking = { vm.navigateTo(AppRoute.Booking()) },
                                onOpenAstrologers = { vm.selectTab(AppRoute.CustomerAstrologers) }
                            )
                            AppRoute.CustomerWallet -> CustomerWalletScreen(
                                state = state,
                                onSwitchRole = vm::openRoleSwitcher,
                                onRecharge = vm::rechargeWallet,
                                onApplyCoupon = vm::applyPromoCode
                            )
                            AppRoute.CustomerProfile -> CustomerProfileScreen(
                                state = state,
                                onAddFamilyProfile = vm::addFamilyProfile,
                                onOpenConsultations = { vm.selectTab(AppRoute.CustomerConsultations) },
                                onOpenWallet = { vm.selectTab(AppRoute.CustomerWallet) },
                                onOpenKundli = { vm.navigateTo(AppRoute.Kundli) },
                                onOpenRoleSwitcher = vm::openRoleSwitcher,
                                onNotify = { vm.showToast(it) }
                            )
                            is AppRoute.AstrologerDetail -> {
                                val astro = vm.getAstrologer(screen.astrologerId)
                                AstrologerProfileScreen(
                                    astrologer = astro,
                                    onBack = { vm.navigateBack() },
                                    onStartChat = { vm.navigateTo(AppRoute.CustomerChat(astro.id)) },
                                    onStartVoiceCall = { vm.navigateTo(AppRoute.VoiceCall(astro.id)) },
                                    onStartVideoCall = { vm.navigateTo(AppRoute.VideoCall(astro.id)) },
                                    onBookAppointment = { vm.navigateTo(AppRoute.Booking(astro.id)) }
                                )
                            }
                            is AppRoute.CustomerChat -> {
                                val astro = vm.getAstrologer(screen.astrologerId)
                                CustomerChatScreen(
                                    astrologer = astro,
                                    messages = state.customerChatMessages,
                                    isTyping = state.customerChatTyping,
                                    sessionSeconds = state.activeSessionSeconds,
                                    onSendMessage = vm::sendCustomerMessage,
                                    onEndConsultation = { vm.endCustomerSession(astro, ConsultationType.CHAT) },
                                    onBack = { vm.navigateBack() }
                                )
                            }
                            is AppRoute.VoiceCall -> {
                                val astro = vm.getAstrologer(screen.astrologerId)
                                VoiceCallScreen(
                                    astrologer = astro,
                                    sessionSeconds = state.activeSessionSeconds,
                                    isMuted = state.isMuted,
                                    isSpeakerOn = state.isSpeakerOn,
                                    onToggleMute = vm::toggleMute,
                                    onToggleSpeaker = vm::toggleSpeaker,
                                    onEndCall = { vm.endCustomerSession(astro, ConsultationType.VOICE) }
                                )
                            }
                            is AppRoute.VideoCall -> {
                                val astro = vm.getAstrologer(screen.astrologerId)
                                VideoCallScreen(
                                    astrologer = astro,
                                    sessionSeconds = state.activeSessionSeconds,
                                    isMuted = state.isMuted,
                                    isCameraOn = state.isCameraOn,
                                    onToggleMute = vm::toggleMute,
                                    onToggleCamera = vm::toggleCamera,
                                    onEndCall = { vm.endCustomerSession(astro, ConsultationType.VIDEO) }
                                )
                            }
                            AppRoute.Kundli -> KundliScreen(
                                report = state.kundliReport,
                                defaultName = state.customerName,
                                defaultDob = state.customerBirthDate,
                                defaultPlace = state.customerBirthPlace,
                                onGenerate = vm::generateKundli,
                                onBack = { vm.navigateBack() }
                            )
                            is AppRoute.Horoscope -> HoroscopeScreen(
                                selectedSignId = state.selectedZodiacId,
                                onSelectSign = vm::selectZodiac,
                                onTalkToAstrologer = { vm.selectTab(AppRoute.CustomerAstrologers) },
                                onBack = { vm.navigateBack() }
                            )
                            is AppRoute.OtherServices -> OtherServicesScreen(
                                initialServiceId = screen.initialServiceId,
                                drawnCard = state.drawnTarotCard,
                                onDrawTarotCard = vm::drawRandomTarotCard,
                                onBookExpert = { vm.navigateTo(AppRoute.Booking()) },
                                onBack = { vm.navigateBack() }
                            )
                            is AppRoute.Booking -> BookingScreen(
                                astrologers = state.astrologers,
                                preselectedAstrologerId = screen.preselectedAstrologerId,
                                onConfirm = vm::createBooking,
                                onBack = { vm.navigateBack() }
                            )
                            is AppRoute.BookingConfirmation -> BookingConfirmationScreen(
                                booking = state.bookings.find { it.id == screen.bookingId },
                                onViewBookings = { vm.selectTab(AppRoute.CustomerConsultations) },
                                onGoHome = { vm.selectTab(AppRoute.CustomerHome) }
                            )

                            // Astrologer Screens
                            AppRoute.AstroDashboard -> AstrologerDashboardScreen(
                                state = state,
                                onSwitchRole = vm::openRoleSwitcher,
                                onToggleOnline = vm::toggleAstrologerOnline,
                                onOpenRequests = { vm.selectTab(AppRoute.AstroRequests) },
                                onOpenEarnings = { vm.selectTab(AppRoute.AstroEarnings) },
                                onOpenChat = { n, t -> vm.navigateTo(AppRoute.AstroChat(n, t)) },
                                onOpenRegistration = { vm.navigateTo(AppRoute.AstroRegistration) },
                                onOpenSettings = { vm.selectTab(AppRoute.AstroProfileSettings) }
                            )
                            AppRoute.AstroRequests -> AstrologerRequestsScreen(
                                requests = state.incomingRequests,
                                onSwitchRole = vm::openRoleSwitcher,
                                onAccept = vm::acceptRequest,
                                onReject = vm::rejectRequest,
                                onOpenChat = { n, t -> vm.navigateTo(AppRoute.AstroChat(n, t)) }
                            )
                            AppRoute.AstroEarnings -> AstrologerEarningsScreen(
                                state = state,
                                onSwitchRole = vm::openRoleSwitcher,
                                onRequestPayout = vm::requestPayout
                            )
                            AppRoute.AstroHistory -> AstrologerHistoryScreen(
                                history = state.astrologerHistory,
                                onSwitchRole = vm::openRoleSwitcher,
                                onOpenChat = { n, t -> vm.navigateTo(AppRoute.AstroChat(n, t)) }
                            )
                            AppRoute.AstroProfileSettings -> AstrologerProfileSettingsScreen(
                                profile = state.astrologerProfile,
                                onSwitchRole = vm::openRoleSwitcher,
                                onOpenRegistration = { vm.navigateTo(AppRoute.AstroRegistration) },
                                onSave = vm::updateAstrologerSettings
                            )
                            is AppRoute.AstroChat -> AstrologerChatScreen(
                                customerName = screen.customerName,
                                topic = screen.topic,
                                ratePerMin = state.astrologerProfile.chatPrice,
                                messages = state.astroChatMessages,
                                isTyping = state.astroChatTyping,
                                sessionSeconds = state.activeSessionSeconds,
                                onSendMessage = vm::sendAstroMessage,
                                onEndSession = { vm.endAstroSession(screen.customerName) },
                                onBack = { vm.navigateBack() }
                            )
                            AppRoute.AstroRegistration -> AstrologerRegistrationScreen(
                                onSubmit = vm::submitAstrologerRegistration,
                                onBack = { vm.navigateBack() }
                            )
                            else -> RoleSelectionScreen(onSelectRole = vm::enterRole)
                        }
                    }
                }
            }
        }

        // Global Toast Feedback Banner
        AstroToastBanner(
            message = state.toastMessage,
            isError = state.toastIsError,
            onDismiss = vm::dismissToast,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
        )
    }
}

@Composable
private fun AstroBottomNavBar(
    tabs: List<NavTab>,
    currentRoute: AppRoute,
    onSelect: (AppRoute) -> Unit
) {
    NavigationBar(
        containerColor = SurfaceWhite,
        tonalElevation = 4.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        tabs.forEach { tab ->
            val selected = currentRoute == tab.route
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(tab.route) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label, maxLines = 1, softWrap = false, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = DeepRoyalPurple,
                    selectedTextColor = DeepRoyalPurple,
                    indicatorColor = WarmGoldContainer,
                    unselectedIconColor = TextTertiary,
                    unselectedTextColor = TextTertiary
                )
            )
        }
    }
}
