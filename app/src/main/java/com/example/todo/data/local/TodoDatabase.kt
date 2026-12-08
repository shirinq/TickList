package com.example.todo.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [TodoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TodoDatabase : RoomDatabase() {

    abstract fun todoDao(): ITodoDao
}