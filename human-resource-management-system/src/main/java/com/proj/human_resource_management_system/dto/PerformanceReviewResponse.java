
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.ReviewRating;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PerformanceReviewResponse {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private String reviewerName;
    private String reviewPeriod;
    private ReviewRating rating;
    private String strengths;
    private String areasForImprovement;
    private String feedback;
    private LocalDate reviewDate;
}
