
package com.proj.human_resource_management_system.controller;

import com.proj.human_resource_management_system.dto.InterviewRequest;
import com.proj.human_resource_management_system.dto.InterviewResponse;
import com.proj.human_resource_management_system.enums.InterviewStatus;
import com.proj.human_resource_management_system.service.InterviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class InterviewController {

    private final InterviewService interviewService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InterviewResponse scheduleInterview(
            @Valid @RequestBody InterviewRequest request
    ) {
        return interviewService.scheduleInterview(request);
    }

    @GetMapping
    public List<InterviewResponse> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @GetMapping("/{id}")
    public InterviewResponse getInterviewById(@PathVariable Long id) {
        return interviewService.getInterviewById(id);
    }

    @GetMapping("/application/{applicationId}")
    public List<InterviewResponse> getInterviewsByApplication(
            @PathVariable Long applicationId
    ) {
        return interviewService.getInterviewsByApplication(applicationId);
    }

    @PutMapping("/{id}")
    public InterviewResponse updateInterview(
            @PathVariable Long id,
            @Valid @RequestBody InterviewRequest request
    ) {
        return interviewService.updateInterview(id, request);
    }

    @PutMapping("/{id}/result")
    public InterviewResponse updateInterviewResult(
            @PathVariable Long id,
            @RequestParam(required = false) String feedback,
            @RequestParam(required = false) Integer rating,
            @RequestParam(required = false) InterviewStatus status
    ) {
        return interviewService.updateInterviewResult(
                id, feedback, rating, status
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInterview(@PathVariable Long id) {
        interviewService.deleteInterview(id);
    }
}
