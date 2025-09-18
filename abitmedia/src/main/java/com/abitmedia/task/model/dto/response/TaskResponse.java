package com.abitmedia.task.model.dto.response;

import lombok.Builder;
import java.time.Instant;

@Builder
public record TaskResponse(
        Long id,
        String title,
        String description,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
}
