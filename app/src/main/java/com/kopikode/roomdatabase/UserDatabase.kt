package com.kopikode.roomdatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// 'entities' berisi daftar semua Entity/tabel
@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class UserDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    companion object {
        @Volatile // Nilai ini akan selalu diperbarui oleh thread manapun
        private var INSTANCE: UserDatabase? = null

        fun getDatabase(context: Context): UserDatabase {
            // Jika instance sudah ada, kembalikan instance itu
            return INSTANCE ?: synchronized(this) { // Proteksi dari banyak thread
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UserDatabase::class.java,
                    "user_database" // Nama file database
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}