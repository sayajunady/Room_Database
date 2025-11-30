package com.kopikode.roomdatabase

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_table")
data class User(
    // Kunci utama (Primary Key) akan dibuat otomatis
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "user_name") // Nama kolom di database
    val name: String,

    @ColumnInfo(name = "user_email")
    val email: String
)