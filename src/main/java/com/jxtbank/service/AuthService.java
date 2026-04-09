package com.jxtbank.service;

import com.jxtbank.dto.request.LoginRequest;
import com.jxtbank.dto.request.RegisterRequest;
import com.jxtbank.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}