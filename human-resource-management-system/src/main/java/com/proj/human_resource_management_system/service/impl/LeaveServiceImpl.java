
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.LeaveRequest;
import com.proj.human_resource_management_system.dto.LeaveResponse;
import com.proj.human_resource_management_system.entity.Employee;
import com.proj.human_resource_management_system.entity.Leave;
import com.proj.human_resource_management_system.enums.LeaveStatus;
import com.proj.human_resource_management_system.repository.EmployeeRepository;
import com.proj.human_resource_management_system.repository.LeaveRepository;
import com.proj.human_resource_management_system.service.LeaveService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public LeaveResponse applyLeave(LeaveRequest request) {

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date cannot be before start date"
            );
        }

        if (request.getStartDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Leave start date cannot be in the past"
            );
        }

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"
                ));

        Leave leave = Leave.builder()
                .employee(employee)
                .leaveType(request.getLeaveType())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .status(LeaveStatus.PENDING)
                .appliedDate(LocalDate.now())
                .build();

        return mapToResponse(leaveRepository.save(leave));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveResponse> getAllLeaves() {
        return leaveRepository.findAllByOrderByAppliedDateDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveResponse> getEmployeeLeaves(Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee not found"
            );
        }

        return leaveRepository.findByEmployeeIdOrderByAppliedDateDesc(employeeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public LeaveResponse approveLeave(Long leaveId, String remarks) {

        Leave leave = findLeave(leaveId);

        if (leave.getStatus() != LeaveStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Only pending leave applications can be approved"
            );
        }

        leave.setStatus(LeaveStatus.APPROVED);
        leave.setRemarks(remarks);

        return mapToResponse(leaveRepository.save(leave));
    }

    @Override
    public LeaveResponse rejectLeave(Long leaveId, String remarks) {

        Leave leave = findLeave(leaveId);

        if (leave.getStatus() != LeaveStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Only pending leave applications can be rejected"
            );
        }

        leave.setStatus(LeaveStatus.REJECTED);
        leave.setRemarks(remarks);

        return mapToResponse(leaveRepository.save(leave));
    }

    private Leave findLeave(Long leaveId) {
        return leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Leave application not found"
                ));
    }

    private LeaveResponse mapToResponse(Leave leave) {

        return LeaveResponse.builder()
                .id(leave.getId())
                .employeeId(leave.getEmployee().getId())
                .employeeName(leave.getEmployee().getFullName())
                .leaveType(leave.getLeaveType())
                .startDate(leave.getStartDate())
                .endDate(leave.getEndDate())
                .reason(leave.getReason())
                .status(leave.getStatus())
                .appliedDate(leave.getAppliedDate())
                .remarks(leave.getRemarks())
                .build();
    }
}
