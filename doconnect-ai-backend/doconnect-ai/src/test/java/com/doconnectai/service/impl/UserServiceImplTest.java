package com.doconnectai.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.doconnectai.dto.request.ChangePasswordRequest;
import com.doconnectai.dto.request.UpdateProfileRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.UserResponse;
import com.doconnectai.entity.Role;
import com.doconnectai.entity.User;
import com.doconnectai.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    UserRepository userRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserServiceImpl userService;

    @Test
    void getProfileSuccess() {

        User user = User.builder()
                .id(1L)
                .username("Shoaib")
                .email("test@gmail.com")
                .role(Role.USER)
                .reputation(0)
                .build();

        when(userRepository.findByEmail(anyString()))
                .thenReturn(Optional.of(user));

        UserResponse response =
                userService.getProfile(
                        "test@gmail.com");

        assertEquals(
                "Shoaib",
                response.getUsername());
    }

    @Test
    void updateProfileSuccess() {

        User user = User.builder()
                .id(1L)
                .username("Old")
                .email("old@gmail.com")
                .role(Role.USER)
                .build();

        UpdateProfileRequest request =
                new UpdateProfileRequest();

        request.setUsername("New");
        request.setEmail("new@gmail.com");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        UserResponse response =
                userService.updateProfile(
                        1L,
                        request);

        assertEquals(
                "New",
                response.getUsername());
    }

    @Test
    void changePasswordSuccess() {

        User user = User.builder()
                .password("old")
                .build();

        ChangePasswordRequest request =
                new ChangePasswordRequest();

        request.setOldPassword("123");
        request.setNewPassword("456");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                anyString(),
                anyString()))
                .thenReturn(true);

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encoded");

        ApiResponse response =
                userService.changePassword(
                        1L,
                        request);

        assertEquals(
                "Password changed successfully",
                response.getMessage());
    }
}