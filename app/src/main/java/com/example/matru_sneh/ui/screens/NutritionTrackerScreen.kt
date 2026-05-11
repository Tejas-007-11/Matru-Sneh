package com.example.matru_sneh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class NutritionItem(val name: String, var isChecked: Boolean = false)

@Composable
fun NutritionTrackerScreen() {
    val items = remember {
        mutableStateListOf(
            NutritionItem("Ragi / Millets"),
            NutritionItem("Green Leafy Vegetables"),
            NutritionItem("Pulses & Dals"),
            NutritionItem("Milk & Curd"),
            NutritionItem("Fresh Fruits"),
            NutritionItem("Eggs / Protein"),
            NutritionItem("Iron Tablet"),
            NutritionItem("Plenty of Water")
        )
    }

    val checkedCount = items.count { it.isChecked }
    val progress = if (items.isEmpty()) 0f else checkedCount.toFloat() / items.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Nutrition Tracker",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(text = "Eat well for your baby's health", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Daily Completion", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(12.dp),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "${(progress * 100).toInt()}% achieved", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Today's Checklist", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(items) { item ->
                var checked by remember { mutableStateOf(item.isChecked) }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { 
                        checked = !checked
                        item.isChecked = checked
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { 
                                checked = it
                                item.isChecked = it
                            }
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = item.name,
                            fontSize = 16.sp,
                            style = if (checked) MaterialTheme.typography.bodyLarge.copy(color = Color.Gray) else MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}