package com.hr.attendance.service.impl;

import com.hr.attendance.dto.AttendanceResponse;
import com.hr.attendance.service.AttendanceService;
import com.hr.common.enums.AttendanceStatus;
import com.hr.common.exception.BadRequestException;
import com.hr.common.exception.ResourceNotFoundException;
import com.hr.persistence.entity.Attendance;
import com.hr.persistence.entity.Employee;
import com.hr.persistence.repository.AttendanceRepository;
import com.hr.persistence.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {
  private final AttendanceRepository attendanceRepository;
  private final EmployeeRepository employeeRepository;

  private final double FULL_DAY_HOURS = 8.0;
  private final double HALF_DAY_HOURS = 4.0;

  @Override
  public AttendanceResponse checkIn(Integer employeeId){
    Employee employee = employeeRepository.findById(employeeId)
            .orElseThrow(()->new ResourceNotFoundException("Employee not found"));

    LocalDate today = LocalDate.now();

    attendanceRepository.findByEmployeeIdAndDate(employeeId, today)
            .ifPresent(a ->{
              throw new BadRequestException("Already checked in today");
            });

    Attendance attendance = new Attendance();
    attendance.setEmployee(employee);
    attendance.setDate(today);
    attendance.setCheckIn(LocalDateTime.now());
    attendance.setAttendanceStatus(AttendanceStatus.PRESENT);

    attendanceRepository.save(attendance);

    return mapToResponse(attendance);
  }

  @Override
  public AttendanceResponse checkOut(Integer employeeId){
    LocalDate today = LocalDate.now();
    Attendance attendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, today)
            .orElseThrow(()->new ResourceNotFoundException("Check-in not found for today"));

    if (attendance.getCheckOut() != null){
      throw new BadRequestException("Already checked out");
    }

    // if (attendance.getCheckOut().isBefore(attendance.getCheckIn())) {
    //   throw new RuntimeException("Invalid checkout time");
    // }

    attendance.setCheckOut(LocalDateTime.now());

    /// Working hour calculation... imp
    Duration duration = Duration.between(
            attendance.getCheckIn(),
            attendance.getCheckOut()
    );

    attendance.setWorkingHours(duration.toMinutes()/60.0);

    /// Half-day or full-day status
    if(duration.toHours() >= FULL_DAY_HOURS){
      attendance.setAttendanceStatus(AttendanceStatus.PRESENT);
    } else if(duration.toHours() >= HALF_DAY_HOURS){
      attendance.setAttendanceStatus(AttendanceStatus.HALF_DAY);
    }else{
      attendance.setAttendanceStatus(AttendanceStatus.ABSENT);
    }
    
    attendanceRepository.save(attendance);

    return mapToResponse(attendance);
  }

  @Override
  public List<AttendanceResponse> getEmployeeAttendance(Integer employeeId){
    return attendanceRepository.findByEmployeeId(employeeId)
            .stream()
            .map(this::mapToResponse)
            .toList();
  }

  private AttendanceResponse mapToResponse(Attendance a){
    return AttendanceResponse.builder()
            .employeeId(a.getEmployee().getId())
            .date(a.getDate())
            .checkIn(a.getCheckIn())
            .checkOut(a.getCheckOut())
            .workingHours(a.getWorkingHours())
            .attendanceStatus(a.getAttendanceStatus() != null ?
                    a.getAttendanceStatus().name() : null)
            .build();
  }
}
