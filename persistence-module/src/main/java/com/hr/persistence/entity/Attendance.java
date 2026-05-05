package com.hr.persistence.entity;

import com.hr.common.enums.AttendanceStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name="attendance")
public class Attendance {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "employee_id", nullable = false)
  private Employee employee;

  private LocalDate date;

  private LocalDateTime checkIn;
  private LocalDateTime checkOut;

  private Double workingHours;

  @Enumerated(EnumType.STRING)
  private AttendanceStatus attendanceStatus;
}
