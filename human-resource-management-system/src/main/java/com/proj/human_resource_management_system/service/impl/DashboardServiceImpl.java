
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.DashboardResponse;
import com.proj.human_resource_management_system.entity.*;
import com.proj.human_resource_management_system.enums.*;
import com.proj.human_resource_management_system.repository.*;
import com.proj.human_resource_management_system.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeaveRepository leaveRepository;
    private final PayrollRepository payrollRepository;
    private final JobOpeningRepository jobOpeningRepository;
    private final CandidateRepository candidateRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final InterviewRepository interviewRepository;

    @Override
    public DashboardResponse getDashboardSummary() {

        LocalDate today = LocalDate.now();

        long activeEmployees = employeeRepository.findAll().stream()
                .filter(e -> e.getEmploymentStatus() == EmploymentStatus.ACTIVE)
                .count();

        long inactiveEmployees = employeeRepository.findAll().stream()
                .filter(e -> e.getEmploymentStatus() == EmploymentStatus.INACTIVE)
                .count();

        long presentToday = attendanceRepository.findByAttendanceDate(today).stream()
                .filter(a -> a.getStatus() == AttendanceStatus.PRESENT
                        || a.getStatus() == AttendanceStatus.LATE)
                .count();

        long absentToday = attendanceRepository.findByAttendanceDate(today).stream()
                .filter(a -> a.getStatus() == AttendanceStatus.ABSENT)
                .count();

        long pendingLeaves = leaveRepository.findAll().stream()
                .filter(l -> l.getStatus() == LeaveStatus.PENDING)
                .count();

        long approvedLeaves = leaveRepository.findAll().stream()
                .filter(l -> l.getStatus() == LeaveStatus.APPROVED)
                .count();

        long pendingPayroll = payrollRepository.findAll().stream()
                .filter(p -> p.getStatus() == PayrollStatus.PENDING)
                .count();

        long openJobs = jobOpeningRepository.findByStatus(JobStatus.OPEN).size();

        long upcomingInterviews = interviewRepository
                .findAllByOrderByInterviewDateTimeAsc().stream()
                .filter(i -> i.getInterviewDateTime().isAfter(LocalDateTime.now())
                        && i.getStatus() == InterviewStatus.SCHEDULED)
                .count();

        return DashboardResponse.builder()
                .totalEmployees(employeeRepository.count())
                .activeEmployees(activeEmployees)
                .inactiveEmployees(inactiveEmployees)
                .totalDepartments(departmentRepository.count())
                .totalAttendance(attendanceRepository.count())
                .presentToday(presentToday)
                .absentToday(absentToday)
                .pendingLeaves(pendingLeaves)
                .approvedLeaves(approvedLeaves)
                .totalPayrollRecords(payrollRepository.count())
                .pendingPayroll(pendingPayroll)
                .openJobs(openJobs)
                .totalCandidates(candidateRepository.count())
                .totalApplications(jobApplicationRepository.count())
                .upcomingInterviews(upcomingInterviews)
                .build();
    }
}
