package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.*
import com.example.ui.theme.*

@Composable
fun BookingScreen(
    astrologers: List<Astrologer>,
    preselectedAstrologerId: String?,
    onConfirm: (Astrologer, ConsultationType, String, String, String) -> Unit,
    onBack: () -> Unit
) {
    val verified = remember(astrologers) { astrologers.filter { it.verification == VerificationStatus.VERIFIED } }
    var selectedAstro by remember {
        mutableStateOf(verified.find { it.id == preselectedAstrologerId } ?: verified.first())
    }
    var selectedType by remember { mutableStateOf(ConsultationType.VIDEO) }
    val dates = listOf("24 Dec 2026", "25 Dec 2026", "26 Dec 2026", "27 Dec 2026")
    var selectedDate by remember { mutableStateOf(dates.first()) }
    val slots = listOf("10:00 AM", "11:30 AM", "03:00 PM", "05:30 PM", "07:00 PM", "08:30 PM")
    var selectedSlot by remember { mutableStateOf(slots[4]) }
    var notes by remember { mutableStateOf("") }

    val fee = when (selectedType) {
        ConsultationType.CHAT -> selectedAstro.chatPricePerMin * 15
        ConsultationType.VOICE -> selectedAstro.callPricePerMin * 15
        ConsultationType.VIDEO -> selectedAstro.videoPricePerMin * 15
    }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(title = "Book Appointment", subtitle = "Reserve a 15-min private slot", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("1. Choose Astrologer", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(verified.take(8), key = { it.id }) { a ->
                    val chosen = a.id == selectedAstro.id
                    Surface(
                        modifier = Modifier.width(116.dp).clickable { selectedAstro = a },
                        shape = RoundedCornerShape(16.dp),
                        color = if (chosen) SoftLavender else SurfaceWhite,
                        border = BorderStroke(if (chosen) 2.dp else 1.dp, if (chosen) RoyalAmethyst else OutlineSubtle)
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            AstroAvatar(a, size = 48.dp, showStatusDot = false)
                            Text(a.name.substringAfter(" ").ifBlank { a.name }, style = MaterialTheme.typography.labelSmall, color = TextPrimary, maxLines = 1)
                            RatingChip(a.rating)
                        }
                    }
                }
            }

            Text("2. Consultation Type", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ConsultationType.entries.forEach { t ->
                    val chosen = selectedType == t
                    Surface(
                        modifier = Modifier.weight(1f).clickable { selectedType = t },
                        shape = RoundedCornerShape(14.dp),
                        color = if (chosen) DeepRoyalPurple else SurfaceWhite,
                        border = BorderStroke(1.dp, if (chosen) RadiantGold else OutlineSubtle)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(t.label, style = MaterialTheme.typography.labelMedium, color = if (chosen) Color.White else TextPrimary, fontWeight = FontWeight.Bold)
                            val rate = when (t) {
                                ConsultationType.CHAT -> selectedAstro.chatPricePerMin
                                ConsultationType.VOICE -> selectedAstro.callPricePerMin
                                ConsultationType.VIDEO -> selectedAstro.videoPricePerMin
                            }
                            Text("₹$rate/min", style = MaterialTheme.typography.labelSmall, color = if (chosen) RadiantGold else TextSecondary)
                        }
                    }
                }
            }

            Text("3. Select Date", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(dates) { d ->
                    FilterChip(
                        selected = selectedDate == d,
                        onClick = { selectedDate = d },
                        label = { Text(d) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalAmethyst, selectedLabelColor = Color.White)
                    )
                }
            }

            Text("4. Select Time Slot", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                slots.chunked(3).forEach { row ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { s ->
                            val chosen = selectedSlot == s
                            Surface(
                                modifier = Modifier.weight(1f).clickable { selectedSlot = s },
                                shape = RoundedCornerShape(12.dp),
                                color = if (chosen) SoftLavender else SurfaceWhite,
                                border = BorderStroke(if (chosen) 2.dp else 1.dp, if (chosen) RoyalAmethyst else OutlineSubtle)
                            ) {
                                Box(modifier = Modifier.padding(vertical = 12.dp), contentAlignment = Alignment.Center) {
                                    Text(s, style = MaterialTheme.typography.labelMedium, color = if (chosen) DeepRoyalPurple else TextPrimary, fontWeight = if (chosen) FontWeight.Bold else FontWeight.Normal)
                                }
                            }
                        }
                    }
                }
            }

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Questions or topic (optional)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )
        }

        Surface(color = SurfaceWhite, shadowElevation = 8.dp) {
            Row(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column {
                    Text("15-min Slot", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    Text(formatInr(fee), style = MaterialTheme.typography.headlineMedium, color = DeepRoyalPurple)
                }
                GoldPrimaryButton(
                    text = "Confirm Appointment",
                    onClick = { onConfirm(selectedAstro, selectedType, selectedDate, selectedSlot, notes) },
                    icon = Icons.Default.EventAvailable,
                    modifier = Modifier.weight(1f).testTag("confirm_booking_btn")
                )
            }
        }
    }
}

@Composable
fun BookingConfirmationScreen(
    booking: BookingRecord?,
    onViewBookings: () -> Unit,
    onGoHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CanvasTint)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier.size(88.dp).clip(CircleShape).background(EmeraldContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = "Confirmed", tint = EmeraldOnline, modifier = Modifier.size(52.dp))
        }
        Spacer(Modifier.height(18.dp))
        Text("Appointment Confirmed!", style = MaterialTheme.typography.headlineLarge, color = DeepRoyalPurple)
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Demo booking saved locally. No payment was processed.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(20.dp))
        if (booking != null) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Reference ID", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text("#${booking.id}", style = MaterialTheme.typography.titleSmall, color = RoyalAmethyst)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Astrologer", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text(booking.astrologerName, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Mode", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text(booking.type.label, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Schedule", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text("${booking.date} • ${booking.timeSlot}", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    }
                    HorizontalDivider(color = OutlineSubtle)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Demo Fee", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text(formatInr(booking.fee), style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
                    }
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        GoldPrimaryButton("View My Bookings", onClick = onViewBookings, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onClick = onGoHome, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(14.dp)) {
            Text("Back to Home")
        }
    }
}
