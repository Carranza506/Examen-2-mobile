package com.moviles.examen2.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.moviles.examen2.core.FeatureFlags
import com.moviles.examen2.navigation.AppDestinations
import com.moviles.examen2.ui.theme.AppIconTint
import com.moviles.examen2.ui.theme.AppPrimary

private data class NavTab(val label: String, val icon: ImageVector, val route: String)

@Composable
fun BottomNavBar(
    selectedRoute: String,
    onTabSelected: (String) -> Unit
) {
    val tabs = buildList {
        add(NavTab("Tickets", Icons.Default.List, AppDestinations.TICKET_LIST))
        if (FeatureFlags.canCreateTicket) {
            add(NavTab("New Ticket", Icons.Default.Add, AppDestinations.CREATE_TICKET))
        }
        add(NavTab("Settings", Icons.Default.Settings, AppDestinations.FEATURE_FLAGS))
    }

    NavigationBar(containerColor = Color.White) {
        tabs.forEach { tab ->
            NavigationBarItem(
                selected = selectedRoute == tab.route,
                onClick = { onTabSelected(tab.route) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AppPrimary,
                    selectedTextColor = AppPrimary,
                    indicatorColor = AppPrimary.copy(alpha = 0.12f),
                    unselectedIconColor = AppIconTint,
                    unselectedTextColor = AppIconTint
                )
            )
        }
    }
}
