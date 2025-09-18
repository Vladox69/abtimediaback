package com.abitmedia.task.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateTaskRequest(
        @NotBlank @NotNull
        String title,
        @NotBlank @NotNull
        String description,
        @NotBlank @NotNull
        String status
) {
}
