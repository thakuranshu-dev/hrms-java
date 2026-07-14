package com.hr.payroll.controller;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hr.payroll.dto.GeneratePayslipRequest;
import com.hr.payroll.dto.PayslipResponseDto;
import com.hr.payroll.entity.PayrollRun;
import com.hr.payroll.entity.Payslip;
import com.hr.payroll.mapper.PayrollMapper;
import com.hr.payroll.service.PayrollService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/payroll")
@RequiredArgsConstructor
public class PayrollController {
  private final PayrollService payrollService;

  @PostMapping("/generate")
  public PayslipResponseDto generatePayslip(
    @RequestBody GeneratePayslipRequest request
  ){
    PayrollRun payrollRun = new PayrollRun();

    payrollRun.setMonth(request.getMonth());
    payrollRun.setYear(request.getYear());
    payrollRun.setProcessedAt(LocalDateTime.now());

    Payslip payslip = payrollService.generatePayslip(request.getEmployeeId(), payrollRun);

    return PayrollMapper.toDto(payslip);
  }
}
