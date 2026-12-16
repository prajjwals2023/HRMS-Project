
package com.proj.human_resource_management_system.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponse {

    private long totalEmployees;
    private long activeEmployees;
    private long inactiveEmployees;

    private long totalDepartments;

    private long totalAttendance;
    private long presentToday;
    private long absentToday;

    private long pendingLeaves;
    private long approvedLeaves;

    private long totalPayrollRecords;
    private long pendingPayroll;

    private long openJobs;
    private long totalCandidates;
    private long totalApplications;

    private long upcomingInterviews;
}
