package com.hr.payroll.repository;

import com.hr.payroll.entity.Payslip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaySlipRepository extends JpaRepository<Payslip, Long> {
}
