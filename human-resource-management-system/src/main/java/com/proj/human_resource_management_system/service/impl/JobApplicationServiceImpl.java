
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.JobApplicationRequest;
import com.proj.human_resource_management_system.dto.JobApplicationResponse;
import com.proj.human_resource_management_system.entity.Candidate;
import com.proj.human_resource_management_system.entity.JobApplication;
import com.proj.human_resource_management_system.entity.JobOpening;
import com.proj.human_resource_management_system.enums.ApplicationStatus;
import com.proj.human_resource_management_system.enums.JobStatus;
import com.proj.human_resource_management_system.repository.CandidateRepository;
import com.proj.human_resource_management_system.repository.JobApplicationRepository;
import com.proj.human_resource_management_system.repository.JobOpeningRepository;
import com.proj.human_resource_management_system.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final CandidateRepository candidateRepository;
    private final JobOpeningRepository jobOpeningRepository;

    @Override
    public JobApplicationResponse applyForJob(JobApplicationRequest request) {

        Candidate candidate = candidateRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        JobOpening job = jobOpeningRepository.findById(request.getJobOpeningId())
                .orElseThrow(() -> new RuntimeException("Job opening not found"));

        if (job.getStatus() != JobStatus.OPEN) {
            throw new RuntimeException("This job is not open for applications");
        }

        if (job.getApplicationDeadline() != null
                && job.getApplicationDeadline().isBefore(LocalDate.now())) {
            throw new RuntimeException("Application deadline has passed");
        }

        if (applicationRepository.existsByCandidateIdAndJobOpeningId(
                candidate.getId(), job.getId())) {
            throw new RuntimeException("Candidate has already applied for this job");
        }

        JobApplication application = JobApplication.builder()
                .candidate(candidate)
                .jobOpening(job)
                .status(ApplicationStatus.APPLIED)
                .remarks(request.getRemarks())
                .build();

        return mapToResponse(applicationRepository.save(application));
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getAllApplications() {
        return applicationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public JobApplicationResponse getApplicationById(Long id) {
        return mapToResponse(findApplication(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getApplicationsByCandidate(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobOpeningId(jobId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public JobApplicationResponse updateApplicationStatus(
            Long id,
            ApplicationStatus status,
            String remarks
    ) {
        JobApplication application = findApplication(id);

        application.setStatus(status);
        application.setRemarks(remarks);

        return mapToResponse(applicationRepository.save(application));
    }

    @Override
    public void deleteApplication(Long id) {
        applicationRepository.delete(findApplication(id));
    }

    private JobApplication findApplication(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with id: " + id));
    }

    private JobApplicationResponse mapToResponse(JobApplication application) {
        return JobApplicationResponse.builder()
                .id(application.getId())
                .candidateId(application.getCandidate().getId())
                .candidateName(application.getCandidate().getFullName())
                .candidateEmail(application.getCandidate().getEmail())
                .jobOpeningId(application.getJobOpening().getId())
                .jobTitle(application.getJobOpening().getJobTitle())
                .status(application.getStatus())
                .appliedAt(application.getAppliedAt())
                .remarks(application.getRemarks())
                .build();
    }
}
