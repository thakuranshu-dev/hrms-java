package com.hr.persistence.entity;

import com.hr.common.enums.LeaveRequestType;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "leave_balance")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveBalance {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "employee_id", nullable = false)
  private Integer employeeId;

  @Enumerated(EnumType.STRING)
  @Column(name = "leave_type",  nullable = false)
  private LeaveRequestType leaveType;

  @Column(name = "year", nullable = false)
  private Integer year;

  @Column(name = "balance_days", nullable = false)
  private Integer balanceDays = 0;

  @Column(name = "used_days", nullable = false)
  private Integer usedDays = 0;

  @Column(name = "pending_days", nullable = false)
  private Integer pendingDays = 0;
}
