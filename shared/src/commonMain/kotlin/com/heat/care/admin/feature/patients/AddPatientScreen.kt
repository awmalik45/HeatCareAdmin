package com.heat.care.admin.feature.patients

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heat.care.admin.core.theme.*
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuDefaults
import co.touchlab.kermit.Logger

data class NewPatient(
    val fullName: String,
    val email: String,
    val age: String,
    val gender: String,
    val diagnosis: String,
    val additionalDiagnosis: String,
    val medicalHistory: List<String>,
    val otherFactors: String
)

@Composable
fun AddPatientScreen(
    onBack: () -> Unit,
    onSave: (NewPatient) -> Unit,
    isSaving: Boolean = false,
    registrationError: String? = null,
    registrationSuccess: String? = null
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var diagnosis by remember { mutableStateOf("") }
    var additionalDiagnosis by remember { mutableStateOf("") }
    var otherFactors by remember { mutableStateOf("") }

    var medicalHistory by remember {
        mutableStateOf(listOf(""))
    }

    var genderExpanded by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HeatBackground)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = HeatSurfaceVariant,
                modifier = Modifier.size(42.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.clickable { onBack() }
                ) {
                    Text(
                        text = "‹",
                        fontSize = 30.sp,
                        color = HeatPrimary
                    )
                }
            }

            Spacer(Modifier.width(14.dp))

            Column {
                Text(
                    text = "Add New Patient",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = HeatTextPrimary
                )
                Text(
                    text = "Register a patient for heat monitoring",
                    fontSize = 12.sp,
                    color = HeatTextSecondary
                )
            }
        }

        // Scrollable form
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Introduction
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(
                    "Patient registration",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = HeatTextPrimary
                )
                Text(
                    "Enter the patient's personal and medical information.",
                    fontSize = 14.sp,
                    color = HeatTextSecondary
                )
            }

            // Personal details
            FormSection(
                title = "Personal Details",
                subtitle = "Basic information about the patient"
            ) {
                FormLabel("Full Name")
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Enter full name") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors()
                )

                FormLabel("Email Address")
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("patient@example.com") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        FormLabel("Age")
                        OutlinedTextField(
                            value = age,
                            onValueChange = {
                                if (it.all { char -> char.isDigit() } &&
                                    it.length <= 3
                                ) age = it
                            },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Age") },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors()
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        FormLabel("Gender")

                        ExposedDropdownMenuBox(
                            expanded = genderExpanded,
                            onExpandedChange = {
                                genderExpanded = !genderExpanded
                            }
                        ) {
                            OutlinedTextField(
                                value = gender,
                                onValueChange = {},
                                readOnly = true,
                                modifier = Modifier
                                    .menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                                    )
                                    .fillMaxWidth(),
                                placeholder = {
                                    Text("Select")
                                },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = genderExpanded
                                    )
                                },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                colors = fieldColors()
                            )

                            ExposedDropdownMenu(
                                expanded = genderExpanded,
                                onDismissRequest = {
                                    genderExpanded = false
                                }
                            ) {
                                listOf(
                                    "Male",
                                    "Female",
                                    "Other",
                                    "Prefer not to say"
                                ).forEach { option ->
                                    DropdownMenuItem(
                                        text = { Text(option) },
                                        onClick = {
                                            gender = option
                                            genderExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Medical information
            FormSection(
                title = "Medical Information",
                subtitle = "Diagnoses and relevant medical history"
            ) {
                FormLabel("Primary Diagnosis")
                OutlinedTextField(
                    value = diagnosis,
                    onValueChange = { diagnosis = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("e.g. Cardiovascular disease")
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors()
                )

                FormLabel("Additional Diagnosis")
                OutlinedTextField(
                    value = additionalDiagnosis,
                    onValueChange = { additionalDiagnosis = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Enter additional diagnoses (optional)")
                    },
                    minLines = 2,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors()
                )

                FormLabel("Medical History")

                medicalHistory.forEachIndexed { index, history ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = history,
                            onValueChange = { updated ->
                                medicalHistory = medicalHistory.toMutableList()
                                    .also { it[index] = updated }
                            },
                            modifier = Modifier.weight(1f),
                            placeholder = {
                                Text("Medical history entry ${index + 1}")
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors()
                        )

                        if (medicalHistory.size > 1) {
                            TextButton(
                                onClick = {
                                    medicalHistory = medicalHistory
                                        .filterIndexed { i, _ -> i != index }
                                }
                            ) {
                                Text(
                                    "Remove",
                                    color = HeatError,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }

                TextButton(
                    onClick = {
                        if (medicalHistory.size < 100) {
                            medicalHistory = medicalHistory + ""
                        }
                    }
                ) {
                    Text(
                        "+ Add Medical History",
                        color = HeatPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // Other risk factors
            FormSection(
                title = "Other Risk Factors",
                subtitle = "Additional information relevant to heat risk"
            ) {
                FormLabel("Other Relevant Factors")
                OutlinedTextField(
                    value = otherFactors,
                    onValueChange = { otherFactors = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            "Medication, mobility limitations, " +
                                    "living conditions, social support..."
                        )
                    },
                    minLines = 4,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors()
                )
            }

            // Invitation information
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = HeatSurfaceVariant
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text("✉", fontSize = 23.sp)

                    Spacer(Modifier.width(12.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            "Patient Invitation",
                            fontWeight = FontWeight.Bold,
                            color = HeatTextPrimary
                        )
                        Text(
                            "After registration, an invitation email will " +
                                    "be sent to the patient. They can use it " +
                                    "to set their own password.",
                            fontSize = 13.sp,
                            color = HeatTextSecondary
                        )
                    }
                }
            }

            if (errorMessage != null) {
                Text(
                    errorMessage!!,
                    color = HeatError,
                    fontSize = 13.sp
                )
            }
        }

        // Bottom save action
        Surface(
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                // Local validation error
                errorMessage?.let {
                    Text(
                        text = it,
                        color = HeatError,
                        fontSize = 13.sp
                    )
                }

                // Supabase registration error
                registrationError?.let {
                    println(it)
                    Text(
                        text = it,
                        color = HeatError,
                        fontSize = 13.sp
                    )
                }

                // Registration success
                registrationSuccess?.let {
                    println(it)
                    Text(
                        text = it,
                        color = HeatSuccess,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Button(
                    onClick = {
                        val validEmail = email.trim().matches(
                            Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                        )

                        val parsedAge = age.toIntOrNull()

                        errorMessage = when {
                            fullName.isBlank() ->
                                "Please enter the patient's full name."

                            !validEmail ->
                                "Please enter a valid email address."

                            parsedAge == null || parsedAge !in 0..120 ->
                                "Please enter a valid age between 0 and 120."

                            gender.isBlank() ->
                                "Please select the patient's gender."

                            diagnosis.isBlank() ->
                                "Please enter the primary diagnosis."

                            else -> null
                        }

                        if (errorMessage == null) {
                            onSave(
                                NewPatient(
                                    fullName = fullName.trim(),
                                    email = email.trim().lowercase(),
                                    age = age,
                                    gender = gender,
                                    diagnosis = diagnosis.trim(),
                                    additionalDiagnosis =
                                        additionalDiagnosis.trim(),
                                    medicalHistory = medicalHistory
                                        .map { it.trim() }
                                        .filter { it.isNotBlank() },
                                    otherFactors = otherFactors.trim()
                                )
                            )
                        }
                    },
                    enabled = !isSaving,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HeatPrimary
                    )
                ) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )

                        Spacer(Modifier.width(10.dp))

                        Text("Sending Invitation...")
                    } else {
                        Text(
                            "Save Patient & Send Invitation",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun FormSection(
    title: String,
    subtitle: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = HeatSurface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = HeatTextPrimary
            )

            Text(
                subtitle,
                fontSize = 12.sp,
                color = HeatTextSecondary
            )

            HorizontalDivider(color = HeatBorder)

            content()
        }
    }
}

@Composable
private fun FormLabel(text: String) {
    Text(
        text,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = HeatTextPrimary
    )
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = HeatPrimary,
    unfocusedBorderColor = HeatBorder,
    focusedLabelColor = HeatPrimary,
    cursorColor = HeatPrimary,
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color.White
)
