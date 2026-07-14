package com.hr.payroll.mapper;

import com.hr.payroll.dto.PayslipResponseDto;
import com.hr.payroll.entity.Payslip;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public final class PayrollMapper {
  public static PayslipResponseDto toDto(Payslip payslip){
    PayslipResponseDto dto = new PayslipResponseDto();

    dto.setId(payslip.getId());
    dto.setEmployeeId(payslip.getEmployeeId());
    dto.setGrossSalary(payslip.getGrossSalary());
    dto.setTotalDeduction(payslip.getTotalDeduction());
    dto.setNetSalary(payslip.getNetSalary());
    dto.setMonth(payslip.getPayrollRun().getMonth());
    dto.setYear(payslip.getPayrollRun().getYear());

    return dto;
  }
}
