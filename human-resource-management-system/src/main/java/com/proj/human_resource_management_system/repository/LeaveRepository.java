
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByEmployeeIdOrderByAppliedDateDesc(Long employeeId);

    List<Leave> findAllByOrderByAppliedDateDesc();
}
