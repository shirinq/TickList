package com.bestapp.ticklist.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
data class AddEditTask(val taskId: String? = null)

@Serializable
object TodoList
