package com.example.Token_Generation.Controller;


import com.example.Token_Generation.Dto.LoginRequest;
import com.example.Token_Generation.Dto.LoginResponse;
import com.example.Token_Generation.Dto.RegisterRequest;
import com.example.Token_Generation.Service.AuthService;
import com.example.Token_Generation.Service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtService jwtService;

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public LoginResponse loginResponse(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    @PostMapping("/validate")
    public ResponseEntity<?> checkTokenValidity(@RequestHeader("Authorization") String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("valid", false, "message", "Missing or invalid Authorization header format"));
        }
        String token = authHeader.substring(7);

        boolean isValid = jwtService.validateToken(token);
        if (isValid) {
            return ResponseEntity.ok(Map.of("valid", true, "message", "Token is active and valid"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("valid", false, "message", "Token is expired or malformed"));
        }
    }
}
