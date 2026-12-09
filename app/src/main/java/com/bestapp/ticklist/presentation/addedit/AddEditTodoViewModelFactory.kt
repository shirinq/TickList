package com.bestapp.ticklist.presentation.addedit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.bestapp.ticklist.domain.usecase.AddTodoUseCase
import com.bestapp.ticklist.domain.usecase.DeleteTodoUseCase
import com.bestapp.ticklist.domain.usecase.GetTodoUseCase
import com.bestapp.ticklist.domain.usecase.UpdateTodoUseCase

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