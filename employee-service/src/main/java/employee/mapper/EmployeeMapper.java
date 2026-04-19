package employee.mapper;

import employee.dto.EmployeeResponse;
import employee.entity.Employee;

public class EmployeeMapper {
  public static EmployeeResponse toDTO(Employee entity){
    EmployeeResponse dto = new EmployeeResponse();
    dto.setEmployeeId(entity.getEmpId());
    dto.setFirstName(entity.getFirstName());
    dto.setLastName(entity.getLastName());
    dto.setEmail(entity.getEmail());
    dto.setDob(entity.getDob());
    dto.setDoj(entity.getDoj());
    return dto;
  }

  public static Employee toEntity(EmployeeResponse dto){
    Employee entity = new Employee();
    entity.setEmpId(dto.getEmployeeId());
    entity.setFirstName(dto.getFirstName());
    entity.setLastName(dto.getLastName());
    entity.setEmail(dto.getEmail());
    entity.setDob(dto.getDob());
    entity.setDoj(dto.getDoj());
    return entity;
  }
}

