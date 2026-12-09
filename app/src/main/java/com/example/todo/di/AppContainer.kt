package com.example.todo.di

import android.content.Context
import com.example.todo.data.local.TodoDatabaseProvider
import com.example.todo.data.repository.TodoRepositoryImp
import com.example.todo.domain.repository.ITodoRepository
import com.example.todo.domain.usecase.AddTodoUseCase
import com.example.todo.domain.usecase.DeleteTodoUseCase
import com.example.todo.domain.usecase.GetTodoUseCase
import com.example.todo.domain.usecase.GetTodosUseCase
import com.example.todo.domain.usecase.ToggleTodoCompletionUseCase
import com.example.todo.domain.usecase.UpdateTodoUseCase
import com.example.todo.presentation.addedit.AddEditTodoViewModelFactory
import com.example.todo.presentation.list.TodoListViewModelFactory

class AppContainer(context: Context) {

    private val database = TodoDatabaseProvider.getDatabase(context)

    private val todoRepository: ITodoRepository by lazy {
        TodoRepositoryImp(database.todoDao())
    }

    val getTodosUseCase by lazy {
        GetTodosUseCase(todoRepository)
    }

    val getTodoUseCase by lazy {
        GetTodoUseCase(todoRepository)
    }

    val addTodoUseCase by lazy {
        AddTodoUseCase(todoRepository)
    }

    val updateTodoUseCase by lazy {
        UpdateTodoUseCase(todoRepository)
    }

    val deleteTodoUseCase by lazy {
        DeleteTodoUseCase(todoRepository)
    }

    val toggleTodoCompletionUseCase by lazy {
        ToggleTodoCompletionUseCase(todoRepository)
    }

    fun createTodoListViewModelFactory() =
        TodoListViewModelFactory(
            getTodosUseCase = getTodosUseCase,
            toggleTodoCompletionUseCase = toggleTodoCompletionUseCase
        )


    fun createAddEditTodoViewModelFactory() =
        AddEditTodoViewModelFactory(
            getTodoUseCase = getTodoUseCase,
            updateTodoUseCase = updateTodoUseCase,
            deleteTodoUseCase = deleteTodoUseCase,
            addTodoUseCase = addTodoUseCase
        )

}