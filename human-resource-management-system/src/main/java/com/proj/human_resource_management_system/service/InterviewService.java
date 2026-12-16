
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.InterviewRequest;
import com.proj.human_resource_management_system.dto.InterviewResponse;
import com.proj.human_resource_management_system.enums.InterviewStatus;

import java.util.List;

public interface InterviewService {

    InterviewResponse scheduleInterview(InterviewRequest request);

    List<InterviewResponse> getAllInterviews();

    InterviewResponse getInterviewById(Long id);

    List<InterviewResponse> getInterviewsByApplication(Long applicationId);

    InterviewResponse updateInterview(
            Long id,
            InterviewRequest request
    );

    InterviewResponse updateInterviewResult(
            Long id,
            String feedback,
            Integer rating,
            InterviewStatus status
    );

    void deleteInterview(Long id);
}
