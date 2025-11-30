package com.kopikode.roomdatabase

import androidx.lifecycle.LiveData

class UserRepository(private val userDao: UserDao) {

    // Room secara otomatis menjalankan query LiveData di background thread
    val allUsers: LiveData<List<User>> = userDao.getAllUsers()

    // Fungsi suspend harus dipanggil dari Coroutine atau fungsi suspend lainnya
    suspend fun insert(user: User) {
        userDao.insertUser(user)
    }
}