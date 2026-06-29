# AGENTS.md

## Project Overview

This project is a **Spring Boot (4.0.6) backend application** built with a strong focus on:

* Clean Architecture (Hexagonal Architecture)
* Domain-Driven Design (DDD-lite)
* Production-ready API design
* High code quality and maintainability

The goal is **learning and practicing advanced backend engineering**, not just building a CRUD app.

---

## Project Goals

This project has one primary goal:

**Learn Spring Boot at an advanced level through deliberate practice**

Spring Boot is not used as a simple framework here, but as a tool to deeply understand:

- How real backend systems are designed
- How Spring abstractions work under the hood
- How to structure maintainable and scalable applications

---

### Secondary Goals

These support the main goal:

1. Apply **Hexagonal Architecture**
2. Model a **rich domain (behavior-driven, not anemic)**
3. Build **production-quality APIs**
4. Practice **real-world backend engineering patterns**

---

### Important

Decisions in this project should prioritize:

- Learning depth over simplicity
- Understanding over shortcuts
- Explicit design over "magic"

if a simpler approach hides important Spring concepts, prefer the more explicit one.

---

## Architecture

The project follows **Hexagonal Architecture** with clear separation of concerns:

### Layers

* **Domain**

  * Core business logic
  * Entities (e.g., `Task`)
  * Domain rules and invariants
  * Custom domain exceptions
  * No framework dependencies

* **Application**

  * Use cases (e.g., `CreateTaskUseCase`, `UpdateTaskUseCase`)
  * DTOs (Request/Response)
  * Orchestration logic
  * Depends only on domain interfaces

* **Infrastructure**

  * Persistence (JPA, Specifications)
  * Controllers (REST API)
  * Mappers
  * External integrations

* **Shared**

  * Cross-cutting concerns
  * Pagination (`PageQuery`, `PageResult`, `PageResponse`)
  * Exception handling (ProblemDetails / RFC 7807)

---

## Domain Design Principles

* The domain is **behavior-driven**, not CRUD-based
* Entities must **protect their invariants**
* All business rules must live inside the domain

### Example rules (Task)

* Cannot start if not `TODO`
* Cannot complete if not `IN_PROGRESS`
* Cannot modify if `DONE`
* Cannot change title if `IN_PROGRESS`

---

## Validation Strategy

Validation is split into two layers:

### 1. Input Validation (Application Layer)

* Implemented using `@Valid` and annotations like `@Size`
* Ensures request structure is valid
* Returns `400 VALIDATION_ERROR`

### 2. Domain Validation (Domain Layer)

* Enforced via methods inside entities
* Throws domain-specific exceptions
* Ensures business rules are always respected

Domain validation must NEVER depend on controllers or frameworks.

---

## Error Handling

The API uses **RFC 7807 (Problem Details)**.

Error types:

* `validation-error` → invalid input
* `domain-error` → business rule violation
* `internal-error` → unexpected failure

All errors must be handled through a **global exception handler**.

---

## Querying & Filtering

* Uses **Specification pattern** (Spring Data JPA)
* Filtering is done via:

  * `TaskCriteria` (domain)
  * `TaskSpecification` (infrastructure)

Pagination is handled via:

* `PageQuery` (input)
* `PageResult<T>` (domain)
* `PageResponse<T>` (API response)

---

## Update Strategy

* Uses **PATCH semantics**
* Partial updates allowed
* `null` means "do not update"
* Domain decides what can be updated

---

## Testing Strategy

### Domain Tests (Unit)

* Test behavior, not implementation
* Cover:

  * State transitions
  * Business rules
  * Edge cases

### Integration Tests (optional for now)

* Full flow (Controller → DB)
* No mocks for repository

---

## Anti-Patterns to Avoid

* Anemic domain models
* Business logic in controllers
* Direct entity mutation without rules
* Returning entities directly from controllers
* Skipping domain validation because of `@Valid`

---

## Design Guidelines

* One use case = one responsibility
* One test = one behavior
* Prefer to clarity over cleverness
* Keep domain independent of frameworks
* Use meaningful method names (behavior-driven)

---

## Future Improvements (Optional)

* Soft delete
* Auditing (createdAt, updatedAt)
* Integration testing (Testcontainers)
* Optimistic locking (concurrency)
* Logging and tracing

---

## Mindset

This project is about thinking like a **backend engineer**, not just writing code.

Always ask:

* Is this logic in the correct layer?
* Does the domain enforce the rule?
* Is this scalable and maintainable?

---

## Summary

This is a **learning-focused, architecture-driven backend project**.

Quality, clarity, and correctness are more important than speed or quantity of features.

---

## Decision-Making Guidelines for Agents

When suggesting changes or improvements, always prioritize:

1. **Learning value over convenience**
2. **Explicitness over abstraction**
3. **Understanding Spring internals when relevant**

Avoid:

- Hiding complexity behind libraries without explanation
- Over-simplifying solutions if it reduces learning
- Introducing tools that bypass core Spring concepts

Prefer:

- Native Spring features over external shortcuts
- Clear, layered designs
- Code that reveals how things work internally