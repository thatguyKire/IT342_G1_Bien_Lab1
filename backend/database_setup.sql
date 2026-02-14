-- LabaLink Database Setup Script
-- This script is optional - Spring Boot will auto-create the tables
-- Use this if you want to set up the database manually or add sample data

-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS labalink_db;
USE labalink_db;

-- Users table (Spring Boot will create this automatically)
-- This is just for reference
/*
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('CUSTOMER', 'ATTENDANT', 'ADMIN') NOT NULL DEFAULT 'CUSTOMER',
    wallet_balance DECIMAL(10,2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);
*/

-- Sample data for testing (passwords are BCrypt hashed for 'password123')
-- You can run this after the application has created the tables

/*
INSERT INTO users (username, email, password, role, wallet_balance, is_active) VALUES
('admin', 'admin@labalink.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'ADMIN', 1000.00, TRUE),
('john_customer', 'john@customer.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'CUSTOMER', 250.00, TRUE),
('jane_attendant', 'jane@attendant.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'ATTENDANT', 50.00, TRUE);
*/

-- Note: All sample users have password 'password123'
-- To generate BCrypt hash for a new password, you can use online tools or the application's registration endpoint