
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.JobOpeningRequest;
import com.proj.human_resource_management_system.dto.JobOpeningResponse;
import com.proj.human_resource_management_system.entity.JobOpening;
import com.proj.human_resource_management_system.enums.JobStatus;
import com.proj.human_resource_management_system.repository.JobOpeningRepository;
import com.proj.human_resource_management_system.service.JobOpeningService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JobOpeningServiceImpl implements JobOpeningService {

    private final JobOpeningRepository jobOpeningRepository;

    @Override
    public JobOpeningResponse createJob(JobOpeningRequest request) {
        JobOpening job = new JobOpening();
        mapRequestToEntity(request, job);
        return mapToResponse(jobOpeningRepository.save(job));
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobOpeningResponse> getAllJobs() {
        return jobOpeningRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public JobOpeningResponse getJobById(Long id) {
        return mapToResponse(findJob(id));
    }

    @Override
    public JobOpeningResponse updateJob(Long id, JobOpeningRequest request) {
        JobOpening job = findJob(id);
        mapRequestToEntity(request, job);
        return mapToResponse(jobOpeningRepository.save(job));
    }

    @Override
    public void deleteJob(Long id) {
        JobOpening job = findJob(id);
        jobOpeningRepository.delete(job);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobOpeningResponse> getJobsByStatus(JobStatus status) {
        return jobOpeningRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobOpeningResponse> searchJobs(String keyword) {
        return jobOpeningRepository
                .findByJobTitleContainingIgnoreCase(keyword)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private JobOpening findJob(Long id) {
        return jobOpeningRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job opening not found with id: " + id));
    }

    private void mapRequestToEntity(
            JobOpeningRequest request,
            JobOpening job
    ) {
        job.setJobTitle(request.getJobTitle());
        job.setDescription(request.getDescription());
        job.setDepartment(request.getDepartment());
        job.setLocation(request.getLocation());
        job.setEmploymentType(request.getEmploymentType());
        job.setVacancies(request.getVacancies());
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setApplicationDeadline(request.getApplicationDeadline());
    }

    private JobOpeningResponse mapToResponse(JobOpening job) {
        return JobOpeningResponse.builder()
                .id(job.getId())
                .jobTitle(job.getJobTitle())
                .description(job.getDescription())
                .department(job.getDepartment())
                .location(job.getLocation())
                .employmentType(job.getEmploymentType())
                .vacancies(job.getVacancies())
                .salaryMin(job.getSalaryMin())
                .salaryMax(job.getSalaryMax())
                .applicationDeadline(job.getApplicationDeadline())
                .status(job.getStatus())
                .createdAt(job.getCreatedAt())
                .build();
    }
}
