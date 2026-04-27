package com.hr.employee.service;

import com.hr.employee.dto.EmployeeRequest;
import com.hr.persistence.entity.Employee;
import jakarta.validation.Valid;

import java.util.List;

public interface EmployeeService {
  public List<Employee> getEmployees();

  public Employee getEmployeeById(Integer id );

  public Employee getEmployeeByEmail(String email);

  public List<Employee> getEmployeeByName(String name);

  public Employee setEmployee(EmployeeRequest req);

  public Employee updateEmployee(Integer id, EmployeeRequest emp);

  public void deleteEmployee(Integer id);
}
