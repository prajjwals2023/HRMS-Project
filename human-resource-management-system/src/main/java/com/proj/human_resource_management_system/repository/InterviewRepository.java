
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.Interview;
import com.proj.human_resource_management_system.enums.InterviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewRepository extends JpaRepository<Interview, Long> {

    List<Interview> findByApplicationId(Long applicationId);

    List<Interview> findByStatus(InterviewStatus status);

    List<Interview> findAllByOrderByInterviewDateTimeAsc();
}
