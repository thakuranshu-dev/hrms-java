package com.hr.leave.service;

import java.util.List;

import com.hr.leave.dto.LeaveRequestDto;

public interface LeaveService {
  /*
  * Creates a new leave request based on the provided LeaveRequestDto.
  * @param leaveRequestDto The data transfer object containing the details of the leave request to be created.
  * @return The created LeaveRequestDto with the generated ID and any additional information filled in by the service.
  */
  LeaveRequestDto applyLeave(LeaveRequestDto leaveRequestDto);

  /*
  * Retrieves a leave request by its unique identifier.
  * @param id The unique identifier of the leave request to be retrieved.
  * @return The LeaveRequestDto corresponding to the provided ID.
  * @throws ResourceNotFoundException if no leave request is found with the given ID.
  */
  LeaveRequestDto getLeaveRequestById(Long id);

  /*
  * Updates an existing leave request with the provided details in the LeaveRequestDto.
  * @param id The unique identifier of the leave request to be updated.
  * @param leaveRequestDto The data transfer object containing the updated details of the leave request.
  * @return The updated LeaveRequestDto reflecting the changes made to the leave request.
  * @throws ResourceNotFoundException if no leave request is found with the given ID.
  */
  LeaveRequestDto updateLeaveRequest(Long id, LeaveRequestDto leaveRequestDto);

  /*
  * Deletes a leave request identified by its unique ID.
  * @param id The unique identifier of the leave request to be deleted.
  * @throws ResourceNotFoundException if no leave request is found with the given ID.
  * @throws BadRequestException if the leave request is not in a pending state and cannot be deleted.
  */
  void deleteLeaveRequest(Long id);

  /*
  * Retrieves all leave requests in the system.
  * @return A list of LeaveRequestDto representing all leave requests.
  */
  List<LeaveRequestDto> getAllLeaveRequests();

  /*
  * Retrieves all leave requests associated with a specific employee ID.
  * @param employeeId The unique identifier of the employee whose leave requests are to be retrieved.
  * @return A list of LeaveRequestDto representing the leave requests of the specified employee.
  */
  List<LeaveRequestDto> getLeaveRequestsByEmployeeId(Integer employeeId);

  /*
  * Approves a pending leave request identified by its unique ID and adds an optional comment.
  * @param id The unique identifier of the leave request to be approved.
  * @param comment An optional comment to be added to the leave request upon approval.
  * @return The updated LeaveRequestDto reflecting the approved status and any additional information.
  * @throws ResourceNotFoundException if no leave request is found with the given ID.
  * @throws BadRequestException if the leave request is not in a pending state and cannot be approved.
  */
  LeaveRequestDto approveLeaveRequest(Long id, String comment);

  /*
  * Rejects a pending leave request identified by its unique ID and adds an optional comment.
  * @param id The unique identifier of the leave request to be rejected.
  * @param comment An optional comment to be added to the leave request upon rejection.
  * @return The updated LeaveRequestDto reflecting the rejected status and any additional information.
  * @throws ResourceNotFoundException if no leave request is found with the given ID.
  * @throws BadRequestException if the leave request is not in a pending state and cannot be rejected.
  */
  LeaveRequestDto rejectLeaveRequest(Long id, String comment);

  /*
  * Cancels a pending leave request identified by its unique ID and adds an optional comment.
  * @param id The unique identifier of the leave request to be cancelled.
  * @param comment An optional comment to be added to the leave request upon cancellation.
  * @return The updated LeaveRequestDto reflecting the cancelled status and any additional information.
  * @throws ResourceNotFoundException if no leave request is found with the given ID.
  * @throws BadRequestException if the leave request is not in a approved state and cannot be cancelled.
  */
  LeaveRequestDto cancelLeaveRequest(Long id, String comment);
}
