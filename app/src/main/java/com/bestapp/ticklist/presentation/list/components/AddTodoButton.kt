package com.bestapp.ticklist.presentation.list.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bestapp.ticklist.presentation.theme.BackgroundColor
import com.bestapp.ticklist.presentation.theme.TextColorDark

@Composable
fun AddTodoButton(onAddTaskClick:()-> Unit){
    Surface(
        color = BackgroundColor,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            onClick = onAddTaskClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .height(64.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = TextColorDark)
        ) {
            Text(
                text = "Add New Task",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}