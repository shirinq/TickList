package com.example.todo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

import com.example.todo.TodoApplication
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority
import com.example.todo.presentation.addedit.AddEditTaskScreen
import com.example.todo.presentation.addedit.AddEditTodoViewModel
import com.example.todo.presentation.list.TodoListScreen
import com.example.todo.presentation.list.TodoListViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = TodoList
    ) {

        composable<TodoList> {

            // Get the application-wide dependency container
            val context = LocalContext.current
            val app = context.applicationContext as TodoApplication

            // Create the ViewModel factory
            val factory = remember(app) {
                app.appContainer.createTodoListViewModelFactory()
            }

            // Obtain the ViewModel
            val todoListViewModel: TodoListViewModel = viewModel(
                factory = factory
            )

            // Observe the ViewModel state
            val uiState by todoListViewModel.uiState.collectAsState()

            TodoListScreen(
                uiState = uiState,

                onAddTaskClick = {
                    navController.navigate(
                        AddEditTask(taskId = null)
                    )
                },

                onTaskClick = { taskId ->
                    navController.navigate(
                        AddEditTask(taskId = taskId)
                    )
                },

                onTodoCheckedChange = { todo, isChecked ->
                    if (todo.isCompleted != isChecked) {
                        todoListViewModel.toggleTodoCompletion(todo)
                    }
                }
            )
        }

        composable<AddEditTask> { backStackEntry ->

            val taskId = backStackEntry
                .toRoute<AddEditTask>()
                .taskId

            val context = LocalContext.current
            val app = context.applicationContext as TodoApplication

            // Create the ViewModel factory
            val factory = remember(app) {
                app.appContainer.createAddEditTodoViewModelFactory()
            }

            // Obtain the ViewModel
            val addEditTodoViewModel: AddEditTodoViewModel = viewModel(
                factory = factory
            )

            LaunchedEffect(taskId) {
                if (taskId != null) {
                    addEditTodoViewModel.getTodo(taskId)
                }
            }

            // Observe the ViewModel state
            val uiState by addEditTodoViewModel.uiState.collectAsState()

            AddEditTaskScreen(
                uiState = uiState,
                taskId = taskId,

                onSaveClick = { taskId: String?,
                                title: String,
                                description: String,
                                category: Category,
                                priority: Priority,
                                dueDate: Long? ->

                    addEditTodoViewModel.saveTodo(
                        taskId,
                        title,
                        description,
                        category,
                        priority,
                        dueDate
                    )
                },
                onDeleteClick = {
                    addEditTodoViewModel.deleteTodo()
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}