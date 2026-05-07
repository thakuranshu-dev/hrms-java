package com.hr.auth.security.service;

import com.hr.persistence.entity.User;
import com.hr.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepo;

  @Override
  public UserDetails loadUserByUsername(String username)
      throws UsernameNotFoundException {

    User user = userRepo.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    var authorities = user.getRoles().stream()
      .map(r->{
        String name = r.getName();
        return name.startsWith("ROLE_") ? name : "ROLE_" + name;
      })
      .map(SimpleGrantedAuthority::new)
      .collect(Collectors.toList());

    Integer employeeId = user.getEmployee() != null ? user.getEmployee().getId() : null;

    boolean active = user.getIsActive() == null ? true : user.getIsActive();

    return new CustomUserDetails(
      user.getId(),
      employeeId,
      user.getUsername(),
      user.getPassword(),
      authorities,
      active
    );
    
  }
}