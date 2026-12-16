
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.JobOpeningRequest;
import com.proj.human_resource_management_system.dto.JobOpeningResponse;
import com.proj.human_resource_management_system.enums.JobStatus;

import java.util.List;

public interface JobOpeningService {

    JobOpeningResponse createJob(JobOpeningRequest request);

    List<JobOpeningResponse> getAllJobs();

    JobOpeningResponse getJobById(Long id);

    JobOpeningResponse updateJob(Long id, JobOpeningRequest request);

    void deleteJob(Long id);

    List<JobOpeningResponse> getJobsByStatus(JobStatus status);

    List<JobOpeningResponse> searchJobs(String keyword);

}
