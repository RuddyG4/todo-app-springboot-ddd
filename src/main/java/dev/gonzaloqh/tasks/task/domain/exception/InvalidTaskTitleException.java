package dev.gonzaloqh.tasks.task.domain.exception;

public class InvalidTaskTitleException extends TaskDomainException {
    // Unnecessary class, maybe
    public InvalidTaskTitleException() {
        super("Title must be between 3 and 100 characters");
    }
}
