package com.heat.care.admin.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.heat.care.admin.core.theme.*

@Composable
fun DashboardScreen(
    onAddPatient: () -> Unit,
    onLogout: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Heat Care",
                    style = MaterialTheme.typography.headlineMedium,
                    color = HeatPrimary
                )
                Text(
                    text = "Admin Dashboard",
                    style = MaterialTheme.typography.bodyMedium,
                    color = HeatTextSecondary
                )
            }

            TextButton(onClick = onLogout) {
                Text("Logout", color = HeatPrimary)
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Overview",
            style = MaterialTheme.typography.titleLarge,
            color = HeatTextPrimary
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Overview cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OverviewCard(
                title = "Total Patients",
                value = "—",
                modifier = Modifier.weight(1f)
            )

            OverviewCard(
                title = "High Risk",
                value = "—",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Patient section
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Patients",
                style = MaterialTheme.typography.titleLarge,
                color = HeatTextPrimary,
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = onAddPatient,
                colors = ButtonDefaults.buttonColors(
                    containerColor = HeatPrimary
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("＋ Add Patient")
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search patients...") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "High Risk", "Medium Risk", "Low Risk")
                .forEach { filter ->
                    FilterChipItem(
                        label = filter,
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter }
                    )
                }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Empty state until Supabase patient data is connected
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "No patients yet",
                style = MaterialTheme.typography.titleMedium,
                color = HeatTextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Add your first patient to get started.",
                style = MaterialTheme.typography.bodyMedium,
                color = HeatTextSecondary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onAddPatient,
                colors = ButtonDefaults.buttonColors(
                    containerColor = HeatPrimary
                )
            ) {
                Text("Add First Patient")
            }
        }
    }
}

@Composable
private fun OverviewCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = HeatSurfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = HeatTextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = HeatPrimary
            )
        }
    }
}

@Composable
private fun FilterChipItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    androidx.compose.material3.FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) }
    )
}
