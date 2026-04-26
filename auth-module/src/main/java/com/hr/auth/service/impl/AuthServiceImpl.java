package com.hr.auth.service.impl;

import com.hr.auth.dto.AuthResponse;
import com.hr.auth.dto.LoginRequest;
import com.hr.auth.security.jwt.JwtService;
import com.hr.auth.security.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl {

  private final AuthenticationManager authManager;
  private final JwtService jwtService;
  private final CustomUserDetailsService userDetailsService;

  public AuthResponse login(LoginRequest request) {

    authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
            )
    );

    UserDetails user = userDetailsService.loadUserByUsername(request.getUsername());

    String token = jwtService.generateToken(user);

    return AuthResponse.builder()
            .token(token)
            .type("Bearer")
            .build();
  }
}
