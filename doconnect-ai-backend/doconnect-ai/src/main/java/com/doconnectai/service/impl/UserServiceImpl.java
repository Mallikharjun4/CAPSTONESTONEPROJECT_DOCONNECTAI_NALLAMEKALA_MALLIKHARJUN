package com.doconnectai.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.doconnectai.dto.request.ChangePasswordRequest;
import com.doconnectai.dto.request.UpdateProfileRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.UserResponse;
import com.doconnectai.entity.User;
import com.doconnectai.repository.UserRepository;
import com.doconnectai.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse getProfile(String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .reputation(user.getReputation())
                .build();
    }

    @Override
    public UserResponse updateProfile(
            Long userId,
            UpdateProfileRequest request) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .reputation(user.getReputation())
                .build();
    }

    @Override
    public ApiResponse changePassword(
            Long userId,
            ChangePasswordRequest request) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                request.getOldPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Old password is incorrect");
        }

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        userRepository.save(user);

        return new ApiResponse(
                "Password changed successfully");
    }
}