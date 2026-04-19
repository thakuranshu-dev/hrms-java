package employee.service;

import employee.dto.EmployeeRequest;
import employee.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EmployeeService {
  public List<Employee> getEmployees();

  public Employee getEmployeeById(Integer id );

  public Employee getEmployeeByEmail(String email);

  public List<Employee> getEmployeeByName(String name);

  public Employee setEmployee(EmployeeRequest req);

  public Employee updateEmployee(Integer id, Employee emp);

  public Employee deleteEmployee(Integer id);
}
