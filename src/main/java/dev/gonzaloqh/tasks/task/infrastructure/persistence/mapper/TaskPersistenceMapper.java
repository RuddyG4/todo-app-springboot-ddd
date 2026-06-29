package dev.gonzaloqh.tasks.task.infrastructure.persistence.mapper;

import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.infrastructure.persistence.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskPersistenceMapper {
    public TaskEntity toEntity(Task task) {
        TaskEntity entity = new TaskEntity();
        entity.setId(task.getId());
        entity.setTitle(task.getTitle());
        entity.setDescription(task.getDescription());
        entity.setStatus(task.getStatus());
        entity.setDeleted(task.isDeleted());
        entity.setCreatedAt(task.getCreatedAt());
        entity.setUpdatedAt(task.getUpdatedAt());
        return entity;
    }

    public Task toDomain(TaskEntity entity) {
        return new Task(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStatus(),
                entity.isDeleted(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
