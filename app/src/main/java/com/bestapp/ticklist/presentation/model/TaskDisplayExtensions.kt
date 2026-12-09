package com.bestapp.ticklist.presentation.model

import com.bestapp.ticklist.domain.model.Category
import com.bestapp.ticklist.domain.model.Priority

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