package de.syntax_institut.theveggieapp.ui.veggie

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.theveggieapp.data.VeggieMealsRepository
import de.syntax_institut.theveggieapp.data.local.FavoriteMeal
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log
import de.syntax_institut.theveggieapp.data.VeggieMeal

class VeggieViewModel(
    application: Application,
    private val veggieRepository: VeggieMealsRepository,      // Repository Für Rezepte
    private val favoriteRepository: FavoriteMealsRepository   // Repository Für Favoriten
) : AndroidViewModel(application) {

    private val _veggieMealsState = MutableStateFlow<List<VeggieMeal>>(emptyList())
    val veggieMealsState = _veggieMealsState.asStateFlow()


    /**
     * Vegetarische Rezepte aus dem Rezeptarchiv
     * */
    fun getVeggieMeals() {
        viewModelScope.launch {
            try {
                val meals = veggieRepository.getVeggieMeals()
                _veggieMealsState.value = meals.shuffled()
                Log.d("VeggieViewModel", "Es wurde gebracht ${meals.size} Ein gelungenes vegetarisches Rezept")
            } catch (e: Exception) {
                Log.e("VeggieViewModel", "Error getting veggie meals: ${e.localizedMessage}")
                _veggieMealsState.value = emptyList()
            }
        }
    }

    /**
    Füge mit FavoriteMealsRepository ein Rezept zu deinen Favoriten hinzu.
     */
    fun markVeggieMealAsFavorite(veggieMeal: VeggieMeal) {
        viewModelScope.launch {
            try {
                val favoriteMeal = convertVeggieMealToFavoriteMeal(veggieMeal)
                favoriteRepository.markAsFavorite(favoriteMeal)
                Log.d("VeggieViewModel", "Hinzugefügt ${veggieMeal.strMeal} Zu Favoriten hinzufügen")
            } catch (e: Exception) {
                Log.e("VeggieViewModel", "Error while trying to insert favorite meal: ${e.localizedMessage}")
            }
        }
    }

    /**
     * Konvertierungsfunktion
     * */
    private fun convertVeggieMealToFavoriteMeal(veggieMeal: VeggieMeal): FavoriteMeal {
        return FavoriteMeal(
            mealName = veggieMeal.strMeal,
            mealImageURL = veggieMeal.strMealThumb
        )
    }
}