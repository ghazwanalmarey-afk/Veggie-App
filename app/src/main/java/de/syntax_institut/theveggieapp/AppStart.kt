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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import de.syntax_institut.theveggieapp.navigation.BottomNavigationBar
import de.syntax_institut.theveggieapp.navigation.FavoritesScreenRoute
import de.syntax_institut.theveggieapp.navigation.NavigationItem
import de.syntax_institut.theveggieapp.navigation.VeggieScreenRoute
import de.syntax_institut.theveggieapp.ui.favorites.FavoriteViewModel
import de.syntax_institut.theveggieapp.ui.favorites.FavoritesScreen
import de.syntax_institut.theveggieapp.ui.veggie.VeggieScreen
import de.syntax_institut.theveggieapp.ui.veggie.VeggieViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppStart() {

    //Koin injiziert ViewModels automatisch
    val veggieViewModel: VeggieViewModel = koinViewModel()
    val favoriteViewModel: FavoriteViewModel = koinViewModel()

    val veggieMeals by veggieViewModel.veggieMealsState.collectAsState(initial = emptyList())
    val favoriteMeals by favoriteViewModel.allFavoriteMeals.collectAsState(initial = emptyList())

    val navController = rememberNavController()
    var selectedNavigationItem by rememberSaveable {
        mutableStateOf(NavigationItem.VeggieList)
    }

// Rezepte beim Start der App herunterladen
LaunchedEffect(Unit) {
        veggieViewModel.getVeggieMeals()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = stringResource(R.string.app_name))
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = stringResource(R.string.meals_count,veggieMeals.size),
                            fontSize = 10.sp,
                            modifier = Modifier.testTag("meals_count_text")
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        veggieViewModel.getVeggieMeals()
                    },
                        modifier = Modifier.testTag("refresh_button")

                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh"
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                navItems = NavigationItem.entries,
                onNavItemSelection = { selectedNavigationItem = it },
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
                VeggieScreen(veggieViewModel = veggieViewModel)
            }

            composable<FavoritesScreenRoute> {
                FavoritesScreen(favoriteViewModel = favoriteViewModel)
            }
        }
    }
}