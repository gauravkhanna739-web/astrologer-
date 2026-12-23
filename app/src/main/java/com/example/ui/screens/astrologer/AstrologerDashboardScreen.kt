package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.*
import com.example.ui.model.RequestStatus
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun AstrologerDashboardScreen(
    state: AstroUiState,
    onSwitchRole: () -> Unit,
    onToggleOnline: () -> Unit,
    onOpenRequests: () -> Unit,
    onOpenEarnings: () -> Unit,
    onOpenChat: (customerName: String, topic: String) -> Unit,
    onOpenRegistration: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val profile = state.astrologerProfile
    val pending = state.incomingRequests.filter { it.status == RequestStatus.PENDING }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(CanvasTint),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(HeroPurpleGradient)
                    .statusBarsPadding()
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_astro_male),
                            contentDescription = profile.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .border(2.dp, RadiantGold, CircleShape)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(profile.name, style = MaterialTheme.typography.titleLarge, color = Color.White)
                                Icon(Icons.Default.Verified, contentDescription = "Verified", tint = RadiantGold, modifier = Modifier.size(18.dp))
                            }
                            Text(profile.title, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f))
                        }
                        RoleSwitchButton(onClick = onSwitchRole)
                    }

                    // Online / Offline Toggle Card
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, if (profile.isOnline) EmeraldOnline.copy(alpha = 0.7f) else Color.White.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = if (profile.isOnline) "You are LIVE Online" else "Currently Offline",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (profile.isOnline) Color(0xFF7FF0B9) else Color.White
                                )
                                Text(
                                    text = "Chat ₹${profile.chatPrice} • Call ₹${profile.callPrice} • Video ₹${profile.videoPrice}/min",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.76f)
                                )
                            }
                            Switch(
                                checked = profile.isOnline,
                                onCheckedChange = { onToggleOnline() },
                                modifier = Modifier.testTag("astro_online_toggle"),
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = EmeraldOnline
                                )
                            )
                        }
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(16.dp))
            Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricKpiCard("Today's Earnings", formatInr(profile.todayEarnings), Icons.Default.CurrencyRupee, EmeraldOnline, EmeraldContainer, "+18%", Modifier.weight(1f), onOpenEarnings)
                    MetricKpiCard("Monthly Earnings", formatInr(profile.monthlyEarnings), Icons.Default.TrendingUp, RoyalAmethyst, SoftLavender, "+12%", Modifier.weight(1f), onOpenEarnings)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricKpiCard("Total Sessions", "${profile.totalConsultations}", Icons.Default.Groups, SapphireInfo, SapphireContainer, null, Modifier.weight(1f))
                    MetricKpiCard("Average Rating", "%.1f ★".format(profile.averageRating), Icons.Default.Star, BronzeGold, WarmGoldContainer, "Top 5%", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricKpiCard("Pending Requests", "${pending.size}", Icons.Default.NotificationsActive, CrimsonAlert, CrimsonContainer, if (pending.isNotEmpty()) "Live" else null, Modifier.weight(1f), onOpenRequests)
                    MetricKpiCard("Available Balance", formatInr(profile.availableBalance), Icons.Default.AccountBalanceWallet, DeepRoyalPurple, MistLavender, null, Modifier.weight(1f), onOpenEarnings)
                }
            }
        }

        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader(
                title = "Incoming Requests (${pending.size})",
                actionLabel = "View All",
                onAction = onOpenRequests,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
            if (pending.isEmpty()) {
                Surface(
                    modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Text(
                        "All caught up! New requests will appear here.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            } else {
                val first = pending.first()
                Surface(
                    modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth().clickable(onClick = onOpenRequests),
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        InitialsAvatar(first.customerInitials, first.avatarColor, size = 48.dp)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(first.customerName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text("${first.type.label} • ${first.topic}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Text("Est. earning: ${formatInr(first.estimatedEarning)} • ${first.requestedAt}", style = MaterialTheme.typography.labelSmall, color = EmeraldOnline, fontWeight = FontWeight.Bold)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = RoyalAmethyst)
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader("Partner Tools", modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PartnerToolCard("Live Chat\nDemo", Icons.AutoMirrored.Filled.Chat, Modifier.weight(1f)) {
                    onOpenChat("Megha Shah", "Monthly finance clarity")
                }
                PartnerToolCard("Onboarding\nForm", Icons.Default.AppRegistration, Modifier.weight(1f), onOpenRegistration)
                PartnerToolCard("Rates &\nSchedule", Icons.Default.Tune, Modifier.weight(1f), onOpenSettings)
            }
        }
    }
}

@Composable
private fun PartnerToolCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(SoftLavender),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = RoyalAmethyst, modifier = Modifier.size(20.dp))
            }
            Text(title, style = MaterialTheme.typography.labelSmall, color = TextPrimary, fontWeight = FontWeight.SemiBold)
        }
    }
}
