
package com.proj.human_resource_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DepartmentRequest {

    @NotBlank
    private String name;

    private String description;

    private String managerName;
}
