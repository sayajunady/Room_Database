package com.kopikode.roomdatabase

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {

    // Fungsi untuk memasukkan data. Menggunakan 'suspend' agar berjalan di background thread.
    @Insert
    suspend fun insertUser(user: User)

    // Fungsi untuk mendapatkan semua data. LiveData akan memperbarui UI secara otomatis
    @Query("SELECT * FROM user_table ORDER BY id DESC")
    fun getAllUsers(): LiveData<List<User>>
}