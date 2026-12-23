package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.model.ConsultationType
import com.example.ui.model.IncomingRequest
import com.example.ui.model.RequestStatus
import com.example.ui.theme.*

@Composable
fun AstrologerRequestsScreen(
    requests: List<IncomingRequest>,
    onSwitchRole: () -> Unit,
    onAccept: (String) -> Unit,
    onReject: (String) -> Unit,
    onOpenChat: (customerName: String, topic: String) -> Unit
) {
    val pendingCount = requests.count { it.status == RequestStatus.PENDING }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Consultation Requests",
            subtitle = "$pendingCount awaiting response",
            actions = { RoleSwitchButton(onClick = onSwitchRole) }
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(requests, key = { it.id }) { req ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, if (req.status == RequestStatus.PENDING) AntiqueGold.copy(alpha = 0.55f) else OutlineSubtle)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            InitialsAvatar(req.customerInitials, req.avatarColor, size = 50.dp)
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(req.customerName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                    val (bg, fg) = when (req.status) {
                                        RequestStatus.PENDING -> WarmGoldContainer to BronzeGold
                                        RequestStatus.ACCEPTED -> EmeraldContainer to EmeraldOnline
                                        RequestStatus.REJECTED -> CrimsonContainer to CrimsonAlert
                                        RequestStatus.COMPLETED -> SoftLavender to RoyalAmethyst
                                    }
                                    StatusPill(req.status.label, bg, fg)
                                }
                                Text(req.topic, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    val modeIcon = when (req.type) {
                                        ConsultationType.CHAT -> Icons.AutoMirrored.Filled.Chat
                                        ConsultationType.VOICE -> Icons.Default.Call
                                        ConsultationType.VIDEO -> Icons.Default.Videocam
                                    }
                                    Icon(modeIcon, contentDescription = null, tint = RoyalAmethyst, modifier = Modifier.size(14.dp))
                                    Text("${req.type.label} • ~${req.estimatedMinutes} min • Est. ${formatInr(req.estimatedEarning)}", style = MaterialTheme.typography.labelSmall, color = RoyalAmethyst)
                                }
                            }
                        }

                        when (req.status) {
                            RequestStatus.PENDING -> {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    OutlinedButton(
                                        onClick = { onReject(req.id) },
                                        modifier = Modifier.weight(1f).height(44.dp).testTag("reject_${req.id}"),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, CrimsonAlert),
                                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CrimsonAlert)
                                    ) {
                                        Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Reject")
                                    }
                                    Button(
                                        onClick = { onAccept(req.id) },
                                        modifier = Modifier.weight(1f).height(44.dp).testTag("accept_${req.id}"),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldOnline)
                                    ) {
                                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Accept")
                                    }
                                }
                            }
                            RequestStatus.ACCEPTED -> {
                                Button(
                                    onClick = { onOpenChat(req.customerName, req.topic) },
                                    modifier = Modifier.fillMaxWidth().height(44.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst)
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Open Consultation Chat")
                                }
                            }
                            else -> {}
                        }
                    }
                }
            }
        }
    }
}
