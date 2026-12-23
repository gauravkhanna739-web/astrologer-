package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.Astrologer
import com.example.ui.model.AvailabilityStatus
import com.example.ui.theme.*

@Composable
fun AstrologerProfileScreen(
    astrologer: Astrologer,
    onBack: () -> Unit,
    onStartChat: () -> Unit,
    onStartVoiceCall: () -> Unit,
    onStartVideoCall: () -> Unit,
    onBookAppointment: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Astrologer Profile",
            subtitle = astrologer.title,
            onBack = onBack,
            actions = {
                val (bg, fg) = when (astrologer.status) {
                    AvailabilityStatus.ONLINE -> EmeraldContainer to EmeraldOnline
                    AvailabilityStatus.BUSY -> AmberContainer to AmberBusy
                    AvailabilityStatus.OFFLINE -> Color.White.copy(alpha = 0.2f) to Color.White
                }
                StatusPill(astrologer.status.label, bg, fg, showDot = true)
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Identity Card
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AstroAvatar(astrologer, size = 104.dp)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(astrologer.name, style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                        Icon(Icons.Default.Verified, contentDescription = "Verified Master", tint = RoyalAmethyst, modifier = Modifier.size(20.dp))
                    }
                    Text(astrologer.education, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    RatingChip(astrologer.rating, astrologer.reviewCount)

                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        ProfileStat("${astrologer.experienceYears} yrs", "Experience")
                        ProfileStat("${astrologer.totalConsultations}+", "Sessions")
                        ProfileStat("₹${astrologer.chatPricePerMin}/m", "Chat Rate")
                    }
                }
            }

            // About
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("About", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Text(astrologer.bio, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }

            // Specialities & Languages
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Specialities", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        astrologer.specialities.forEach { sp ->
                            StatusPill(sp, SoftLavender, RoyalAmethyst)
                        }
                    }
                    HorizontalDivider(color = OutlineSubtle)
                    Text("Languages Spoken", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        astrologer.languages.forEach { lang ->
                            StatusPill(lang, WarmGoldContainer, BronzeGold)
                        }
                    }
                }
            }

            // Consultation Pricing Breakdown
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = DeepRoyalPurple,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Schedule a Private Session", style = MaterialTheme.typography.titleMedium, color = Color.White)
                        Text("Chat ₹${astrologer.chatPricePerMin} • Voice ₹${astrologer.callPricePerMin} • Video ₹${astrologer.videoPricePerMin} /min", style = MaterialTheme.typography.labelSmall, color = RadiantGold)
                    }
                    FilledTonalButton(
                        onClick = onBookAppointment,
                        colors = ButtonDefaults.filledTonalButtonColors(containerColor = RadiantGold, contentColor = DeepRoyalPurple)
                    ) {
                        Text("Book Slot", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Reviews
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Client Reviews", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        RatingChip(astrologer.rating, astrologer.reviewCount)
                    }
                    val displayReviews = astrologer.reviews.ifEmpty {
                        listOf(
                            com.example.ui.model.ReviewItem("d1", "Aarav Khanna", 5.0f, "3 days ago", "Deeply insightful and comforting consultation. Practical advice without jargon."),
                            com.example.ui.model.ReviewItem("d2", "Neha Verma", 4.8f, "1 week ago", "Spot-on observations about my career timeline.")
                        )
                    }
                    displayReviews.forEachIndexed { idx, rev ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(rev.author, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                Text(rev.date, style = MaterialTheme.typography.labelSmall, color = TextTertiary)
                            }
                            RatingChip(rev.rating)
                            Text(rev.comment, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        if (idx < displayReviews.lastIndex) HorizontalDivider(color = OutlineSubtle)
                    }
                }
            }
        }

        // Fixed Action Bar: Chat / Voice / Video
        Surface(
            color = SurfaceWhite,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, OutlineSubtle)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartChat,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("profile_chat_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Chat", style = MaterialTheme.typography.labelMedium)
                }
                Button(
                    onClick = onStartVoiceCall,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("profile_voice_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldOnline),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Voice", style = MaterialTheme.typography.labelMedium)
                }
                Button(
                    onClick = onStartVideoCall,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("profile_video_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AntiqueGold, contentColor = DeepRoyalPurple),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.Videocam, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Video", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ProfileStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}
