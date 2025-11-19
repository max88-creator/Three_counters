package com.example.facteverything.data.manager

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoritesManager @Inject constructor() {

    private val _favorites = MutableStateFlow<Set<Int>>(emptySet())

    val favorites: StateFlow<Set<Int>> = _favorites

    fun addToFavorites(id: Int) {
        _favorites.value += id
    }

    fun removeFromFavorites(id: Int) {
        _favorites.value -= id
    }

    fun isFavorite(id: Int): Boolean {
        return _favorites.value.contains(id)
    }
}