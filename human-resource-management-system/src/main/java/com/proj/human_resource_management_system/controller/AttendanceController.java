
package com.proj.human_resource_management_system.controller;

import com.proj.human_resource_management_system.dto.AttendanceResponse;
import com.proj.human_resource_management_system.service.AttendanceService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/check-in/{employeeId}")
    public ResponseEntity<AttendanceResponse> checkIn(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(
                attendanceService.checkIn(employeeId));
    }

    @PostMapping("/check-out/{employeeId}")
    public ResponseEntity<AttendanceResponse> checkOut(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(
                attendanceService.checkOut(employeeId));
    }

    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getAllAttendance() {
        return ResponseEntity.ok(
                attendanceService.getAllAttendance());
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AttendanceResponse>> getEmployeeAttendance(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(
                attendanceService.getEmployeeAttendance(employeeId));
    }

    @GetMapping("/date")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByDate(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return ResponseEntity.ok(
                attendanceService.getAttendanceByDate(date));
    }
}
