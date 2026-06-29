package dev.gonzaloqh.tasks.task.domain.exception;

public class CannotModifyCompletedTaskException extends TaskDomainException {
    public CannotModifyCompletedTaskException() {
        super("Cannot modify a completed task");
    }
}
