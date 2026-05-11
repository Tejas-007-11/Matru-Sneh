package com.example.matru_sneh.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.matru_sneh.data.UserPreferences
import com.example.matru_sneh.data.UserProfile
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val userPreferences = UserPreferences(application)

    val userProfile: StateFlow<UserProfile> = userPreferences.userProfile.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserProfile("", 1, "", false)
    )

    fun saveProfile(name: String, month: Int, checkupDate: String) {
        viewModelScope.launch {
            userPreferences.saveProfile(name, month, checkupDate)
        }
    }
}