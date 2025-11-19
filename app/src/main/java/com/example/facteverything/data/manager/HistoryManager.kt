package com.example.facteverything.data.manager

import com.example.facteverything.model.Fact
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HistoryManager @Inject constructor() {
    private val _history = MutableStateFlow<List<Fact>>(emptyList())
    val history: StateFlow<List<Fact>> = _history

    fun addToHistory(fact: Fact) {
        _history.value = listOf(fact) + _history.value.take(19)
    }
}


//take()