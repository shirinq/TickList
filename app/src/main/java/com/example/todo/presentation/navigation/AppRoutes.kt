package com.example.todo.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object AddEditTask

@Serializable
object TodoList

@Serializable
data class TaskDetail(val taskId: String)
