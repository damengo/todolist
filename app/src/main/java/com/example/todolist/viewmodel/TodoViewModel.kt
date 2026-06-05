package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import com.example.todolist.model.TodoItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TodoViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<TodoItem>>(emptyList())
    val items: StateFlow<List<TodoItem>> = _items.asStateFlow()

    fun getItemsForUser(userId: String): List<TodoItem> {
        return _items.value.filter { it.userId == userId }
    }

    fun addItem(title: String, userId: String) {
        if (title.isBlank()) return
        _items.update { currentItems ->
            currentItems + TodoItem(title = title, userId = userId)
        }
    }

    fun toggleItem(itemId: String) {
        _items.update { currentItems ->
            currentItems.map {
                if (it.id == itemId) it.copy(isDone = !it.isDone) else it
            }
        }
    }

    fun removeItem(itemId: String) {
        _items.update { currentItems ->
            currentItems.filter { it.id != itemId }
        }
    }
}
