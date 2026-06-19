package com.doconnectai.service;

import com.doconnectai.dto.request.LoginRequest;
import com.doconnectai.dto.request.RegisterRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.AuthResponse;

public interface AuthService {

    ApiResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}