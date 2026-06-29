package dev.gonzaloqh.tasks.shared.exception;

import dev.gonzaloqh.tasks.shared.infrastructure.exception.ProblemDetails;
import dev.gonzaloqh.tasks.task.domain.exception.TaskDomainException;
import dev.gonzaloqh.tasks.task.domain.exception.TaskNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskDomainException.class)
    public ResponseEntity<ProblemDetails> handleTaskDomainException(
            TaskDomainException ex,
            HttpServletRequest request
    ) {
        ProblemDetails problem = new ProblemDetails(
                "https://api.tasks/errors/domain-error",
                "Domain rule violated",
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getRequestURI(),
                null
        );

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ProblemDetails> handleTaskNotFoundException(
            TaskNotFoundException ex,
            HttpServletRequest request
    ) {
        ProblemDetails problem = new ProblemDetails(
                "https://api.tasks/errors/task-not-found",
                "Task not found",
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex) {
//
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error ->
//                errors.put(error.getField(), error.getDefaultMessage())
//        );
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("code", "VALIDATION_ERROR");
//        response.put("errors", errors);
//        response.put("timestamp", LocalDateTime.now());
//
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetails> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        ProblemDetails problem = new ProblemDetails(
                "https://api.tasks/errors/validation-error",
                "Validation failed",
                HttpStatus.BAD_REQUEST.value(),
                "One or more fields are invalid",
                request.getRequestURI(),
                errors
        );

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetails> handleGeneric(
            Exception ex,
            HttpServletRequest request
    ) {
        ProblemDetails problem = new ProblemDetails(
                "https://api.tasks/errors/internal-error",
                "Internal server error",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred",
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problem);
    }

}
