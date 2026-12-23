package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.BookingStatus
import com.example.ui.model.ConsultationType
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun CustomerConsultationsScreen(
    state: AstroUiState,
    onSwitchRole: () -> Unit,
    onOpenChat: (String) -> Unit,
    onOpenBooking: () -> Unit,
    onOpenAstrologers: () -> Unit
) {
    var tab by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Consultations",
            subtitle = "History & upcoming appointments",
            actions = { RoleSwitchButton(onClick = onSwitchRole) }
        )

        TabRow(selectedTabIndex = tab, containerColor = SurfaceWhite, contentColor = RoyalAmethyst) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Past Sessions") })
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Bookings (${state.bookings.size})") })
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            if (tab == 0) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = DeepRoyalPurple
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Need instant guidance?", style = MaterialTheme.typography.titleMedium, color = Color.White)
                                Text("Connect with an online master now", style = MaterialTheme.typography.bodySmall, color = RadiantGold)
                            }
                            FilledTonalButton(
                                onClick = onOpenAstrologers,
                                colors = ButtonDefaults.filledTonalButtonColors(containerColor = RadiantGold, contentColor = DeepRoyalPurple)
                            ) {
                                Text("Consult")
                            }
                        }
                    }
                }
                items(state.customerHistory, key = { it.id }) { item ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            val icon = when (item.type) {
                                ConsultationType.CHAT -> Icons.AutoMirrored.Filled.Chat
                                ConsultationType.VOICE -> Icons.Default.Call
                                ConsultationType.VIDEO -> Icons.Default.Videocam
                            }
                            Box(
                                modifier = Modifier.size(44.dp).background(SoftLavender, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(icon, contentDescription = null, tint = RoyalAmethyst)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.partnerName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Text(item.partnerSub, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                Text("${item.date} • ${formatInr(item.amount)}", style = MaterialTheme.typography.labelSmall, color = TextTertiary)
                            }
                            OutlinedButton(
                                onClick = {
                                    val astroId = state.astrologers.find { it.name == item.partnerName }?.id ?: "a1"
                                    onOpenChat(astroId)
                                },
                                shape = RoundedCornerShape(50),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text("Chat Again", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            } else {
                item {
                    GoldPrimaryButton(
                        text = "Schedule New Appointment",
                        onClick = onOpenBooking,
                        icon = Icons.Default.EventAvailable,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                items(state.bookings, key = { it.id }) { bk ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(bk.astrologerName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                val (bg, fg) = when (bk.status) {
                                    BookingStatus.UPCOMING -> SoftLavender to RoyalAmethyst
                                    BookingStatus.COMPLETED -> EmeraldContainer to EmeraldOnline
                                    BookingStatus.CANCELLED -> CrimsonContainer to CrimsonAlert
                                }
                                StatusPill(bk.status.label, bg, fg)
                            }
                            Text("${bk.type.label} • ${bk.date} at ${bk.timeSlot}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            if (bk.notes.isNotBlank()) {
                                Text("Topic: ${bk.notes}", style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Ref #${bk.id}", style = MaterialTheme.typography.labelSmall, color = TextTertiary)
                                Text(formatInr(bk.fee), style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple)
                            }
                        }
                    }
                }
            }
        }
    }
}
