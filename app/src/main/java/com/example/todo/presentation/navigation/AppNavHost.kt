package com.example.todo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority
import com.example.todo.presentation.addedit.AddEditTaskScreen
import com.example.todo.presentation.todo.list.TodoListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = TodoList)
    {
        composable<TodoList> {
            TodoListScreen(
                onAddTaskClick = { navController.navigate(AddEditTask) },
                onTaskClick = { taskId ->
                    //navController.navigate(TaskDetailScreen(taskId = taskId))
                }
            )
        }

        composable<AddEditTask> {
            AddEditTaskScreen(onSaveClick = {title: String, description: String, category: Category, priority: Priority, date:Long?->},
                onBackClick={navController.popBackStack()})
        }
    }
}