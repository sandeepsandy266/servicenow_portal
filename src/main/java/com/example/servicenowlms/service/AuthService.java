package com.example.servicenowlms.service;

import com.example.servicenowlms.dto.auth.LoginRequest;
import com.example.servicenowlms.dto.auth.LoginResponse;
import com.example.servicenowlms.dto.auth.RegisterRequest;
import com.example.servicenowlms.dto.auth.ForgotPasswordRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);

    void register(RegisterRequest request);

    void forgotPasswordByEmail(ForgotPasswordRequest request);
}
