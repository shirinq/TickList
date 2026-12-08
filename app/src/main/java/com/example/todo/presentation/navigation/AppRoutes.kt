package com.example.todo.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
data class AddEditTask(val taskId: String? = null)

@Serializable
object TodoList
