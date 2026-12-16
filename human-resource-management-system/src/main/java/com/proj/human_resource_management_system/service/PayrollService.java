
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.PayrollRequest;
import com.proj.human_resource_management_system.dto.PayrollResponse;

import java.util.List;

public interface PayrollService {

    PayrollResponse createPayroll(PayrollRequest request);

    List<PayrollResponse> getAllPayrolls();

    List<PayrollResponse> getEmployeePayrolls(Long employeeId);

    PayrollResponse getPayrollById(Long id);

    PayrollResponse markAsPaid(Long id);
}
