package com.moviles.examen2.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.moviles.examen2.ui.components.BottomNavBar
import com.moviles.examen2.ui.screens.create.CreateTicketScreen
import com.moviles.examen2.ui.screens.create.CreateTicketViewModel
import com.moviles.examen2.ui.screens.detail.TicketDetailScreen
import com.moviles.examen2.ui.screens.detail.TicketDetailViewModel
import com.moviles.examen2.ui.screens.login.LoginScreen
import com.moviles.examen2.ui.screens.login.LoginViewModel
import com.moviles.examen2.ui.screens.settings.FeatureFlagsScreen
import com.moviles.examen2.ui.screens.tickets.TicketListScreen
import com.moviles.examen2.ui.screens.tickets.TicketListViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val showBottomBar = currentRoute != null && currentRoute != AppDestinations.LOGIN

    // When on ticket_detail the Tickets tab stays highlighted
    val selectedTab = when (currentRoute) {
        AppDestinations.CREATE_TICKET -> AppDestinations.CREATE_TICKET
        AppDestinations.FEATURE_FLAGS -> AppDestinations.FEATURE_FLAGS
        else -> AppDestinations.TICKET_LIST
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    selectedRoute = selectedTab,
                    onTabSelected = { route ->
                        navController.navigate(route) {
                            launchSingleTop = true
                            popUpTo(AppDestinations.TICKET_LIST) { saveState = true }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestinations.LOGIN,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppDestinations.LOGIN) {
                LoginScreen(
                    viewModel = viewModel(factory = LoginViewModel.Factory),
                    onLoginSuccess = {
                        navController.navigate(AppDestinations.TICKET_LIST) {
                            popUpTo(AppDestinations.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            composable(AppDestinations.TICKET_LIST) {
                TicketListScreen(
                    viewModel = viewModel(factory = TicketListViewModel.Factory),
                    onTicketClick = { id ->
                        navController.navigate(AppDestinations.ticketDetail(id))
                    }
                )
            }

            composable(
                route = AppDestinations.TICKET_DETAIL,
                arguments = listOf(navArgument("ticketId") { type = NavType.StringType })
            ) { backStackEntry ->
                val ticketId = backStackEntry.arguments?.getString("ticketId") ?: return@composable
                TicketDetailScreen(
                    ticketId = ticketId,
                    viewModel = viewModel(factory = TicketDetailViewModel.Factory),
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AppDestinations.CREATE_TICKET) {
                CreateTicketScreen(
                    viewModel = viewModel(factory = CreateTicketViewModel.Factory),
                    onBack = { navController.popBackStack() },
                    onSuccess = { navController.popBackStack() }
                )
            }

            composable(AppDestinations.FEATURE_FLAGS) {
                FeatureFlagsScreen()
            }
        }
    }
}
