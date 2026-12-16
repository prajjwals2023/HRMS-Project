
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.LeaveStatus;
import com.proj.human_resource_management_system.enums.LeaveType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class LeaveResponse {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private LeaveType leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private LeaveStatus status;
    private LocalDate appliedDate;
    private String remarks;
}
