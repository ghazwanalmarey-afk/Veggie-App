package de.syntax_institut.theveggieapp.data

import de.syntax_institut.theveggieapp.data.local.FavoritesDao
import de.syntax_institut.theveggieapp.data.local.FavoriteMeal
import kotlinx.coroutines.flow.Flow

class FavoriteMealsRepository(
    private val favoritesDao: FavoritesDao
) {

    /**

     * Ruft alle Lieblingsrezepte als Flow ab

     * (Diese Funktion wurde im FavoriteViewModel verwendet)

     */
    fun getAllFavoriteMeals(): Flow<List<FavoriteMeal>> {
        return favoritesDao.getAllVeggieMeals()
    }
    /**

     * Füge ein Rezept zu den Favoriten hinzu

     * (Dies wurde im VeggieViewModel als markVeggieMealAsFavorite verwendet)

     */
    suspend fun markAsFavorite(favoriteMeal: FavoriteMeal) {
        favoritesDao.insertFavoriteMeal(favoriteMeal)
    }

    /**

     * Rezept aus Favoriten löschen

     */
    suspend fun removeFavorite(favoriteMeal: FavoriteMeal) {
        favoritesDao.deleteMeal(favoriteMeal)
    }

    /**

     * Alle Favoriten löschen (optional, aber in DAO verfügbar)

     */
    suspend fun deleteAllFavorites() {
        favoritesDao.deleteAll()
    }
}