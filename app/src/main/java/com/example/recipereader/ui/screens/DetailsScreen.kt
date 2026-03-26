package com.example.recipereader.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipereader.ui.viewmodel.DetailsViewModel

@Composable
fun DetailsScreen(
    mealId: String,
    viewModel: DetailsViewModel,
    onBack: () -> Unit
) {
    val meal by viewModel.meal.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(mealId) {
        viewModel.loadMeal(mealId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (loading) {
            CircularProgressIndicator()
        } else if (error != null) {
            Text(
                text = error ?: "",
                color = MaterialTheme.colorScheme.error
            )

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        } else if (meal != null) {
            Text(
                text = meal?.strMeal ?: "",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(text = "Category: ${meal?.strCategory ?: "N/A"}")
            Text(text = "Area: ${meal?.strArea ?: "N/A"}")
            Text(text = meal?.strInstructions ?: "No instructions available")

            Button(
                onClick = { viewModel.saveFavorite() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save to Favorites")
            }

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}
