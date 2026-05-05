package com.hr.attendance.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class AttendanceResponse {
  private Integer employeeId;
  private LocalDate date;
  private LocalDateTime checkIn;
  private LocalDateTime checkOut;
  private Double workingHours;
  private String attendanceStatus;
}
