package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.InitialsAvatar
import com.example.ui.components.StatusPill
import com.example.ui.components.formatTimer
import com.example.ui.components.initialsOf
import com.example.ui.model.ChatMessage
import com.example.ui.screens.customer.ChatBubbleRow
import com.example.ui.theme.*

@Composable
fun AstrologerChatScreen(
    customerName: String,
    topic: String,
    ratePerMin: Int,
    messages: List<ChatMessage>,
    isTyping: Boolean,
    sessionSeconds: Int,
    onSendMessage: (String) -> Unit,
    onEndSession: () -> Unit,
    onBack: () -> Unit
) {
    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, isTyping) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    val earned = (((sessionSeconds + 59) / 60).coerceAtLeast(1)) * ratePerMin

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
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
                    InitialsAvatar(initialsOf(customerName), VibrantOrchid, size = 40.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(customerName, style = MaterialTheme.typography.titleMedium, color = Color.White, maxLines = 1)
                        Text(
                            text = if (isTyping) "Customer typing..." else topic,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isTyping) RadiantGold else Color.White.copy(alpha = 0.78f),
                            maxLines = 1
                        )
                    }
                    TextButton(onClick = onEndSession, colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFFF8F9C))) {
                        Icon(Icons.Default.CallEnd, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("End", fontWeight = FontWeight.Bold)
                    }
                }
                Surface(color = ImperialViolet, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusPill("Session ${formatTimer(sessionSeconds)}", Color.White.copy(alpha = 0.14f), Color.White, showDot = true)
                        Text("Earned: ₹$earned (@ ₹$ratePerMin/m)", style = MaterialTheme.typography.labelSmall, color = RadiantGold, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg -> ChatBubbleRow(msg) }
            if (isTyping) {
                item {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp),
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Text(
                            "$customerName is typing •••",
                            style = MaterialTheme.typography.bodySmall,
                            color = RoyalAmethyst,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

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
                    placeholder = { Text("Share your astrological guidance...") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    maxLines = 3
                )
                FilledIconButton(
                    onClick = {
                        if (draft.isNotBlank()) {
                            onSendMessage(draft)
                            draft = ""
                        }
                    },
                    modifier = Modifier.size(48.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = RoyalAmethyst, contentColor = Color.White)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
                }
            }
        }
    }
}
