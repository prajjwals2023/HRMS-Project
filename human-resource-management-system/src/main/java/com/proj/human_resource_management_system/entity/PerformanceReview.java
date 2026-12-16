
package com.proj.human_resource_management_system.entity;

import com.proj.human_resource_management_system.enums.ReviewRating;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "performance_reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerformanceReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(nullable = false)
    private String reviewerName;

    @Column(nullable = false)
    private String reviewPeriod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReviewRating rating;

    @Column(length = 2000)
    private String strengths;

    @Column(length = 2000)
    private String areasForImprovement;

    @Column(length = 3000)
    private String feedback;

    @Column(nullable = false)
    private LocalDate reviewDate;
}
