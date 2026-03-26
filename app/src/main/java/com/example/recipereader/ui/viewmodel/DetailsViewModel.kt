package com.example.recipereader.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipereader.data.local.FavoriteMealEntity
import com.example.recipereader.data.repository.MealRepository
import com.example.recipereader.model.Meal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val repository: MealRepository
) : ViewModel() {

    private val _meal = MutableStateFlow<Meal?>(null)
    val meal: StateFlow<Meal?> = _meal.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadMeal(id: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val result = repository.getMealById(id)
                val loadedMeal = result.meals?.firstOrNull()
                _meal.value = loadedMeal

                if (loadedMeal == null) {
                    _error.value = "Meal not found"
                }
            } catch (e: Exception) {
                _meal.value = null
                _error.value = e.message ?: "Failed to load meal"
            } finally {
                _loading.value = false
            }
        }
    }

    fun saveFavorite() {
        val currentMeal = _meal.value ?: return

        viewModelScope.launch {
            val favoriteMeal = FavoriteMealEntity(
                idMeal = currentMeal.idMeal,
                strMeal = currentMeal.strMeal,
                strCategory = currentMeal.strCategory,
                strArea = currentMeal.strArea,
                strMealThumb = currentMeal.strMealThumb
            )

            repository.addFavorite(favoriteMeal)
        }
    }
}
