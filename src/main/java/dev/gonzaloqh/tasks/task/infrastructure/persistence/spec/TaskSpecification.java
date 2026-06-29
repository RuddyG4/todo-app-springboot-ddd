package dev.gonzaloqh.tasks.task.infrastructure.persistence.spec;

import dev.gonzaloqh.tasks.task.domain.model.TaskCriteria;
import dev.gonzaloqh.tasks.task.infrastructure.persistence.TaskEntity;
import org.springframework.data.jpa.domain.Specification;

public class TaskSpecification {

    public static Specification<TaskEntity> withCriteria(TaskCriteria criteria) {

        return (root, query, cb) -> {

            var predicates = cb.conjunction();

            predicates = cb.and(predicates,
                    cb.isFalse(root.get("deleted")));

            if (criteria.hasStatus()) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("status"), criteria.getStatus()));
            }

            if (criteria.hasTitle()) {
                predicates = cb.and(predicates,
                        cb.like(root.get("title"), "%" + criteria.getTitle() + "%"));
            }

            return predicates;
        };
    }
}