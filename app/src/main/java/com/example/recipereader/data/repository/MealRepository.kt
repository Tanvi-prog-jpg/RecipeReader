package com.example.recipereader.data.repository

import com.example.recipereader.data.local.FavoriteMealDao
import com.example.recipereader.data.local.FavoriteMealEntity
import com.example.recipereader.data.remote.MealApiService
import kotlinx.coroutines.flow.Flow

class MealRepository(
    private val api: MealApiService,
    private val dao: FavoriteMealDao
) {

    suspend fun searchMeals(query: String) = api.searchMeals(query)

    suspend fun getMealById(id: String) = api.getMealById(id)

    suspend fun addFavorite(meal: FavoriteMealEntity) = dao.insertFavorite(meal)

    fun getFavorites(): Flow<List<FavoriteMealEntity>> = dao.getAllFavorites()

    suspend fun removeFavorite(id: String) = dao.deleteFavoriteById(id)

    fun isFavorite(id: String): Flow<Boolean> = dao.isFavorite(id)
}
