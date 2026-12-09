package com.bestapp.ticklist.di

import android.content.Context
import com.bestapp.ticklist.data.local.TodoDatabaseProvider
import com.bestapp.ticklist.data.repository.TodoRepositoryImp
import com.bestapp.ticklist.data.util.SystemTimeProvider
import com.bestapp.ticklist.data.util.UuidGenerator
import com.bestapp.ticklist.domain.repository.ITodoRepository
import com.bestapp.ticklist.domain.usecase.AddTodoUseCase
import com.bestapp.ticklist.domain.usecase.DeleteTodoUseCase
import com.bestapp.ticklist.domain.usecase.GetTodoUseCase
import com.bestapp.ticklist.domain.usecase.GetTodosUseCase
import com.bestapp.ticklist.domain.usecase.ToggleTodoCompletionUseCase
import com.bestapp.ticklist.domain.usecase.UpdateTodoUseCase
import com.bestapp.ticklist.domain.util.IdGenerator
import com.bestapp.ticklist.domain.util.TimeProvider
import com.bestapp.ticklist.presentation.addedit.AddEditTodoViewModelFactory
import com.bestapp.ticklist.presentation.list.TodoListViewModelFactory

class AppContainer(context: Context) {

    private val database = TodoDatabaseProvider.getDatabase(context)

    private val todoRepository: ITodoRepository by lazy {
        TodoRepositoryImp(database.todoDao())
    }

    private val timeProvider: TimeProvider = SystemTimeProvider()
    private val idGenerator: IdGenerator = UuidGenerator()

    val getTodosUseCase by lazy {
        GetTodosUseCase(todoRepository)
    }

    val getTodoUseCase by lazy {
        GetTodoUseCase(todoRepository)
    }

    val addTodoUseCase by lazy {
        AddTodoUseCase(todoRepository, idGenerator, timeProvider)
    }

    val updateTodoUseCase by lazy {
        UpdateTodoUseCase(todoRepository)
    }

    val deleteTodoUseCase by lazy {
        DeleteTodoUseCase(todoRepository)
    }

    val toggleTodoCompletionUseCase by lazy {
        ToggleTodoCompletionUseCase(todoRepository, timeProvider)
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