package com.hr.employee.mapper;

import com.hr.common.enums.EmployeeStatus;
import com.hr.employee.dto.EmployeeResponse;
import com.hr.persistence.entity.Employee;

public class EmployeeMapper {
  public static EmployeeResponse toDTO(Employee entity){
    EmployeeResponse dto = new EmployeeResponse();
    dto.setEmployeeId(entity.getEmpId());
    dto.setFirstName(entity.getFirstName());
    dto.setLastName(entity.getLastName());
    dto.setEmail(entity.getEmail());
    dto.setDob(entity.getDob());
    dto.setDoj(entity.getDoj());
    dto.setStatus(entity.getStatus().toString());
//    dto.setStatus(entity.getStatus() != null ?
//            EmployeeStatus.valueOf(entity.getStatus().toUpperCase()) :
//            EmployeeStatus.ACTIVE);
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
    entity.setStatus(dto.getStatus() != null ?
            EmployeeStatus.valueOf(dto.getStatus().toUpperCase()) :
            EmployeeStatus.ACTIVE);
    return entity;
  }
}

