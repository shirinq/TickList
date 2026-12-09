package com.bestapp.ticklist.presentation.addedit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bestapp.ticklist.presentation.components.AppTextField

@Composable
fun TaskBasicInfo(title: String, description: String, titleError: Boolean, setTitle:(txt: String)-> Unit, setDesc:(txt: String)-> Unit){
    Column(){
        AppTextField(value = title, onValueChange = setTitle, label = "Task Title", singleLine = true, isError = titleError )
        Spacer(Modifier.height(15.dp))
        AppTextField(value = description, onValueChange = setDesc, label = "Description", placeholder = "Description (optional)" )
    }
}