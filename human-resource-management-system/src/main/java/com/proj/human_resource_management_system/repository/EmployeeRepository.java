
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    List<Employee> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String name, String email);
}
