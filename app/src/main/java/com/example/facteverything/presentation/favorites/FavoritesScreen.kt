package com.example.facteverything.presentation.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.facteverything.components.FactCard
import com.example.facteverything.model.Fact

@Composable
fun FavoritesScreen(favoritesViewModel: FavoritesViewModel = hiltViewModel()) {
    val favorites by favoritesViewModel.favoritesFact.collectAsState()
    if (favorites.isEmpty()) {
        Text(
            text = "Избранное пусто",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(16.dp)
        )
    }else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) { items(favorites) { fav ->
            FactCard(fact = fav,
                isFavorite = favorites.contains(fav.id),
                onToggleFavorite = {favoritesViewModel.toggleFavorite(fav.id)})
        }

        }
    }
}