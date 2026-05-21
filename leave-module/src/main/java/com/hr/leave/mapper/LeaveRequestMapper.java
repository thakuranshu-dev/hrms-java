package com.hr.leave.mapper;

import org.springframework.stereotype.Component;

import com.hr.leave.dto.LeaveRequestDto;
import com.hr.persistence.entity.LeaveRequest;

@Component
public class LeaveRequestMapper {
  /*
   * Convert LeaveRequest entity to LeaveRequestDto
   * This method will map the fields from the entity to the DTO and return the DTO
   * object.
   * 
   * @param entity the LeaveRequest entity to be converted
   * 
   * @return the corresponding LeaveRequestDto object
   */
  public LeaveRequestDto toDto(LeaveRequest entity) {
    if (entity == null)
      return null;

    LeaveRequestDto dto = new LeaveRequestDto();
    dto.setId(entity.getId());
    dto.setEmployeeId(entity.getEmployeeId());
    dto.setStartDate(entity.getStartDate());
    dto.setEndDate(entity.getEndDate());
    dto.setAppliedDate(entity.getAppliedDate());
    dto.setLeaveType(entity.getLeaveType());
    dto.setLeaveStatus(entity.getLeaveStatus());
    dto.setReason(entity.getReason());
    dto.setComment(entity.getComment());
    return dto;
  }

  /*
   * Convert LeaveRequestDto to LeaveRequest entity
   * This method will map the fields from the DTO to the entity and return the
   * entity object.
   * 
   * @param dto the LeaveRequestDto to be converted
   * 
   * @return the corresponding LeaveRequest entity object
   */
  public LeaveRequest toEntity(LeaveRequestDto dto) {
    if (dto == null)
      return null;
    
    LeaveRequest entity = new LeaveRequest();
    entity.setId(dto.getId());
    entity.setEmployeeId(dto.getEmployeeId());
    entity.setStartDate(dto.getStartDate());
    entity.setEndDate(dto.getEndDate());
    entity.setAppliedDate(dto.getAppliedDate());
    entity.setLeaveType(dto.getLeaveType());
    entity.setLeaveStatus(dto.getLeaveStatus());
    entity.setReason(dto.getReason());
    entity.setComment(dto.getComment());
    return entity;
  }
}
