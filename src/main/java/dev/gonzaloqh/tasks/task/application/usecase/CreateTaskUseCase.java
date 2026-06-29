package dev.gonzaloqh.tasks.task.application.usecase;

import dev.gonzaloqh.tasks.task.application.dto.CreateTaskRequest;
import dev.gonzaloqh.tasks.task.application.dto.TaskResponse;
import dev.gonzaloqh.tasks.task.application.mapper.TaskMapper;
import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateTaskUseCase {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskResponse execute(CreateTaskRequest request) {

        Task task = Task.create(
                request.title(),
                request.description()
        );

        Task saved = taskRepository.save(task);

        return taskMapper.toResponse(saved);
    }
}
