package com.ayush.firstApp.controller;

import com.ayush.firstApp.LoginRequest;
import com.ayush.firstApp.SignupRequest;
import com.ayush.firstApp.dto.ApiResponse;
import com.ayush.firstApp.dto.JwtResponse;
import com.ayush.firstApp.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<String>> signup(@Valid @RequestBody SignupRequest request) {
        String message = authService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(message));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);
        JwtResponse jwtResponse = new JwtResponse(token, request.getEmail());
        return ResponseEntity.ok(ApiResponse.success("Login successful", jwtResponse));
    }
}
