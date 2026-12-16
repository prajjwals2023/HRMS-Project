
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.JobStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class JobOpeningResponse {

    private Long id;
    private String jobTitle;
    private String description;
    private String department;
    private String location;
    private String employmentType;
    private Integer vacancies;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private LocalDate applicationDeadline;
    private JobStatus status;
    private LocalDateTime createdAt;
}
