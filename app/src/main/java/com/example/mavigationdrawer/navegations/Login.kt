package com.example.mavigationdrawer.navegations

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material3.Button

@Composable
fun Login(onLogin: () -> Unit) {
    Button(onClick = onLogin) {
        Text("Login")
    }
}