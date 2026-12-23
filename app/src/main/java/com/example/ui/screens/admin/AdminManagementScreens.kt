package com.example.ui.screens.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.Astrologer
import com.example.ui.model.CustomerAdminRecord
import com.example.ui.model.VerificationStatus
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun AdminAstrologersScreen(
    astrologers: List<Astrologer>,
    onSetVerification: (String, VerificationStatus) -> Unit,
    onToggleActive: (String) -> Unit
) {
    var filterTab by remember { mutableIntStateOf(0) } // 0=All, 1=Pending, 2=Verified
    var detailAstro by remember { mutableStateOf<Astrologer?>(null) }

    val filtered = remember(astrologers, filterTab) {
        when (filterTab) {
            1 -> astrologers.filter { it.verification == VerificationStatus.PENDING }
            2 -> astrologers.filter { it.verification == VerificationStatus.VERIFIED }
            else -> astrologers
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = filterTab, containerColor = SurfaceWhite, contentColor = RoyalAmethyst) {
            Tab(selected = filterTab == 0, onClick = { filterTab = 0 }, text = { Text("All (${astrologers.size})") })
            Tab(selected = filterTab == 1, onClick = { filterTab = 1 }, text = { Text("Pending (${astrologers.count { it.verification == VerificationStatus.PENDING }})") })
            Tab(selected = filterTab == 2, onClick = { filterTab = 2 }, text = { Text("Verified") })
        }

        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(filtered, key = { it.id }) { a ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, if (a.verification == VerificationStatus.PENDING) AntiqueGold else OutlineSubtle),
                    modifier = Modifier.fillMaxWidth().clickable { detailAstro = a }
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            AstroAvatar(a, size = 50.dp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(a.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Text("${a.specialities.take(2).joinToString(", ")} • ${a.experienceYears} yrs", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                Text("Earnings: ${formatInr(a.earningsTotal)} • ★ ${a.rating}", style = MaterialTheme.typography.labelSmall, color = RoyalAmethyst)
                            }
                            val (bg, fg) = when (a.verification) {
                                VerificationStatus.VERIFIED -> EmeraldContainer to EmeraldOnline
                                VerificationStatus.PENDING -> WarmGoldContainer to BronzeGold
                                VerificationStatus.REJECTED -> CrimsonContainer to CrimsonAlert
                            }
                            StatusPill(a.verification.label, bg, fg)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (a.verification == VerificationStatus.PENDING) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { onSetVerification(a.id, VerificationStatus.VERIFIED) },
                                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldOnline),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(15.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Approve", style = MaterialTheme.typography.labelSmall)
                                    }
                                    OutlinedButton(
                                        onClick = { onSetVerification(a.id, VerificationStatus.REJECTED) },
                                        border = BorderStroke(1.dp, CrimsonAlert),
                                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CrimsonAlert),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(15.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Reject", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            } else {
                                Text("Status: ${if (a.isActive) "Active" else "Paused"}", style = MaterialTheme.typography.labelMedium, color = if (a.isActive) EmeraldOnline else TextTertiary)
                            }
                            Switch(checked = a.isActive, onCheckedChange = { onToggleActive(a.id) })
                        }
                    }
                }
            }
        }
    }

    detailAstro?.let { a ->
        AlertDialog(
            onDismissRequest = { detailAstro = null },
            title = { Text(a.name) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(a.education, style = MaterialTheme.typography.labelMedium, color = RoyalAmethyst)
                    Text(a.bio, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    HorizontalDivider(color = OutlineSubtle)
                    Text("Rates: Chat ₹${a.chatPricePerMin} • Call ₹${a.callPricePerMin} • Video ₹${a.videoPricePerMin}/min", style = MaterialTheme.typography.bodySmall)
                    Text("Languages: ${a.languages.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                    Text("Total Consultations: ${a.totalConsultations}", style = MaterialTheme.typography.bodySmall)
                    Text("Lifetime Earnings: ${formatInr(a.earningsTotal)}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                }
            },
            confirmButton = { TextButton(onClick = { detailAstro = null }) { Text("Close") } }
        )
    }
}

@Composable
fun AdminCustomersScreen(customers: List<CustomerAdminRecord>) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<CustomerAdminRecord?>(null) }
    val filtered = remember(customers, query) {
        customers.filter { query.isBlank() || it.name.contains(query, ignoreCase = true) || it.city.contains(query, ignoreCase = true) }
    }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search customers by name or city...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )
        }
        items(filtered, key = { it.id }) { c ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle),
                modifier = Modifier.fillMaxWidth().clickable { selected = c }
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    InitialsAvatar(initialsOf(c.name), RoyalAmethyst, size = 46.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(c.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("${c.city} • ${c.totalConsultations} consultations", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text("Spent ${formatInr(c.totalSpent)} • Joined ${c.joinedDate}", style = MaterialTheme.typography.labelSmall, color = TextTertiary)
                    }
                    Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(formatInr(c.walletBalance), style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple, fontWeight = FontWeight.Bold)
                        StatusPill(c.status, if (c.status == "VIP") WarmGoldContainer else EmeraldContainer, if (c.status == "VIP") BronzeGold else EmeraldOnline)
                    }
                }
            }
        }
    }

    selected?.let { c ->
        AlertDialog(
            onDismissRequest = { selected = null },
            title = { Text(c.name) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("City: ${c.city}", style = MaterialTheme.typography.bodySmall)
                    Text("Phone: ${c.phone}", style = MaterialTheme.typography.bodySmall)
                    Text("Wallet Balance: ${formatInr(c.walletBalance)}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                    Text("Total Consultations: ${c.totalConsultations}", style = MaterialTheme.typography.bodySmall)
                    Text("Lifetime Spend: ${formatInr(c.totalSpent)}", style = MaterialTheme.typography.bodySmall)
                }
            },
            confirmButton = { TextButton(onClick = { selected = null }) { Text("Close") } }
        )
    }
}

@Composable
fun AdminConsultationsScreen(state: AstroUiState) {
    val rows = remember(state.customerHistory, state.astrologerHistory) {
        state.customerHistory + state.astrologerHistory
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Text("Platform Consultations (${rows.size} recent)", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
        }
        items(rows, key = { it.id }) { item ->
            Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.partnerName, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("${item.type.label} • ${item.durationMinutes} min • ${item.date}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(formatInr(item.amount), style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple, fontWeight = FontWeight.Bold)
                        StatusPill(item.status, EmeraldContainer, EmeraldOnline)
                    }
                }
            }
        }
    }
}
