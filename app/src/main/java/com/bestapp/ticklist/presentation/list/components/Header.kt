package com.bestapp.ticklist.presentation.list.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun Header(){
    val currentDate = remember {
        SimpleDateFormat(
            "EEEE, MMMM d",
            Locale.getDefault()
        ).format(Date())
    }

    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(text = "My Tasks", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text = currentDate, fontSize = 14.sp, color= Color.Gray)
    }
}

@Preview
@Composable
fun PreHeader(){
    Header()
}