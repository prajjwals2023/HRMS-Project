
package com.proj.human_resource_management_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class InterviewRequest {

    @NotNull
    private Long applicationId;

    @NotBlank
    private String interviewerName;

    @NotNull
    @Future
    private LocalDateTime interviewDateTime;

    @NotBlank
    private String interviewType;

    private String meetingLink;
}
