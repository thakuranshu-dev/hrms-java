package com.hr.attendance.service;

import com.hr.attendance.dto.AttendanceResponse;

import java.util.List;

public interface AttendanceService {
  AttendanceResponse checkIn(Integer employeeId);

  AttendanceResponse checkOut(Integer EmployeeId);

  List<AttendanceResponse> getEmployeeAttendance(Integer employeeId);
}
