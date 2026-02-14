package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.api.ApiService
import kotlinx.coroutines.launch

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val prefs = getSharedPreferences("LabaLinkPrefs", MODE_PRIVATE)
        val token = prefs.getString("TOKEN", null)

        // 1. Security Check
        if (token == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        // 2. Bind Views
        val tvWelcome = findViewById<TextView>(R.id.tvWelcomeUser)
        val tvRole = findViewById<TextView>(R.id.tvUserRole)
        val tvBalance = findViewById<TextView>(R.id.tvWalletBalance)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val llLaundryContainer = findViewById<LinearLayout>(R.id.llLaundryContainer)
        val llTransactionsContainer = findViewById<LinearLayout>(R.id.llTransactionsContainer)

        // 3. Fetch User Data from API
        lifecycleScope.launch {
            try {
                val response = ApiService.create().getProfile(token)
                if (response.isSuccessful && response.body() != null) {
                    val user = response.body()!!
                    tvWelcome.text = "Hello, ${user.username}"
                    tvRole.text = user.role
                    tvBalance.text = "$${user.wallet_balance}"
                } else {
                    Toast.makeText(this@DashboardActivity, "Failed to load profile", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@DashboardActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        // 4. Logout Logic
        btnLogout.setOnClickListener {
            prefs.edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // 5. Populate Static Data (Replicating your React useState)
        populateLaundryList(llLaundryContainer)
        populateTransactions(llTransactionsContainer)
    }

    private fun populateLaundryList(container: LinearLayout) {
        // Hardcoded data matching your React code
        val items = listOf(
            Triple("Washing", "WASHING", "25 min"),
            Triple("Drying", "DRYING", "10 min"),
            Triple("Ready", "READY", "Ready!")
        )

        for ((type, status, time) in items) {
            // Inflate item_laundry.xml
            val view = LayoutInflater.from(this).inflate(R.layout.item_laundry, container, false)

            val tvType = view.findViewById<TextView>(R.id.tvType)
            val tvStatus = view.findViewById<TextView>(R.id.tvStatusBadge)
            val tvTime = view.findViewById<TextView>(R.id.tvTimeLeft)

            tvType.text = type
            tvStatus.text = status
            tvTime.text = "Time Remaining: $time"

            // Simple styling logic
            if (status == "DRYING") {
                tvStatus.setTextColor(Color.parseColor("#FF9800")) // Orange
                tvStatus.setBackgroundColor(Color.parseColor("#FFF3E0"))
            } else if (status == "READY") {
                tvStatus.setTextColor(Color.parseColor("#4CAF50")) // Green
                tvStatus.setBackgroundColor(Color.parseColor("#E8F5E9"))
            }

            container.addView(view)
        }
    }

    private fun populateTransactions(container: LinearLayout) {
        // You can add similar logic here to inflate a transaction row
        // For now, I'll leave it empty or you can duplicate the logic above
    }
}