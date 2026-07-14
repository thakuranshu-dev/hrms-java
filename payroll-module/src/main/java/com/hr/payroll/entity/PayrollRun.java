package com.hr.payroll.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "payroll_runs")
public class PayrollRun {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Integer month;

  private Integer year;

  private LocalDateTime processedAt;

}
