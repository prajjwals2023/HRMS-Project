
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.JobApplicationRequest;
import com.proj.human_resource_management_system.dto.JobApplicationResponse;
import com.proj.human_resource_management_system.enums.ApplicationStatus;

import java.util.List;

public interface JobApplicationService {

    JobApplicationResponse applyForJob(JobApplicationRequest request);

    List<JobApplicationResponse> getAllApplications();

    JobApplicationResponse getApplicationById(Long id);

    List<JobApplicationResponse> getApplicationsByCandidate(Long candidateId);

    List<JobApplicationResponse> getApplicationsByJob(Long jobId);

    JobApplicationResponse updateApplicationStatus(
            Long id,
            ApplicationStatus status,
            String remarks
    );

    void deleteApplication(Long id);
}
