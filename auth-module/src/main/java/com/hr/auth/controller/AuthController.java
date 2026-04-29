package com.hr.auth.controller;

import com.hr.auth.dto.AuthResponse;
import com.hr.auth.dto.LoginRequest;
import com.hr.auth.dto.RegisterRequest;
import com.hr.auth.dto.RegisterResponse;
import com.hr.auth.service.impl.AuthServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthServiceImpl authService;

  @PostMapping("/login")
  public AuthResponse login(
          @Valid @RequestBody LoginRequest request) {
    System.out.println("LOGIN hit");
    return authService.login(request);
  }

  @PostMapping("register")
  public ResponseEntity<RegisterResponse> register(
          @Valid @RequestBody RegisterRequest request ){
    return ResponseEntity.ok(authService.register(request));
  }
}