
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findAllByOrderByYearDescMonthDesc();

    List<Payroll> findByEmployeeIdOrderByYearDescMonthDesc(Long employeeId);

    boolean existsByEmployeeIdAndMonthAndYear(
            Long employeeId, Integer month, Integer year);
}
