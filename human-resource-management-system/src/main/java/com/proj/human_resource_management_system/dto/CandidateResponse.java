
package com.proj.human_resource_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CandidateResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String resumeUrl;
    private String skills;
    private Integer experienceYears;
    private String currentCompany;
    private String highestQualification;
    private LocalDateTime createdAt;
}
