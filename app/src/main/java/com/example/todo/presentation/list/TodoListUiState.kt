package com.example.todo.presentation.list

import com.example.todo.domain.model.Todo

data class TodoListUiState(
    val todos: List<Todo> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
) {
    val completedCount: Int
        get() = todos.count { it.isCompleted }

    val totalCount: Int
        get() = todos.size

    val progress: Float
        get() = if (totalCount == 0) {
            0f
        } else {
            completedCount.toFloat() / totalCount
        }
}