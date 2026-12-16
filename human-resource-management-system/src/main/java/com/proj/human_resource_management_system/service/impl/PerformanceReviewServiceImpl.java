
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.PerformanceReviewRequest;
import com.proj.human_resource_management_system.dto.PerformanceReviewResponse;
import com.proj.human_resource_management_system.entity.Employee;
import com.proj.human_resource_management_system.entity.PerformanceReview;
import com.proj.human_resource_management_system.repository.EmployeeRepository;
import com.proj.human_resource_management_system.repository.PerformanceReviewRepository;
import com.proj.human_resource_management_system.service.PerformanceReviewService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PerformanceReviewServiceImpl implements PerformanceReviewService {

    private final PerformanceReviewRepository reviewRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public PerformanceReviewResponse createReview(PerformanceReviewRequest request) {

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        PerformanceReview review = PerformanceReview.builder()
                .employee(employee)
                .reviewerName(request.getReviewerName())
                .reviewPeriod(request.getReviewPeriod())
                .rating(request.getRating())
                .strengths(request.getStrengths())
                .areasForImprovement(request.getAreasForImprovement())
                .feedback(request.getFeedback())
                .reviewDate(request.getReviewDate())
                .build();

        return mapToResponse(reviewRepository.save(review));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PerformanceReviewResponse> getAllReviews() {

        return reviewRepository.findAllByOrderByReviewDateDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PerformanceReviewResponse> getEmployeeReviews(Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Employee not found");
        }

        return reviewRepository.findByEmployeeIdOrderByReviewDateDesc(employeeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PerformanceReviewResponse getReviewById(Long id) {

        PerformanceReview review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Performance review not found"));

        return mapToResponse(review);
    }

    private PerformanceReviewResponse mapToResponse(PerformanceReview review) {

        return PerformanceReviewResponse.builder()
                .id(review.getId())
                .employeeId(review.getEmployee().getId())
                .employeeName(review.getEmployee().getFullName())
                .reviewerName(review.getReviewerName())
                .reviewPeriod(review.getReviewPeriod())
                .rating(review.getRating())
                .strengths(review.getStrengths())
                .areasForImprovement(review.getAreasForImprovement())
                .feedback(review.getFeedback())
                .reviewDate(review.getReviewDate())
                .build();
    }
}
