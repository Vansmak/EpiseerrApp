package com.episeerr.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.episeerr.app.ui.screens.overview.OverviewNavHost
import com.episeerr.app.ui.screens.pending.PendingScreen
import com.episeerr.app.ui.screens.pending.PendingViewModel
import com.episeerr.app.ui.screens.rules.RulesNavHost
import com.episeerr.app.ui.screens.settings.SettingsNavHost

private sealed class MainTab(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Overview : MainTab("main/overview", "Overview", Icons.Filled.Dashboard)
    object Rules : MainTab("main/rules", "Rules", Icons.Filled.List)
    object Pending : MainTab("main/pending", "Pending", Icons.Filled.HourglassEmpty)
    object Settings : MainTab("main/settings", "Settings", Icons.Filled.Settings)
}

private val mainTabs = listOf(MainTab.Overview, MainTab.Rules, MainTab.Pending, MainTab.Settings)

@Composable
fun MainScaffold() {
    val navController: NavHostController = rememberNavController()
    val pendingViewModel: PendingViewModel = hiltViewModel()
    val pendingState by pendingViewModel.uiState.collectAsState()
    val pendingCount = pendingState.episodesSummary.totalEpisodes +
        pendingState.moviesSummary.totalMovies +
        pendingState.watchEvents.size +
        pendingState.selectionRequests.size

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                mainTabs.forEach { tab ->
                    NavigationBarItem(
                        icon = {
                            if (tab == MainTab.Pending && pendingCount > 0) {
                                BadgedBox(badge = { Badge { Text(pendingCount.toString()) } }) {
                                    Icon(tab.icon, contentDescription = tab.label)
                                }
                            } else {
                                Icon(tab.icon, contentDescription = tab.label)
                            }
                        },
                        label = { Text(tab.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true,
                        onClick = { navigateToTab(tab.route) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = MainTab.Overview.route,
            modifier = androidx.compose.ui.Modifier.padding(padding)
        ) {
            composable(MainTab.Overview.route) {
                OverviewNavHost(onNavigateToPending = { navigateToTab(MainTab.Pending.route) })
            }
            composable(MainTab.Rules.route) { RulesNavHost() }
            composable(MainTab.Pending.route) { PendingScreen() }
            composable(MainTab.Settings.route) { SettingsNavHost() }
        }
    }
}
