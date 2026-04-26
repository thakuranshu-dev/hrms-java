package com.hr.persistence.repository;

import com.hr.persistence.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
  List<Employee> findByFirstName(String firstName);

  Optional<Employee> findByEmail(String email);
}
