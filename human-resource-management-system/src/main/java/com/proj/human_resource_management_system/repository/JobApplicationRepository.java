
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.JobApplication;
import com.proj.human_resource_management_system.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByCandidateId(Long candidateId);

    List<JobApplication> findByJobOpeningId(Long jobOpeningId);

    List<JobApplication> findByStatus(ApplicationStatus status);

    boolean existsByCandidateIdAndJobOpeningId(
            Long candidateId,
            Long jobOpeningId
    );
}
