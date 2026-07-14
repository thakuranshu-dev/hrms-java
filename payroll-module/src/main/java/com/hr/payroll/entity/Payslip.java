package com.hr.payroll.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "payslips")
public class Payslip {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Integer employeeId;

  private Double grossSalary;

  private Double totalDeduction;

  private Double netSalary;

  @ManyToOne
  @JoinColumn(name = "payroll_run_id")
  private PayrollRun payrollRun;

}
