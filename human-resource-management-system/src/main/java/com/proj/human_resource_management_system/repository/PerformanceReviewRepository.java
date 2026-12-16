
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PerformanceReviewRepository
        extends JpaRepository<PerformanceReview, Long> {

    List<PerformanceReview> findByEmployeeIdOrderByReviewDateDesc(Long employeeId);

    List<PerformanceReview> findAllByOrderByReviewDateDesc();
}
