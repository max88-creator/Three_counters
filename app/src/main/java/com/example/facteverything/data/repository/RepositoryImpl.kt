package com.example.facteverything.data.repository

import com.example.facteverything.model.Category
import com.example.facteverything.model.Fact
import javax.inject.Inject
import kotlin.collections.listOf
import kotlin.to


class FactRepositoryImpl @Inject constructor() : FactRepository {

    private val factsByCategory = mapOf(
        Category.TECHNOLOGY to listOf(
            Fact(id = 1, text = "fact", category = Category.TECHNOLOGY),
            Fact(id = 2, text = "fact2", category = Category.TECHNOLOGY),
        ),
        Category.HISTORY to listOf(
            Fact(id = 3, text = "fact3", category = Category.HISTORY),
            Fact(id = 4, text = "fact4", category = Category.HISTORY)
        )
    )

    override fun getRandomFact(category: Category): Fact {

        val facts = when (category) {
            Category.RANDOM -> factsByCategory.values.flatten()
            else -> factsByCategory[category] ?: emptyList()
        }
        return facts.random()
    }

    override fun getFactById(id: Int): Fact? {
        return factsByCategory.values.flatten()
            .find { it.id == id } ?: throw RuntimeException("не найдено")
    }
}

//find()
//flatten()