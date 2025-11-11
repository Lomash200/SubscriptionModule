package com.ministream.backend.controller;

// --- YEH NAYE IMPORTS ADD KARO ---
import com.ministream.backend.dto.LoginRequest;
import com.ministream.backend.dto.LoginResponse;
// --- BAAKI IMPORTS WAISE HI RAHENGE ---
import com.ministream.backend.dto.MessageResponse;
import com.ministream.backend.dto.RegisterRequest;
import com.ministream.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
// --- NAYA IMPORT ---
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // --- registerUser method jaisa tha waisa hi ---
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        try {
            authService.registerUser(registerRequest);
            return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse(e.getMessage()));
        }
    }

    // --- YEH NAYA LOGIN ENDPOINT ADD KARO ---
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequest loginRequest) {

        try {
            // AuthService se token generate karwao
            LoginResponse response = authService.loginUser(loginRequest);

            // Token ko "OK" (200) response mein bhejo
            return ResponseEntity.ok(response);

        } catch (AuthenticationException e) {

            // Agar password galat hai (AuthenticationException)
            // toh "Unauthorized" (401) response bhejo
            return ResponseEntity
                    .status(401) // 401 Unauthorized
                    .body(new MessageResponse("Error: Invalid email or password"));
        }
    }
}