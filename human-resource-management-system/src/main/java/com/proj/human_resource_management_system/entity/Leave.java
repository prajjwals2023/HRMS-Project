
package com.proj.human_resource_management_system.entity;

import com.proj.human_resource_management_system.enums.LeaveStatus;
import com.proj.human_resource_management_system.enums.LeaveType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "leaves")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeaveType leaveType;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false, length = 500)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeaveStatus status;

    private LocalDate appliedDate;

    private String remarks;

    @PrePersist
    public void onCreate() {
        if (status == null) status = LeaveStatus.PENDING;
        if (appliedDate == null) appliedDate = LocalDate.now();
    }
}
