package com.example.todo.domain.model

data class Todo(
    val id: String,
    val title: String,
    val description: String? = "",
    val category: Category,
    val isCompleted: Boolean = false
)
