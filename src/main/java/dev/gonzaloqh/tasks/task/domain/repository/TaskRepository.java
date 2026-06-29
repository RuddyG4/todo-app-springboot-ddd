package dev.gonzaloqh.tasks.task.domain.repository;

import dev.gonzaloqh.tasks.shared.domain.pagination.PageQuery;
import dev.gonzaloqh.tasks.shared.domain.pagination.PageResult;
import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.domain.model.TaskCriteria;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    Task save(Task task);

    Optional<Task> findById(Long id);

    PageResult<Task> findByCriteria(TaskCriteria criteria, PageQuery pageQuery);
}
