package dev.gonzaloqh.tasks.task.infrastructure.persistence;

import dev.gonzaloqh.tasks.shared.domain.pagination.PageQuery;
import dev.gonzaloqh.tasks.shared.domain.pagination.PageResult;
import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.domain.model.TaskCriteria;
import dev.gonzaloqh.tasks.task.domain.repository.TaskRepository;
import dev.gonzaloqh.tasks.task.infrastructure.persistence.mapper.TaskPersistenceMapper;
import dev.gonzaloqh.tasks.task.infrastructure.persistence.spec.TaskSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskRepositoryImpl implements TaskRepository {

    private final JpaTaskRepository jpaRepository;
    private final TaskPersistenceMapper mapper;

    @Override
    public Task save(Task task) {

        TaskEntity entity = mapper.toEntity(task);

        TaskEntity saved = jpaRepository.save(entity);

        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return jpaRepository.findById(id)
                .filter(entity -> !entity.isDeleted())
                .map(mapper::toDomain);
    }

    @Override
    public PageResult<Task> findByCriteria(TaskCriteria criteria, PageQuery query) {

        Sort sort = Sort.by(
                query.isAscending() ? Sort.Direction.ASC : Sort.Direction.DESC,
                query.getSortBy()
        );

        PageRequest pageRequest = PageRequest.of(
                query.getPage(),
                query.getSize(),
                sort
        );

        Page<TaskEntity> result = jpaRepository.findAll(
                TaskSpecification.withCriteria(criteria),
                pageRequest
        );

        return new PageResult<>(
                result.getContent().stream().map(mapper::toDomain).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements()
        );
    }
}
