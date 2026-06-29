package dev.gonzaloqh.tasks.task.domain.model;

public class TaskCriteria {

    private final TaskStatus status;
    private final String title;

    public TaskCriteria(TaskStatus status, String title) {
        this.status = status;
        this.title = title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getTitle() {
        return title;
    }

    public boolean hasStatus() {
        return status != null;
    }

    public boolean hasTitle() {
        return title != null && !title.isBlank();
    }
}