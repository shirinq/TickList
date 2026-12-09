package com.bestapp.ticklist.presentation.addedit

import com.bestapp.ticklist.domain.model.Todo

data class AddEditTodoUiState(
    val isLoading: Boolean = false,
    val isSaved: Boolean = false,
    val isDeleted: Boolean = false,
    val isTaskNotFound: Boolean = false,
    val errorMessage: String? = null,
    val todo: Todo? = null
)