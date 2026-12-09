package com.example.todo.presentation.addedit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todo.domain.usecase.AddTodoUseCase
import com.example.todo.domain.usecase.DeleteTodoUseCase
import com.example.todo.domain.usecase.GetTodoUseCase
import com.example.todo.domain.usecase.UpdateTodoUseCase

class AddEditTodoViewModelFactory(
    private val getTodoUseCase: GetTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val addTodoUseCase: AddTodoUseCase,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddEditTodoViewModel::class.java)) {
            return AddEditTodoViewModel(
                getTodoUseCase = getTodoUseCase,
                updateTodoUseCase = updateTodoUseCase,
                addTodoUseCase = addTodoUseCase,
                deleteTodoUseCase = deleteTodoUseCase,
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}