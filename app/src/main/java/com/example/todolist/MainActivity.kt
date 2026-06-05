package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.todolist.ui.AppNavGraph
import com.example.todolist.ui.theme.TodolistTheme
import com.example.todolist.viewmodel.AuthViewModel
import com.example.todolist.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val authViewModel: AuthViewModel by viewModels()
    private val todoViewModel: TodoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodolistTheme {
                AppNavGraph(authViewModel, todoViewModel)
            }
        }
    }
}
