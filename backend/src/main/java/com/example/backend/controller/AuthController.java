package com.example.backend.controller;

import com.example.backend.dto.ApiResponse;
import com.example.backend.dto.LoginRequest;
import com.example.backend.dto.RegisterRequest;
import com.example.backend.dto.UserResponse;
import com.example.backend.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"}, allowCredentials = "true")
public class AuthController {
    
    private final AuthService authService;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Registration request received for username: {}", request.getUsername());
        
        try {
            UserResponse userResponse = authService.register(request);
            ApiResponse<UserResponse> response = ApiResponse.success("User registered successfully!", userResponse);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            log.error("Registration failed: {}", e.getMessage());
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponse>> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {
        log.info("Login request received for username: {}", request.getUsername());
        
        try {
            UserResponse userResponse = authService.login(request);
            
            // Create session
            HttpSession session = httpRequest.getSession(true);
            session.setAttribute("user", userResponse);
            
            ApiResponse<UserResponse> response = ApiResponse.success("Login successful!", userResponse);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Login failed: {}", e.getMessage());
            ApiResponse<UserResponse> response = ApiResponse.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(HttpServletRequest request) {
        log.info("Logout request received");
        
        try {
            // Invalidate session
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            
            authService.logout();
            
            ApiResponse<String> response = ApiResponse.success("Logout successful!");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Logout failed: {}", e.getMessage());
            ApiResponse<String> response = ApiResponse.error("Logout failed");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @GetMapping("/status")
    public ResponseEntity<ApiResponse<Boolean>> getAuthStatus() {
        try {
            boolean isAuthenticated = authService.isAuthenticated();
            ApiResponse<Boolean> response = ApiResponse.success(isAuthenticated);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse<Boolean> response = ApiResponse.success(false);
            return ResponseEntity.ok(response);
        }
    }
}