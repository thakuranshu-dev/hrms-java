package com.hr.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponse {
  private Integer employeeId;

  private String firstName;

  private String lastName;

  private String email;

  private Date dob;

  private Date doj;

  private String status;
}
