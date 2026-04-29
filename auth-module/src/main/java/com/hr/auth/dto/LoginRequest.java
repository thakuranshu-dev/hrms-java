package com.hr.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
  @NotBlank(message = "Username id required")
  private String username;

  @NotBlank(message = "Password is required")
  private String password;
}
