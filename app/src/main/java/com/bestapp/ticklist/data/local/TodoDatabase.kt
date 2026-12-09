package com.bestapp.ticklist.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [TodoEntity::class],
    version = 1
)
abstract class TodoDatabase : RoomDatabase() {

    abstract fun todoDao(): ITodoDao
}