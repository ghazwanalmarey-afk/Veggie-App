package de.syntax_institut.theveggieapp.ui.veggie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import android.app.Application
import de.syntax_institut.theveggieapp.data.VeggieMealsRepository
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository

class VeggieViewModelFactory(
    private val veggieRepository: VeggieMealsRepository,
    private val favoriteRepository: FavoriteMealsRepository,
    private val application: Application
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VeggieViewModel::class.java)) {
            return VeggieViewModel(
                application = application,
                veggieRepository = veggieRepository,
                favoriteRepository = favoriteRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}