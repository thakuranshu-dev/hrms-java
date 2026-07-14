package com.hr.payroll.dto;

import lombok.Data;

@Data
public class PayslipResponseDto {
  private Long id;
  private Integer employeeId;

  private Double grossSalary;
  private Double totalDeduction;
  private Double netSalary;

  private Integer month;
  private Integer year;
}
