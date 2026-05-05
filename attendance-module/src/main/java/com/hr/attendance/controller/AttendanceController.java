package com.hr.attendance.controller;

import com.hr.attendance.dto.AttendanceResponse;
import com.hr.attendance.service.AttendanceService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hr.common.exception.AuthException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
@RequiredArgsConstructor
public class AttendanceController {
  private final AttendanceService attendanceService;

  @GetMapping("/")
  public ResponseEntity<String> hello() {
    return ResponseEntity.ok("Attendance API is running");
  }

  @PreAuthorize("hasAnyRole('ADMIN','HR') or (hasRole('EMPLOYEE')and @securityService.isSelf(authentication, #empId))")
  @PostMapping("/checkin/{empId}")
  public AttendanceResponse checkIn(@PathVariable Integer empId){
    System.out.println("Check In Hit");
    return attendanceService.checkIn(empId);
  }

  @PreAuthorize("hasAnyRole('ADMIN','HR') or (hasRole('EMPLOYEE') and @securityService.isSelf(authentication, #empId))")
  @PostMapping("/checkout/{empId}")
  public AttendanceResponse checkOut(@PathVariable Integer empId){
    System.out.println("Check Out Hit");
    return attendanceService.checkOut(empId);
  }

  @PreAuthorize("hasAnyRole('ADMIN','HR') or (hasRole('EMPLOYEE') and @securityService.isSelf(authentication, #empId))")
  @GetMapping("/{empId}")
  public List<AttendanceResponse> getAttendance(@PathVariable Integer empId){
    System.out.println("Listing Attendance of: "+empId);
    return attendanceService.getEmployeeAttendance(empId);
  }

}
