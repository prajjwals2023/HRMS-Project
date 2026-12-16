
package com.proj.human_resource_management_system.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class JobApplicationRequest {

    @NotNull
    private Long candidateId;

    @NotNull
    private Long jobOpeningId;

    @Size(max = 1000)
    private String remarks;
}
