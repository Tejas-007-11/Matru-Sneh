package com.example.matru_sneh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.matru_sneh.ui.MainViewModel

@Composable
fun BabyGrowthScreen(viewModel: MainViewModel) {
    val profile by viewModel.userProfile.collectAsState()
    val month = profile.pregnancyMonth

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Baby's Journey",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = "Track how your baby grows month by month", fontSize = 16.sp)
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Current Month: $month", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = getGrowthInfo(month))
                }
            }
        }

        item {
            Text(text = "Health Tips for Month $month", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    getTips(month).forEach { tip ->
                        Row(modifier = Modifier.padding(vertical = 4.dp)) {
                            Text("• ", fontWeight = FontWeight.Bold)
                            Text(tip)
                        }
                    }
                }
            }
        }
    }
}

fun getGrowthInfo(month: Int): String {
    return when (month) {
        1 -> "Your baby is a tiny embryo. The heart and lungs are beginning to form."
        2 -> "Major organs like the brain and heart are developing. Tiny buds for limbs appear."
        3 -> "Fingernails are forming. The baby starts making small movements."
        4 -> "The baby can swallow and might even start sucking its thumb."
        5 -> "A soft hair called lanugo covers the baby's body. You might feel first kicks!"
        6 -> "The baby's skin is wrinkled and reddish. Eyes begin to open."
        7 -> "Brain is developing rapidly. The baby can now respond to light and sound."
        8 -> "Most body systems are well developed. The baby is gaining weight quickly."
        9 -> "The baby is fully developed and getting ready for birth!"
        else -> "Select your pregnancy month to see growth updates."
    }
}

fun getTips(month: Int): List<String> {
    return when (month) {
        in 1..3 -> listOf("Take folic acid daily", "Stay hydrated", "Avoid heavy lifting", "Get plenty of rest")
        in 4..6 -> listOf("Eat iron-rich foods", "Sleep on your side", "Start light exercises", "Talk to your baby")
        else -> listOf("Pack your hospital bag", "Practice breathing exercises", "Monitor kick counts", "Keep emergency contacts ready")
    }
}