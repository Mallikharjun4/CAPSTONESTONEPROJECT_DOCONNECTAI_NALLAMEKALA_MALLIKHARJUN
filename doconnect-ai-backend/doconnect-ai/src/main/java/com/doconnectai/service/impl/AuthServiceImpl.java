package com.doconnectai.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.doconnectai.dto.request.LoginRequest;
import com.doconnectai.dto.request.RegisterRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.AuthResponse;
import com.doconnectai.entity.Role;
import com.doconnectai.entity.User;
import com.doconnectai.repository.UserRepository;
import com.doconnectai.security.JwtService;
import com.doconnectai.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {


private static final Logger logger =
        LoggerFactory.getLogger(AuthServiceImpl.class);

private final UserRepository userRepository;
private final JwtService jwtService;
private final PasswordEncoder passwordEncoder;

public AuthServiceImpl(
        UserRepository userRepository,
        JwtService jwtService,
        PasswordEncoder passwordEncoder) {

    this.userRepository = userRepository;
    this.jwtService = jwtService;
    this.passwordEncoder = passwordEncoder;
}

@Override
public ApiResponse register(RegisterRequest request) {

    logger.info(
            "Registering user with email: {}",
            request.getEmail());

    if (userRepository.existsByEmail(
            request.getEmail())) {

        logger.warn(
                "Registration failed. Email already exists: {}",
                request.getEmail());

        return new ApiResponse(
                "Email already exists");
    }

    User user = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .password(
                    passwordEncoder.encode(
                            request.getPassword()))
            .role(Role.USER)
            .reputation(0)
            .build();

    userRepository.save(user);

    logger.info(
            "User registered successfully: {}",
            request.getEmail());

    return new ApiResponse(
            "User Registered Successfully");
}

@Override
public AuthResponse login(LoginRequest request) {

    logger.info(
            "Login attempt for email: {}",
            request.getEmail());

    User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() -> {

                logger.error(
                        "User not found: {}",
                        request.getEmail());

                return new RuntimeException(
                        "User not found");
            });

    if (!passwordEncoder.matches(
            request.getPassword(),
            user.getPassword())) {

        logger.error(
                "Invalid password for user: {}",
                request.getEmail());

        throw new RuntimeException(
                "Invalid Password");
    }

    String token =
            jwtService.generateToken(
                    user.getEmail());

    logger.info(
            "Login successful for user: {}",
            request.getEmail());

    return new AuthResponse(
            token,
            user.getRole().name());
}


}
