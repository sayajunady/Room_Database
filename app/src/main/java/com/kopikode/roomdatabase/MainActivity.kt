package com.kopikode.roomdatabase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val userViewModel: UserViewModel by viewModels {
        // Inisialisasi ViewModel dengan Factory dan Repository
        UserViewModelFactory(
            UserRepository(UserDatabase.getDatabase(applicationContext).userDao())
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)
        val adapter = UserListAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val nameEditText = findViewById<EditText>(R.id.edit_text_name)
        val emailEditText = findViewById<EditText>(R.id.edit_text_email)
        val saveButton = findViewById<Button>(R.id.button_save)

        // Amati (Observe) LiveData dari ViewModel
        userViewModel.allUsers.observe(this) { users ->
            // Update UI (RecyclerView) setiap kali data database berubah
            adapter.submitList(users)
        }

        saveButton.setOnClickListener {
            val name = nameEditText.text.toString()
            val email = emailEditText.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty()) {
                val user = User(name = name, email = email)
                userViewModel.insert(user)

                // Bersihkan input
                nameEditText.setText("")
                emailEditText.setText("")
            }
        }
    }
}