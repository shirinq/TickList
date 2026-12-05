package com.example.todo.presentation.model

import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority

fun Category.displayName(): String {
    return when (this) {
        Category.PERSONAL -> "Personal"
        Category.WORK -> "Work"
        Category.SHOPPING -> "Shopping"
        Category.HEALTH -> "Health"
        Category.FINANCE -> "Finance"
        Category.EDUCATION -> "Education"
    }
}

fun Priority.displayName(): String {
    return when (this) {
        Priority.LOW -> "Low"
        Priority.MEDIUM -> "Medium"
        Priority.HIGH -> "High"
    }
}