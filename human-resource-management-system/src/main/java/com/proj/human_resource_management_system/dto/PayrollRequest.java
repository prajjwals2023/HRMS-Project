
package com.proj.human_resource_management_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PayrollRequest {

    @NotNull
    private Long employeeId;

    @NotNull
    @Min(1)
    @Max(12)
    private Integer month;

    @NotNull
    @Min(2000)
    private Integer year;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal basicSalary;

    @DecimalMin("0.00")
    private BigDecimal allowances = BigDecimal.ZERO;

    @DecimalMin("0.00")
    private BigDecimal deductions = BigDecimal.ZERO;
}
