
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.EmploymentStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EmployeeResponse {

    private Long id;
    private String employeeCode;
    private String fullName;
    private String email;
    private String phone;
    private String department;
    private String designation;
    private String address;
    private LocalDate joiningDate;
    private EmploymentStatus employmentStatus;
}
