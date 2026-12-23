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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PurpleTopBar
import com.example.ui.components.ScoreProgressRow
import com.example.ui.components.StatusPill
import com.example.ui.data.MockData
import com.example.ui.theme.*

@Composable
fun HoroscopeScreen(
    selectedSignId: String,
    onSelectSign: (String) -> Unit,
    onTalkToAstrologer: () -> Unit,
    onBack: () -> Unit
) {
    var periodTab by remember { mutableIntStateOf(0) } // 0=Daily, 1=Weekly, 2=Monthly
    val sign = MockData.zodiacSigns.find { it.id == selectedSignId } ?: MockData.zodiacSigns.first()

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Horoscope",
            subtitle = "Daily, Weekly & Monthly insights",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(Modifier.height(4.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(MockData.zodiacSigns, key = { it.id }) { z ->
                    val selected = z.id == sign.id
                    Surface(
                        modifier = Modifier.width(82.dp).clickable { onSelectSign(z.id) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) DeepRoyalPurple else SurfaceWhite,
                        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) RadiantGold else OutlineSubtle)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(z.symbol, fontSize = 24.sp, color = if (selected) RadiantGold else RoyalAmethyst)
                            Text(z.name, style = MaterialTheme.typography.labelSmall, color = if (selected) Color.White else TextPrimary, fontWeight = FontWeight.Bold)
                            Text(z.sanskritName, style = MaterialTheme.typography.labelSmall, fontSize = 9.sp, color = if (selected) Color.White.copy(alpha = 0.72f) else TextTertiary)
                        }
                    }
                }
            }

            // Period Tabs
            TabRow(
                selectedTabIndex = periodTab,
                containerColor = SurfaceWhite,
                contentColor = RoyalAmethyst,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Tab(selected = periodTab == 0, onClick = { periodTab = 0 }, text = { Text("Daily") })
                Tab(selected = periodTab == 1, onClick = { periodTab = 1 }, text = { Text("Weekly") })
                Tab(selected = periodTab == 2, onClick = { periodTab = 2 }, text = { Text("Monthly") })
            }

            // Hero Prediction Card
            Surface(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = DeepRoyalPurple
            ) {
                Column(
                    modifier = Modifier.background(HeroPurpleGradient).padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("${sign.symbol} ${sign.name} (${sign.sanskritName})", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                            Text(sign.dateRange, style = MaterialTheme.typography.labelSmall, color = RadiantGold)
                        }
                        StatusPill(sign.element, RadiantGold.copy(alpha = 0.2f), RadiantGold)
                    }
                    val bodyText = when (periodTab) {
                        0 -> sign.dailyText
                        1 -> sign.weeklyText
                        else -> sign.monthlyText
                    }
                    Text(bodyText, style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(alpha = 0.92f))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatusPill("Lucky #: ${sign.luckyNumber}", Color.White.copy(alpha = 0.14f), Color.White)
                        StatusPill("Color: ${sign.luckyColor}", Color.White.copy(alpha = 0.14f), Color.White)
                    }
                }
            }

            // Love / Career / Health / Finance Meters
            Surface(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Life Aspect Forecast", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    ScoreProgressRow("Love & Relationships", sign.loveScore, CrimsonAlert)
                    ScoreProgressRow("Career & Growth", sign.careerScore, RoyalAmethyst)
                    ScoreProgressRow("Health & Vitality", sign.healthScore, EmeraldOnline)
                    ScoreProgressRow("Finance & Wealth", sign.financeScore, AntiqueGold)
                }
            }

            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                Button(
                    onClick = onTalkToAstrologer,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst)
                ) {
                    Text("Get Personal Reading for ${sign.name}")
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}
