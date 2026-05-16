package com.hr.employee.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrgNode {
  private Integer id;
  private String name;
  private String designation;
  private List<OrgNode> reports;
}
