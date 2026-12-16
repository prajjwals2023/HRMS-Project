
package com.proj.human_resource_management_system.repository;

import com.proj.human_resource_management_system.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeIdAndAttendanceDate(
            Long employeeId, LocalDate date);

    List<Attendance> findByEmployeeIdOrderByAttendanceDateDesc(
            Long employeeId);

    List<Attendance> findByAttendanceDate(LocalDate date);

    List<Attendance> findAllByOrderByAttendanceDateDesc();
}
