package com.example.recipereader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.room.Room
import com.example.recipereader.data.local.AppDatabase
import com.example.recipereader.data.remote.RetrofitInstance
import com.example.recipereader.data.repository.MealRepository
import com.example.recipereader.navigation.AppNavGraph
import com.example.recipereader.ui.theme.RecipeReaderTheme
import com.example.recipereader.ui.viewmodel.DetailsViewModel
import com.example.recipereader.ui.viewmodel.FavoritesViewModel
import com.example.recipereader.ui.viewmodel.SearchViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "recipe_reader_database"
        ).build()

        val repository = MealRepository(
            api = RetrofitInstance.api,
            dao = db.favoriteMealDao()
        )

        setContent {
            RecipeReaderTheme {
                val searchViewModel = remember { SearchViewModel(repository) }
                val detailsViewModel = remember { DetailsViewModel(repository) }
                val favoritesViewModel = remember { FavoritesViewModel(repository) }

                AppNavGraph(
                    searchViewModel = searchViewModel,
                    detailsViewModel = detailsViewModel,
                    favoritesViewModel = favoritesViewModel
                )
            }
        }
    }
}
