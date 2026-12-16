
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.InterviewRequest;
import com.proj.human_resource_management_system.dto.InterviewResponse;
import com.proj.human_resource_management_system.entity.Interview;
import com.proj.human_resource_management_system.entity.JobApplication;
import com.proj.human_resource_management_system.enums.InterviewStatus;
import com.proj.human_resource_management_system.repository.InterviewRepository;
import com.proj.human_resource_management_system.repository.JobApplicationRepository;
import com.proj.human_resource_management_system.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;
    private final JobApplicationRepository applicationRepository;

    @Override
    public InterviewResponse scheduleInterview(InterviewRequest request) {

        JobApplication application = applicationRepository
                .findById(request.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found"));

        Interview interview = Interview.builder()
                .application(application)
                .interviewerName(request.getInterviewerName())
                .interviewDateTime(request.getInterviewDateTime())
                .interviewType(request.getInterviewType())
                .meetingLink(request.getMeetingLink())
                .status(InterviewStatus.SCHEDULED)
                .build();

        return mapToResponse(interviewRepository.save(interview));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewResponse> getAllInterviews() {
        return interviewRepository.findAllByOrderByInterviewDateTimeAsc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public InterviewResponse getInterviewById(Long id) {
        return mapToResponse(findInterview(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewResponse> getInterviewsByApplication(Long applicationId) {
        return interviewRepository.findByApplicationId(applicationId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public InterviewResponse updateInterview(
            Long id,
            InterviewRequest request
    ) {
        Interview interview = findInterview(id);

        JobApplication application = applicationRepository
                .findById(request.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found"));

        interview.setApplication(application);
        interview.setInterviewerName(request.getInterviewerName());
        interview.setInterviewDateTime(request.getInterviewDateTime());
        interview.setInterviewType(request.getInterviewType());
        interview.setMeetingLink(request.getMeetingLink());

        return mapToResponse(interviewRepository.save(interview));
    }

    @Override
    public InterviewResponse updateInterviewResult(
            Long id,
            String feedback,
            Integer rating,
            InterviewStatus status
    ) {
        Interview interview = findInterview(id);

        if (rating != null && (rating < 1 || rating > 5)) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        interview.setFeedback(feedback);

        if (rating != null) {
            interview.setRating(rating);
        }

        if (status != null) {
            interview.setStatus(status);
        }

        return mapToResponse(interviewRepository.save(interview));
    }

    @Override
    public void deleteInterview(Long id) {
        interviewRepository.delete(findInterview(id));
    }

    private Interview findInterview(Long id) {
        return interviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Interview not found with id: " + id));
    }

    private InterviewResponse mapToResponse(Interview interview) {
        return InterviewResponse.builder()
                .id(interview.getId())
                .applicationId(interview.getApplication().getId())
                .candidateName(
                        interview.getApplication().getCandidate().getFullName()
                )
                .jobTitle(
                        interview.getApplication().getJobOpening().getJobTitle()
                )
                .interviewerName(interview.getInterviewerName())
                .interviewDateTime(interview.getInterviewDateTime())
                .interviewType(interview.getInterviewType())
                .meetingLink(interview.getMeetingLink())
                .feedback(interview.getFeedback())
                .rating(interview.getRating())
                .status(interview.getStatus())
                .createdAt(interview.getCreatedAt())
                .build();
    }
}
