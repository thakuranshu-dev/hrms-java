package com.hr.employee.dto;

import com.hr.common.enums.EmployeeStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class EmployeeRequest {
  @NotBlank(message = "First name is required")
  private String firstName;

  @NotBlank(message = "Last Name is required")
  private String lastName;

  @Email(message = "Invalid email")
  @NotBlank(message = "Email is required")
  private String email;

  @NotNull(message = "Date of Birth is required")
  private Date dob;

  @NotNull(message = "Date of Joining is required")
  private Date doj;

  private EmployeeStatus status;
}
