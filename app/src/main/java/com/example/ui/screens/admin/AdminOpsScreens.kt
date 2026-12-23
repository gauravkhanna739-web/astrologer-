package com.example.ui.screens.admin

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.data.MockData
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun AdminFinanceScreen(
    state: AstroUiState,
    onUpdatePayout: (String, String) -> Unit,
    onApproveRefund: (String) -> Unit
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricKpiCard("Gross Revenue", "₹49.6L", Icons.Default.CurrencyRupee, EmeraldOnline, EmeraldContainer, "+15%", Modifier.weight(1f))
                MetricKpiCard("Commission", "₹${(49.6f * state.platformCommissionPercent / 100f).toInt()}L", Icons.Default.PieChart, RoyalAmethyst, SoftLavender, "${state.platformCommissionPercent}%", Modifier.weight(1f))
            }
        }
        item { Text("Payout Requests", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple) }
        items(state.adminPayouts, key = { it.id }) { p ->
            Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text(p.requesterName, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            Text("Acct ••${p.bankSuffix} • ${p.date}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Text(formatInr(p.amount), style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple, fontWeight = FontWeight.Bold)
                    }
                    if (p.status == "Pending") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { onUpdatePayout(p.id, "Paid") }, colors = ButtonDefaults.buttonColors(containerColor = EmeraldOnline)) {
                                Text("Approve Payout", style = MaterialTheme.typography.labelSmall)
                            }
                            OutlinedButton(onClick = { onUpdatePayout(p.id, "Rejected") }, border = BorderStroke(1.dp, CrimsonAlert), colors = ButtonDefaults.outlinedButtonColors(contentColor = CrimsonAlert)) {
                                Text("Reject", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    } else {
                        StatusPill(p.status, if (p.status == "Paid") EmeraldContainer else CrimsonContainer, if (p.status == "Paid") EmeraldOnline else CrimsonAlert)
                    }
                }
            }
        }

        item { Text("Refund Records", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple) }
        items(state.adminRefunds, key = { it.id }) { r ->
            Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${r.customerName} • ${formatInr(r.amount)}", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("${r.reason} • ${r.date}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    if (r.status == "Pending") {
                        TextButton(onClick = { onApproveRefund(r.id) }) { Text("Process") }
                    } else {
                        StatusPill(r.status, EmeraldContainer, EmeraldOnline)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminMarketingScreen(
    state: AstroUiState,
    onToggleBanner: (String) -> Unit,
    onToggleCoupon: (String) -> Unit,
    onAddCoupon: (String, String) -> Unit,
    onSendPush: (String, String) -> Unit
) {
    var pushMsg by remember { mutableStateOf("") }
    var audience by remember { mutableStateOf("All Customers") }
    var newCode by remember { mutableStateOf("") }
    var newOffer by remember { mutableStateOf("") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Push Notification Composer
        item {
            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Push Campaign Composer", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                        StatusPill("${state.sentPushCount} Sent", SoftLavender, RoyalAmethyst)
                    }
                    OutlinedTextField(pushMsg, { pushMsg = it }, label = { Text("Notification message") }, placeholder = { Text("e.g. Full Moon Offer: 25% extra credits!") }, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("All Customers", "VIP Users", "Inactive 7d").forEach { aud ->
                            FilterChip(selected = audience == aud, onClick = { audience = aud }, label = { Text(aud, maxLines = 1) })
                        }
                    }
                    GoldPrimaryButton("Send Demo Push", icon = Icons.Default.NotificationsActive, onClick = {
                        onSendPush(pushMsg, audience)
                        pushMsg = ""
                    }, modifier = Modifier.fillMaxWidth())
                    state.lastPushPreview?.let {
                        Text("Last: $it", style = MaterialTheme.typography.labelSmall, color = EmeraldOnline)
                    }
                }
            }
        }

        // Coupons
        item {
            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Coupons & Discount Offers", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(newCode, { newCode = it }, label = { Text("Code") }, singleLine = true, modifier = Modifier.weight(0.45f))
                        OutlinedTextField(newOffer, { newOffer = it }, label = { Text("Offer label") }, singleLine = true, modifier = Modifier.weight(0.55f))
                    }
                    Button(
                        onClick = {
                            onAddCoupon(newCode, newOffer)
                            newCode = ""
                            newOffer = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst),
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Create Coupon") }
                }
            }
        }
        items(state.adminCoupons, key = { it.id }) { cp ->
            Surface(shape = RoundedCornerShape(14.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(cp.code, style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple, fontWeight = FontWeight.Bold)
                        Text("${cp.discountLabel} • ${cp.usageCount} redemptions", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Switch(checked = cp.isActive, onCheckedChange = { onToggleCoupon(cp.id) })
                }
            }
        }

        // Promo Banners
        item { Text("Promotional Banners", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple) }
        items(state.adminBanners, key = { it.id }) { bn ->
            Surface(shape = RoundedCornerShape(14.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(bn.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("${bn.subtitle} (${bn.code})", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Switch(checked = bn.isActive, onCheckedChange = { onToggleBanner(bn.id) })
                }
            }
        }
    }
}

@Composable
fun AdminReportsScreen(state: AstroUiState) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Revenue Growth (₹ Lakhs)", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                    BarAnalyticsChart(MockData.monthlyRevenueLakhs, MockData.monthLabels, unitPrefix = "₹", unitSuffix = "L")
                }
            }
        }
        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Monthly Consultations Volume", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                    LineAreaChart(MockData.monthlyConsultations, MockData.monthLabels, lineColor = RoyalAmethyst, fillColor = VibrantOrchid)
                }
            }
        }
        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("User Growth (Thousands)", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                    LineAreaChart(MockData.userGrowthThousands, MockData.monthLabels, lineColor = EmeraldOnline, fillColor = EmeraldOnline)
                }
            }
        }
        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Top Astrologer Performance", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                    state.astrologers.sortedByDescending { it.earningsTotal }.take(5).forEachIndexed { i, a ->
                        val maxEarn = state.astrologers.maxOfOrNull { it.earningsTotal } ?: 1
                        ScoreProgressRow("${i + 1}. ${a.name} (${formatInr(a.earningsTotal)})", ((a.earningsTotal * 100f) / maxEarn).toInt(), if (i == 0) AntiqueGold else RoyalAmethyst)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminSettingsScreen(
    commissionPercent: Int,
    onUpdateCommission: (Int) -> Unit,
    onSwitchRole: () -> Unit
) {
    var sliderVal by remember(commissionPercent) { mutableFloatStateOf(commissionPercent.toFloat()) }
    var autoApproveEnabled by remember { mutableStateOf(false) }
    var maintenanceMode by remember { mutableStateOf(false) }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Platform Commission Rate", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                    Text("${sliderVal.toInt()}% platform fee • ${100 - sliderVal.toInt()}% to astrologer", style = MaterialTheme.typography.bodyMedium, color = RoyalAmethyst, fontWeight = FontWeight.Bold)
                    Slider(
                        value = sliderVal,
                        onValueChange = { sliderVal = it },
                        valueRange = 10f..40f,
                        steps = 5,
                        colors = SliderDefaults.colors(thumbColor = AntiqueGold, activeTrackColor = RoyalAmethyst)
                    )
                    GoldPrimaryButton("Apply Commission Rate", onClick = { onUpdateCommission(sliderVal.toInt()) }, modifier = Modifier.fillMaxWidth())
                }
            }
        }
        item {
            Surface(shape = RoundedCornerShape(20.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Auto-approve demo applications", style = MaterialTheme.typography.titleSmall)
                            Text("Simulated toggle for onboarding workflow", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Switch(checked = autoApproveEnabled, onCheckedChange = { autoApproveEnabled = it })
                    }
                    HorizontalDivider(color = OutlineSubtle)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Maintenance banner mode", style = MaterialTheme.typography.titleSmall)
                            Text("Shows demo maintenance indicator", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Switch(checked = maintenanceMode, onCheckedChange = { maintenanceMode = it })
                    }
                }
            }
        }
        item {
            OutlinedButton(
                onClick = onSwitchRole,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, RoyalAmethyst)
            ) {
                Icon(Icons.Default.SwapHoriz, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Return to Role Selection")
            }
        }
    }
}
