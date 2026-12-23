package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.*
import com.example.ui.data.MockData
import com.example.ui.model.Astrologer
import com.example.ui.model.AvailabilityStatus
import com.example.ui.model.VerificationStatus
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun CustomerHomeScreen(
    state: AstroUiState,
    onSwitchRole: () -> Unit,
    onOpenWallet: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAstrologerList: (String?) -> Unit,
    onOpenAstrologerDetail: (String) -> Unit,
    onStartChat: (String) -> Unit,
    onStartCall: (String) -> Unit,
    onOpenKundli: () -> Unit,
    onOpenHoroscope: (String) -> Unit,
    onOpenOtherService: (String?) -> Unit,
    onOpenBooking: () -> Unit,
    onApplyBannerPromo: (String) -> Unit
) {
    val verified = remember(state.astrologers) {
        state.astrologers.filter { it.verification == VerificationStatus.VERIFIED }
    }
    val onlineNow = verified.filter { it.status == AvailabilityStatus.ONLINE }
    val topRated = verified.filter { it.isTopRated }
    val recommended = verified.filter { it.isRecommended }
    val popular = verified.filter { it.isPopular }
    val activeZodiac = MockData.zodiacSigns.find { it.id == state.selectedZodiacId } ?: MockData.zodiacSigns.first()

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(CanvasTint),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Luxury Royal Header with Wallet & Search
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(HeroPurpleGradient)
                    .statusBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.clickable(onClick = onOpenProfile)
                        ) {
                            InitialsAvatar("AK", RoyalAmethyst, size = 44.dp)
                            Column {
                                Text(
                                    text = "Namaste, ${state.customerName.substringBefore(" ")} ✨",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White
                                )
                                Text(
                                    text = "Find clarity in the stars today",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.78f)
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable(onClick = onOpenWallet)
                                    .testTag("home_wallet_chip"),
                                shape = RoundedCornerShape(50),
                                color = RadiantGold,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Wallet", tint = DeepRoyalPurple, modifier = Modifier.size(16.dp))
                                    Text(formatInr(state.walletBalance), style = MaterialTheme.typography.labelMedium, color = DeepRoyalPurple, fontWeight = FontWeight.Bold)
                                }
                            }
                            RoleSwitchButton(onClick = onSwitchRole)
                        }
                    }

                    // Search Bar
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenAstrologerList(null) }
                            .testTag("home_search_bar"),
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White.copy(alpha = 0.96f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = RoyalAmethyst)
                            Text(
                                text = "Search Vedic, Tarot, Numerology, Vastu...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextTertiary,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(Icons.Default.Tune, contentDescription = "Filter", tint = TextSecondary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }

        // Hero Banner
        item {
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
                    .height(168.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onStartChat(verified.first().id) }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_banner),
                    contentDescription = "AstroConnect celestial consultation banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(DeepRoyalPurple.copy(alpha = 0.92f), DeepRoyalPurple.copy(alpha = 0.35f), Color.Transparent)
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(18.dp)
                        .fillMaxWidth(0.68f),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    StatusPill("First Offer • Demo", RadiantGold, DeepRoyalPurple)
                    Column {
                        Text(
                            text = "Talk to India's\nTop Astrologers",
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White,
                            lineHeight = 28.sp
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "24/7 Chat, Voice & Video clarity",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.White,
                    ) {
                        Text(
                            text = "Start Consultation →",
                            style = MaterialTheme.typography.labelMedium,
                            color = DeepRoyalPurple,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Core Services Quick Grid (Kundli, Tarot, Numerology, Vastu, Horoscope, Booking)
        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader(
                title = "Astrology Services",
                actionLabel = "All 8+",
                onAction = { onOpenOtherService(null) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickServiceTile("Free Kundli", Icons.Default.GridOn, Color(0xFF5B2D9E), Modifier.weight(1f), onOpenKundli)
                QuickServiceTile("Horoscope", Icons.Default.WbSunny, Color(0xFFD99A1E), Modifier.weight(1f)) { onOpenHoroscope(state.selectedZodiacId) }
                QuickServiceTile("Tarot", Icons.Default.Style, Color(0xFF8B2E7B), Modifier.weight(1f)) { onOpenOtherService("tarot") }
                QuickServiceTile("Numerology", Icons.Default.Dialpad, Color(0xFF2B6CB0), Modifier.weight(1f)) { onOpenOtherService("numerology") }
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickServiceTile("Vastu", Icons.Default.HomeWork, Color(0xFF8A5A12), Modifier.weight(1f)) { onOpenOtherService("vastu") }
                QuickServiceTile("Matching", Icons.Default.Favorite, Color(0xFFC2325F), Modifier.weight(1f)) { onOpenOtherService("matching") }
                QuickServiceTile("Panchang", Icons.Default.CalendarMonth, Color(0xFF3A5A9C), Modifier.weight(1f)) { onOpenOtherService("panchang") }
                QuickServiceTile("Book Slot", Icons.Default.EventAvailable, Color(0xFF15A362), Modifier.weight(1f), onOpenBooking)
            }
        }

        // Daily Horoscope Card
        item {
            Spacer(Modifier.height(18.dp))
            Surface(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
                    .clickable { onOpenHoroscope(activeZodiac.id) },
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(WarmGoldContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(activeZodiac.symbol, fontSize = 22.sp, color = BronzeGold)
                            }
                            Column {
                                Text("Daily Horoscope • ${activeZodiac.name}", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Text("${activeZodiac.sanskritName} • Lucky #${activeZodiac.luckyNumber} • ${activeZodiac.luckyColor}", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                        }
                        Text("Read All", style = MaterialTheme.typography.labelMedium, color = RoyalAmethyst)
                    }
                    Text(
                        text = activeZodiac.dailyText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatusPill("Love ${activeZodiac.loveScore}%", CrimsonContainer, CrimsonAlert)
                        StatusPill("Career ${activeZodiac.careerScore}%", SoftLavender, RoyalAmethyst)
                        StatusPill("Finance ${activeZodiac.financeScore}%", EmeraldContainer, EmeraldOnline)
                    }
                }
            }
        }

        // Category Chips
        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader("Browse by Category", modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(Modifier.height(8.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(MockData.allSpecialities.drop(1)) { cat ->
                    AssistChip(
                        onClick = { onOpenAstrologerList(cat) },
                        label = { Text(cat, style = MaterialTheme.typography.labelMedium) },
                        leadingIcon = { Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp), tint = AntiqueGold) },
                        shape = RoundedCornerShape(50),
                        colors = AssistChipDefaults.assistChipColors(containerColor = SurfaceWhite, labelColor = TextPrimary),
                        border = BorderStroke(1.dp, OutlineSubtle)
                    )
                }
            }
        }

        // Online Astrologers Row
        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader(
                title = "Live Online Now (${onlineNow.size})",
                actionLabel = "See All",
                onAction = { onOpenAstrologerList(null) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(onlineNow, key = { it.id }) { astro ->
                    AstrologerCompactCard(
                        astrologer = astro,
                        onClick = { onOpenAstrologerDetail(astro.id) },
                        onChat = { onStartChat(astro.id) }
                    )
                }
            }
        }

        // Promotional Banners Carousel
        item {
            Spacer(Modifier.height(18.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.adminBanners.filter { it.isActive }, key = { it.id }) { banner ->
                    Surface(
                        modifier = Modifier
                            .width(290.dp)
                            .clickable { onApplyBannerPromo(banner.code) },
                        shape = RoundedCornerShape(18.dp),
                        color = DeepRoyalPurple
                    ) {
                        Box(
                            modifier = Modifier
                                .background(
                                    Brush.linearGradient(listOf(DeepRoyalPurple, RoyalAmethyst))
                                )
                                .padding(16.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                StatusPill("CODE: ${banner.code}", RadiantGold.copy(alpha = 0.22f), RadiantGold)
                                Text(banner.title, style = MaterialTheme.typography.titleMedium, color = Color.White)
                                Text(banner.subtitle, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f), maxLines = 2)
                                Spacer(Modifier.height(2.dp))
                                Text("${banner.ctaLabel} →", style = MaterialTheme.typography.labelLarge, color = RadiantGold, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        // Top-Rated Astrologers
        item {
            Spacer(Modifier.height(20.dp))
            SectionHeader(
                title = "Top-Rated Masters",
                actionLabel = "Explore",
                onAction = { onOpenAstrologerList(null) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
        }
        items(topRated, key = { "top_${it.id}" }) { astro ->
            AstrologerHorizontalCard(
                astrologer = astro,
                onClick = { onOpenAstrologerDetail(astro.id) },
                onChat = { onStartChat(astro.id) },
                onCall = { onStartCall(astro.id) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)
            )
        }

        // Recommended For You
        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader(title = "Recommended For You", modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(Modifier.height(8.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recommended, key = { "rec_${it.id}" }) { astro ->
                    AstrologerCompactCard(
                        astrologer = astro,
                        onClick = { onOpenAstrologerDetail(astro.id) },
                        onChat = { onStartChat(astro.id) }
                    )
                }
            }
        }

        // Popular Astrologers
        item {
            Spacer(Modifier.height(18.dp))
            SectionHeader(title = "Popular This Week", modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(Modifier.height(8.dp))
        }
        items(popular.take(3), key = { "pop_${it.id}" }) { astro ->
            AstrologerHorizontalCard(
                astrologer = astro,
                onClick = { onOpenAstrologerDetail(astro.id) },
                onChat = { onStartChat(astro.id) },
                onCall = { onStartCall(astro.id) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)
            )
        }
    }
}

@Composable
private fun QuickServiceTile(
    title: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = tint, modifier = Modifier.size(21.dp))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = TextPrimary,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun AstrologerCompactCard(
    astrologer: Astrologer,
    onClick: () -> Unit,
    onChat: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(164.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AstroAvatar(astrologer, size = 62.dp)
            Text(
                text = astrologer.name,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = astrologer.specialities.firstOrNull() ?: "Vedic",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                maxLines = 1
            )
            RatingChip(astrologer.rating, astrologer.reviewCount)
            Text(
                text = "₹${astrologer.chatPricePerMin}/min",
                style = MaterialTheme.typography.labelMedium,
                color = RoyalAmethyst,
                fontWeight = FontWeight.Bold
            )
            OutlinedButton(
                onClick = onChat,
                modifier = Modifier.fillMaxWidth().height(36.dp),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, EmeraldOnline),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
            ) {
                Text("Chat Now", style = MaterialTheme.typography.labelSmall, color = EmeraldOnline, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AstrologerHorizontalCard(
    astrologer: Astrologer,
    onClick: () -> Unit,
    onChat: () -> Unit,
    onCall: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AstroAvatar(astrologer, size = 66.dp)
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = astrologer.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (astrologer.verification == VerificationStatus.VERIFIED) {
                        Icon(Icons.Default.Verified, contentDescription = "Verified", tint = RoyalAmethyst, modifier = Modifier.size(16.dp))
                    }
                }
                Text(
                    text = astrologer.specialities.take(2).joinToString(" • "),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${astrologer.languages.take(2).joinToString(", ")} • ${astrologer.experienceYears} yrs exp",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextTertiary,
                    maxLines = 1
                )
                Spacer(Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RatingChip(astrologer.rating, astrologer.reviewCount)
                    val (bg, fg) = when (astrologer.status) {
                        AvailabilityStatus.ONLINE -> EmeraldContainer to EmeraldOnline
                        AvailabilityStatus.BUSY -> AmberContainer to AmberBusy
                        AvailabilityStatus.OFFLINE -> Color(0xFFEEEBF2) to TextTertiary
                    }
                    StatusPill(astrologer.status.label, bg, fg, showDot = true)
                }
            }
            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedButton(
                    onClick = onChat,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, RoyalAmethyst),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.defaultMinSize(minHeight = 36.dp)
                ) {
                    Text("Chat ₹${astrologer.chatPricePerMin}", style = MaterialTheme.typography.labelSmall, color = RoyalAmethyst, fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onCall,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, AntiqueGold),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.defaultMinSize(minHeight = 36.dp)
                ) {
                    Text("Call ₹${astrologer.callPricePerMin}", style = MaterialTheme.typography.labelSmall, color = BronzeGold, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
