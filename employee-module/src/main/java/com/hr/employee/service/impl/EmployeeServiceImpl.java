package com.hr.employee.service.impl;

import com.hr.employee.dto.EmployeeRequest;
import com.hr.persistence.entity.Employee;
import com.hr.persistence.repository.EmployeeRepository;
import com.hr.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
  @Autowired
  private EmployeeRepository employeeRepository;

  public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }

  @Override
  public List<Employee> getEmployees() {
    return employeeRepository.findAll();
  }

  @Override
  public Employee getEmployeeById(Integer id) {
    return employeeRepository.findById(id)
            .orElseThrow(()->new RuntimeException("Employee Not Found With ID: "+ id));
  }

  @Override
  public Employee getEmployeeByEmail(String email) {
    return employeeRepository.findByEmail(email)
            .orElseThrow(()-> new RuntimeException("Employee Not Found With Email: "+ email));
  }

  @Override
  public List<Employee> getEmployeeByName(String name) {
    return employeeRepository.findByFirstName(name);
  }

  @Override
  public Employee setEmployee(EmployeeRequest request) {
    Employee employee = new Employee();
    employee.setFirstName(request.getFirstName());
    employee.setLastName(request.getLastName());
    employee.setEmail(request.getEmail());
    employee.setDob(request.getDob());
    employee.setDoj(request.getDoj());

    return employeeRepository.save(employee);
  }

  @Override
  public Employee updateEmployee(Integer id, Employee emp) {
    return null;
  }

  @Override
  public Employee deleteEmployee(Integer id) {
    return null;
  }
}
