
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.LeaveRequest;
import com.proj.human_resource_management_system.dto.LeaveResponse;

import java.util.List;

public interface LeaveService {

    LeaveResponse applyLeave(LeaveRequest request);

    List<LeaveResponse> getAllLeaves();

    List<LeaveResponse> getEmployeeLeaves(Long employeeId);

    LeaveResponse approveLeave(Long leaveId, String remarks);

    LeaveResponse rejectLeave(Long leaveId, String remarks);
}
