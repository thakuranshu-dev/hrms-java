package com.hr.payroll.repository;

import com.hr.payroll.entity.SalaryComponent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaryComponentRepository extends JpaRepository<SalaryComponent, Long> {
}
