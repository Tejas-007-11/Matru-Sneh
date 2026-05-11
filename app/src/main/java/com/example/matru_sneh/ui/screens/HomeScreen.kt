package com.example.matru_sneh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.matru_sneh.ui.MainViewModel

@Composable
fun HomeScreen(viewModel: MainViewModel) {
    val profile by viewModel.userProfile.collectAsState()
    val week = profile.pregnancyMonth * 4

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Namaste, ${profile.name}!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = "How are you feeling today?", fontSize = 16.sp, color = Color.Gray)
        }

        item {
            StatCard(
                title = "Pregnancy Week",
                value = "Week $week",
                subtitle = "Month ${profile.pregnancyMonth}",
                icon = Icons.Default.CalendarMonth,
                color = MaterialTheme.colorScheme.primaryContainer
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Baby's Growth", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Your baby is now the size of a ${getBabySize(profile.pregnancyMonth)}.")
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { profile.pregnancyMonth / 9f },
                        modifier = Modifier.fillMaxWidth(),
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                SmallStatCard(
                    modifier = Modifier.weight(1f),
                    title = "Nutrition",
                    value = "80%",
                    icon = Icons.Default.Restaurant,
                    color = Color(0xFFE8F5E9)
                )
                SmallStatCard(
                    modifier = Modifier.weight(1f),
                    title = "Kick Count",
                    value = "12",
                    icon = Icons.Default.Favorite,
                    color = Color(0xFFFFF3E0)
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.CalendarMonth, contentDescription = null)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = "Next Checkup", fontWeight = FontWeight.Bold)
                        Text(text = profile.nextCheckupDate)
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, subtitle: String, icon: ImageVector, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Row(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = title, fontSize = 14.sp)
                Text(text = value, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(text = subtitle, fontSize = 14.sp)
            }
            Icon(icon, contentDescription = null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun SmallStatCard(modifier: Modifier = Modifier, title: String, value: String, icon: ImageVector, color: Color) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = Color.DarkGray)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontSize = 12.sp)
            Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

fun getBabySize(month: Int): String {
    return when (month) {
        1 -> "Poppy Seed"
        2 -> "Raspberry"
        3 -> "Lime"
        4 -> "Avocado"
        5 -> "Banana"
        6 -> "Corn"
        7 -> "Eggplant"
        8 -> "Pineapple"
        9 -> "Watermelon"
        else -> "Pea"
    }
}