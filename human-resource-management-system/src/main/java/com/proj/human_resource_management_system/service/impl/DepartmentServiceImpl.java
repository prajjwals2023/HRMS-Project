
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.DepartmentRequest;
import com.proj.human_resource_management_system.dto.DepartmentResponse;
import com.proj.human_resource_management_system.entity.Department;
import com.proj.human_resource_management_system.repository.DepartmentRepository;
import com.proj.human_resource_management_system.service.DepartmentService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {

        if (departmentRepository.existsByNameIgnoreCase(request.getName())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Department already exists");
        }

        Department department = Department.builder()
                .name(request.getName().trim())
                .description(request.getDescription())
                .managerName(request.getManagerName())
                .build();

        return mapToResponse(departmentRepository.save(department));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long id) {
        return mapToResponse(findDepartment(id));
    }

    @Override
    public DepartmentResponse updateDepartment(
            Long id, DepartmentRequest request) {

        Department department = findDepartment(id);

        if (departmentRepository.existsByNameIgnoreCaseAndIdNot(
                request.getName().trim(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Department name already exists");
        }

        department.setName(request.getName().trim());
        department.setDescription(request.getDescription());
        department.setManagerName(request.getManagerName());

        return mapToResponse(departmentRepository.save(department));
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = findDepartment(id);
        departmentRepository.delete(department);
    }

    private Department findDepartment(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Department not found"));
    }

    private DepartmentResponse mapToResponse(Department department) {
        return DepartmentResponse.builder()
                .id(department.getId())
                .name(department.getName())
                .description(department.getDescription())
                .managerName(department.getManagerName())
                .createdAt(department.getCreatedAt())
                .build();
    }
}
