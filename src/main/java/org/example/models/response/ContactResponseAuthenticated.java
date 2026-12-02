package org.example.models.response;

public class ContactResponseAuthenticated extends ContactResponse {
    private String userId; // JSON: user_id

    public ContactResponseAuthenticated() {
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
