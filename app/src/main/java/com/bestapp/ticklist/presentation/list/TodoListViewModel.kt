package com.bestapp.ticklist.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.usecase.GetTodosUseCase
import com.bestapp.ticklist.domain.usecase.ToggleTodoCompletionUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodoListViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoCompletionUseCase: ToggleTodoCompletionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodoListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeTodos()
    }

    private fun observeTodos() {
        getTodosUseCase()
            .onEach { todos ->
                _uiState.update {
                    it.copy(
                        todos = todos,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            }
            .catch { exception ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message
                            ?: "Something went wrong"
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    fun toggleTodoCompletion(todo: Todo) {
        executeAction {
            toggleTodoCompletionUseCase(todo)
        }
    }

    fun clearError() {
        _uiState.update {
            it.copy(errorMessage = null)
        }
    }

    private fun executeAction(
        action: suspend () -> Unit
    ) {
        viewModelScope.launch {
            try {
                action()
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        errorMessage = exception.message
                            ?: "Something went wrong"
                    )
                }
            }
        }
    }
}