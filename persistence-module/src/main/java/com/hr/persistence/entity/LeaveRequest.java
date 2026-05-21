package com.hr.persistence.entity;

import java.time.LocalDate;

import com.hr.common.enums.LeaveRequestStatus;
import com.hr.common.enums.LeaveRequestType;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "leave_requests")
public class LeaveRequest {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column
  private Integer employeeId;

  @Column
  private LocalDate startDate;

  @Column
  private LocalDate endDate;

  @Column
  private LocalDate appliedDate;

  @Column
  @Enumerated(EnumType.STRING)
  private LeaveRequestType leaveType;

  @Column
  @Enumerated(EnumType.STRING)
  private LeaveRequestStatus leaveStatus;

  @Column
  private String reason;

  @Column
  private String comment;
}
