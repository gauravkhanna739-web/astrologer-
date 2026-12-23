package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.KundliReport
import com.example.ui.theme.*

@Composable
fun KundliScreen(
    report: KundliReport?,
    defaultName: String,
    defaultDob: String,
    defaultPlace: String,
    onGenerate: (name: String, dob: String, time: String, place: String) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(defaultName) }
    var dob by remember { mutableStateOf(defaultDob) }
    var time by remember { mutableStateOf("07:35 AM") }
    var place by remember { mutableStateOf(defaultPlace) }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Free Janam Kundli",
            subtitle = "Instant Vedic birth chart • Demo report",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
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
                        Text("Enter Birth Details", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        DemoDataBadge("Demo Chart")
                    }
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = dob,
                            onValueChange = { dob = it },
                            label = { Text("Date of Birth") },
                            placeholder = { Text("14 Aug 1995") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        OutlinedTextField(
                            value = time,
                            onValueChange = { time = it },
                            label = { Text("Time of Birth") },
                            placeholder = { Text("07:35 AM") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                    OutlinedTextField(
                        value = place,
                        onValueChange = { place = it },
                        label = { Text("Place of Birth") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    GoldPrimaryButton(
                        text = "Generate Kundli Report",
                        onClick = { onGenerate(name, dob, time, place) },
                        icon = Icons.Default.GridOn,
                        modifier = Modifier.fillMaxWidth().testTag("generate_kundli_btn")
                    )
                }
            }

            if (report != null) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.5.dp, AntiqueGold.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("${report.name}'s Kundli", style = MaterialTheme.typography.headlineSmall, color = DeepRoyalPurple)
                                Text("${report.dob} • ${report.time} • ${report.place}", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                            StatusPill("DEMO DATA", WarmGoldContainer, BronzeGold)
                        }
                        NorthIndianKundliChart(modifier = Modifier.padding(horizontal = 16.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            KundliChip("Lagna", report.lagna, Modifier.weight(1f))
                            KundliChip("Moon Sign", report.moonSign, Modifier.weight(1f))
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            KundliChip("Nakshatra", report.nakshatra, Modifier.weight(1f))
                            KundliChip("Lucky Gem", report.luckyGem, Modifier.weight(1f))
                        }
                        Surface(color = SoftLavender, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = RoyalAmethyst, modifier = Modifier.size(16.dp))
                                    Text("Current Mahadasha: ${report.mahadasha}", style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple)
                                }
                                Text(report.summary, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                        Text("Planetary Positions (Sample)", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        report.planetPositions.forEach { (planet, pos) ->
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(planet, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                                Text(pos, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            HorizontalDivider(color = OutlineSubtle)
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun KundliChip(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = CanvasTint,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextTertiary)
            Text(value, style = MaterialTheme.typography.titleSmall, color = DeepRoyalPurple)
        }
    }
}
