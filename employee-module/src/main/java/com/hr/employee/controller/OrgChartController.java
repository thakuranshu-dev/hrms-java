package com.hr.employee.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import java.util.List;

import com.hr.employee.dto.OrgNode;
import com.hr.employee.service.OrgChartService;


@RestController
@RequestMapping("/api/v1/orgchart")
@RequiredArgsConstructor
public class OrgChartController {
  private final OrgChartService orgChartService;

  @GetMapping("/")
  public List<OrgNode> getFullTree(){
    return orgChartService.getFullOrgTree();
  }

  @GetMapping("/{id}")
  public OrgNode subTree(@PathVariable Integer id){
    return orgChartService.setSubTree(id);
  }

  @GetMapping("/move")
  public void move(@RequestParam Integer id,
    @RequestParam(required = false) Integer newManagerId){
      orgChartService.moveEmployee(id, newManagerId);
    }
}
