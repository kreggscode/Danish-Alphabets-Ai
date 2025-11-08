package com.kreggscode.danishalphabets.ui.chat

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.danishalphabets.data.database.DanishDatabase
import com.kreggscode.danishalphabets.data.database.entities.ChatMessageEntity
import com.kreggscode.danishalphabets.data.repository.AIRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DanishDatabase.getDatabase(application)
    private val repository = AIRepository(database.chatDao())
    
    private val _messages = MutableStateFlow<List<ChatMessageEntity>>(emptyList())
    val messages: StateFlow<List<ChatMessageEntity>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        viewModelScope.launch {
            repository.getAllMessages().collect { messageList ->
                _messages.value = messageList
            }
        }
    }
    
    fun sendMessage(message: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.sendMessage(message)
            } catch (e: Exception) {
                // Handle error - could add error state
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }
}
