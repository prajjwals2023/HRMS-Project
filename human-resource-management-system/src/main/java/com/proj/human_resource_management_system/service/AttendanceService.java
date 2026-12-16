
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.AttendanceResponse;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {

    AttendanceResponse checkIn(Long employeeId);

    AttendanceResponse checkOut(Long employeeId);

    List<AttendanceResponse> getAllAttendance();

    List<AttendanceResponse> getEmployeeAttendance(Long employeeId);

    List<AttendanceResponse> getAttendanceByDate(LocalDate date);
}
