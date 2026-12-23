package com.example.ui.screens.astrologer

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.PurpleTopBar
import com.example.ui.components.StatusPill
import com.example.ui.model.RegistrationApplication
import com.example.ui.theme.*

@Composable
fun AstrologerRegistrationScreen(
    onSubmit: (RegistrationApplication) -> Unit,
    onBack: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("+91 ") }
    var email by remember { mutableStateOf("") }
    var exp by remember { mutableStateOf("8") }
    var specs by remember { mutableStateOf("Vedic, Tarot") }
    var langs by remember { mutableStateOf("Hindi, English") }
    var qual by remember { mutableStateOf("Jyotish Acharya") }
    var intro by remember { mutableStateOf("") }
    var bankName by remember { mutableStateOf("HDFC Bank") }
    var accountLast4 by remember { mutableStateOf("5519") }
    var photoUploaded by remember { mutableStateOf(false) }
    var docsUploaded by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize().background(CanvasTint)) {
        PurpleTopBar(
            title = "Astrologer Onboarding",
            subtitle = "Demo registration • Updates Admin panel",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Partner Application", style = MaterialTheme.typography.titleLarge, color = DeepRoyalPurple)
                DemoDataBadge("Local State Only")
            }

            // Simulated Photo Upload Card
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { photoUploaded = true },
                shape = RoundedCornerShape(16.dp),
                color = if (photoUploaded) EmeraldContainer else SurfaceWhite,
                border = BorderStroke(1.dp, if (photoUploaded) EmeraldOnline else OutlineSubtle)
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(if (photoUploaded) Icons.Default.CheckCircle else Icons.Default.AddAPhoto, contentDescription = null, tint = if (photoUploaded) EmeraldOnline else RoyalAmethyst)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(if (photoUploaded) "Profile photo attached (demo)" else "Upload Profile Photograph UI", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("Tap to simulate uploading a portrait", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }

            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(fullName, { fullName = it }, label = { Text("Full Name") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("reg_name_input"))
                    OutlinedTextField(mobile, { mobile = it }, label = { Text("Mobile Number") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(email, { email = it }, label = { Text("Email Address") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(exp, { exp = it.filter(Char::isDigit) }, label = { Text("Experience (yrs)") }, singleLine = true, modifier = Modifier.weight(1f))
                        OutlinedTextField(qual, { qual = it }, label = { Text("Qualification") }, singleLine = true, modifier = Modifier.weight(1f))
                    }
                    OutlinedTextField(specs, { specs = it }, label = { Text("Specialities (comma-separated)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(langs, { langs = it }, label = { Text("Languages (comma-separated)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(intro, { intro = it }, label = { Text("Short Introduction") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                }
            }

            // Document Upload UI
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { docsUploaded = (docsUploaded + 1).coerceAtMost(3) },
                shape = RoundedCornerShape(16.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(Icons.Default.UploadFile, contentDescription = null, tint = RoyalAmethyst)
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Verification Documents UI", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("ID proof, degree certificate, experience letter", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    StatusPill("$docsUploaded/3", if (docsUploaded > 0) EmeraldContainer else SoftLavender, if (docsUploaded > 0) EmeraldOnline else RoyalAmethyst)
                }
            }

            // Bank Details UI
            Surface(shape = RoundedCornerShape(18.dp), color = SurfaceWhite, border = BorderStroke(1.dp, OutlineSubtle)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Bank Payout Details (Demo UI)", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(bankName, { bankName = it }, label = { Text("Bank Name") }, singleLine = true, modifier = Modifier.weight(1f))
                        OutlinedTextField(accountLast4, { accountLast4 = it.filter(Char::isDigit).take(4) }, label = { Text("Last 4 Digits") }, singleLine = true, modifier = Modifier.weight(1f))
                    }
                }
            }

            GoldPrimaryButton(
                text = "Submit Application",
                icon = Icons.Default.Send,
                onClick = {
                    onSubmit(
                        RegistrationApplication(
                            id = "app_${System.currentTimeMillis()}",
                            fullName = fullName.ifBlank { "Pt. Raghav Kulkarni" },
                            mobile = mobile,
                            email = email.ifBlank { "applicant@astroconnect.demo" },
                            experienceYears = exp,
                            specialities = specs,
                            languages = langs,
                            qualification = qual,
                            intro = intro,
                            bankName = bankName,
                            accountLast4 = accountLast4,
                            uploadedDocsCount = docsUploaded
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth().testTag("submit_registration_btn")
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}
