package com.bestapp.ticklist.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val category: String,
    val priority: String,
    val description: String,
    val dueDate: Long?,
    val creationDate: Long,
    val completionDate: Long?,
    val isCompleted: Boolean
)
