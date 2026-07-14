package com.hr.payroll.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class GeneratePayslipRequest {

  @NotNull(message = "Employee Id is required")
  @Positive(message = "Employee Id must be a positive integer")
  private Integer employeeId;

  @NotNull(message = "Year is required")
  @Min(value = 2000, message = "Year must be >= 2000")
  @Max(value = 2100, message = "Year must be <= 2100")
  private Integer year;

  @NotNull(message = "Month is required")
  @Min(value = 1, message = "Month must be between 1 and 12")
  @Max(value = 12, message = "Month must be between 1 and 12")
  private Integer month;
}
