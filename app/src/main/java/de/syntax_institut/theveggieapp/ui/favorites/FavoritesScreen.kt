package de.syntax_institut.theveggieapp.ui.favorites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun FavoritesScreen(
    modifier: Modifier = Modifier,
    favoriteViewModel: FavoriteViewModel = viewModel()
) {
    val favoriteMeals by favoriteViewModel.allFavoriteMeals.collectAsState(initial = emptyList())
    Box(modifier = modifier.fillMaxSize()) {
        FavoriteMealsList(
            favoriteMeals = favoriteMeals,
            deleteFavoriteMeal = { favoriteMeal ->
                favoriteViewModel.removeFavoriteMeal(favoriteMeal)
            }
        )
    }
}