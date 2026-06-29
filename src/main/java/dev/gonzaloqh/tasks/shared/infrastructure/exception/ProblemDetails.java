package dev.gonzaloqh.tasks.shared.infrastructure.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ProblemDetails {

    private String type;
    private String title;
    private int status;
    private String detail;
    private String instance;
    private LocalDateTime timestamp;
    private Map<String, String> errors;

    public ProblemDetails(
            String type,
            String title,
            int status,
            String detail,
            String instance,
            Map<String, String> errors
    ) {
        this.type = type;
        this.title = title;
        this.status = status;
        this.detail = detail;
        this.instance = instance;
        this.errors = errors;
        this.timestamp = LocalDateTime.now();
    }

    public String getType() { return type; }
    public String getTitle() { return title; }
    public int getStatus() { return status; }
    public String getDetail() { return detail; }
    public String getInstance() { return instance; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Map<String, String> getErrors() { return errors; }
}
