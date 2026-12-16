
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.PerformanceReviewRequest;
import com.proj.human_resource_management_system.dto.PerformanceReviewResponse;

import java.util.List;

public interface PerformanceReviewService {

    PerformanceReviewResponse createReview(PerformanceReviewRequest request);

    List<PerformanceReviewResponse> getAllReviews();

    List<PerformanceReviewResponse> getEmployeeReviews(Long employeeId);

    PerformanceReviewResponse getReviewById(Long id);
}
