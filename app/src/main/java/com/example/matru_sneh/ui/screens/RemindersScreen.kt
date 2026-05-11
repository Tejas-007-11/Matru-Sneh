package com.example.matru_sneh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Vaccines
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Reminder(
    val title: String,
    val time: String,
    val icon: ImageVector,
    var isEnabled: Boolean = true
)

@Composable
fun RemindersScreen() {
    val reminders = remember {
        mutableStateListOf(
            Reminder("Morning Iron Tablet", "08:00 AM", Icons.Default.MedicalServices),
            Reminder("Calcium Supplement", "01:00 PM", Icons.Default.MedicalServices),
            Reminder("TT Vaccination", "Tomorrow", Icons.Default.Vaccines),
            Reminder("Evening Walk", "05:30 PM", Icons.Default.Alarm),
            Reminder("Folic Acid Tablet", "09:00 PM", Icons.Default.MedicalServices)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Reminders",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(text = "Stay on track with your health", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(reminders) { reminder ->
                var enabled by remember { mutableStateOf(reminder.isEnabled) }
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            reminder.icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = reminder.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(text = reminder.time, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = enabled,
                            onCheckedChange = { 
                                enabled = it
                                reminder.isEnabled = it
                            }
                        )
                    }
                }
            }
        }
        
        Button(
            onClick = { /* Logic for adding new reminder */ },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Add Custom Reminder")
        }
    }
}