
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.ApplicationStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class JobApplicationResponse {

    private Long id;

    private Long candidateId;

    private String candidateName;

    private String candidateEmail;

    private Long jobOpeningId;

    private String jobTitle;

    private ApplicationStatus status;

    private LocalDateTime appliedAt;

    private String remarks;
}
