package dev.gonzaloqh.tasks.task.application.dto;

import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
        String title,

        @Size(max = 255, message = "Description must be at most 255 characters")
        String description
) {
}
