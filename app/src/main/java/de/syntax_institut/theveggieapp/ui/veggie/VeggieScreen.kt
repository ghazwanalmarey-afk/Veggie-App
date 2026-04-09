package de.syntax_institut.theveggieapp.ui.veggie

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import de.syntax_institut.theveggieapp.ui.veggie.VeggieViewModel

@Composable
fun VeggieScreen(
    modifier: Modifier = Modifier,
    veggieViewModel: VeggieViewModel = viewModel(),
) {
    val veggieMeals by veggieViewModel.veggieMealsState.collectAsState()

    Box(modifier = modifier.fillMaxSize()) {
        VeggieMealsList(veggieMeals) { meal ->
            veggieViewModel.markVeggieMealAsFavorite(meal)
        }
    }
}