package com.hr.auth.service.impl;

import com.hr.auth.dto.AuthResponse;
import com.hr.auth.dto.LoginRequest;
import com.hr.auth.dto.RegisterRequest;
import com.hr.auth.dto.RegisterResponse;
import com.hr.auth.security.jwt.JwtService;
import com.hr.auth.security.service.CustomUserDetailsService;
import com.hr.auth.service.AuthService;
import com.hr.persistence.entity.Role;
import com.hr.persistence.entity.User;
import com.hr.persistence.repository.RoleRepository;
import com.hr.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

  private final AuthenticationManager authManager;
  private final JwtService jwtService;
  private final CustomUserDetailsService userDetailsService;

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;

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

  @Override
  public RegisterResponse register(RegisterRequest request) {
    if (userRepository.findByUsername(request.getUsername()).isPresent()){
      throw new RuntimeException("User already exists!");
    }

    String roleName = "ROLE_"+ request.getRole().toUpperCase();
    Role role = roleRepository.findByName(roleName)
            .orElseThrow(()-> new RuntimeException("Role not found"));

    User user = new User();
    user.setUsername(request.getUsername());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    user.setIsActive(true);
    user.setRoles(Set.of(role));

    userRepository.save(user);

    return RegisterResponse.builder()
            .message("User registered successfully")
            .build();
  }
}
