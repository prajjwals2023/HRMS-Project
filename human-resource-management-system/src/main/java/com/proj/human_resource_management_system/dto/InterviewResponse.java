
package com.proj.human_resource_management_system.dto;

import com.proj.human_resource_management_system.enums.InterviewStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InterviewResponse {

    private Long id;

    private Long applicationId;

    private String candidateName;

    private String jobTitle;

    private String interviewerName;

    private LocalDateTime interviewDateTime;

    private String interviewType;

    private String meetingLink;

    private String feedback;

    private Integer rating;

    private InterviewStatus status;

    private LocalDateTime createdAt;
}
