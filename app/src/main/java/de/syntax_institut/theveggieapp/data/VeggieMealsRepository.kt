package de.syntax_institut.theveggieapp.data

import de.syntax_institut.theveggieapp.data.remote.APIService
import de.syntax_institut.theveggieapp.data.VeggieMeal

class VeggieMealsRepository(
    private val apiService: APIService
) {

    /**
     * Alle vegetarischen Rezepte stammen von der Meal API.
     * */
    suspend fun getVeggieMeals(): List<VeggieMeal> {
        return try {
            val response = apiService.getVeggieMeals()
            response.meals ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}