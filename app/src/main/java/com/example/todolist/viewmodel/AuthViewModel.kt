package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import com.example.todolist.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel() {
    private val _users = mutableListOf<User>()
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun register(username: String, password: String): Boolean {
        if (_users.any { it.username == username }) {
            _error.value = "Username already exists"
            return false
        }
        val newUser = User(username = username, password = password)
        _users.add(newUser)
        _currentUser.value = newUser
        _error.value = null
        return true
    }

    fun login(username: String, password: String): Boolean {
        val user = _users.find { it.username == username && it.password == password }
        if (user != null) {
            _currentUser.value = user
            _error.value = null
            return true
        }
        _error.value = "Invalid username or password"
        return false
    }

    fun logout() {
        _currentUser.value = null
    }
}
