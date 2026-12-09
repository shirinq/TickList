package com.example.todo.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todo.presentation.theme.BackgroundColorFade
import com.example.todo.presentation.theme.LinearTrackColor
import com.example.todo.presentation.theme.Primary
import com.example.todo.presentation.theme.Secondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppLoading(loading: Boolean) {
    if (loading)
        Box(
            modifier = Modifier.fillMaxSize().background(color = BackgroundColorFade),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(64.dp),
                color = Primary,
                trackColor = LinearTrackColor,
            )
        }
}