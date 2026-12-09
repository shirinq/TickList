package com.example.todo.presentation.addedit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority
import com.example.todo.domain.model.Todo
import com.example.todo.domain.usecase.AddTodoUseCase
import com.example.todo.domain.usecase.DeleteTodoUseCase
import com.example.todo.domain.usecase.GetTodoUseCase
import com.example.todo.domain.usecase.UpdateTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddEditTodoViewModel(
    private val getTodoUseCase: GetTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddEditTodoUiState())
    val uiState = _uiState.asStateFlow()

    private var getTodoJob: Job? = null

    // Retrieve an existing task
    fun getTodo(taskId: String) {
        getTodoJob?.cancel()

        _uiState.update {
            it.copy(
                isLoading = true,
                isTaskNotFound = false,
                errorMessage = null,
                todo = null
            )
        }

        getTodoJob = viewModelScope.launch {
            getTodoUseCase(taskId)
                .catch { exception ->
                    if (exception is CancellationException) throw exception

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = exception.message
                                ?: "Unable to load task"
                        )
                    }
                }
                .collect { todo ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            todo = todo,
                            isTaskNotFound = todo == null
                        )
                    }
                }
        }
    }

    // Create a new task or update an existing one
    fun saveTodo(
        taskId: String?,
        title: String,
        description: String,
        category: Category,
        priority: Priority,
        dueDate: Long?
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    isSaved = false,
                    errorMessage = null
                )
            }

            try {
                if (taskId == null) {
                    val newTodo = Todo(
                        title = title,
                        description = description,
                        category = category,
                        priority = priority,
                        dueDate = dueDate
                    )

                    addTodoUseCase(newTodo)
                } else {
                    val existingTodo = _uiState.value.todo
                        ?: throw IllegalStateException(
                            "Task has not been loaded yet"
                        )

                    val updatedTodo = existingTodo.copy(
                        title = title,
                        description = description,
                        category = category,
                        priority = priority,
                        dueDate = dueDate
                    )

                    updateTodoUseCase(updatedTodo)
                }

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isSaved = true
                    )
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message
                            ?: "Unable to save task"
                    )
                }
            }
        }
    }

    fun deleteTodo() {
        val todo = _uiState.value.todo ?: return

        viewModelScope.launch {
            try {
                deleteTodoUseCase(todo)

                _uiState.update {
                    it.copy(isDeleted = true)
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        errorMessage = exception.message
                            ?: "Unable to delete task"
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.update {
            it.copy(errorMessage = null)
        }
    }
}
