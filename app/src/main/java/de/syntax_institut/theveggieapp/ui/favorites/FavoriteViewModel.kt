package de.syntax_institut.theveggieapp.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import de.syntax_institut.theveggieapp.data.local.FavoriteMeal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import android.util.Log

class FavoriteViewModel(
    private val repository: FavoriteMealsRepository
) : ViewModel() {

    /**
    Rufe alle deine Favoriten aus dem Repository ab.
    */

    val allFavoriteMeals: Flow<List<FavoriteMeal>> = repository.getAllFavoriteMeals()

    /**
    Ein Rezept aus den Favoriten löschen
     */
    fun removeFavoriteMeal(favoriteMeal: FavoriteMeal) {
        viewModelScope.launch {
            try {
                repository.removeFavorite(favoriteMeal)
            } catch (e: Exception) {
                Log.e("FavoriteViewModel", "Error while trying to delete favorite meal ${e.localizedMessage}")
            }
        }
    }
}