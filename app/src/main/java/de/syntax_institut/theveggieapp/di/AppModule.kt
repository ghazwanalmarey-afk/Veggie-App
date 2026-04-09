package de.syntax_institut.theveggieapp.di

import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import de.syntax_institut.theveggieapp.data.VeggieMealsRepository
import de.syntax_institut.theveggieapp.data.local.FavoritesDatabase
import de.syntax_institut.theveggieapp.data.remote.VeggieMealAPI
import de.syntax_institut.theveggieapp.ui.favorites.FavoriteViewModel
import de.syntax_institut.theveggieapp.ui.veggie.VeggieViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    // 1. FavoritesDatabase (Singleton)
    single { FavoritesDatabase.getDatabase(androidApplication()) }

    // 2. DAO
    single { get<FavoritesDatabase>().dao() }

    // 3. Retrofit Service
    single { VeggieMealAPI.retrofitService }

    // 4. Repositories
    single { VeggieMealsRepository(get()) }                   // ApiService nimmt

    single { FavoriteMealsRepository(get()) }                  // nimmt FavoritesDao

    // 5. ViewModels
    viewModel {
        VeggieViewModel(
            application = androidApplication(),
            veggieRepository = get(),
            favoriteRepository = get()
        )
    }

    viewModel { FavoriteViewModel(get()) }
}