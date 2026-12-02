package org.example.models.common;

public class UpdateResponse {
    private boolean success;

    public UpdateResponse() {
    }

    public UpdateResponse(boolean success) {
        this.success = success;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
}
