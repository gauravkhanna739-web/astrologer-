package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun CustomerProfileScreen(
    state: AstroUiState,
    onAddFamilyProfile: (String, String, String, String) -> Unit,
    onOpenConsultations: () -> Unit,
    onOpenWallet: () -> Unit,
    onOpenKundli: () -> Unit,
    onOpenRoleSwitcher: () -> Unit,
    onNotify: (String) -> Unit
) {
    var showAddFamilyDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Profile",
            subtitle = "Customer Demo Account",
            actions = { RoleSwitchButton(onClick = onOpenRoleSwitcher) }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Identity Card
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    InitialsAvatar("AK", RoyalAmethyst, size = 64.dp)
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(state.customerName, style = MaterialTheme.typography.headlineSmall, color = TextPrimary)
                        Text(state.customerPhone, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text(state.customerEmail, style = MaterialTheme.typography.bodySmall, color = TextTertiary)
                        Spacer(Modifier.height(2.dp))
                        StatusPill("DOB: ${state.customerBirthDate} • ${state.customerBirthPlace}", SoftLavender, RoyalAmethyst)
                    }
                }
            }

            // Family Profiles
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Family Birth Profiles", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        TextButton(onClick = { showAddFamilyDialog = true }) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Add")
                        }
                    }
                    state.familyProfiles.forEach { fp ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            InitialsAvatar(initialsOf(fp.name), VibrantOrchid, size = 38.dp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(fp.name, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                Text("${fp.relation} • ${fp.birthDate} • ${fp.birthPlace}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            TextButton(onClick = onOpenKundli) { Text("Kundli", style = MaterialTheme.typography.labelSmall) }
                        }
                    }
                }
            }

            // Menu Rows
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column {
                    ProfileMenuItem("My Consultations & History", "${state.customerHistory.size} completed sessions", Icons.Default.History, onOpenConsultations)
                    HorizontalDivider(color = OutlineSubtle)
                    ProfileMenuItem("My Bookings", "${state.bookings.size} appointments", Icons.Default.EventAvailable, onOpenConsultations)
                    HorizontalDivider(color = OutlineSubtle)
                    ProfileMenuItem("Wallet & Recharge History", "Balance ${formatInr(state.walletBalance)}", Icons.Default.AccountBalanceWallet, onOpenWallet)
                    HorizontalDivider(color = OutlineSubtle)
                    ProfileMenuItem(
                        title = "App Settings",
                        subtitle = "Notifications, Language: English",
                        icon = Icons.Default.Settings,
                        onClick = { onNotify("Demo settings are active") }
                    )
                    HorizontalDivider(color = OutlineSubtle)
                    ProfileMenuItem(
                        title = "Help & Support",
                        subtitle = "24/7 concierge & FAQs",
                        icon = Icons.AutoMirrored.Filled.HelpOutline,
                        onClick = { onNotify("Demo support team is ready!") }
                    )
                    HorizontalDivider(color = OutlineSubtle)
                    ProfileMenuItem(
                        title = "Switch Demo Role / Logout",
                        subtitle = "Customer, Astrologer, or Admin",
                        icon = Icons.AutoMirrored.Filled.Logout,
                        onClick = onOpenRoleSwitcher,
                        isDestructive = true
                    )
                }
            }
        }
    }

    if (showAddFamilyDialog) {
        var fName by remember { mutableStateOf("") }
        var fRel by remember { mutableStateOf("") }
        var fDob by remember { mutableStateOf("") }
        var fPlace by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAddFamilyDialog = false },
            title = { Text("Add Family Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(fName, { fName = it }, label = { Text("Name") }, singleLine = true)
                    OutlinedTextField(fRel, { fRel = it }, label = { Text("Relation") }, singleLine = true)
                    OutlinedTextField(fDob, { fDob = it }, label = { Text("Date of Birth") }, singleLine = true)
                    OutlinedTextField(fPlace, { fPlace = it }, label = { Text("Place of Birth") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(onClick = {
                    onAddFamilyProfile(fName, fRel, fDob, fPlace)
                    showAddFamilyDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showAddFamilyDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun ProfileMenuItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    isDestructive: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = if (isDestructive) CrimsonAlert else RoyalAmethyst, modifier = Modifier.size(22.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = if (isDestructive) CrimsonAlert else TextPrimary)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(18.dp))
    }
}
