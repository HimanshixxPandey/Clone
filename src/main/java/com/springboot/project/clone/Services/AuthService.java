package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Auth.AuthResponse;
import com.springboot.project.clone.Dto.Auth.LoginRequest;
import com.springboot.project.clone.Dto.Auth.SignUpRequest;

public interface AuthService {
    AuthResponse sign();

    AuthResponse signUp(SignUpRequest request);

    AuthResponse logIn(LoginRequest request);
}
