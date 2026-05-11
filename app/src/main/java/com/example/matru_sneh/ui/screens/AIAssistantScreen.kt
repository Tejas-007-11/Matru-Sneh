package com.example.matru_sneh.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class ChatMessage(val text: String, val isUser: Boolean)

@Composable
fun AIAssistantScreen() {
    var inputText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf(ChatMessage("Hello! I am your Matru-Sneh Assistant. How can I help you today?", false)) }
    val coroutineScope = rememberCoroutineScope()
    var isTyping by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Health Assistant",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(text = "Ask me anything about your pregnancy", fontSize = 14.sp)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(messages) { message ->
                ChatBubble(message)
            }
            if (isTyping) {
                item {
                    Text("Assistant is typing...", fontSize = 12.sp, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask about diet, scans...") },
                shape = RoundedCornerShape(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = {
                    if (inputText.isNotBlank()) {
                        val userMsg = inputText
                        messages.add(ChatMessage(userMsg, true))
                        inputText = ""
                        coroutineScope.launch {
                            isTyping = true
                            delay(1500)
                            messages.add(ChatMessage(getFakeResponse(userMsg), false))
                            isTyping = false
                        }
                    }
                },
                colors = IconButtonDefaults.iconButtonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = if (message.isUser) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Surface(
            color = if (message.isUser) MaterialTheme.colorScheme.primary else Color(0xFFE0E0E0),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 0.dp,
                bottomEnd = if (message.isUser) 0.dp else 16.dp
            ),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(12.dp),
                color = if (message.isUser) Color.White else Color.Black
            )
        }
    }
}

fun getFakeResponse(input: String): String {
    val query = input.lowercase()
    return when {
        query.contains("diet") || query.contains("eat") -> "A balanced diet with leafy greens, ragi, and proteins is essential. Don't forget your iron supplements!"
        query.contains("scan") || query.contains("ultrasound") -> "Scans are important to monitor baby's growth. Usually, scans happen at 12, 20, and 32 weeks."
        query.contains("pain") -> "Mild aches are common, but if the pain is severe or accompanied by bleeding, please see a doctor immediately."
        query.contains("kick") -> "You should start feeling kicks between 18-24 weeks. Use the Kick Counter to track them daily."
        else -> "That's a good question. It's always best to discuss specific symptoms with your healthcare provider during your next checkup."
    }
}