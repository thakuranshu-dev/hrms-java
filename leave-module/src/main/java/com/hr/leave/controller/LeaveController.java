package com.hr.leave.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hr.leave.dto.LeaveRequestDto;
import com.hr.leave.service.LeaveService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/leaves")
@RequiredArgsConstructor
public class LeaveController {
  private final LeaveService leaveService;

  @PostMapping("/apply")
  public ResponseEntity<LeaveRequestDto> applyLeave(@Valid @RequestBody LeaveRequestDto dto){
    LeaveRequestDto created = leaveService.applyLeave(dto);
    return ResponseEntity.status(HttpStatus.CREATED)
    .body(created);
  }

  @GetMapping("/{id}")
  public ResponseEntity<LeaveRequestDto> getById(@PathVariable Long id){
    return ResponseEntity.ok(leaveService.getLeaveRequestById(id));
  }

  @GetMapping("/my/{employeeId}")
  public ResponseEntity<List<LeaveRequestDto>> getByEmployeeId(@PathVariable Integer employeeId){
    return ResponseEntity.ok(leaveService.getLeaveRequestsByEmployeeId(employeeId));
  }

  @GetMapping
  public ResponseEntity<List<LeaveRequestDto>> getAll(){
    return ResponseEntity.ok(leaveService.getAllLeaveRequests());
  }

  @PutMapping("/{id}")
  public ResponseEntity<LeaveRequestDto> update(@PathVariable Long id, 
            @Valid @RequestBody LeaveRequestDto dto){
    return ResponseEntity.ok(leaveService.updateLeaveRequest(id, dto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){
    leaveService.deleteLeaveRequest(id);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{id}/approve")
  public ResponseEntity<LeaveRequestDto> approve(@PathVariable Long id,
            @RequestParam(required = false) String comment){
    return ResponseEntity.ok(leaveService.approveLeaveRequest(id, comment));
  }

  @PostMapping("/{id}/reject")
  public ResponseEntity<LeaveRequestDto> reject(@PathVariable Long id,
            @RequestParam(required = false) String comment){
    return ResponseEntity.ok(leaveService.rejectLeaveRequest(id, comment));
  }

  @PostMapping("/{id}/cancel")
  public ResponseEntity<LeaveRequestDto> cancel(@PathVariable Long id,
            @RequestParam(required = false) String comment){
    return ResponseEntity.ok(leaveService.cancelLeaveRequest(id, comment));
  }
}
