package dev.gonzaloqh.tasks.task.domain.model;

import dev.gonzaloqh.tasks.task.domain.exception.CannotModifyCompletedTaskException;
import dev.gonzaloqh.tasks.task.domain.exception.InvalidTaskTitleException;
import dev.gonzaloqh.tasks.task.domain.exception.TaskDomainException;

import java.time.LocalDateTime;
import java.util.Objects;

public final class Task {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(Long id, String title, String description, TaskStatus status, boolean deleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = validateTitle(title);
        this.description = validateDescription(description);
        this.status = status;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Task create(String title, String description) {
        return new Task(null, title, description, TaskStatus.TODO, false, LocalDateTime.now(), LocalDateTime.now());
    }

    public void start() {
        validateNotDeletedOnUpdate();

        if (this.status != TaskStatus.TODO) {
            throw new TaskDomainException("Task must be TODO to start");
        }
        this.status = TaskStatus.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now();
    }

    public void complete() {
        validateNotDeletedOnUpdate();

        if (this.status != TaskStatus.IN_PROGRESS) {
            throw new TaskDomainException("Task must be IN_PROGRESS to complete");
        }
        this.status = TaskStatus.DONE;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateInfo(String title, String description) {
        validateNotDeletedOnUpdate();

        if (this.status == TaskStatus.DONE) {
            throw new CannotModifyCompletedTaskException();
        }

        if (this.status == TaskStatus.IN_PROGRESS && title != null) {
            throw new TaskDomainException("Cannot change title while task is in progress");
        }

        if (title != null) {
            this.title = validateTitle(title);
        }

        if (description != null) {
            this.description = validateDescription(description);
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void delete() {
        if (this.deleted) {
            throw new TaskDomainException("Task is already deleted");
        }
        this.deleted = true;
        this.updatedAt = LocalDateTime.now();
    }

    private String validateTitle(String title) {
        if (title == null || title.length() < 3 || title.length() > 100) {
            throw new InvalidTaskTitleException();
        }
        return title;
    }

    private String validateDescription(String description) {
        if (description != null && description.length() > 255) {
            throw new TaskDomainException("Description must be at most 255 characters");
        }
        return description;
    }

    private void validateNotDeletedOnUpdate() {
        if (this.deleted) {
            throw new TaskDomainException("Cannot modify a deleted task");
        }
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
