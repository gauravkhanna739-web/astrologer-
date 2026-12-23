package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AppRegistration
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.PurpleTopBar
import com.example.ui.components.RoleSwitchButton
import com.example.ui.model.AstrologerProfileState
import com.example.ui.theme.*

@Composable
fun AstrologerProfileSettingsScreen(
    profile: AstrologerProfileState,
    onSwitchRole: () -> Unit,
    onOpenRegistration: () -> Unit,
    onSave: (
        bio: String,
        chatPrice: Int,
        callPrice: Int,
        videoPrice: Int,
        workingHours: String,
        languages: List<String>,
        specialities: List<String>,
        availableDays: Set<String>
    ) -> Unit
) {
    var bio by remember(profile.bio) { mutableStateOf(profile.bio) }
    var chatPrice by remember(profile.chatPrice) { mutableStateOf(profile.chatPrice.toString()) }
    var callPrice by remember(profile.callPrice) { mutableStateOf(profile.callPrice.toString()) }
    var videoPrice by remember(profile.videoPrice) { mutableStateOf(profile.videoPrice.toString()) }
    var workingHours by remember(profile.workingHours) { mutableStateOf(profile.workingHours) }
    var selectedLangs by remember(profile.languages) { mutableStateOf(profile.languages.toSet()) }
    var selectedSpecs by remember(profile.specialities) { mutableStateOf(profile.specialities.toSet()) }
    var selectedDays by remember(profile.availableDays) { mutableStateOf(profile.availableDays) }

    val allLangs = listOf("Hindi", "English", "Sanskrit", "Tamil", "Marathi", "Bengali")
    val allSpecs = listOf("Vedic", "KP System", "Tarot", "Numerology", "Vastu", "Marriage", "Career")
    val allDays = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Profile & Pricing",
            subtitle = "Edit bio, rates & availability",
            actions = { RoleSwitchButton(onClick = onSwitchRole) }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Biography", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    OutlinedTextField(
                        value = bio,
                        onValueChange = { bio = it },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = workingHours,
                        onValueChange = { workingHours = it },
                        label = { Text("Working Hours") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Per-Minute Consultation Rates (₹)", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = chatPrice,
                            onValueChange = { chatPrice = it.filter(Char::isDigit) },
                            label = { Text("Chat") },
                            singleLine = true,
                            modifier = Modifier.weight(1f).testTag("rate_chat_input")
                        )
                        OutlinedTextField(
                            value = callPrice,
                            onValueChange = { callPrice = it.filter(Char::isDigit) },
                            label = { Text("Voice") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = videoPrice,
                            onValueChange = { videoPrice = it.filter(Char::isDigit) },
                            label = { Text("Video") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Availability Calendar", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        allDays.forEach { d ->
                            val on = d in selectedDays
                            Surface(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable {
                                        selectedDays = if (on) selectedDays - d else selectedDays + d
                                    },
                                shape = RoundedCornerShape(10.dp),
                                color = if (on) DeepRoyalPurple else SoftLavender
                            ) {
                                Text(
                                    text = d.take(2),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (on) RadiantGold else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Specialities", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    FlowChipRow(allSpecs, selectedSpecs) { item ->
                        selectedSpecs = if (item in selectedSpecs) selectedSpecs - item else selectedSpecs + item
                    }
                    HorizontalDivider(color = OutlineSubtle)
                    Text("Languages", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    FlowChipRow(allLangs, selectedLangs) { item ->
                        selectedLangs = if (item in selectedLangs) selectedLangs - item else selectedLangs + item
                    }
                }
            }

            GoldPrimaryButton(
                text = "Save Profile & Rates",
                icon = Icons.Default.Save,
                onClick = {
                    onSave(
                        bio,
                        chatPrice.toIntOrNull() ?: profile.chatPrice,
                        callPrice.toIntOrNull() ?: profile.callPrice,
                        videoPrice.toIntOrNull() ?: profile.videoPrice,
                        workingHours,
                        selectedLangs.toList(),
                        selectedSpecs.toList(),
                        selectedDays
                    )
                },
                modifier = Modifier.fillMaxWidth().testTag("save_astro_settings_btn")
            )

            OutlinedButton(
                onClick = onOpenRegistration,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.AppRegistration, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Preview New Astrologer Registration Form")
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun FlowChipRow(items: List<String>, selected: Set<String>, onToggle: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { label ->
                    val isSel = label in selected
                    FilterChip(
                        selected = isSel,
                        onClick = { onToggle(label) },
                        label = { Text(label, maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalAmethyst, selectedLabelColor = Color.White)
                    )
                }
            }
        }
    }
}
