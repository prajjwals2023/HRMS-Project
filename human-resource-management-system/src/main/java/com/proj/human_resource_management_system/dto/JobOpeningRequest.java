
package com.proj.human_resource_management_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class JobOpeningRequest {

    @NotBlank
    private String jobTitle;

    @NotBlank
    private String description;

    @NotBlank
    private String department;

    private String location;

    private String employmentType;

    @NotNull
    @Min(1)
    private Integer vacancies;

    @DecimalMin("0.0")
    private BigDecimal salaryMin;

    @DecimalMin("0.0")
    private BigDecimal salaryMax;

    @FutureOrPresent
    private LocalDate applicationDeadline;
}
