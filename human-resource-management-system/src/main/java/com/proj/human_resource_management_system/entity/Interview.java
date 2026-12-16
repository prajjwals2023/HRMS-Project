
package com.proj.human_resource_management_system.entity;

import com.proj.human_resource_management_system.enums.InterviewStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "interviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private JobApplication application;

    @Column(nullable = false)
    private String interviewerName;

    @Column(nullable = false)
    private LocalDateTime interviewDateTime;

    private String interviewType;

    private String meetingLink;

    @Column(length = 2000)
    private String feedback;

    private Integer rating;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InterviewStatus status;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        if (status == null) {
            status = InterviewStatus.SCHEDULED;
        }
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
