package com.ayush.firstApp.dto;

import java.time.Instant;
import java.util.Map;

public class ApiError {
    private int status;
    private String error;
    private String message;
    private Instant timestamp;
    private String path;
    private Map<String, String> validationErrors;

    public ApiError(int status, String error, String message, String path, Map<String, String> validationErrors) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = Instant.now();
        this.path = path;
        this.validationErrors = validationErrors;
    }

    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }
    public String getPath() { return path; }
    public Map<String, String> getValidationErrors() { return validationErrors; }
}
