package dev.gonzaloqh.tasks.task.domain.model;

import dev.gonzaloqh.tasks.task.domain.exception.CannotModifyCompletedTaskException;
import dev.gonzaloqh.tasks.task.domain.exception.InvalidTaskTitleException;
import dev.gonzaloqh.tasks.task.domain.exception.TaskDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void should_create_task_with_todo_status() {
        Task task = Task.create("Test", "desc");

        assertEquals(TaskStatus.TODO, task.getStatus());
    }

    @Test
    void should_fail_create_task_with_invalid_min_length_title() {
        assertThrows(
                InvalidTaskTitleException.class,
                () -> Task.create("T1", "desc")
        );
    }

    @Test
    void should_fail_create_task_with_invalid_max_length_title() {
        assertThrows(
                InvalidTaskTitleException.class,
                () -> Task.create("T".repeat(101), "desc")
        );
    }

    @Test
    void should_fail_create_when_description_too_long() {
        assertThrows(
                TaskDomainException.class,
                () -> Task.create("Valid Title", "A".repeat(256))
        );
    }

    // Start Task
    @Test
    void should_start_task() {
        Task task = Task.create("Test", "desc");

        task.start();

        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
    }

    @Test
    void should_fail_start_if_already_in_progress() {
        Task task = Task.create("Test", "desc");
        task.start();

        assertThrows(TaskDomainException.class, task::start);
    }

    @Test
    void should_fail_start_if_done() {
        Task task = Task.create("Test", "desc");

        task.start();
        task.complete();

        assertThrows(TaskDomainException.class, task::start);
    }

    // Complete Task
    @Test
    void should_complete_task() {
        Task task = Task.create("Test", "desc");
        task.start();

        task.complete();

        assertEquals(TaskStatus.DONE, task.getStatus());
    }

    @Test
    void should_fail_complete_if_not_in_progress() {
        Task task = Task.create("Test", "desc");

        assertThrows(TaskDomainException.class, task::complete);

        // Never mix two scenarios
        Task task2 = Task.create("Test", "desc");

        task2.start();
        task2.complete();

        assertThrows(TaskDomainException.class, task2::complete);
    }

    // Update Task
    @Test
    void should_update_title_and_description_when_valid() {
        Task task = Task.create("Test", "desc");

        task.updateInfo("New Title", "New Desc");

        assertEquals("New Title", task.getTitle());
        assertEquals("New Desc", task.getDescription());
    }

    @Test
    void should_fail_update_title_when_not_valid() {
        Task task = Task.create("Test", "desc");

        TaskDomainException ex = assertThrows(
                TaskDomainException.class,
                () -> task.updateInfo("T1", "New Desc")
        );

        assertEquals("Title must be between 3 and 100 characters", ex.getMessage());
    }

    @Test
    void should_fail_update_description_when_not_valid() {
        Task task = Task.create("Test", "desc");

        TaskDomainException ex = assertThrows(
                TaskDomainException.class,
                () -> task.updateInfo("New title", "A".repeat(256))
        );

        assertEquals("Description must be at most 255 characters", ex.getMessage());
    }

    @Test
    void should_fail_update_if_in_done() {
        Task task = Task.create("Test", "desc");

        task.start();
        task.complete();

        assertThrows(
                CannotModifyCompletedTaskException.class,
                () -> task.updateInfo("New Title", "New Desc")
        );
        assertEquals("Test", task.getTitle());
        assertEquals("desc", task.getDescription());
    }

    @Test
    void should_fail_update_title_if_in_progress() {
        Task task = Task.create("Test", "desc");

        task.start();

        TaskDomainException ex = assertThrows(
                TaskDomainException.class,
                () -> task.updateInfo("New Title", null)
        );

        assertEquals("Cannot change title while task is in progress", ex.getMessage());
        assertEquals("Test",  task.getTitle());
    }

    @Test
    void should_update_only_description_when_title_is_null() {
        Task task = Task.create("Test", "desc");

        task.updateInfo(null, "New description");

        assertEquals("New description", task.getDescription());
        assertEquals("Test", task.getTitle());
    }

    @Test
    void should_update_only_title_when_description_is_null() {
        Task task = Task.create("Test", "desc");

        task.updateInfo("New Title", null);

        assertEquals("New Title", task.getTitle());
        assertEquals("desc", task.getDescription());
    }
}
