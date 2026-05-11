package com.example.matru_sneh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.matru_sneh.ui.MainViewModel
import com.example.matru_sneh.ui.navigation.Screen
import com.example.matru_sneh.ui.navigation.bottomNavItems
import com.example.matru_sneh.ui.screens.*
import com.example.matru_sneh.ui.theme.MatruSnehTheme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MatruSnehTheme {
                val userProfile by viewModel.userProfile.collectAsState()
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val startDestination = if (userProfile.isOnboarded) Screen.Home.route else Screen.Onboarding.route

                LaunchedEffect(userProfile.isOnboarded) {
                    if (userProfile.isOnboarded && currentDestination?.route == Screen.Onboarding.route) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        val showBottomBar = userProfile.isOnboarded && currentDestination?.route != Screen.Onboarding.route
                        if (showBottomBar) {
                            NavigationBar {
                                bottomNavItems.forEach { screen ->
                                    NavigationBarItem(
                                        icon = { Icon(screen.icon!!, contentDescription = screen.title) },
                                        label = { Text(screen.title) },
                                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                                        onClick = {
                                            navController.navigate(screen.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    },
                    topBar = {
                        if (userProfile.isOnboarded && currentDestination?.route != Screen.Onboarding.route) {
                            CenterAlignedTopAppBar(
                                title = { Text("Matru-Sneh", style = MaterialTheme.typography.titleLarge) },
                                actions = {
                                    IconButton(onClick = { navController.navigate(Screen.DangerAlert.route) }) {
                                        Icon(Icons.Default.Warning, contentDescription = "SOS", tint = MaterialTheme.colorScheme.error)
                                    }
                                    IconButton(onClick = { navController.navigate(Screen.Settings.route) }) {
                                        Icon(Screen.Settings.icon!!, contentDescription = "Settings")
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = startDestination,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Onboarding.route) {
                            OnboardingScreen(viewModel) {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                                }
                            }
                        }
                        composable(Screen.Home.route) { HomeScreen(viewModel) }
                        composable(Screen.KickCounter.route) { KickCounterScreen() }
                        composable(Screen.Nutrition.route) { NutritionTrackerScreen() }
                        composable(Screen.Reminders.route) { RemindersScreen() }
                        composable(Screen.AIAssistant.route) { AIAssistantScreen() }
                        composable(Screen.DangerAlert.route) { DangerAlertScreen() }
                        composable(Screen.Settings.route) { SettingsScreen(viewModel) }
                        composable(Screen.BabyGrowth.route) { BabyGrowthScreen(viewModel) }
                    }
                }
            }
        }
    }
}
