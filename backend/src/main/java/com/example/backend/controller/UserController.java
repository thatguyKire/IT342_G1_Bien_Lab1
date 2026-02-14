package com.example.backend.controller;

import com.example.backend.dto.ApiResponse;
import com.example.backend.dto.UserResponse;
import com.example.backend.services.AuthService;
import com.example.backend.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"}, allowCredentials = "true")
public class UserController {
    
    private final AuthService authService;
    private final UserService userService;
    
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser() {
        log.info("Get current user request received");
        
        try {
            UserResponse userResponse = authService.getCurrentUser();
            ApiResponse<UserResponse> response = ApiResponse.success("User details retrieved successfully", userResponse);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Failed to get current user: {}", e.getMessage());
            ApiResponse<UserResponse> response = ApiResponse.error("Failed to get user details: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserResponse>> getUserProfile() {
        log.info("Get user profile request received");
        
        try {
            UserResponse userResponse = authService.getCurrentUser();
            ApiResponse<UserResponse> response = ApiResponse.success("Profile retrieved successfully", userResponse);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Failed to get user profile: {}", e.getMessage());
            ApiResponse<UserResponse> response = ApiResponse.error("Failed to get profile: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN') or hasRole('ATTENDANT')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        log.info("Get all users request received");
        
        try {
            List<UserResponse> users = userService.getAllUsers();
            ApiResponse<List<UserResponse>> response = ApiResponse.success("Users retrieved successfully", users);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Failed to get all users: {}", e.getMessage());
            ApiResponse<List<UserResponse>> response = ApiResponse.error("Failed to get users: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}