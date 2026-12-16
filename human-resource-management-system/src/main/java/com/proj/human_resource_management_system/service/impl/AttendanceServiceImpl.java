
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.AttendanceResponse;
import com.proj.human_resource_management_system.entity.Attendance;
import com.proj.human_resource_management_system.entity.Employee;
import com.proj.human_resource_management_system.enums.AttendanceStatus;
import com.proj.human_resource_management_system.repository.AttendanceRepository;
import com.proj.human_resource_management_system.repository.EmployeeRepository;
import com.proj.human_resource_management_system.service.AttendanceService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceServiceImpl(
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public AttendanceResponse checkIn(Long employeeId) {

        Employee employee = getEmployee(employeeId);
        LocalDate today = LocalDate.now();

        if (attendanceRepository.findByEmployeeIdAndAttendanceDate(
                employeeId, today).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Attendance already marked");
        }

        LocalTime now = LocalTime.now();

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .attendanceDate(today)
                .checkIn(now)
                .status(now.isAfter(LocalTime.of(9, 30))
                        ? AttendanceStatus.LATE
                        : AttendanceStatus.PRESENT)
                .build();

        return mapToResponse(attendanceRepository.save(attendance));
    }

    @Override
    public AttendanceResponse checkOut(Long employeeId) {

        Attendance attendance = attendanceRepository
                .findByEmployeeIdAndAttendanceDate(
                        employeeId, LocalDate.now())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Please check in first"));

        if (attendance.getCheckOut() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Already checked out");
        }

        if (LocalTime.now().isBefore(attendance.getCheckIn())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid checkout time");
        }

        attendance.setCheckOut(LocalTime.now());

        long minutes = Duration.between(
                attendance.getCheckIn(),
                attendance.getCheckOut()
        ).toMinutes();

        if (minutes < 240) {
            attendance.setStatus(AttendanceStatus.HALF_DAY);
        }

        return mapToResponse(attendanceRepository.save(attendance));
    }

    @Override
    public List<AttendanceResponse> getAllAttendance() {

        return attendanceRepository.findAllByOrderByAttendanceDateDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<AttendanceResponse> getEmployeeAttendance(
            Long employeeId) {

        getEmployee(employeeId);

        return attendanceRepository
                .findByEmployeeIdOrderByAttendanceDateDesc(employeeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<AttendanceResponse> getAttendanceByDate(
            LocalDate date) {

        return attendanceRepository.findByAttendanceDate(date)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Employee getEmployee(Long employeeId) {

        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));
    }

    private AttendanceResponse mapToResponse(Attendance attendance) {

        Long workingMinutes = null;

        if (attendance.getCheckIn() != null &&
                attendance.getCheckOut() != null) {
            workingMinutes = Duration.between(
                    attendance.getCheckIn(),
                    attendance.getCheckOut()
            ).toMinutes();
        }

        return AttendanceResponse.builder()
                .id(attendance.getId())
                .employeeId(attendance.getEmployee().getId())
                .employeeName(attendance.getEmployee().getFullName())
                .attendanceDate(attendance.getAttendanceDate())
                .checkIn(attendance.getCheckIn())
                .checkOut(attendance.getCheckOut())
                .status(attendance.getStatus())
                .workingMinutes(workingMinutes)
                .build();
    }
}
