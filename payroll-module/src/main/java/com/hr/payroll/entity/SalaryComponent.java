package com.hr.payroll.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="salary_components")
public class SalaryComponent {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String Name;

  @Enumerated(EnumType.STRING)
  private SalaryComponentType type;

  private Double amount;


}
