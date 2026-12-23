package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.PurpleTopBar
import com.example.ui.components.ScoreProgressRow
import com.example.ui.components.StatusPill
import com.example.ui.data.MockData
import com.example.ui.model.TarotCard
import com.example.ui.theme.*

@Composable
fun OtherServicesScreen(
    initialServiceId: String?,
    drawnCard: TarotCard,
    onDrawTarotCard: () -> Unit,
    onBookExpert: () -> Unit,
    onBack: () -> Unit
) {
    var activeServiceId by remember { mutableStateOf(initialServiceId ?: "tarot") }

    // Numerology local calculator state
    var numName by remember { mutableStateOf("Aarav Khanna") }
    var numDob by remember { mutableStateOf("14081995") }
    val lifePathNumber = remember(numDob) {
        val digits = numDob.filter { it.isDigit() }
        if (digits.isEmpty()) 7 else {
            var sum = digits.sumOf { it.digitToInt() }
            while (sum > 9) sum = sum.toString().sumOf { it.digitToInt() }
            sum.coerceAtLeast(1)
        }
    }

    // Kundli matching local state
    var partnerA by remember { mutableStateOf("Aarav") }
    var partnerB by remember { mutableStateOf("Priya") }
    var showMatchResult by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Astrology Services",
            subtitle = "Tarot, Numerology, Vastu, Matching & more",
            onBack = onBack
        )

        Spacer(Modifier.height(10.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(MockData.otherServices, key = { it.id }) { svc ->
                val selected = activeServiceId == svc.id
                FilterChip(
                    selected = selected,
                    onClick = { activeServiceId = svc.id },
                    label = { Text(svc.title) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = DeepRoyalPurple,
                        selectedLabelColor = RadiantGold
                    )
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (activeServiceId) {
                "tarot" -> {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = drawnCard.elementColor,
                        border = BorderStroke(2.dp, RadiantGold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .background(Brush.verticalGradient(listOf(drawnCard.elementColor, DeepRoyalPurple)))
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            DemoDataBadge("Interactive Tarot Draw")
                            Spacer(Modifier.height(6.dp))
                            Text("✦", fontSize = 48.sp, color = RadiantGold)
                            Text(drawnCard.arcana, style = MaterialTheme.typography.labelMedium, color = RadiantGold)
                            Text(drawnCard.name, style = MaterialTheme.typography.displayMedium, color = Color.White)
                            StatusPill(drawnCard.keyword, Color.White.copy(alpha = 0.16f), Color.White)
                            Text(
                                text = drawnCard.message,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White.copy(alpha = 0.9f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    GoldPrimaryButton(
                        text = "Draw Another Card",
                        onClick = onDrawTarotCard,
                        icon = Icons.Default.Style,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                "numerology" -> {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Life Path Numerology Calculator", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
                            OutlinedTextField(value = numName, onValueChange = { numName = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
                            OutlinedTextField(value = numDob, onValueChange = { numDob = it }, label = { Text("DOB Digits (DDMMYYYY)") }, modifier = Modifier.fillMaxWidth())
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SoftLavender,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                                    Surface(shape = RoundedCornerShape(14.dp), color = DeepRoyalPurple, modifier = Modifier.size(60.dp)) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text("$lifePathNumber", style = MaterialTheme.typography.displayMedium, color = RadiantGold)
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Life Path Number $lifePathNumber", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                                        Text("Aligned with leadership, intuition, and balanced expression. Ideal lucky day: Thursday.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    }
                                }
                            }
                        }
                    }
                }

                "vastu" -> {
                    ServiceInfoCard(
                        title = "Vastu Shastra Room Guide",
                        badge = "Harmony Tips",
                        points = listOf(
                            "Main Entrance" to "North-East or East draws morning sunlight & fresh prosperity.",
                            "Home Office" to "Face North or East while seated; keep solid wall support behind you.",
                            "Kitchen" to "South-East (Agni corner) balances warmth and family vitality.",
                            "Master Bedroom" to "South-West anchors restful sleep and long-term stability."
                        )
                    )
                }

                "palmistry" -> {
                    ServiceInfoCard(
                        title = "Palmistry Line Essentials",
                        badge = "Hast Rekha",
                        points = listOf(
                            "Heart Line" to "Reflects emotional openness, empathy, and bonding style.",
                            "Head Line" to "Indicates analytical focus, imagination, and decision rhythm.",
                            "Life Line" to "Shows vitality reserves, resilience, and key life transitions.",
                            "Fate Line" to "Highlights career milestones, independence, and timing shifts."
                        )
                    )
                }

                "matching", "compatibility" -> {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = if (activeServiceId == "matching") "Ashtakoota Kundli Matching" else "Love & Zodiac Compatibility",
                                style = MaterialTheme.typography.titleLarge,
                                color = DeepRoyalPurple
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedTextField(value = partnerA, onValueChange = { partnerA = it }, label = { Text("Partner 1") }, modifier = Modifier.weight(1f))
                                OutlinedTextField(value = partnerB, onValueChange = { partnerB = it }, label = { Text("Partner 2") }, modifier = Modifier.weight(1f))
                            }
                            Button(
                                onClick = { showMatchResult = true },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst)
                            ) {
                                Text("Check Compatibility (Demo)")
                            }
                            if (showMatchResult) {
                                Surface(shape = RoundedCornerShape(16.dp), color = WarmGoldContainer, modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text("$partnerA ♥ $partnerB • 29.5 / 36 Gunas", style = MaterialTheme.typography.titleMedium, color = DeepRoyalPurple)
                                        Text("Strong emotional rapport, shared family values, and harmonious long-term growth. (Sample Demo Score)", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                        ScoreProgressRow("Mental Harmony", 88, RoyalAmethyst)
                                        ScoreProgressRow("Values & Trust", 91, EmeraldOnline)
                                        ScoreProgressRow("Family Synergy", 79, AntiqueGold)
                                    }
                                }
                            }
                        }
                    }
                }

                "panchang" -> {
                    ServiceInfoCard(
                        title = "Today's Panchang • Demo",
                        badge = "23 Dec 2026",
                        points = listOf(
                            "Tithi" to "Shukla Paksha Trayodashi (till 08:14 PM)",
                            "Nakshatra" to "Rohini • Auspicious for beginnings",
                            "Yoga & Karana" to "Siddha Yoga • Taitila Karana",
                            "Abhijit Muhurat" to "11:58 AM – 12:41 PM (Best Window)",
                            "Rahu Kaal" to "12:19 PM – 01:38 PM (Avoid major signing)"
                        )
                    )
                }

                else -> {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Sample Astrology Reports", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
                            listOf(
                                Triple("2027 Annual Life Forecast", "42-page PDF • Dasha & Transits", "₹299"),
                                Triple("Career & Wealth Blueprint", "30-page PDF • 10th House Deep Dive", "₹249"),
                                Triple("Marriage & Compatibility Report", "36-Guna Analysis + Remedies", "₹349")
                            ).forEach { (title, sub, price) ->
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = CanvasTint,
                                    border = BorderStroke(1.dp, OutlineSubtle),
                                    modifier = Modifier.fillMaxWidth().clickable(onClick = onBookExpert)
                                ) {
                                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        Icon(Icons.Default.Description, contentDescription = null, tint = RoyalAmethyst)
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                            Text(sub, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                        }
                                        StatusPill(price, WarmGoldContainer, BronzeGold)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onBookExpert,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DeepRoyalPurple)
            ) {
                Text("Consult an Expert in ${MockData.otherServices.find { it.id == activeServiceId }?.title ?: "Astrology"}")
            }
        }
    }
}

@Composable
private fun ServiceInfoCard(title: String, badge: String, points: List<Pair<String, String>>) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(title, style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
                StatusPill(badge, SoftLavender, RoyalAmethyst)
            }
            points.forEachIndexed { idx, (k, v) ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(k, style = MaterialTheme.typography.titleSmall, color = RoyalAmethyst, fontWeight = FontWeight.Bold)
                    Text(v, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
                if (idx < points.lastIndex) HorizontalDivider(color = OutlineSubtle)
            }
        }
    }
}
