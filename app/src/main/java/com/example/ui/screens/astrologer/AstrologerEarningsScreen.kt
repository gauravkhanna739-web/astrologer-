package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun AstrologerEarningsScreen(
    state: AstroUiState,
    onSwitchRole: () -> Unit,
    onRequestPayout: (Int) -> Unit
) {
    val profile = state.astrologerProfile
    var showPayoutDialog by remember { mutableStateOf(false) }
    val commissionPct = state.platformCommissionPercent
    val netMonthly = (profile.monthlyEarnings * (100 - commissionPct)) / 100
    val platformFee = profile.monthlyEarnings - netMonthly

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Earnings & Payouts",
            subtitle = "Transparent commission overview",
            actions = { RoleSwitchButton(onClick = onSwitchRole) }
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(shape = RoundedCornerShape(22.dp), color = DeepRoyalPurple) {
                    Column(
                        modifier = Modifier.background(HeroPurpleGradient).padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Withdrawable Balance", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                        Text(formatInr(profile.availableBalance), style = MaterialTheme.typography.displayLarge, color = Color.White)
                        Text("Total Lifetime Earnings: ${formatInr(profile.totalEarnings)}", style = MaterialTheme.typography.labelSmall, color = RadiantGold)
                        Spacer(Modifier.height(4.dp))
                        GoldPrimaryButton(
                            text = "Request Payout (Demo)",
                            onClick = { showPayoutDialog = true },
                            icon = Icons.Default.AccountBalance,
                            modifier = Modifier.fillMaxWidth().testTag("request_payout_btn")
                        )
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricKpiCard("Today", formatInr(profile.todayEarnings), Icons.Default.Today, EmeraldOnline, EmeraldContainer, null, Modifier.weight(1f))
                    MetricKpiCard("This Week", formatInr(profile.weeklyEarnings), Icons.Default.DateRange, RoyalAmethyst, SoftLavender, null, Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricKpiCard("This Month", formatInr(profile.monthlyEarnings), Icons.Default.CalendarMonth, BronzeGold, WarmGoldContainer, null, Modifier.weight(1f))
                    MetricKpiCard("Net Payout", formatInr(netMonthly), Icons.Default.Verified, SapphireInfo, SapphireContainer, "${100 - commissionPct}%", Modifier.weight(1f))
                }
            }

            item {
                Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Monthly Commission Breakdown", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        ScoreProgressRow("Astrologer Share (${100 - commissionPct}%)", 100 - commissionPct, EmeraldOnline)
                        ScoreProgressRow("Platform Commission ($commissionPct%)", commissionPct, RoyalAmethyst)
                        HorizontalDivider(color = OutlineSubtle)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Platform Fee Deducted", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Text(formatInr(platformFee), style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        }
                    }
                }
            }

            item {
                Text("Recent Earnings Ledger", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
            }
            items(state.astrologerHistory, key = { it.id }) { h ->
                Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(h.partnerName, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            Text("${h.partnerSub} • ${h.date}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Text("+${formatInr(h.amount)}", style = MaterialTheme.typography.titleMedium, color = EmeraldOnline, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }

    if (showPayoutDialog) {
        var amountText by remember { mutableStateOf("10000") }
        AlertDialog(
            onDismissRequest = { showPayoutDialog = false },
            title = { Text("Request Bank Payout (Demo)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Available: ${formatInr(profile.availableBalance)} • Account ending ••4821", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    OutlinedTextField(
                        value = amountText,
                        onValueChange = { amountText = it.filter { c -> c.isDigit() } },
                        label = { Text("Amount (INR)") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    onRequestPayout(amountText.toIntOrNull() ?: 0)
                    showPayoutDialog = false
                }) { Text("Submit Request") }
            },
            dismissButton = {
                TextButton(onClick = { showPayoutDialog = false }) { Text("Cancel") }
            }
        )
    }
}
