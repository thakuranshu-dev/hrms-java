package com.hr.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hr.common.enums.LeaveRequestType;
import com.hr.persistence.entity.LeaveBalance;

import jakarta.persistence.LockModeType;

@Repository
public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Integer>{
  Optional<LeaveBalance> findByEmployeeIdAndLeaveTypeAndYear(Integer employeeId, LeaveRequestType leaveType, Integer year);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select lb from LeaveBalance lb where lb.employeeId = :employeeId and lb.leaveType = :leaveType and lb.year = :year")
  /*
    * This method is used to acquire a pessimistic write lock on the LeaveBalance record for the specified employee, leave type, and year. 
    * It ensures that when one transaction is updating the leave balance, other transactions will be blocked from reading or writing to the same record until the lock is released. 
    * This is crucial for maintaining data integrity when multiple transactions are trying to update the same leave balance concurrently.
    * @param employeeId The ID of the employee whose leave balance is being accessed.
    * @param leaveType The type of leave for which the balance is being accessed.
    * @param year The year for which the leave balance is being accessed.
    * @return An Optional containing the LeaveBalance if found, or empty if not found.
  */
  Optional<LeaveBalance> findForUpdate(@Param("employeeId") Integer employeeId, @Param("leaveType") LeaveRequestType leaveType, @Param("year") Integer year);
}
