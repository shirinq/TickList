package com.example.todo.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todo.domain.usecase.GetTodosUseCase
import com.example.todo.domain.usecase.ToggleTodoCompletionUseCase
import com.example.todo.domain.usecase.UpdateTodoUseCase

class TodoListViewModelFactory(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoCompletionUseCase: ToggleTodoCompletionUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoListViewModel::class.java)) {
            return TodoListViewModel(
                getTodosUseCase = getTodosUseCase,
                toggleTodoCompletionUseCase = toggleTodoCompletionUseCase
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}