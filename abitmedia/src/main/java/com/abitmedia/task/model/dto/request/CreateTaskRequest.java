package com.abitmedia.task.model.dto.request;

import com.abitmedia.user.model.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTaskRequest(
        @NotBlank @NotNull
        String title,
        @NotBlank @NotNull
        String description
) {
}
