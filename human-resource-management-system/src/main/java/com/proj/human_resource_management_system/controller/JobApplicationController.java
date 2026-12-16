
package com.proj.human_resource_management_system.controller;

import com.proj.human_resource_management_system.dto.JobApplicationRequest;
import com.proj.human_resource_management_system.dto.JobApplicationResponse;
import com.proj.human_resource_management_system.enums.ApplicationStatus;
import com.proj.human_resource_management_system.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class JobApplicationController {

    private final JobApplicationService applicationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplicationResponse applyForJob(
            @Valid @RequestBody JobApplicationRequest request
    ) {
        return applicationService.applyForJob(request);
    }

    @GetMapping
    public List<JobApplicationResponse> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @GetMapping("/{id}")
    public JobApplicationResponse getApplicationById(
            @PathVariable Long id
    ) {
        return applicationService.getApplicationById(id);
    }

    @GetMapping("/candidate/{candidateId}")
    public List<JobApplicationResponse> getApplicationsByCandidate(
            @PathVariable Long candidateId
    ) {
        return applicationService.getApplicationsByCandidate(candidateId);
    }

    @GetMapping("/job/{jobId}")
    public List<JobApplicationResponse> getApplicationsByJob(
            @PathVariable Long jobId
    ) {
        return applicationService.getApplicationsByJob(jobId);
    }

    @PutMapping("/{id}/status")
    public JobApplicationResponse updateApplicationStatus(
            @PathVariable Long id,
            @RequestParam ApplicationStatus status,
            @RequestParam(required = false) String remarks
    ) {
        return applicationService.updateApplicationStatus(id, status, remarks);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
    }
}
