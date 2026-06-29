package dev.gonzaloqh.tasks.task.interface_.rest;

import dev.gonzaloqh.tasks.shared.pagination.PageResponse;
import dev.gonzaloqh.tasks.task.application.dto.CreateTaskRequest;
import dev.gonzaloqh.tasks.task.application.dto.TaskFilter;
import dev.gonzaloqh.tasks.task.application.dto.TaskResponse;
import dev.gonzaloqh.tasks.task.application.dto.UpdateTaskRequest;
import dev.gonzaloqh.tasks.task.application.usecase.*;
import dev.gonzaloqh.tasks.task.domain.model.TaskStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskByIdUseCase getTaskByIdUseCase;
    private final StartTaskUseCase startTaskUseCase;
    private final CompleteTaskUseCase completeTaskUseCase;
    private final SearchTasksUseCase searchTasksUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    @PostMapping
    public ResponseEntity<TaskResponse> create(
            @Valid @RequestBody CreateTaskRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createTaskUseCase.execute(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(getTaskByIdUseCase.execute(id));
    }

    @GetMapping
    public ResponseEntity<PageResponse<TaskResponse>> getAll(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort
    ) {
        TaskFilter filter = new TaskFilter(status, title);

        return ResponseEntity.ok(
                searchTasksUseCase.execute(filter, page, size, sort)
        );
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<TaskResponse> start(@PathVariable Long id) {
        return ResponseEntity.ok(startTaskUseCase.execute(id));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> complete(@PathVariable Long id) {
        return ResponseEntity.ok(completeTaskUseCase.execute(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request
    ) {
        return ResponseEntity.ok(updateTaskUseCase.execute(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TaskResponse> delete(@PathVariable Long id) {
        deleteTaskUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
