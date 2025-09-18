package com.example.mychat.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SearchHistoryManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        "search_history", 
        Context.MODE_PRIVATE
    )
    
    private val _searchHistory = MutableStateFlow<List<String>>(emptyList())
    val searchHistory: StateFlow<List<String>> = _searchHistory.asStateFlow()
    
    companion object {
        private const val KEY_SEARCH_HISTORY = "model_search_history"
        private const val MAX_HISTORY_SIZE = 10
    }
    
    init {
        loadSearchHistory()
    }
    
    private fun loadSearchHistory() {
        val historySet = prefs.getStringSet(KEY_SEARCH_HISTORY, emptySet()) ?: emptySet()
        _searchHistory.value = historySet.toList().take(MAX_HISTORY_SIZE)
    }
    
    fun addSearchQuery(query: String) {
        if (query.isBlank()) return
        
        val currentHistory = _searchHistory.value.toMutableList()
        
        // Remove if already exists
        currentHistory.remove(query)
        
        // Add to beginning
        currentHistory.add(0, query)
        
        // Limit size
        val limitedHistory = currentHistory.take(MAX_HISTORY_SIZE)
        
        // Save to preferences
        prefs.edit()
            .putStringSet(KEY_SEARCH_HISTORY, limitedHistory.toSet())
            .apply()
        
        // Update state
        _searchHistory.value = limitedHistory
    }
    
    fun clearSearchHistory() {
        prefs.edit()
            .remove(KEY_SEARCH_HISTORY)
            .apply()
        
        _searchHistory.value = emptyList()
    }
}
