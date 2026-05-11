package com.example.matru_sneh.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.matru_sneh.ui.MainViewModel

@Composable
fun OnboardingScreen(viewModel: MainViewModel, onFinish: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var month by remember { mutableStateOf("1") }
    var checkupDate by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome to Matru-Sneh",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Your maternal health companion", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Your Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = month,
            onValueChange = { month = it },
            label = { Text("Pregnancy Month (1-9)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = checkupDate,
            onValueChange = { checkupDate = it },
            label = { Text("Next Checkup Date (e.g. 25 Oct)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (name.isNotBlank() && checkupDate.isNotBlank()) {
                    viewModel.saveProfile(name, month.toIntOrNull() ?: 1, checkupDate)
                    onFinish()
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Start Journey", fontSize = 18.sp)
        }
    }
}