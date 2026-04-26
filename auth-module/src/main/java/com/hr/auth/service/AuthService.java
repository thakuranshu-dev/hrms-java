package com.hr.auth.service;

import com.hr.auth.dto.AuthResponse;
import com.hr.auth.dto.LoginRequest;

public interface AuthService {

  AuthResponse login(LoginRequest request);

}