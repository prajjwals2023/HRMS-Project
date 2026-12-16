
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.ReviewRating;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PerformanceReviewRequest {

    @NotNull
    private Long employeeId;

    @NotBlank
    private String reviewerName;

    @NotBlank
    private String reviewPeriod;

    @NotNull
    private ReviewRating rating;

    private String strengths;

    private String areasForImprovement;

    private String feedback;

    @NotNull
    private LocalDate reviewDate;
}
