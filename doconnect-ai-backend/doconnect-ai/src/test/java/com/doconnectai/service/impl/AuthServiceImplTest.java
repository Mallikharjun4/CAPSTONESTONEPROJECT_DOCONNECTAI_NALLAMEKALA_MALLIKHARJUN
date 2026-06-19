package com.doconnectai.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.doconnectai.dto.request.LoginRequest;
import com.doconnectai.dto.request.RegisterRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.AuthResponse;
import com.doconnectai.entity.Role;
import com.doconnectai.entity.User;
import com.doconnectai.repository.UserRepository;
import com.doconnectai.security.JwtService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    UserRepository userRepository;

    @Mock
    JwtService jwtService;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    AuthServiceImpl authService;

    @Test
    void registerSuccess() {

        RegisterRequest request = new RegisterRequest();
        request.setUsername("test");
        request.setEmail("test@gmail.com");
        request.setPassword("123");

        when(userRepository.existsByEmail(anyString()))
                .thenReturn(false);

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encoded");

        ApiResponse response =
                authService.register(request);

        assertEquals(
                "User Registered Successfully",
                response.getMessage());

        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerDuplicateEmail() {

        RegisterRequest request =
                new RegisterRequest();

        request.setEmail("test@gmail.com");

        when(userRepository.existsByEmail(anyString()))
                .thenReturn(true);

        ApiResponse response =
                authService.register(request);

        assertEquals(
                "Email already exists",
                response.getMessage());
    }

    @Test
    void loginSuccess() {

        LoginRequest request =
                new LoginRequest();

        request.setEmail("test@gmail.com");
        request.setPassword("123");

        User user = User.builder()
                .email("test@gmail.com")
                .password("encoded")
                .role(Role.USER)
                .build();

        when(userRepository.findByEmail(anyString()))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                anyString(),
                anyString()))
                .thenReturn(true);

        when(jwtService.generateToken(anyString()))
                .thenReturn("token");

        AuthResponse response =
                authService.login(request);

        assertEquals("token",
                response.getToken());

        assertEquals("USER",
                response.getRole());
    }

    @Test
    void loginUserNotFound() {

        LoginRequest request =
                new LoginRequest();

        request.setEmail("abc@gmail.com");

        when(userRepository.findByEmail(anyString()))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> authService.login(request));
    }
}