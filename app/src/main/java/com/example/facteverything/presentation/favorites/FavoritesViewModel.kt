package com.example.facteverything.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.facteverything.data.manager.FavoritesManager
import com.example.facteverything.data.repository.FactRepository
import com.example.facteverything.model.Fact
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel

class FavoritesViewModel @Inject constructor(
    private val favoritesManager: FavoritesManager,
    private val repository: FactRepository,
) : ViewModel() {

    private val _favoritesFact = MutableStateFlow<List<Fact>>(emptyList())
    val favoritesFact: StateFlow<List<Fact>> = _favoritesFact

    init {
        viewModelScope.launch {
            favoritesManager.favorites.collect { favs ->
                _favoritesFact.value = favs.mapNotNull { repository.getFactById(it) }
            }
        }
    }

    fun toggleFavorite(id: Int) {
        if (favoritesManager.isFavorite(id)) {
            favoritesManager.removeFromFavorites(id)
        }else {
            favoritesManager.addToFavorites(id)
        }
    }
}

//viewModelScope
//mapNotNull
//init