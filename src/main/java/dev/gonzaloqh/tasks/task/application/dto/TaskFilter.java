package dev.gonzaloqh.tasks.task.application.dto;

import dev.gonzaloqh.tasks.task.domain.model.TaskStatus;

public record TaskFilter(
        TaskStatus status,
        String title
) {
}
