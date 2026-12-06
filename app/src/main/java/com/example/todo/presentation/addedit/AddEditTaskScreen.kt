package com.example.todo.presentation.addedit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority
import com.example.todo.presentation.addedit.components.PrioritySelector
import com.example.todo.presentation.addedit.components.TaskBasicInfo
import com.example.todo.presentation.theme.BackgroundColor
import com.example.todo.presentation.theme.TextColorDark
import com.example.todo.presentation.todo.addedit.components.CategorySelector
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AddEditTaskScreen(
    onSaveClick: (
        String,
        String,
        Category,
        Priority,
        Long?
    ) -> Unit,
    onBackClick:()-> Unit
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

    val formattedDate = dueDateMillis?.let {
        SimpleDateFormat(
            "EEEE, MMMM d, yyyy",
            Locale.getDefault()
        ).format(Date(it))
    } ?: "Select due date"

    val handleSave = {
        onSaveClick(
            title.trim(),
            description.trim(),
            selectedCategory,
            selectedPriority,
            dueDateMillis
        )
    }

    Scaffold(
        containerColor = BackgroundColor,
        topBar = { TopBar(onBackClick) },
        bottomBar = {
            BottomBar(
                title,
                setTitleError = { titleError = it },
                onSaveClick = handleSave
            )
        }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            TaskBasicInfo(
                title = title,
                description = description,
                setTitle = { title = it },
                setDesc = { description = it })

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

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Priority",
                    style = MaterialTheme.typography.titleMedium
                )

                PrioritySelector(
                    selectedPriority = selectedPriority,
                    onPrioritySelected = {
                        selectedPriority = it
                    }
                )
            }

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
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        dueDateMillis =
                            datePickerState.selectedDateMillis

                        showDatePicker = false
                    }
                ) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(
                state = datePickerState
            )

        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(onBackClick:()-> Unit) {
    TopAppBar(
        title = {
            Text("Create New Task")
        },
        navigationIcon = {
            TextButton(onClick = onBackClick) {
                Text(text="←", fontSize = 24.sp)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BackgroundColor
        )
    )
}

@Composable
fun BottomBar(title: String, setTitleError: (Boolean) -> Unit, onSaveClick: () -> Unit) {
    Surface(
        color = BackgroundColor
    ) {
        Button(
            onClick = {
                if (title.isBlank()) {
                    setTitleError(true)
                } else {
                    onSaveClick()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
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
    }
}