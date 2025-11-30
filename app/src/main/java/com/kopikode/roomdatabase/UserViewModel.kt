package com.kopikode.roomdatabase

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    // LiveData yang akan diamati oleh UI
    val allUsers = repository.allUsers

    // Fungsi yang dipanggil dari UI untuk menyimpan data
    fun insert(user: User) = viewModelScope.launch {
        repository.insert(user)
    }
}

// Factory untuk membuat instance ViewModel dengan dependency Repository
class UserViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UserViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}