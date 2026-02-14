package com.example.backend.services;

import com.example.backend.dto.LoginRequest;
import com.example.backend.dto.RegisterRequest;
import com.example.backend.dto.UserResponse;
import com.example.backend.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    
    public UserResponse register(RegisterRequest request) {
        log.info("Processing registration request for username: {}", request.getUsername());
        
        try {
            User user = userService.registerUser(request);
            return userService.getUserResponse(user);
        } catch (Exception e) {
            log.error("Registration failed for username: {}: {}", request.getUsername(), e.getMessage());
            throw new RuntimeException("Registration failed: " + e.getMessage());
        }
    }
    
    public UserResponse login(LoginRequest request) {
        log.info("Processing login request for username: {}", request.getUsername());
        
        try {
            // Authenticate user
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
                )
            );
            
            // Set authentication context
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Get user details
            User user = (User) authentication.getPrincipal();
            
            log.info("Login successful for user: {}", user.getUsername());
            return userService.getUserResponse(user);
            
        } catch (BadCredentialsException e) {
            log.error("Invalid credentials for username: {}", request.getUsername());
            throw new RuntimeException("Invalid username or password");
        } catch (AuthenticationException e) {
            log.error("Authentication failed for username: {}: {}", request.getUsername(), e.getMessage());
            throw new RuntimeException("Authentication failed: " + e.getMessage());
        } catch (Exception e) {
            log.error("Login failed for username: {}: {}", request.getUsername(), e.getMessage());
            throw new RuntimeException("Login failed: " + e.getMessage());
        }
    }
    
    public UserResponse getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated() || 
            authentication.getPrincipal().equals("anonymousUser")) {
            throw new RuntimeException("No authenticated user found");
        }
        
        User user = (User) authentication.getPrincipal();
        return userService.getUserResponse(user);
    }
    
    public void logout() {
        SecurityContextHolder.clearContext();
        log.info("User logged out successfully");
    }
    
    public boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.isAuthenticated() && 
               !authentication.getPrincipal().equals("anonymousUser");
    }
}