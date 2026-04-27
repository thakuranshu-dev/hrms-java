package com.hr.auth.security.service;

import com.hr.persistence.entity.User;
import com.hr.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class    CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepo;

  @Override
  public UserDetails loadUserByUsername(String username)
          throws UsernameNotFoundException {

    User user = userRepo.findByUsername(username)
            .orElseThrow(() ->
                    new UsernameNotFoundException("User not found"));

    // ✅ IMPORTANT: convert entity → Spring Security User
    return org.springframework.security.core.userdetails.User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .authorities(
                    user.getRoles().stream()
                            .map(role -> role.getName())
                            .toArray(String[]::new)
            )
            .build();
  }
}