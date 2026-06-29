package dev.gonzaloqh.tasks.project.domain.model;

import dev.gonzaloqh.tasks.project.domain.exception.ProjectDomainException;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class Project {
    private Long id;
    private String name;
    private final Set<Long> memberIds;
    private final Set<Long> taskIds;
    private boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Project(
            Long id,
            String name,
            Set<Long> memberIds,
            Set<Long> taskIds,
            boolean deleted,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.name = validateName(name);
        this.memberIds = new HashSet<>(memberIds != null ? memberIds : Set.of());
        this.taskIds = new HashSet<>(taskIds != null ? taskIds : Set.of());
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Project create(String name, Long ownerId) {
        if (ownerId == null) {
            throw new ProjectDomainException("Owner is required");
        }

        Set<Long> members = new HashSet<>();
        members.add(ownerId);

        LocalDateTime now = LocalDateTime.now();

        return new Project(
                null,
                name,
                members,
                null,
                false,
                now,
                now
        );
    }

    // ========================
    // BEHAVIOR
    // ========================

    public void addMember(Long userId) {
        validateNotDeleted();

        if (userId == null) {
            throw new ProjectDomainException("UserId is required");
        }

        if (hasMember(userId)) {
            throw new ProjectDomainException("User already in project");
        }

        this.memberIds.add(userId);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeMember(Long userId) {
        validateNotDeleted();

        if (userId == null) {
            throw new ProjectDomainException("UserId is required");
        }

        if (!hasMember(userId)) {
            throw new ProjectDomainException("User is not part of the project");
        }

        this.memberIds.remove(userId);
        this.updatedAt = LocalDateTime.now();
    }

    public boolean hasMember(Long userId) {
        return this.memberIds.contains(userId);
    }

    public void delete() {
        if (this.deleted) {
            throw new ProjectDomainException("Project is already deleted");
        }

        this.deleted = true;
        this.updatedAt = LocalDateTime.now();
    }

    // ========================
    // VALIDATIONS
    // ========================

    private String validateName(String name) {
        if (name == null || name.isBlank() || name.length() > 100) {
            throw new ProjectDomainException("Project name is invalid");
        }
        return name;
    }

    private void validateNotDeleted() {
        if (this.deleted) {
            throw new ProjectDomainException("Cannot modify a deleted project");
        }
    }

    // ========================
    // GETTERS
    // ========================

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<Long> getMemberIds() {
        return Set.copyOf(memberIds);
    }

    public Set<Long> getTaskIds() {
        return Set.copyOf(taskIds);
    }

    public boolean isDeleted() {
        return deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // ========================
    // EQUALITY
    // ========================

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Project)) return false;
        Project project = (Project) o;
        return Objects.equals(id, project.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
