package com.hr.employee.service.impl;

import com.hr.employee.dto.OrgNode;
import com.hr.employee.service.OrgChartService;
import com.hr.persistence.entity.Employee;
import com.hr.persistence.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.*;

@Service
@RequiredArgsConstructor
public class OrgChartServiceImpl implements OrgChartService{
  private final EmployeeRepository repo;

  @Override
  public List<OrgNode> getFullOrgTree() {
    List<Employee> allEmployees = repo.findAll();
    Map<Integer, OrgNode> map =new HashMap<>();
    allEmployees.forEach(emp -> {
      OrgNode node = new OrgNode();
      node.setId(emp.getId());
      node.setName(emp.getFirstName());
      node.setDesignation(emp.getDesignation()!= null ?
        emp.getDesignation().getTitle(): "N/A");
      node.setReports(new ArrayList<>());
      map.put(emp.getId(), node);
    });

    List<OrgNode> roots = new ArrayList<>();
    for(Employee emp : allEmployees){
      OrgNode node = map.get(emp.getId());
      if(emp.getManager() != null){
        OrgNode parent = map.get(emp.getManager().getId());
        if(parent != null) 
          parent.getReports().add(node);
      } 
      else{
        roots.add(node);
      }
    }
    return roots;
  }

  @Override
  public OrgNode setSubTree(Integer managerId){
    return getFullOrgTree().stream()
      .flatMap(this::flatten)
      .filter(node -> node.getId().equals(managerId))
      .findFirst()
      .orElse(null);
  }

  private Stream<OrgNode> flatten(OrgNode root){
    return Stream.concat(
      Stream.of(root),
      root.getReports()
        .stream().flatMap(this::flatten)
    );
  }

  @Override
  @Transactional
  public void moveEmployee(Integer employeeId, Integer newManagerId){
    if(employeeId.equals(newManagerId))
      throw new IllegalArgumentException("Employee cannot be their own manager");

    Employee emp = repo.findById(employeeId).orElseThrow();
    Employee mgr = newManagerId == null ? null : repo.findById(newManagerId).orElseThrow();

    if(mgr != null){
      Employee current = mgr;
      while(current != null){
        if(current.getId().equals(employeeId))
          throw new IllegalArgumentException("Cannot move employee under their own subtree");
        current = current.getManager();
      }
    }
    emp.setManager(mgr);
    repo.save(emp);
  }
}
