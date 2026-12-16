
package com.proj.human_resource_management_system.controller;

import com.proj.human_resource_management_system.dto.PerformanceReviewRequest;
import com.proj.human_resource_management_system.dto.PerformanceReviewResponse;
import com.proj.human_resource_management_system.service.PerformanceReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/performance-reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PerformanceReviewController {

    private final PerformanceReviewService performanceReviewService;

    @PostMapping
    public ResponseEntity<PerformanceReviewResponse> createReview(
            @Valid @RequestBody PerformanceReviewRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(performanceReviewService.createReview(request));
    }

    @GetMapping
    public ResponseEntity<List<PerformanceReviewResponse>> getAllReviews() {
        return ResponseEntity.ok(performanceReviewService.getAllReviews());
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PerformanceReviewResponse>> getEmployeeReviews(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                performanceReviewService.getEmployeeReviews(employeeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerformanceReviewResponse> getReviewById(
            @PathVariable Long id) {

        return ResponseEntity.ok(performanceReviewService.getReviewById(id));
    }
}
