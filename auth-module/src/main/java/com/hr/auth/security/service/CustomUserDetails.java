package com.hr.auth.security.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class CustomUserDetails implements UserDetails {
  private final Integer userId;
  private final Integer employeeId;
  private final String username;
  private final String password;
  private final Collection<? extends GrantedAuthority> authorities;
  private final boolean active;

  public CustomUserDetails(Integer userId, Integer employeeId, String username, String password,
      Collection<? extends GrantedAuthority> authorities, boolean active) {
    this.userId = userId;
    this.employeeId = employeeId;
    this.username = username;
    this.password = password;
    this.authorities = authorities;
    this.active = active;
  }

  public Integer getUserId() {
    return userId;
  }

  public Integer getEmployeeId() {
    return employeeId;
  }

  public Integer getId() {
    return employeeId;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return authorities;
  }

  @Override
  public String getPassword() {
    return password;
  }

  @Override
  public String getUsername() {
    return username;
  }

  @Override
  public boolean isAccountNonExpired() {
    return active;
  }

  @Override
  public boolean isAccountNonLocked() {
    return active;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return active;
  }

  @Override
  public boolean isEnabled() {
    return active;
  }
}