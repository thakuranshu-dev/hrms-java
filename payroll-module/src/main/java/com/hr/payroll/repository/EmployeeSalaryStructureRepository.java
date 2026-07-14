package com.hr.payroll.repository;

import com.hr.payroll.entity.EmployeeSalaryStructure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeSalaryStructureRepository extends JpaRepository<EmployeeSalaryStructure, Long> {
  Optional<EmployeeSalaryStructure> findByEmployeeId(Integer employeeId);
}
