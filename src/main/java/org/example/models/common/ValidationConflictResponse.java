package org.example.models.common;

import java.util.List;
import java.util.Map;

/**
 * Represents 409 DuplicateConflictResponse or 422 UnprocessableEntityResponse.
 * Can contain either a single message or field-level validation messages.
 */
public class ValidationConflictResponse {
    private String message;
    private Map<String, List<String>> fieldErrors;

    public ValidationConflictResponse() {
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Map<String, List<String>> getFieldErrors() { return fieldErrors; }
    public void setFieldErrors(Map<String, List<String>> fieldErrors) { this.fieldErrors = fieldErrors; }
}
