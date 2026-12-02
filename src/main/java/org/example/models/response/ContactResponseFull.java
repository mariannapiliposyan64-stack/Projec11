package org.example.models.response;

import java.util.List;

public class ContactResponseFull extends ContactResponseAuthenticated {
    private UserResponse user;
    private List<ContactReplyResponse> replies;

    public ContactResponseFull() {
    }

    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }

    public List<ContactReplyResponse> getReplies() { return replies; }
    public void setReplies(List<ContactReplyResponse> replies) { this.replies = replies; }
}
