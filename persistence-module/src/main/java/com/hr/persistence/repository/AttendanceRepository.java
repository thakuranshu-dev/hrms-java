package com.hr.persistence.repository;

import com.hr.persistence.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {

  Optional<Attendance> findByEmployeeIdAndDate(Integer employeeId, LocalDate date);

  List<Attendance> findByEmployeeId(Integer employeeId);
}
