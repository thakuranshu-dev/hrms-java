package com.hr.persistence.repository;

import com.hr.persistence.entity.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
  List<Employee> findByFirstName(String firstName);

  Optional<Employee> findByEmail(String email);

  List<Employee> findByManagerId(Integer managerId);
  @Query("SELECT e FROM Employee e left join fetch e.manager where e.id in :ids")
  List<Employee> findAllWithManagerByIds(List<Integer> ids);
}
