package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AstroAvatar
import com.example.ui.components.StatusPill
import com.example.ui.components.formatTimer
import com.example.ui.model.Astrologer
import com.example.ui.model.ChatMessage
import com.example.ui.theme.*

@Composable
fun CustomerChatScreen(
    astrologer: Astrologer,
    messages: List<ChatMessage>,
    isTyping: Boolean,
    sessionSeconds: Int,
    onSendMessage: (String) -> Unit,
    onEndConsultation: () -> Unit,
    onBack: () -> Unit
) {
    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, isTyping) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    val liveCost = (((sessionSeconds + 59) / 60).coerceAtLeast(1)) * astrologer.chatPricePerMin

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        // Chat Header
        Surface(color = DeepRoyalPurple, shadowElevation = 4.dp) {
            Column(modifier = Modifier.statusBarsPadding()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    AstroAvatar(astrologer, size = 40.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(astrologer.name, style = MaterialTheme.typography.titleMedium, color = Color.White, maxLines = 1)
                            Icon(Icons.Default.Verified, contentDescription = null, tint = RadiantGold, modifier = Modifier.size(14.dp))
                        }
                        Text(
                            text = if (isTyping) "Typing..." else "Online • ₹${astrologer.chatPricePerMin}/min (Demo)",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isTyping) RadiantGold else Color(0xFF81EAB7)
                        )
                    }
                    TextButton(
                        onClick = onEndConsultation,
                        colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFFF8F9C)),
                        modifier = Modifier.testTag("end_chat_button")
                    ) {
                        Icon(Icons.Default.CallEnd, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("End", fontWeight = FontWeight.Bold)
                    }
                }
                // Timer Strip
                Surface(color = ImperialViolet, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusPill("Live Timer • ${formatTimer(sessionSeconds)}", Color.White.copy(alpha = 0.14f), Color.White, showDot = true)
                        Text("Est. ₹$liveCost • Simulated Chat", style = MaterialTheme.typography.labelSmall, color = RadiantGold, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // Messages
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                ChatBubbleRow(msg)
            }
            if (isTyping) {
                item {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp),
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Text(
                            text = "${astrologer.name.substringBefore(" ")} is typing •••",
                            style = MaterialTheme.typography.bodySmall,
                            color = RoyalAmethyst,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        // Composer
        Surface(color = SurfaceWhite, shadowElevation = 8.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = { Text("Ask about career, love, remedies...") },
                    modifier = Modifier.weight(1f).testTag("chat_message_input"),
                    shape = RoundedCornerShape(24.dp),
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RoyalAmethyst,
                        unfocusedBorderColor = OutlineSubtle,
                        focusedContainerColor = CanvasTint,
                        unfocusedContainerColor = CanvasTint
                    )
                )
                FilledIconButton(
                    onClick = {
                        if (draft.isNotBlank()) {
                            onSendMessage(draft)
                            draft = ""
                        }
                    },
                    modifier = Modifier.size(48.dp).testTag("chat_send_button"),
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = RoyalAmethyst, contentColor = Color.White)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send message")
                }
            }
        }
    }
}

@Composable
fun ChatBubbleRow(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.senderIsUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = if (message.senderIsUser) {
                RoundedCornerShape(18.dp, 18.dp, 4.dp, 18.dp)
            } else {
                RoundedCornerShape(18.dp, 18.dp, 18.dp, 4.dp)
            },
            color = if (message.senderIsUser) RoyalAmethyst else SurfaceWhite,
            border = if (message.senderIsUser) null else BorderStroke(1.dp, OutlineSubtle),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (message.senderIsUser) Color.White else TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = message.timestamp,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (message.senderIsUser) Color.White.copy(alpha = 0.72f) else TextTertiary,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}
