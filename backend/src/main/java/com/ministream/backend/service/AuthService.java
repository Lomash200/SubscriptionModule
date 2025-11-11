package com.ministream.backend.service;

import com.ministream.backend.dto.LoginRequest;
import com.ministream.backend.dto.LoginResponse;
import com.ministream.backend.dto.RegisterRequest;
import com.ministream.backend.entity.User;
import com.ministream.backend.repository.UserRepository;
import com.ministream.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Naye injections login ke liye
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // Register method (jaisa tha waisa hi)
    public void registerUser(RegisterRequest registerRequest) {
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Error: Email is already in use!");
        }

        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);
    }

    // Naya login method
    public LoginResponse loginUser(LoginRequest loginRequest) {

        // 1. Spring Security se user ko authenticate karwao
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        // 2. Agar authentication successful hai, toh security context set karo
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 3. Authenticated user ki details nikalo
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 4. JWT Token generate karo
        String jwt = jwtUtil.generateToken(userDetails);

        // 5. Token aur email ko response mein wapas bhejo
        return new LoginResponse(jwt, userDetails.getUsername());
    }
}