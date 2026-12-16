
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.PayrollRequest;
import com.proj.human_resource_management_system.dto.PayrollResponse;
import com.proj.human_resource_management_system.entity.Employee;
import com.proj.human_resource_management_system.entity.Payroll;
import com.proj.human_resource_management_system.enums.PayrollStatus;
import com.proj.human_resource_management_system.repository.EmployeeRepository;
import com.proj.human_resource_management_system.repository.PayrollRepository;
import com.proj.human_resource_management_system.service.PayrollService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PayrollServiceImpl implements PayrollService {

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public PayrollResponse createPayroll(PayrollRequest request) {

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        if (payrollRepository.existsByEmployeeIdAndMonthAndYear(
                request.getEmployeeId(), request.getMonth(), request.getYear())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Payroll already exists for this employee and month");
        }

        BigDecimal allowances = request.getAllowances() == null
                ? BigDecimal.ZERO : request.getAllowances();

        BigDecimal deductions = request.getDeductions() == null
                ? BigDecimal.ZERO : request.getDeductions();

        BigDecimal netSalary = request.getBasicSalary()
                .add(allowances)
                .subtract(deductions);

        if (netSalary.compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Deductions cannot exceed basic salary plus allowances");
        }

        Payroll payroll = Payroll.builder()
                .employee(employee)
                .month(request.getMonth())
                .year(request.getYear())
                .basicSalary(request.getBasicSalary())
                .allowances(allowances)
                .deductions(deductions)
                .netSalary(netSalary)
                .status(PayrollStatus.PENDING)
                .build();

        return mapToResponse(payrollRepository.save(payroll));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PayrollResponse> getAllPayrolls() {
        return payrollRepository.findAllByOrderByYearDescMonthDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PayrollResponse> getEmployeePayrolls(Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Employee not found");
        }

        return payrollRepository.findByEmployeeIdOrderByYearDescMonthDesc(employeeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PayrollResponse getPayrollById(Long id) {
        return mapToResponse(findPayroll(id));
    }

    @Override
    public PayrollResponse markAsPaid(Long id) {

        Payroll payroll = findPayroll(id);

        if (payroll.getStatus() == PayrollStatus.PAID) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Payroll is already marked as paid");
        }

        payroll.setStatus(PayrollStatus.PAID);
        payroll.setPaymentDate(LocalDate.now());

        return mapToResponse(payrollRepository.save(payroll));
    }

    private Payroll findPayroll(Long id) {
        return payrollRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Payroll not found"));
    }

    private PayrollResponse mapToResponse(Payroll payroll) {
        return PayrollResponse.builder()
                .id(payroll.getId())
                .employeeId(payroll.getEmployee().getId())
                .employeeName(payroll.getEmployee().getFullName())
                .month(payroll.getMonth())
                .year(payroll.getYear())
                .basicSalary(payroll.getBasicSalary())
                .allowances(payroll.getAllowances())
                .deductions(payroll.getDeductions())
                .netSalary(payroll.getNetSalary())
                .status(payroll.getStatus())
                .paymentDate(payroll.getPaymentDate())
                .build();
    }
}
