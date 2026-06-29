package dev.gonzaloqh.tasks.task.application.usecase;

import dev.gonzaloqh.tasks.task.application.dto.TaskResponse;
import dev.gonzaloqh.tasks.task.application.dto.UpdateTaskRequest;
import dev.gonzaloqh.tasks.task.application.mapper.TaskMapper;
import dev.gonzaloqh.tasks.task.domain.exception.TaskNotFoundException;
import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateTaskUseCase {

    private final TaskRepository taskRepository;
    private final TaskMapper mapper;

    public TaskResponse execute(Long id, UpdateTaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.updateInfo(
                request.title(),
                request.description()
        );

        Task updated = taskRepository.save(task);

        return mapper.toResponse(updated);
    }
}
