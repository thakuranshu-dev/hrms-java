package com.hr.employee.service;

import com.hr.employee.dto.OrgNode;
import java.util.List;

public interface OrgChartService {
  List<OrgNode> getFullOrgTree();
  OrgNode setSubTree(Integer managerId);
  void moveEmployee(Integer employeeId, Integer newManagerId);
}
