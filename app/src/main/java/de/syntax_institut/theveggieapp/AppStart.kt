package de.syntax_institut.theveggieapp

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppStart() {
    val veggieViewModel: VeggieViewModel = viewModel()
    val veggieMeals by veggieViewModel.veggieMealsState.collectAsState()
    val favoriteViewModel: FavoriteViewModel = viewModel()
    val favoriteMeals by favoriteViewModel.allFavoriteMeals.collectAsState()

    val navController = rememberNavController()
    var selectedNavigationItem by rememberSaveable { mutableStateOf(NavigationItem.VeggieList) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("The Veggie App")
                        Spacer(Modifier.weight(1f))
                        Text("(${veggieMeals.size} Gerichte)", fontSize = 10.sp)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        veggieViewModel.getVeggieMeals()
                    }) {
                        Icon(Icons.Default.Refresh, Icons.Default.Refresh.name)
                    }
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                navItems = NavigationItem.entries,
                onNavItemSelection = {
                    selectedNavigationItem = it
                },
                selectedNavItem = selectedNavigationItem,
                favoritesCount = favoriteMeals.size
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = selectedNavigationItem.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable<VeggieScreenRoute> {
                VeggieScreen(
                    veggieViewModel = veggieViewModel
                )
            }
            composable<FavoritesScreenRoute> {
                FavoritesScreen(
                    favoriteViewModel = favoriteViewModel
                )
            }
        }
    }
}

