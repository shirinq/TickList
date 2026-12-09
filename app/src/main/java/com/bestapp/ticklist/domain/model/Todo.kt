package com.bestapp.ticklist.domain.model

data class Todo(
    val id: String,
    val title: String,
    val category: Category,
    val priority: Priority,
    val description: String = "",
    val dueDate: Long? = null,
    val creationDate: Long,
    val completionDate: Long? = null,
    val isCompleted: Boolean = false
)