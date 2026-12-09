package com.example.todo.presentation.addedit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo.R
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority
import com.example.todo.presentation.addedit.components.CategorySelector
import com.example.todo.presentation.addedit.components.PrioritySelector
import com.example.todo.presentation.addedit.components.TaskBasicInfo
import com.example.todo.presentation.components.AppLoading
import com.example.todo.presentation.theme.BackgroundColor
import com.example.todo.presentation.theme.TextColorDark
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AddEditTaskScreen(
    uiState: AddEditTodoUiState,
    taskId: String?,
    onSaveClick: (
        String?,
        String,
        String,
        Category,
        Priority,
        Long?
    ) -> Unit,
    onDeleteClick: () -> Unit,
    onBackClick: () -> Unit,
) {

    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var selectedCategory by remember {
        mutableStateOf(Category.PERSONAL)
    }

    var selectedPriority by remember {
        mutableStateOf(Priority.MEDIUM)
    }

    var dueDateMillis by remember {
        mutableStateOf<Long?>(null)
    }

    var showDatePicker by remember {
        mutableStateOf(false)
    }

    var titleError by remember {
        mutableStateOf(false)
    }

    val datePickerState = rememberDatePickerState()

    val dateFormatter = remember {
        SimpleDateFormat(
            "EEEE, MMMM d, yyyy",
            Locale.getDefault()
        ).apply {
            timeZone = java.util.TimeZone.getTimeZone("UTC")
        }
    }

    val formattedDate = dueDateMillis?.let {
        dateFormatter.format(Date(it))
    } ?: "Select due date"

    val handleSave = {
        onSaveClick(
            taskId,
            title.trim(),
            description.trim(),
            selectedCategory,
            selectedPriority,
            dueDateMillis
        )
    }

    LaunchedEffect(uiState.todo) {
        uiState.todo?.let { todo ->
            title = todo.title
            description = todo.description
            selectedCategory = todo.category
            selectedPriority = todo.priority
            dueDateMillis = todo.dueDate
        }
    }

    LaunchedEffect(uiState.isDeleted, uiState.isSaved) {
        if (uiState.isDeleted or uiState.isSaved)
            onBackClick()
    }

    Scaffold(
        containerColor = BackgroundColor,
        topBar = { TopBar(onBackClick) },
        bottomBar = {
            BottomBar(
                taskId = taskId,
                title,
                setTitleError = { titleError = it },
                onSaveClick = handleSave,
                onDeleteClick = onDeleteClick
            )
        }) { innerPadding ->

        Box {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
            ) {
                TaskBasicInfo(
                    title = title,
                    description = description,
                    setTitle = { title = it },
                    setDesc = { description = it },
                    titleError = titleError
                )

                // Category

                Spacer(modifier = Modifier.height(16.dp))

                CategorySelector(
                    selectedCategory = selectedCategory,
                    onCategorySelected = {
                        selectedCategory = it
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Priority

                PrioritySelector(
                    selectedPriority = selectedPriority,
                    onPrioritySelected = {
                        selectedPriority = it
                    }
                )


                Spacer(modifier = Modifier.height(16.dp))

                // Due date

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Due date",
                        style = MaterialTheme.typography.titleMedium
                    )

                    OutlinedButton(
                        onClick = {
                            showDatePicker = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(formattedDate)
                    }

                    TextButton(
                        onClick = {
                            dueDateMillis = null
                        }
                    ) {
                        Text("Remove due date")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            AppLoading(uiState.isLoading)
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        dueDateMillis = datePickerState.selectedDateMillis
                        showDatePicker = false
                    }
                ) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text("Create New Task")
        },
        navigationIcon = {
            TextButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back_24dp),
                    contentDescription = "back"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BackgroundColor
        )
    )
}

@Composable
fun BottomBar(
    taskId: String?,
    title: String,
    setTitleError: (Boolean) -> Unit,
    onSaveClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Surface(color = BackgroundColor) {
        Row(modifier = Modifier.padding(24.dp)) {
            Button(
                onClick = {
                    if (title.isBlank()) {
                        setTitleError(true)
                    } else {
                        onSaveClick()
                    }
                },
                modifier = Modifier
                    .weight(1.5f)
                    .height(56.dp),
                shape = MaterialTheme.shapes.extraLarge,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TextColorDark
                )
            ) {
                Text(
                    text = "Save Task",
                    fontSize = 18.sp
                )
            }

            if (!taskId.isNullOrBlank()) {
                Button(
                    onClick = {
                        onDeleteClick()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text(
                        text = "Delete",
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}