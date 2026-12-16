
package com.proj.human_resource_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class DepartmentResponse {

    private Long id;
    private String name;
    private String description;
    private String managerName;
    private LocalDateTime createdAt;
}
