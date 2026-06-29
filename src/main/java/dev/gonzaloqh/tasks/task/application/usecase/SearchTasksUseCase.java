package dev.gonzaloqh.tasks.task.application.usecase;

import dev.gonzaloqh.tasks.shared.domain.pagination.PageQuery;
import dev.gonzaloqh.tasks.shared.domain.pagination.PageResult;
import dev.gonzaloqh.tasks.shared.pagination.PageResponse;
import dev.gonzaloqh.tasks.task.application.dto.TaskFilter;
import dev.gonzaloqh.tasks.task.application.dto.TaskResponse;
import dev.gonzaloqh.tasks.task.application.mapper.TaskMapper;
import dev.gonzaloqh.tasks.task.domain.exception.TaskDomainException;
import dev.gonzaloqh.tasks.task.domain.model.Task;
import dev.gonzaloqh.tasks.task.domain.model.TaskCriteria;
import dev.gonzaloqh.tasks.task.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SearchTasksUseCase {

    private final TaskRepository repository;
    private final TaskMapper mapper;
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "title", "status");

    public PageResponse<TaskResponse> execute(TaskFilter filter, int page, int size, String sort) {

        TaskCriteria criteria = new TaskCriteria(
                filter.status(),
                filter.title()
        );

        PageQuery pageQuery = buildPageQuery(page, size, sort);

        PageResult<Task> result = repository.findByCriteria(criteria, pageQuery);

        return new PageResponse<>(
                result.getContent().stream()
                        .map(task -> mapper.toResponse((dev.gonzaloqh.tasks.task.domain.model.Task) task))
                        .toList(),
                result.getPage(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    private PageQuery buildPageQuery(int page, int size, String sort) {
        String[] sortParts = sort.split(",");
        String sortBy = sortParts[0].trim();
        boolean asc = sortParts.length < 2 || sortParts[1].trim().equalsIgnoreCase("asc");

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new TaskDomainException("Invalid sort field: " + sortBy);
        }

        if (sortParts.length > 1
                && !sortParts[1].equalsIgnoreCase("asc")
                && !sortParts[1].equalsIgnoreCase("desc")) {
            throw new TaskDomainException("Sort direction must be asc or desc");
        }

        return new PageQuery(page, size, sortBy, asc);
    }
}
