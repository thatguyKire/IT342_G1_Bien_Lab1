package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if user is already logged in (Optional optimization)
        // val prefs = getSharedPreferences("LabaLinkPrefs", MODE_PRIVATE)
        // val token = prefs.getString("TOKEN", null)

        // Logic: Redirect immediately to LoginActivity
        // If you wanted to check for a token, you could send them to DashboardActivity instead
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)

        // Finish this activity so the user can't press "Back" and return to a blank screen
        finish()
    }
}