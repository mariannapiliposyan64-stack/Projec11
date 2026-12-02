package org.example.models.request;

import org.example.models.enums.InvoiceStatus;

public class InvoiceStatusRequest {
    private InvoiceStatus status;
    private String statusMessage; // JSON: status_message (minLength: 5, maxLength: 50, nullable)

    public InvoiceStatusRequest() {
    }

    public InvoiceStatusRequest(InvoiceStatus status, String statusMessage) {
        this.status = status;
        this.statusMessage = statusMessage;
    }

    public InvoiceStatus getStatus() { return status; }
    public void setStatus(InvoiceStatus status) { this.status = status; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }
}
