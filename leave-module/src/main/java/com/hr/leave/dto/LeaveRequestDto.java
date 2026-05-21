package com.hr.leave.dto;

import java.time.LocalDate;

import com.hr.common.enums.LeaveRequestStatus;
import com.hr.common.enums.LeaveRequestType;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LeaveRequestDto {
  public Long id;
  
  @NotNull(message = "Employee ID cannot be null")
  public Integer employeeId;

  @NotNull(message = "Start date cannot be null")
  @FutureOrPresent(message = "Start date must be in the present or future")
  public LocalDate startDate;

  @NotNull(message = "End date cannot be null")
  @Future(message = "End date must be in the future")
  public LocalDate endDate;

  
  public LocalDate appliedDate;

  @Size(max = 500, message = "Reason cannot exceed 500 characters")
  public String reason;

  @NotNull(message = "Leave type cannot be null")
  public LeaveRequestType leaveType;

  public LeaveRequestStatus leaveStatus;
  
  public String comment;
}
