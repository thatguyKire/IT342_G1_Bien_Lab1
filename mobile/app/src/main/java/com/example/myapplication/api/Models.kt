package com.example.myapplication.api

// This class defines exactly what you send to the backend
data class LoginRequest(
    val username: String,
    val password: String
)

// This class defines exactly what the backend sends back
data class LoginResponse(
    val token: String,
    val username: String,
    val role: String
)

// This class defines the Register data
data class RegisterRequest(
    val username: String,
    val password: String,
    val role: String
)

data class UserResponse(
    val username: String,
    val role: String,
    val wallet_balance: Double
)