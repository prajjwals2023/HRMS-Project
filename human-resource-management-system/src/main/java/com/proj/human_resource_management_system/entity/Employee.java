
package com.proj.human_resource_management_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import com.proj.human_resource_management_system.enums.EmploymentStatus;
@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String employeeCode;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    private String department;

    private String designation;

    private String address;

    private LocalDate joiningDate;

    @Enumerated(EnumType.STRING)
    private EmploymentStatus employmentStatus;

    @PrePersist
    public void generateEmployeeCode() {
        if (employeeCode == null) {
            employeeCode = "EMP-" +
                    java.util.UUID.randomUUID()
                            .toString()
                            .substring(0, 8)
                            .toUpperCase();
        }

        if (employmentStatus == null) {
            employmentStatus = EmploymentStatus.ACTIVE;
        }
    }
}
