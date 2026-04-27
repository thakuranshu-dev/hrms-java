package com.hr.auth.service;

import com.hr.auth.dto.AuthResponse;
import com.hr.auth.dto.LoginRequest;
import com.hr.auth.dto.RegisterRequest;
import com.hr.auth.dto.RegisterResponse;

public interface AuthService {

  AuthResponse login(LoginRequest request);

  RegisterResponse register(RegisterRequest request);

}