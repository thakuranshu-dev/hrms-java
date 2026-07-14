package com.hr.payroll.service;

import com.hr.payroll.entity.EmployeeSalaryStructure;
import com.hr.payroll.entity.PayrollRun;
import com.hr.payroll.entity.Payslip;
import com.hr.payroll.entity.SalaryComponent;
import com.hr.payroll.entity.SalaryComponentType;
import com.hr.payroll.repository.EmployeeSalaryStructureRepository;
import com.hr.payroll.repository.PaySlipRepository;
import com.hr.common.exception.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayrollService {
  private final EmployeeSalaryStructureRepository structureRepository;

  private final PaySlipRepository paySlipRepository;

  public Payslip generatePayslip(Integer employeeId, PayrollRun payrollRun){
    EmployeeSalaryStructure structure = structureRepository.findByEmployeeId(employeeId)
    .orElseThrow(()-> new ResourceNotFoundException("Salary structure not found"));

    double earnings = 0;
    double deductions = 0;

    for(SalaryComponent component : structure.getComponents()){
      if(component.getType() == SalaryComponentType.EARNING){
        earnings += component.getAmount();
      }
      else{
        deductions += component.getAmount();
      }
    }

    Payslip payslip = new Payslip();
    payslip.setEmployeeId(employeeId);
    payslip.setGrossSalary(earnings);
    payslip.setTotalDeduction(deductions);
    payslip.setGrossSalary(earnings - deductions);
    payslip.setPayrollRun(payrollRun);

    return paySlipRepository.save(payslip);
  }
}
