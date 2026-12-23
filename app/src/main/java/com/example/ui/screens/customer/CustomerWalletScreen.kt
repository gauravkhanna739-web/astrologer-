package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.data.MockData
import com.example.ui.model.RechargePackage
import com.example.ui.state.AstroUiState
import com.example.ui.theme.*

@Composable
fun CustomerWalletScreen(
    state: AstroUiState,
    onSwitchRole: () -> Unit,
    onRecharge: (RechargePackage) -> Unit,
    onApplyCoupon: (String) -> Unit
) {
    var selectedPack by remember { mutableStateOf(MockData.rechargePackages[2]) }
    var couponInput by remember { mutableStateOf("") }
    var showConfirmSheet by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "My Wallet",
            subtitle = "Simulated INR balance • No real charges",
            actions = { RoleSwitchButton(onClick = onSwitchRole) }
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Balance Hero Card
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = DeepRoyalPurple,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .background(HeroPurpleGradient)
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Available Balance", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                            DemoDataBadge("Demo Wallet")
                        }
                        Text(formatInr(state.walletBalance), style = MaterialTheme.typography.displayLarge, color = Color.White)
                        HorizontalDivider(color = Color.White.copy(alpha = 0.16f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = RadiantGold, modifier = Modifier.size(18.dp))
                                Text("Promo Credits: ${formatInr(state.promoCredits)}", style = MaterialTheme.typography.labelLarge, color = RadiantGold)
                            }
                            if (state.appliedCoupon != null) {
                                StatusPill(state.appliedCoupon, EmeraldContainer, EmeraldOnline)
                            }
                        }
                    }
                }
            }

            // Recharge Packages Grid
            item {
                Text("Select Recharge Pack", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    MockData.rechargePackages.chunked(3).forEach { rowPacks ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            rowPacks.forEach { pack ->
                                val isSelected = selectedPack.amount == pack.amount
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { selectedPack = pack }
                                        .testTag("pack_${pack.amount}"),
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (isSelected) SoftLavender else SurfaceWhite,
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) RoyalAmethyst else OutlineSubtle
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        if (pack.tag != null) {
                                            StatusPill(pack.tag, WarmGoldContainer, BronzeGold)
                                        } else {
                                            Spacer(Modifier.height(18.dp))
                                        }
                                        Text("₹${pack.amount}", style = MaterialTheme.typography.headlineMedium, color = DeepRoyalPurple)
                                        Text("+${pack.bonusPercent}% bonus", style = MaterialTheme.typography.labelSmall, color = EmeraldOnline, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            if (rowPacks.size < 3) {
                                repeat(3 - rowPacks.size) { Spacer(Modifier.weight(1f)) }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                GoldPrimaryButton(
                    text = "Add ${formatInr(selectedPack.amount)} (Simulated)",
                    onClick = { showConfirmSheet = true },
                    icon = Icons.Default.AddCircleOutline,
                    modifier = Modifier.fillMaxWidth().testTag("wallet_add_money_btn")
                )
            }

            // Promo Code Box
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = couponInput,
                            onValueChange = { couponInput = it },
                            placeholder = { Text("Promo code (e.g. ASTROFIRST)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Button(
                            onClick = {
                                onApplyCoupon(couponInput)
                                couponInput = ""
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst),
                            modifier = Modifier.height(52.dp)
                        ) {
                            Text("Apply")
                        }
                    }
                }
            }

            // Transaction History
            item {
                Text("Transaction History", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
            }
            items(state.walletTransactions, key = { it.id }) { tx ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(if (tx.isCredit) EmeraldContainer else SoftLavender),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (tx.isCredit) Icons.Default.SouthWest else Icons.Default.NorthEast,
                                contentDescription = null,
                                tint = if (tx.isCredit) EmeraldOnline else RoyalAmethyst,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(tx.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            Text(tx.subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Text(tx.dateLabel, style = MaterialTheme.typography.labelSmall, color = TextTertiary)
                        }
                        Text(
                            text = "${if (tx.isCredit) "+" else "-"}${formatInr(tx.amount)}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (tx.isCredit) EmeraldOnline else TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    if (showConfirmSheet) {
        val bonus = (selectedPack.amount * selectedPack.bonusPercent) / 100
        AlertDialog(
            onDismissRequest = { showConfirmSheet = false },
            icon = { Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = RoyalAmethyst) },
            title = { Text("Simulated Recharge") },
            text = {
                Text("This demo adds ₹${selectedPack.amount} to your wallet plus ₹$bonus promotional credits. No real bank account or payment gateway is charged.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onRecharge(selectedPack)
                        showConfirmSheet = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalAmethyst)
                ) {
                    Text("Confirm Demo Payment")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmSheet = false }) { Text("Cancel") }
            }
        )
    }
}
