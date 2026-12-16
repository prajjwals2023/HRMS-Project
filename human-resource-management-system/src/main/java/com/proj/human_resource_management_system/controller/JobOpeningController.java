
package com.proj.human_resource_management_system.controller;

import com.proj.human_resource_management_system.dto.JobOpeningRequest;
import com.proj.human_resource_management_system.dto.JobOpeningResponse;
import com.proj.human_resource_management_system.enums.JobStatus;
import com.proj.human_resource_management_system.service.JobOpeningService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class JobOpeningController {

    private final JobOpeningService jobOpeningService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobOpeningResponse createJob(
            @Valid @RequestBody JobOpeningRequest request
    ) {
        return jobOpeningService.createJob(request);
    }

    @GetMapping
    public List<JobOpeningResponse> getAllJobs() {
        return jobOpeningService.getAllJobs();
    }

    @GetMapping("/{id}")
    public JobOpeningResponse getJobById(@PathVariable Long id) {
        return jobOpeningService.getJobById(id);
    }

    @PutMapping("/{id}")
    public JobOpeningResponse updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobOpeningRequest request
    ) {
        return jobOpeningService.updateJob(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJob(@PathVariable Long id) {
        jobOpeningService.deleteJob(id);
    }

    @GetMapping("/status/{status}")
    public List<JobOpeningResponse> getJobsByStatus(
            @PathVariable JobStatus status
    ) {
        return jobOpeningService.getJobsByStatus(status);
    }

    @GetMapping("/search")
    public List<JobOpeningResponse> searchJobs(
            @RequestParam String keyword
    ) {
        return jobOpeningService.searchJobs(keyword);
    }
}
