package org.example.models.request;

public class ContactRequestAuthenticated {
    private String name;    // required, requires Authorization header
    private String subject;
    private String message;

    public ContactRequestAuthenticated() {
    }

    public ContactRequestAuthenticated(String name, String subject, String message) {
        this.name = name;
        this.subject = subject;
        this.message = message;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
