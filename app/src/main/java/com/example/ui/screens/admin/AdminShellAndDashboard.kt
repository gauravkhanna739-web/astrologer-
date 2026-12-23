package com.example.ui.screens.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.data.MockData
import com.example.ui.model.VerificationStatus
import com.example.ui.state.AppRoute
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

data class AdminNavItem(val route: AppRoute, val label: String, val icon: ImageVector)

val adminNavItems = listOf(
    AdminNavItem(AppRoute.AdminDashboard, "Dashboard", Icons.Default.Dashboard),
    AdminNavItem(AppRoute.AdminAstrologers, "Astrologers", Icons.Default.Psychology),
    AdminNavItem(AppRoute.AdminCustomers, "Customers", Icons.Default.People),
    AdminNavItem(AppRoute.AdminConsultations, "Consultations", Icons.Default.Forum),
    AdminNavItem(AppRoute.AdminFinance, "Finance", Icons.Default.AccountBalance),
    AdminNavItem(AppRoute.AdminMarketing, "Marketing", Icons.Default.Campaign),
    AdminNavItem(AppRoute.AdminReports, "Reports", Icons.Default.BarChart),
    AdminNavItem(AppRoute.AdminSettings, "Settings", Icons.Default.Settings)
)

@Composable
fun AdminShell(
    currentRoute: AppRoute,
    onSelectRoute: (AppRoute) -> Unit,
    onSwitchRole: () -> Unit,
    content: @Composable () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        val isWide = maxWidth >= 720.dp
        if (isWide) {
            Row(modifier = Modifier.fillMaxSize()) {
                // Desktop / Tablet Sidebar
                Column(
                    modifier = Modifier
                        .width(220.dp)
                        .fillMaxHeight()
                        .background(DeepRoyalPurple)
                        .statusBarsPadding()
                        .navigationBarsPadding()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("AstroConnect", style = MaterialTheme.typography.headlineSmall, color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                    Text("ADMIN CONSOLE", style = MaterialTheme.typography.labelSmall, color = RadiantGold, modifier = Modifier.padding(horizontal = 8.dp))
                    Spacer(Modifier.height(10.dp))
                    adminNavItems.forEach { item ->
                        val selected = currentRoute == item.route
                        Surface(
                            modifier = Modifier.fillMaxWidth().clickable { onSelectRoute(item.route) },
                            shape = RoundedCornerShape(12.dp),
                            color = if (selected) RoyalAmethyst else Color.Transparent
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(item.icon, contentDescription = null, tint = if (selected) RadiantGold else Color.White.copy(alpha = 0.7f), modifier = Modifier.size(19.dp))
                                Text(item.label, style = MaterialTheme.typography.labelLarge, color = if (selected) Color.White else Color.White.copy(alpha = 0.78f))
                            }
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    OutlinedButton(
                        onClick = onSwitchRole,
                        modifier = Modifier.fillMaxWidth(),
                        border = BorderStroke(1.dp, RadiantGold.copy(alpha = 0.6f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = RadiantGold)
                    ) {
                        Icon(Icons.Default.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Switch Role")
                    }
                }
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) { content() }
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                PurpleTopBar(
                    title = "Admin Console",
                    subtitle = adminNavItems.find { it.route == currentRoute }?.label ?: "Operations",
                    actions = { RoleSwitchButton(onClick = onSwitchRole) }
                )
                // Sleek Horizontal Navigation Bar for Mobile
                Surface(color = SurfaceWhite, shadowElevation = 2.dp) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(adminNavItems) { item ->
                            val selected = currentRoute == item.route
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectRoute(item.route) },
                                leadingIcon = { Icon(item.icon, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag("admin_nav_${item.label.lowercase()}"),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = DeepRoyalPurple,
                                    selectedLabelColor = Color.White,
                                    selectedLeadingIconColor = RadiantGold
                                )
                            )
                        }
                    }
                }
                Box(modifier = Modifier.weight(1f).navigationBarsPadding()) { content() }
            }
        }
    }
}

@Composable
fun AdminDashboardScreen(
    state: AstroUiState,
    onOpenSection: (AppRoute) -> Unit
) {
    val totalAstrologers = state.astrologers.size
    val activeAstrologers = state.astrologers.count { it.isActive && it.verification == VerificationStatus.VERIFIED }
    val pendingApps = state.astrologers.count { it.verification == VerificationStatus.PENDING }
    val pendingPayouts = state.adminPayouts.count { it.status == "Pending" }
    val totalRevenue = 4960000
    val commissionEarned = (totalRevenue * state.platformCommissionPercent) / 100

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Platform Overview", style = MaterialTheme.typography.headlineSmall, color = DeepRoyalPurple)
                    Text("Real-time marketplace demo metrics", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
                DemoDataBadge("Demo KPIs")
            }
        }

        if (pendingApps > 0) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = WarmGoldContainer,
                    border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth().clickable { onOpenSection(AppRoute.AdminAstrologers) }
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Default.PendingActions, contentDescription = null, tint = BronzeGold)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("$pendingApps pending astrologer applications", style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple, fontWeight = FontWeight.Bold)
                            Text("Tap to review, approve or reject", style = MaterialTheme.typography.labelSmall, color = BronzeGold)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = BronzeGold)
                    }
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricKpiCard("Total Users", "52,840", Icons.Default.People, RoyalAmethyst, SoftLavender, "+18%", Modifier.weight(1f)) { onOpenSection(AppRoute.AdminCustomers) }
                MetricKpiCard("Total Astrologers", "$totalAstrologers", Icons.Default.Psychology, SapphireInfo, SapphireContainer, null, Modifier.weight(1f)) { onOpenSection(AppRoute.AdminAstrologers) }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricKpiCard("Active Astrologers", "$activeAstrologers", Icons.Default.Verified, EmeraldOnline, EmeraldContainer, "Live", Modifier.weight(1f)) { onOpenSection(AppRoute.AdminAstrologers) }
                MetricKpiCard("Pending Apps", "$pendingApps", Icons.Default.HourglassTop, BronzeGold, WarmGoldContainer, null, Modifier.weight(1f)) { onOpenSection(AppRoute.AdminAstrologers) }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricKpiCard("Consultations", "48,920", Icons.Default.Forum, VibrantOrchid, MistLavender, "+24%", Modifier.weight(1f)) { onOpenSection(AppRoute.AdminConsultations) }
                MetricKpiCard("Total Revenue", "₹49.6L", Icons.Default.CurrencyRupee, EmeraldOnline, EmeraldContainer, "+15%", Modifier.weight(1f)) { onOpenSection(AppRoute.AdminFinance) }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricKpiCard("Commission (${state.platformCommissionPercent}%)", formatInr(commissionEarned), Icons.AutoMirrored.Filled.TrendingUp, DeepRoyalPurple, SoftLavender, null, Modifier.weight(1f)) { onOpenSection(AppRoute.AdminFinance) }
                MetricKpiCard("Pending Payouts", "$pendingPayouts", Icons.Default.AccountBalance, CrimsonAlert, CrimsonContainer, null, Modifier.weight(1f)) { onOpenSection(AppRoute.AdminFinance) }
            }
        }

        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Monthly Revenue (₹ Lakhs)", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        TextButton(onClick = { onOpenSection(AppRoute.AdminReports) }) { Text("Full Reports") }
                    }
                    BarAnalyticsChart(MockData.monthlyRevenueLakhs, MockData.monthLabels, unitPrefix = "₹", unitSuffix = "L")
                }
            }
        }
    }
}
