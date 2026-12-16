
package com.proj.human_resource_management_system.controller;

import com.proj.human_resource_management_system.dto.PayrollRequest;
import com.proj.human_resource_management_system.dto.PayrollResponse;
import com.proj.human_resource_management_system.service.PayrollService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping
    public ResponseEntity<PayrollResponse> createPayroll(
            @Valid @RequestBody PayrollRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(payrollService.createPayroll(request));
    }

    @GetMapping
    public ResponseEntity<List<PayrollResponse>> getAllPayrolls() {
        return ResponseEntity.ok(payrollService.getAllPayrolls());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PayrollResponse> getPayrollById(
            @PathVariable Long id) {

        return ResponseEntity.ok(payrollService.getPayrollById(id));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PayrollResponse>> getEmployeePayrolls(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                payrollService.getEmployeePayrolls(employeeId));
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<PayrollResponse> markAsPaid(
            @PathVariable Long id) {

        return ResponseEntity.ok(payrollService.markAsPaid(id));
    }
}
