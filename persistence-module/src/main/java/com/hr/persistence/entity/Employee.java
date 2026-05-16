package com.hr.persistence.entity;

import com.hr.common.enums.EmployeeStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="employees")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Employee {
  @Column(name = "employee_id")
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column
  private String firstName;

  @Column
  private String lastName;

  @Column
  private String email;

  @Column
  private Date dob;

  @Column
  private Date doj;

  @ManyToOne
  @JoinColumn(name = "designation_id")
  private Designation designation;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private EmployeeStatus status = EmployeeStatus.ACTIVE;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "manager_id")
  private Employee manager;

  @OneToMany(mappedBy = "manager", fetch = FetchType.LAZY)
  private Set<Employee> subordinates = new HashSet<>();
}
