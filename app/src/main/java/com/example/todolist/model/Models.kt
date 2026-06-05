package com.example.todolist.model

import java.util.UUID

data class TodoItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val isDone: Boolean = false,
    val userId: String
)

data class User(
    val id: String = UUID.randomUUID().toString(),
    val username: String,
    val password: String
)
