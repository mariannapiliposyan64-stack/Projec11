package org.example.models.request;

import org.example.models.enums.ContactStatus;

public class ContactStatusRequest {
    private ContactStatus status;

    public ContactStatusRequest() {
    }

    public ContactStatusRequest(ContactStatus status) {
        this.status = status;
    }

    public ContactStatus getStatus() { return status; }
    public void setStatus(ContactStatus status) { this.status = status; }
}
