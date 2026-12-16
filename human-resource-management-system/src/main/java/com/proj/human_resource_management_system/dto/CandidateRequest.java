
package com.proj.human_resource_management_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CandidateRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    private String phone;

    private String resumeUrl;

    private String skills;

    @Min(0)
    private Integer experienceYears;

    private String currentCompany;

    private String highestQualification;
}
