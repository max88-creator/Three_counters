package com.example.facteverything.model

import com.example.facteverything.R

enum class Category(
    val displayName: String,
    val iconResId: Int
) {
    ANIMALS("Животные", R.drawable.pets),
    HISTORY("История", R.drawable.history),
    SCIENCE("Наука", R.drawable.science),
    TECHNOLOGY("Технология", R.drawable.technology),
    RANDOM("Случайно", R.drawable.random)
}