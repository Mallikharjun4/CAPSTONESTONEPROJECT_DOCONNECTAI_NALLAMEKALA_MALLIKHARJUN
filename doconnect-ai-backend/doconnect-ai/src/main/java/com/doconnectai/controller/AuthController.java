package com.doconnectai.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.doconnectai.dto.request.LoginRequest;
import com.doconnectai.dto.request.RegisterRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.AuthResponse;
import com.doconnectai.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {


private static final Logger logger =
        LoggerFactory.getLogger(AuthController.class);

private final AuthService authService;

public AuthController(
        AuthService authService) {

    this.authService = authService;
}

@PostMapping("/register")
public ResponseEntity<ApiResponse> register(
        @RequestBody RegisterRequest request) {

    logger.info(
            "Registration request received for email: {}",
            request.getEmail());

    ApiResponse response =
            authService.register(request);

    logger.info(
            "Registration completed for email: {}",
            request.getEmail());

    return ResponseEntity.ok(response);
}

@PostMapping("/login")
public ResponseEntity<AuthResponse> login(
        @RequestBody LoginRequest request) {

    logger.info(
            "Login request received for email: {}",
            request.getEmail());

    AuthResponse response =
            authService.login(request);

    logger.info(
            "Login successful for email: {}",
            request.getEmail());

    return ResponseEntity.ok(response);
}

}
