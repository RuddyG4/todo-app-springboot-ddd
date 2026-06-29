package dev.gonzaloqh.tasks.task.application.usecase;

import dev.gonzaloqh.tasks.task.application.dto.TaskResponse;
import dev.gonzaloqh.tasks.task.application.mapper.TaskMapper;
import dev.gonzaloqh.tasks.task.domain.exception.TaskNotFoundException;
import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompleteTaskUseCase {

    private final TaskRepository taskRepository;
    private final TaskMapper mapper;

    public TaskResponse execute(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.complete();

        Task updated = taskRepository.save(task);

        return mapper.toResponse(updated);
    }
}
