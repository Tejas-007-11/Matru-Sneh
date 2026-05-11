package com.example.matru_sneh.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WavingHand
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object Onboarding : Screen("onboarding", "Onboarding")
    object Home : Screen("home", "Dashboard", Icons.Default.Dashboard)
    object KickCounter : Screen("kick_counter", "Kick Counter", Icons.Default.WavingHand)
    object Nutrition : Screen("nutrition", "Nutrition", Icons.Default.Checklist)
    object BabyGrowth : Screen("baby_growth", "Baby Growth", Icons.Default.ChildCare)
    object DangerAlert : Screen("danger_alert", "Danger Alert", Icons.Default.Warning)
    object Reminders : Screen("reminders", "Reminders", Icons.Default.Notifications)
    object AIAssistant : Screen("ai_assistant", "AI Assistant", Icons.Default.Chat)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.KickCounter,
    Screen.Nutrition,
    Screen.Reminders,
    Screen.AIAssistant
)