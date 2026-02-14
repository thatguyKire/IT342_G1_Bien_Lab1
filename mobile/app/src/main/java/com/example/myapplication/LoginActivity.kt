package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.api.ApiService
import com.example.myapplication.api.LoginRequest
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Initialize API Service
        val apiService = ApiService.create()

        // 2. Bind UI Elements
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // 3. Handle Login Click
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Disable button to prevent double clicks
            btnLogin.isEnabled = false
            btnLogin.text = "Signing In..."

            lifecycleScope.launch {
                try {
                    // Call the API using your LoginRequest model
                    val response = apiService.login(LoginRequest(username, password))

                    if (response.isSuccessful && response.body() != null) {
                        val loginResponse = response.body()!!

                        // Save Token to Shared Preferences
                        val prefs = getSharedPreferences("LabaLinkPrefs", MODE_PRIVATE)
                        prefs.edit().putString("TOKEN", "Bearer ${loginResponse.token}").apply()

                        Toast.makeText(this@LoginActivity, "Welcome ${loginResponse.username}!", Toast.LENGTH_SHORT).show()

                        // Navigate to Dashboard
                        startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                        finish() // Close Login Activity
                    } else {
                        Toast.makeText(this@LoginActivity, "Login Failed", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@LoginActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                } finally {
                    btnLogin.isEnabled = true
                    btnLogin.text = "Sign In"
                }
            }
        }

        // 4. Handle Register Link Click
        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}