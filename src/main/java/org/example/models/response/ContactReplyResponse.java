package org.example.models.response;

public class ContactReplyResponse {
    private String id;
    private String message;
    private String createdAt; // JSON: created_at
    private UserResponse user;

    public ContactReplyResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }
}
