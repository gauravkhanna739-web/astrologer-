package com.example.ui.screens.customer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.components.PurpleTopBar
import com.example.ui.components.RoleSwitchButton
import com.example.ui.data.MockData
import com.example.ui.model.Astrologer
import com.example.ui.model.AvailabilityStatus
import com.example.ui.model.VerificationStatus
import com.example.ui.theme.*

@Composable
fun AstrologerListScreen(
    astrologers: List<Astrologer>,
    initialCategory: String? = null,
    onBack: (() -> Unit)? = null,
    onSwitchRole: () -> Unit,
    onOpenDetail: (String) -> Unit,
    onStartChat: (String) -> Unit,
    onStartCall: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember(initialCategory) { mutableStateOf(initialCategory ?: "All") }
    var onlineOnly by remember { mutableStateOf(false) }
    var sortOption by remember { mutableStateOf("Popular") }
    var sortMenuExpanded by remember { mutableStateOf(false) }

    val filtered = remember(astrologers, query, selectedCategory, onlineOnly, sortOption) {
        astrologers
            .filter { it.verification == VerificationStatus.VERIFIED }
            .filter { !onlineOnly || it.status == AvailabilityStatus.ONLINE }
            .filter {
                selectedCategory == "All" || it.specialities.any { s -> s.contains(selectedCategory, ignoreCase = true) }
            }
            .filter {
                query.isBlank() ||
                    it.name.contains(query, ignoreCase = true) ||
                    it.specialities.any { s -> s.contains(query, ignoreCase = true) } ||
                    it.languages.any { l -> l.contains(query, ignoreCase = true) }
            }
            .let { list ->
                when (sortOption) {
                    "Rating" -> list.sortedByDescending { it.rating }
                    "Price Low" -> list.sortedBy { it.chatPricePerMin }
                    "Experience" -> list.sortedByDescending { it.experienceYears }
                    else -> list.sortedByDescending { it.totalConsultations }
                }
            }
    }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Astrologers",
            subtitle = "${filtered.size} verified experts available",
            onBack = onBack,
            actions = {
                Box {
                    IconButton(onClick = { sortMenuExpanded = true }) {
                        Icon(Icons.Default.Sort, contentDescription = "Sort astrologers", tint = Color.White)
                    }
                    DropdownMenu(expanded = sortMenuExpanded, onDismissRequest = { sortMenuExpanded = false }) {
                        listOf("Popular", "Rating", "Experience", "Price Low").forEach { opt ->
                            DropdownMenuItem(
                                text = { Text(opt) },
                                onClick = {
                                    sortOption = opt
                                    sortMenuExpanded = false
                                }
                            )
                        }
                    }
                }
                RoleSwitchButton(onClick = onSwitchRole)
            }
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth().testTag("astro_search_input"),
                placeholder = { Text("Search name, speciality, or language...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = RoyalAmethyst) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceWhite,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedBorderColor = RoyalAmethyst,
                    unfocusedBorderColor = OutlineSubtle
                )
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = onlineOnly,
                        onClick = { onlineOnly = !onlineOnly },
                        label = { Text("Online Only") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = EmeraldContainer,
                            selectedLabelColor = EmeraldOnline
                        )
                    )
                }
                items(MockData.allSpecialities) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DeepRoyalPurple,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Sorted by: $sortOption", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                if (selectedCategory != "All" || onlineOnly || query.isNotBlank()) {
                    TextButton(onClick = {
                        query = ""
                        selectedCategory = "All"
                        onlineOnly = false
                    }) {
                        Text("Reset Filters", style = MaterialTheme.typography.labelSmall, color = RoyalAmethyst)
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("No matching astrologers", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("Try clearing your search or selecting 'All' categories.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered, key = { it.id }) { astro ->
                    AstrologerHorizontalCard(
                        astrologer = astro,
                        onClick = { onOpenDetail(astro.id) },
                        onChat = { onStartChat(astro.id) },
                        onCall = { onStartCall(astro.id) }
                    )
                }
            }
        }
    }
}
