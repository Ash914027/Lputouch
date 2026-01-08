package com.example.lputouch2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


import kotlin.text.isBlank


class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)


        val loginButton = findViewById<Button>(R.id.button)
        val usernameEditText = findViewById<EditText>(R.id.editTextText) // Replace with your EditText ID
        val passwordEditText = findViewById<EditText>(R.id.password) // Replace with your EditText ID
    // Replace with your button ID
        loginButton.setOnClickListener {
            // Handle login button click
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()

            // Basic validation (you should add more robust validation)
            if (username.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (username == "ashish" && password == "ashish") {
                // Create an Intent to start Activity1
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }
            else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show()
            }
        }


    }
}