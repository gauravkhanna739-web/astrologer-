package com.example.ui.screens.customer

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.AstroAvatar
import com.example.ui.components.StatusPill
import com.example.ui.components.formatTimer
import com.example.ui.model.Astrologer
import com.example.ui.theme.*

@Composable
fun VoiceCallScreen(
    astrologer: Astrologer,
    sessionSeconds: Int,
    isMuted: Boolean,
    isSpeakerOn: Boolean,
    onToggleMute: () -> Unit,
    onToggleSpeaker: () -> Unit,
    onEndCall: () -> Unit
) {
    val pulse = rememberInfiniteTransition(label = "call_pulse")
    val ringScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.24f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "ring"
    )
    val connected = sessionSeconds >= 2

    Box(modifier = Modifier.fillMaxSize().background(CosmicGradient)) {
        Image(
            painter = painterResource(id = R.drawable.img_splash_cosmic),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.22f)
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusPill("Simulated Voice Call • Demo", RadiantGold.copy(alpha = 0.2f), RadiantGold, showDot = true)
                Text(
                    text = if (connected) "Connected • ₹${astrologer.callPricePerMin}/min" else "Ringing Astrologer...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(168.dp)
                            .scale(ringScale)
                            .clip(CircleShape)
                            .background(RadiantGold.copy(alpha = 0.14f))
                    )
                    AstroAvatar(astrologer, size = 132.dp, showStatusDot = false, ringColor = RadiantGold)
                }
                Text(astrologer.name, style = MaterialTheme.typography.headlineLarge, color = Color.White)
                Text(astrologer.title, style = MaterialTheme.typography.bodyMedium, color = RadiantGold.copy(alpha = 0.9f))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f))
                ) {
                    Text(
                        text = formatTimer(sessionSeconds),
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CallControlCircle(
                    icon = if (isMuted) Icons.Default.MicOff else Icons.Default.Mic,
                    label = if (isMuted) "Unmute" else "Mute",
                    active = isMuted,
                    onClick = onToggleMute
                )
                CallControlCircle(
                    icon = Icons.Default.CallEnd,
                    label = "End Call",
                    active = false,
                    containerColor = CrimsonAlert,
                    iconTint = Color.White,
                    size = 68.dp,
                    onClick = onEndCall,
                    testTag = "voice_end_call_btn"
                )
                CallControlCircle(
                    icon = if (isSpeakerOn) Icons.Default.VolumeUp else Icons.Default.VolumeDown,
                    label = "Speaker",
                    active = isSpeakerOn,
                    onClick = onToggleSpeaker
                )
            }
        }
    }
}

@Composable
fun VideoCallScreen(
    astrologer: Astrologer,
    sessionSeconds: Int,
    isMuted: Boolean,
    isCameraOn: Boolean,
    onToggleMute: () -> Unit,
    onToggleCamera: () -> Unit,
    onEndCall: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(CosmicMidnight)) {
        // Astrologer Simulated Video Feed
        Image(
            painter = painterResource(
                id = if (astrologer.avatarStyle == com.example.ui.model.AvatarStyle.PHOTO_FEMALE) R.drawable.img_astro_female else R.drawable.img_astro_male
            ),
            contentDescription = "Simulated video feed of ${astrologer.name}",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.9f)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(CosmicMidnight.copy(alpha = 0.72f), Color.Transparent, CosmicMidnight.copy(alpha = 0.88f))
                    )
                )
        )

        // Top overlay
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(astrologer.name, style = MaterialTheme.typography.titleLarge, color = Color.White)
                Text("Video Demo • ₹${astrologer.videoPricePerMin}/min", style = MaterialTheme.typography.labelSmall, color = RadiantGold)
            }
            StatusPill(formatTimer(sessionSeconds), Color.Black.copy(alpha = 0.55f), Color.White, showDot = true)
        }

        // User Self-View PiP Placeholder
        Surface(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 16.dp, bottom = 128.dp)
                .size(width = 104.dp, height = 142.dp),
            shape = RoundedCornerShape(16.dp),
            color = DeepRoyalPurple.copy(alpha = 0.92f),
            border = BorderStroke(1.5.dp, RadiantGold.copy(alpha = 0.8f)),
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = if (isCameraOn) Icons.Default.Face else Icons.Default.VideocamOff,
                    contentDescription = "Your camera preview",
                    tint = if (isCameraOn) RadiantGold else Color.White.copy(alpha = 0.6f),
                    modifier = Modifier.size(34.dp)
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = if (isCameraOn) "You (Demo)" else "Camera Off",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White
                )
            }
        }

        // Bottom controls
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(bottom = 26.dp, start = 24.dp, end = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CallControlCircle(
                icon = if (isMuted) Icons.Default.MicOff else Icons.Default.Mic,
                label = if (isMuted) "Muted" else "Mic",
                active = isMuted,
                onClick = onToggleMute
            )
            CallControlCircle(
                icon = if (isCameraOn) Icons.Default.Videocam else Icons.Default.VideocamOff,
                label = if (isCameraOn) "Camera" else "Cam Off",
                active = !isCameraOn,
                onClick = onToggleCamera
            )
            CallControlCircle(
                icon = Icons.Default.CallEnd,
                label = "End",
                active = false,
                containerColor = CrimsonAlert,
                iconTint = Color.White,
                size = 64.dp,
                onClick = onEndCall,
                testTag = "video_end_call_btn"
            )
        }
    }
}

@Composable
private fun CallControlCircle(
    icon: ImageVector,
    label: String,
    active: Boolean,
    containerColor: Color? = null,
    iconTint: Color? = null,
    size: androidx.compose.ui.unit.Dp = 56.dp,
    testTag: String? = null,
    onClick: () -> Unit
) {
    val bg = containerColor ?: if (active) Color.White else Color.White.copy(alpha = 0.18f)
    val fg = iconTint ?: if (active) DeepRoyalPurple else Color.White
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(bg)
                .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = fg, modifier = Modifier.size(26.dp))
        }
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.9f), fontWeight = FontWeight.Medium)
    }
}
