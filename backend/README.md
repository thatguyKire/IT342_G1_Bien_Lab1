# LabaLink Backend Setup Guide

## Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- XAMPP with MySQL running on port 3306

## Database Setup

### 1. Start XAMPP
- Start Apache and MySQL services in XAMPP Control Panel

### 2. Create Database
1. Open phpMyAdmin (http://localhost/phpmyadmin)
2. Create a new database named `labalink_db`
3. No need to create tables manually - Spring Boot will auto-create them

### 3. Database Configuration
The application is configured to connect to:
- **Host:** localhost:3306
- **Database:** labalink_db
- **Username:** root
- **Password:** (empty - default XAMPP setup)

## Running the Application

```bash
# 1. Navigate to backend directory
cd backend

# 2. Install dependencies
mvn clean install

# 3. Run the application
mvn spring-boot:run
```

The backend will start on **http://localhost:8080**

## API Endpoints

### Authentication Endpoints
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `POST /api/auth/logout` - User logout
- `GET /api/auth/status` - Check authentication status

### User Endpoints (Protected)
- `GET /api/user/me` - Get current user profile
- `GET /api/user/profile` - Get user profile details
- `GET /api/user/all` - Get all users (Admin/Attendant only)

## Testing the API

### Register a new user
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123",
    "confirmPassword": "password123",
    "role": "CUSTOMER"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "password": "password123"
  }'
```

### Get current user (after login)
```bash
curl -X GET http://localhost:8080/api/user/me \
  -H "Authorization: Basic <base64-encoded-credentials>"
```

## Features Implemented

✅ **User Registration** with validation
✅ **User Authentication** with BCrypt password encryption
✅ **Session Management** with Spring Security
✅ **Role-based Access Control** (CUSTOMER, ATTENDANT, ADMIN)
✅ **CORS Configuration** for frontend integration
✅ **Global Exception Handling**
✅ **Database Integration** with MySQL
✅ **RESTful API Design** with consistent response format

## Database Schema

The User entity includes:
- `id` - Primary key (auto-generated)
- `username` - Unique username
- `email` - Unique email address
- `password` - BCrypt encrypted password
- `role` - User role (CUSTOMER, ATTENDANT, ADMIN)
- `wallet_balance` - User's wallet balance (default: 0.00)
- `created_at` - Account creation timestamp
- `updated_at` - Last update timestamp
- `is_active` - Account status flag

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Ensure XAMPP MySQL is running
   - Check if database `labalink_db` exists
   - Verify connection settings in `application.properties`

2. **Port Already in Use**
   - Change server port in `application.properties`: `server.port=8081`

3. **CORS Issues**
   - Frontend should run on http://localhost:5173 or http://localhost:3000
   - Check CORS configuration in `SecurityConfig.java`

### Logs
Check application logs for detailed error information:
```bash
mvn spring-boot:run --debug
```