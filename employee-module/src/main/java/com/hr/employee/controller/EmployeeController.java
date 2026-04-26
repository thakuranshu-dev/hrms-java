package com.hr.employee.controller;

import com.hr.employee.dto.EmployeeRequest;
import com.hr.employee.dto.EmployeeResponse;
import com.hr.persistence.entity.Employee;
import com.hr.employee.mapper.EmployeeMapper;
import com.hr.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
  @Autowired
  private final EmployeeService employeeService;

  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @GetMapping
//  public String hello() {
//    return "Hello from HR Management Platform";
//  }
  public ResponseEntity<List<EmployeeResponse>> getEmployees(){
    List<Employee> employees = employeeService.getEmployees();
    List<EmployeeResponse> employeeResponses = employees.stream()
            .map(EmployeeMapper::toDTO)
            .toList();

    return ResponseEntity.ok(employeeResponses);
  }

  @PostMapping
  public ResponseEntity<EmployeeResponse> createEmployee(
          @Valid @RequestBody EmployeeRequest request ){
    Employee employee = employeeService.setEmployee(request);
    EmployeeResponse response = EmployeeMapper.toDTO(employee);

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<EmployeeResponse> getEmployeeById(
          @PathVariable Integer id ){
    Employee employee = employeeService.getEmployeeById(id);

    return ResponseEntity.ok(EmployeeMapper.toDTO(employee));
  }
}
