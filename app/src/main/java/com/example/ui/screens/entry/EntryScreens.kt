package com.example.ui.screens.entry

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.model.UserRole
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val scale = remember { Animatable(0.75f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scale.animateTo(1f, spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessLow))
        alpha.animateTo(1f, tween(700))
        delay(1700)
        onFinished()
    }

    val pulseTransition = rememberInfiniteTransition(label = "pulse")
    val glowScale by pulseTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "glow"
    )

    Box(modifier = Modifier.fillMaxSize().background(CosmicMidnight)) {
        Image(
            painter = painterResource(id = R.drawable.img_splash_cosmic),
            contentDescription = "Cosmic celestial sky",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.15f),
                            CosmicMidnight.copy(alpha = 0.55f),
                            CosmicMidnight.copy(alpha = 0.88f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 32.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.height(16.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.scale(scale.value)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(134.dp)
                            .scale(glowScale)
                            .clip(CircleShape)
                            .background(RadiantGold.copy(alpha = 0.16f))
                    )
                    Surface(
                        modifier = Modifier.size(106.dp),
                        shape = CircleShape,
                        color = DeepRoyalPurple,
                        border = BorderStroke(2.dp, RadiantGold.copy(alpha = 0.9f)),
                        shadowElevation = 12.dp
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_astro_logo_src),
                            contentDescription = "AstroConnect emblem",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
                Spacer(Modifier.height(26.dp))
                Text(
                    text = "AstroConnect",
                    style = MaterialTheme.typography.displayLarge,
                    color = Color.White,
                    letterSpacing = 0.5.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Ancient Vedic Wisdom • Modern Clarity",
                    style = MaterialTheme.typography.bodyMedium,
                    color = RadiantGold,
                    textAlign = TextAlign.Center
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(alpha.value.coerceAtLeast(0.85f)),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                GoldPrimaryButton(
                    text = "Explore Demo",
                    onClick = onFinished,
                    icon = Icons.Default.AutoAwesome,
                    modifier = Modifier.fillMaxWidth().testTag("splash_continue_button")
                )
                Text(
                    text = "Interactive Frontend Prototype • No Real Payments",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.65f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun RoleSelectionScreen(onSelectRole: (UserRole) -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(CosmicGradient)) {
        Image(
            painter = painterResource(id = R.drawable.img_splash_cosmic),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.28f)
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(10.dp))
            Surface(
                modifier = Modifier.size(72.dp),
                shape = CircleShape,
                border = BorderStroke(1.5.dp, RadiantGold),
                color = DeepRoyalPurple
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_astro_logo_src),
                    contentDescription = "AstroConnect",
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Welcome to AstroConnect",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Choose any demo role below to explore the complete interactive marketplace. Switch roles anytime.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.78f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Spacer(Modifier.height(28.dp))

            RoleChoiceCard(
                title = "Continue as Customer",
                subtitle = "Browse 12+ verified astrologers, chat, voice & video calls, Kundli, Tarot & Wallet demo.",
                badge = "Most Popular",
                icon = Icons.Default.Person,
                accentColor = RadiantGold,
                onClick = { onSelectRole(UserRole.CUSTOMER) },
                testTag = "role_customer_card"
            )
            Spacer(Modifier.height(16.dp))
            RoleChoiceCard(
                title = "Continue as Astrologer",
                subtitle = "Manage online status, accept/reject requests, chat live, track earnings & payouts.",
                badge = "Partner App",
                icon = Icons.Default.Psychology,
                accentColor = Color(0xFFC09BFF),
                onClick = { onSelectRole(UserRole.ASTROLOGER) },
                testTag = "role_astrologer_card"
            )
            Spacer(Modifier.height(16.dp))
            RoleChoiceCard(
                title = "Continue as Admin",
                subtitle = "Inspect KPIs, approve astrologers, oversee finance, coupons, push campaigns & reports.",
                badge = "Operations",
                icon = Icons.Default.AdminPanelSettings,
                accentColor = Color(0xFF6FE3B0),
                onClick = { onSelectRole(UserRole.ADMIN) },
                testTag = "role_admin_card"
            )

            Spacer(Modifier.height(28.dp))
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White.copy(alpha = 0.08f),
                border = BorderStroke(1.dp, RadiantGold.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = RadiantGold, modifier = Modifier.size(20.dp))
                    Text(
                        text = "Frontend-only investor prototype using simulated Indian mock data. No login or backend required.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }
    }
}

@Composable
private fun RoleChoiceCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(22.dp),
        color = Color.White.copy(alpha = 0.97f),
        shadowElevation = 6.dp,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(DeepRoyalPurple),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accentColor, modifier = Modifier.size(28.dp))
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Surface(
                    color = SoftLavender,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = RoyalAmethyst,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Enter",
                tint = RoyalAmethyst,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}
