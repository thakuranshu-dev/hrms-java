package com.hr.leave.service.impl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hr.common.enums.LeaveRequestStatus;
import com.hr.common.enums.LeaveRequestType;
import com.hr.common.exception.BadRequestException;
import com.hr.common.exception.ResourceNotFoundException;
import com.hr.leave.dto.LeaveRequestDto;
import com.hr.leave.mapper.LeaveRequestMapper;
import com.hr.leave.service.LeaveService;
import com.hr.persistence.entity.LeaveBalance;
import com.hr.persistence.entity.LeaveRequest;
import com.hr.persistence.repository.LeaveBalanceRepository;
import com.hr.persistence.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {
  private final LeaveRepository leaveRepository;
  private final LeaveBalanceRepository leaveBalanceRepository;
  private final LeaveRequestMapper leaveRequestMapper;
  private final int defaultAnnualAllocation = 30; // Default annual leave allocation, can be made configurable

  private int calculateDaysInclusive(LocalDate start, LocalDate end) {
    if (start == null || end == null)
      return 0;
    return (int) ChronoUnit.DAYS.between(start, end) + 1; // +1 to include both start and end dates
  }

  @Override
  @Transactional
  public LeaveRequestDto applyLeave(LeaveRequestDto leaveRequestDto) {
    if (leaveRequestDto.getStartDate() == null || leaveRequestDto.getEndDate() == null) {
      throw new BadRequestException("Start date and end date must be provided");
    }

    if (leaveRequestDto.getEndDate().isBefore(leaveRequestDto.getStartDate())) {
      throw new BadRequestException("End date cannot be before start date");
    }

    int requestedDays = calculateDaysInclusive(leaveRequestDto.getStartDate(), leaveRequestDto.getEndDate());

    LeaveRequestType type = leaveRequestDto.getLeaveType();
    Integer empId = leaveRequestDto.getEmployeeId();
    int year = leaveRequestDto.getStartDate().getYear();

    if(type != LeaveRequestType.UNPAID){
      LeaveBalance balance = leaveBalanceRepository.findForUpdate(empId, type, year)
      .orElseGet(()->{
        LeaveBalance newBalance = new LeaveBalance();
        newBalance.setEmployeeId(empId);
        newBalance.setLeaveType(type);
        newBalance.setYear(year);
        newBalance.setBalanceDays(defaultAnnualAllocation);
        newBalance.setUsedDays(0);
        newBalance.setPendingDays(0);
        return newBalance;
      });

      int availableDays = balance.getBalanceDays() - balance.getPendingDays();
      if(availableDays < requestedDays) {
        throw new BadRequestException("You don't have sufficient leave days available. Available days: " + availableDays);
      }

      balance.setPendingDays(balance.getPendingDays()+requestedDays);
      leaveBalanceRepository.save(balance);
    }

    LeaveRequest entity = leaveRequestMapper.toEntity(leaveRequestDto);
    entity.setAppliedDate(LocalDate.now());
    entity.setLeaveStatus(LeaveRequestStatus.PENDING);
    LeaveRequest saved = leaveRepository.save(entity);
    return leaveRequestMapper.toDto(saved);
  }

  @Override
  public LeaveRequestDto getLeaveRequestById(Long id) {
    LeaveRequest lr = leaveRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Leave Request not found with id: " + id));
    return leaveRequestMapper.toDto(lr);
  }

  @Override
  public LeaveRequestDto updateLeaveRequest(Long id, LeaveRequestDto leaveRequestDto) {
    LeaveRequest existing = leaveRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));

    if (existing.getLeaveStatus() != LeaveRequestStatus.PENDING) {
      throw new BadRequestException("Only pending leave requests can be updated");
    }

    // Calculate the number of days in the existing request before updating, to adjust the leave balance if needed
    int oldRequestDays = calculateDaysInclusive(existing.getStartDate(), existing.getEndDate());
    LeaveRequestType oldReqtype = existing.getLeaveType();
    Integer empId = existing.getEmployeeId();
    int year = existing.getStartDate().getYear();

    if (leaveRequestDto.getEmployeeId() != null)
      existing.setEmployeeId(leaveRequestDto.getEmployeeId());
    if (leaveRequestDto.getStartDate() != null)
      existing.setStartDate(leaveRequestDto.getStartDate());
    if (leaveRequestDto.getEndDate() != null)
      existing.setEndDate(leaveRequestDto.getEndDate());
    if (leaveRequestDto.getLeaveType() != null)
      existing.setLeaveType(leaveRequestDto.getLeaveType());
    if (leaveRequestDto.getLeaveStatus() != null)
      existing.setLeaveStatus(leaveRequestDto.getLeaveStatus());
    if (leaveRequestDto.getReason() != null)
      existing.setReason(leaveRequestDto.getReason());
    if (leaveRequestDto.getComment() != null)
      existing.setComment(leaveRequestDto.getComment());

    // If leave type or dates are updated, check and adjust the leave balance
    int newRequestDays = calculateDaysInclusive(existing.getStartDate(), existing.getEndDate());
    LeaveRequestType newReqType = existing.getLeaveType();
    int newYear = existing.getStartDate().getYear();

    if(oldReqtype != LeaveRequestType.UNPAID){
      LeaveBalance oldBalance = leaveBalanceRepository
      .findByEmployeeIdAndLeaveTypeAndYear(empId, oldReqtype, year)
      .orElse(null);
      
      if(oldBalance != null){
        oldBalance.setPendingDays(Math.max(0, oldBalance.getPendingDays()-oldRequestDays));
        leaveBalanceRepository.save(oldBalance);
      }
    }

    if(newReqType != LeaveRequestType.UNPAID){
      LeaveBalance newBalance = leaveBalanceRepository.findForUpdate(empId, newReqType, empId)
      .orElseGet(()->{
        LeaveBalance nb = new LeaveBalance();
        nb.setEmployeeId(empId);
        nb.setLeaveType(newReqType);
        nb.setYear(newYear);
        nb.setBalanceDays(defaultAnnualAllocation);
        nb.setPendingDays(0);
        nb.setUsedDays(0);
        return nb;
      });

      int availableDays = newBalance.getBalanceDays() - newBalance.getPendingDays();
      if(availableDays < newRequestDays){
        throw new BadRequestException("You don't have sufficient leave days available for the updated request. Available days: " + availableDays);
      }
      newBalance.setPendingDays(newBalance.getPendingDays()+newRequestDays);
      leaveBalanceRepository.save(newBalance);
    }

    LeaveRequest saved = leaveRepository.save(existing);
    return leaveRequestMapper.toDto(saved);
  }

  @Override
  @Transactional
  public void deleteLeaveRequest(Long id) {
    LeaveRequest existing = leaveRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));
    
    if (existing.getLeaveStatus() != LeaveRequestStatus.PENDING) {
      throw new BadRequestException("Only pending leave requests can be deleted");
    }
    
    if(existing.getLeaveType() != LeaveRequestType.UNPAID){
      int days = calculateDaysInclusive(existing.getStartDate(), existing.getEndDate());
      LeaveBalance balance = leaveBalanceRepository.findForUpdate(existing.getEmployeeId(), existing.getLeaveType(), existing.getStartDate().getYear())
      .orElse(null);
      if(balance != null){
        balance.setPendingDays(Math.max(0, balance.getPendingDays()-days));
        leaveBalanceRepository.save(balance);
      }
    }
    leaveRepository.deleteById(id);
  }

  @Override
  public List<LeaveRequestDto> getAllLeaveRequests() {
    return leaveRepository.findAll().stream()
        .map(leaveRequestMapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public List<LeaveRequestDto> getLeaveRequestsByEmployeeId(Integer employeeId) {
    return leaveRepository.findAll().stream()
        .filter(lr -> lr.getEmployeeId() != null && lr.getEmployeeId().equals(employeeId))
        .map(leaveRequestMapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional
  public LeaveRequestDto approveLeaveRequest(Long id, String comment) {
    LeaveRequest existing = leaveRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));

    if (existing.getLeaveStatus() != LeaveRequestStatus.PENDING) {
      throw new BadRequestException("Only pending leave requests can be approved");
    }

    int days = calculateDaysInclusive(existing.getStartDate(), existing.getEndDate());
    LeaveRequestType type = existing.getLeaveType();
    Integer empId = existing.getEmployeeId();
    int year = existing.getStartDate().getYear();

    if(type != LeaveRequestType.UNPAID){
      LeaveBalance balance = leaveBalanceRepository.findForUpdate(empId, type, year)
      .orElseThrow(()-> new ResourceNotFoundException("Leave Balance not found"));

      if(balance.getPendingDays() < days){
        int avail = balance.getBalanceDays();
        if(avail < days)
          throw new BadRequestException("Insifficient leave balance at approval time");
      }

      balance.setPendingDays(Math.max(0, balance.getPendingDays() + days));
      balance.setUsedDays(balance.getUsedDays()+days);
      balance.setBalanceDays(Math.max(0, balance.getBalanceDays()-days));
      leaveBalanceRepository.save(balance);
    }

    existing.setLeaveStatus(LeaveRequestStatus.APPROVED);
    existing.setComment(comment);
    LeaveRequest saved = leaveRepository.save(existing);
    return leaveRequestMapper.toDto(saved);
  }

  @Override
  @Transactional
  public LeaveRequestDto rejectLeaveRequest(Long id, String comment) {
    LeaveRequest existing = leaveRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));

    if (existing.getLeaveStatus() != LeaveRequestStatus.PENDING) {
      throw new BadRequestException("Only pending leave requests can be rejected");
    }

    int days = calculateDaysInclusive(existing.getStartDate(), existing.getEndDate());
    if(existing.getLeaveType() != LeaveRequestType.UNPAID){
      LeaveBalance balance = leaveBalanceRepository.findForUpdate(existing.getEmployeeId(), existing.getLeaveType(), existing.getStartDate().getYear())
        .orElse(null);
      if(balance != null){
        balance.setPendingDays(Math.max(0, balance.getPendingDays() - days));
        leaveBalanceRepository.save(balance);
      }
    }

    existing.setLeaveStatus(LeaveRequestStatus.REJECTED);
    existing.setComment(comment);
    LeaveRequest saved = leaveRepository.save(existing);
    return leaveRequestMapper.toDto(saved);
  }

  @Override
  @Transactional
  public LeaveRequestDto cancelLeaveRequest(Long id, String comment) {
    LeaveRequest existing = leaveRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));

    if (existing.getLeaveStatus() != LeaveRequestStatus.APPROVED) {
      throw new BadRequestException("Only approved leave requests can be cancelled");
    }

    int days = calculateDaysInclusive(existing.getStartDate(), existing.getEndDate());
    if(existing.getLeaveType() != LeaveRequestType.UNPAID){
      LeaveBalance balance = leaveBalanceRepository.findForUpdate(existing.getEmployeeId(), existing.getLeaveType(), existing.getStartDate().getYear())
        .orElse(null);
      if(balance != null){
        balance.setUsedDays(Math.max(0, balance.getUsedDays() - days));
        balance.setBalanceDays(balance.getBalanceDays() + days);
        leaveBalanceRepository.save(balance);
      }
    }

    existing.setLeaveStatus(LeaveRequestStatus.CANCELLED);
    existing.setComment(comment);
    LeaveRequest saved = leaveRepository.save(existing);
    return leaveRequestMapper.toDto(saved);
  }
}