
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.JobOpening;
import com.proj.human_resource_management_system.enums.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobOpeningRepository extends JpaRepository<JobOpening, Long> {

    List<JobOpening> findByStatus(JobStatus status);

    List<JobOpening> findByJobTitleContainingIgnoreCase(String jobTitle);
}
