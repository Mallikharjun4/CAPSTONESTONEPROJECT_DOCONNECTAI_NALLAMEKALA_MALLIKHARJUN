package com.doconnectai.service;

import com.doconnectai.dto.request.ChangePasswordRequest;
import com.doconnectai.dto.request.UpdateProfileRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.UserResponse;

public interface UserService {

    UserResponse getProfile(String email);

    UserResponse updateProfile(
            Long userId,
            UpdateProfileRequest request);

    ApiResponse changePassword(
            Long userId,
            ChangePasswordRequest request);
}