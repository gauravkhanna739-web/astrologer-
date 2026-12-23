package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.ConsultationHistoryItem
import com.example.ui.model.ConsultationType
import com.example.ui.theme.*

@Composable
fun AstrologerHistoryScreen(
    history: List<ConsultationHistoryItem>,
    onSwitchRole: () -> Unit,
    onOpenChat: (String, String) -> Unit
) {
    var filter by remember { mutableStateOf<ConsultationType?>(null) }
    val filtered = remember(history, filter) {
        if (filter == null) history else history.filter { it.type == filter }
    }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Consultation History",
            subtitle = "${filtered.size} completed sessions",
            actions = { RoleSwitchButton(onClick = onSwitchRole) }
        )
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(selected = filter == null, onClick = { filter = null }, label = { Text("All") })
            ConsultationType.entries.forEach { t ->
                FilterChip(selected = filter == t, onClick = { filter = t }, label = { Text(t.label) })
            }
        }
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filtered, key = { it.id }) { item ->
                Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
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
                            Text(item.date, style = MaterialTheme.typography.labelSmall, color = TextTertiary)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(formatInr(item.amount), style = MaterialTheme.typography.titleSmall, color = EmeraldOnline, fontWeight = FontWeight.Bold)
                            TextButton(onClick = { onOpenChat(item.partnerName, "Follow-up session") }) {
                                Text("Follow up", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
