package com.hr.payroll.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="employee_salary_structure")
public class EmployeeSalaryStructure {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Integer employeeId;

  @ManyToMany
  @JoinTable(name = "employee_salary_component_mapping",
    joinColumns = @JoinColumn(name = "salary_structure_id"),
  inverseJoinColumns = @JoinColumn(name = "salary_component_id"))
  private List<SalaryComponent> components;

}
